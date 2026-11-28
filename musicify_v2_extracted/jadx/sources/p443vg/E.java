package p443vg;

import Ve.l;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import p229kg.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f77757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f77758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f77759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l<Void> f77760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f77761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f77762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l<Void> f77763g;

    public E(f fVar) {
        Object obj = new Object();
        this.f77759c = obj;
        this.f77760d = new l<>();
        this.f77761e = false;
        this.f77763g = new l<>();
        fVar.a();
        Context context = fVar.f62893a;
        this.f77758b = fVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f77757a = sharedPreferences;
        Boolean boolValueOf = sharedPreferences.contains("firebase_crashlytics_collection_enabled") ? Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true)) : null;
        this.f77762f = boolValueOf == null ? a(context) : boolValueOf;
        synchronized (obj) {
            try {
                if (b()) {
                    this.f77760d.d(null);
                    this.f77761e = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Boolean a(Context context) {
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

    public final synchronized boolean b() {
        boolean zG;
        Boolean bool = this.f77762f;
        if (bool != null) {
            zG = bool.booleanValue();
        } else {
            try {
                zG = this.f77758b.g();
            } catch (IllegalStateException unused) {
                zG = false;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        return zG;
    }
}
