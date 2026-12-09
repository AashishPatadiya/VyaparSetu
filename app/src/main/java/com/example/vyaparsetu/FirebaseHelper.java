package com.example.vyaparsetu;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;

public class FirebaseHelper {

    private final SharedPreferences prefs;
    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    public interface AuthCallback {
        void onSuccess(User user);
        void onFailure(String errorMessage);
    }

    public interface VendorCallback {
        void onVendorsLoaded(List<Vendor> vendors);
        void onError(String error);
    }

    public FirebaseHelper(Context context) {
        this.prefs = context.getSharedPreferences("VyaparSetuPrefs", Context.MODE_PRIVATE);
        try {
            this.mAuth = FirebaseAuth.getInstance();
            this.mDatabase = FirebaseDatabase.getInstance().getReference("users");
        } catch (Exception e) {
            this.mAuth = null;
            this.mDatabase = null;
        }
    }

    public void registerUser(String name, String email, String password, String role, AuthCallback callback) {
        // Save local backup preferences
        prefs.edit()
                .putString("user_name_" + email, name)
                .putString("user_role_" + email, role)
                .putString("user_pass_" + email, password)
                .apply();

        if (mAuth != null) {
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && mAuth.getCurrentUser() != null) {
                            String uid = mAuth.getCurrentUser().getUid();
                            User user = new User(uid, name, email, role);
                            if (mDatabase != null) {
                                mDatabase.child(uid).setValue(user);
                                if ("Vendor".equalsIgnoreCase(role)) {
                                    DatabaseReference vendorsRef = FirebaseDatabase.getInstance().getReference("vendors");
                                    Vendor vendor = new Vendor(uid, name, "Apparel & Fabrics", "India", 5.0f, "", email, "Registered vendor business on VyaparSetu.");
                                    vendorsRef.child(uid).setValue(vendor);
                                }
                            }
                            callback.onSuccess(user);
                        } else {
                            String errorMsg = (task.getException() != null) ? task.getException().getMessage() : "Firebase Auth failed";
                            callback.onFailure(errorMsg);
                        }
                    });
        } else {
            callback.onFailure("Firebase SDK not initialized. Please paste your downloaded google-services.json file into app/ folder.");
        }
    }

    public void loginUser(String email, String password, String selectedRoleFallback, AuthCallback callback) {
        if (mAuth != null) {
            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && mAuth.getCurrentUser() != null) {
                            String uid = mAuth.getCurrentUser().getUid();
                            if (mDatabase != null) {
                                mDatabase.child(uid).get().addOnCompleteListener(dbTask -> {
                                    if (dbTask.isSuccessful() && dbTask.getResult().exists()) {
                                        User user = dbTask.getResult().getValue(User.class);
                                        if (user != null) {
                                            callback.onSuccess(user);
                                            return;
                                        }
                                    }
                                    String savedRole = prefs.getString("user_role_" + email, selectedRoleFallback);
                                    String savedName = prefs.getString("user_name_" + email, email);
                                    callback.onSuccess(new User(uid, savedName, email, savedRole));
                                });
                            } else {
                                String savedRole = prefs.getString("user_role_" + email, selectedRoleFallback);
                                String savedName = prefs.getString("user_name_" + email, email);
                                callback.onSuccess(new User(uid, savedName, email, savedRole));
                            }
                        } else {
                            String errorMsg = (task.getException() != null) ? task.getException().getMessage() : "Firebase Login failed";
                            callback.onFailure(errorMsg);
                        }
                    });
        } else {
            callback.onFailure("Firebase SDK not initialized. Please paste your downloaded google-services.json file into app/ folder.");
        }
    }

    public void getVendors(VendorCallback callback) {
        if (mDatabase != null) {
            DatabaseReference vendorsRef = FirebaseDatabase.getInstance().getReference("vendors");
            vendorsRef.get().addOnCompleteListener(task -> {
                if (task.isSuccessful() && task.getResult().exists()) {
                    List<Vendor> list = new ArrayList<>();
                    for (DataSnapshot snapshot : task.getResult().getChildren()) {
                        Vendor vendor = snapshot.getValue(Vendor.class);
                        if (vendor != null) {
                            list.add(vendor);
                        }
                    }
                    callback.onVendorsLoaded(list);
                } else {
                    seedDefaultVendors(callback);
                }
            });
        } else {
            // Fallback to sample local vendors if Firebase offline/not initialized
            callback.onVendorsLoaded(getSampleVendors());
        }
    }

    private void seedDefaultVendors(VendorCallback callback) {
        DatabaseReference vendorsRef = FirebaseDatabase.getInstance().getReference("vendors");
        List<Vendor> list = getSampleVendors();
        for (Vendor v : list) {
            if (v.getId() != null) {
                vendorsRef.child(v.getId()).setValue(v);
            }
        }
        callback.onVendorsLoaded(list);
    }

    public static List<Vendor> getSampleVendors() {
        List<Vendor> list = new ArrayList<>();
        list.add(new Vendor(
                "v1",
                "Royal Spice Catering & Events",
                "Catering",
                "Mumbai, Maharashtra",
                4.9f,
                "+91 98765 11223",
                "orders@royalspice.com",
                "Premium multi-cuisine catering services for weddings, corporate events, and parties with expert chefs and hygienic preparation."
        ));
        list.add(new Vendor(
                "v2",
                "Glamour Bridal & Ethnic Dresses",
                "Dresses",
                "Delhi NCR",
                4.8f,
                "+91 91234 33445",
                "contact@glamourdresses.in",
                "Exclusive wholesale designers of bridal lehengas, party wear gowns, ethnic sherwanis, and designer suits."
        ));
        list.add(new Vendor(
                "v3",
                "LensCraft Studio & Photography",
                "Photography",
                "Bangalore, Karnataka",
                4.7f,
                "+91 99887 55667",
                "capture@lenscraft.com",
                "Professional wedding cinematography, commercial product photography, and high-end drone coverage by experienced photographers."
        ));
        list.add(new Vendor(
                "v4",
                "Shree Ganesh Textiles",
                "Apparel & Fabrics",
                "Surat, Gujarat",
                4.8f,
                "+91 98765 43210",
                "contact@ganeshtextiles.com",
                "Leading wholesale manufacturers of cotton sarees, designer suits, and ethnic wear at factory prices with Pan-India shipping."
        ));
        list.add(new Vendor(
                "v5",
                "Annapurna Groceries & Food Supply",
                "Groceries & Food",
                "Indore, Madhya Pradesh",
                4.6f,
                "+91 91234 56789",
                "sales@annapurnafoods.in",
                "Direct farm suppliers of premium basmati rice, organic pulses, spices, and wholesale food grains with assured quality."
        ));
        return list;
    }
}
