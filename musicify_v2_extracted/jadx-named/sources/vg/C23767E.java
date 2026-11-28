package vg;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import kg.C19945f;
import p452Ve.C7202l;

/* JADX INFO: renamed from: vg.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23767E {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f79519a;

    /* JADX INFO: renamed from: b */
    public final C19945f f79520b;

    /* JADX INFO: renamed from: c */
    public final Object f79521c;

    /* JADX INFO: renamed from: d */
    public C7202l<Void> f79522d;

    /* JADX INFO: renamed from: e */
    public boolean f79523e;

    /* JADX INFO: renamed from: f */
    public Boolean f79524f;

    /* JADX INFO: renamed from: g */
    public final C7202l<Void> f79525g;

    public C23767E(C19945f c19945f) {
        Object obj = new Object();
        this.f79521c = obj;
        this.f79522d = new C7202l<>();
        this.f79523e = false;
        this.f79525g = new C7202l<>();
        c19945f.m26416a();
        Context context = c19945f.f64510a;
        this.f79520b = c19945f;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f79519a = sharedPreferences;
        Boolean boolValueOf = sharedPreferences.contains("firebase_crashlytics_collection_enabled") ? Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true)) : null;
        this.f79524f = boolValueOf == null ? m30126a(context) : boolValueOf;
        synchronized (obj) {
            try {
                if (m30127b()) {
                    this.f79522d.m9688d(null);
                    this.f79523e = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m30126a(Context context) {
        Boolean boolValueOf;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            boolValueOf = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (boolValueOf == null) {
            return null;
        }
        return Boolean.valueOf(Boolean.TRUE.equals(boolValueOf));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m30127b() {
        boolean zM26420g;
        Boolean bool = this.f79524f;
        if (bool != null) {
            zM26420g = bool.booleanValue();
        } else {
            try {
                zM26420g = this.f79520b.m26420g();
            } catch (IllegalStateException unused) {
                zM26420g = false;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        return zM26420g;
    }
}
