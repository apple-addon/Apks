package androidx.mediarouter.app;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f32154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f32155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f32156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f32157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f32158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f32159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f32160g;

    public static boolean a(Resources resources) {
        boolean z10 = false;
        if (resources == null) {
            return false;
        }
        if (f32157d == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z10 = true;
            }
            f32157d = Boolean.valueOf(z10);
        }
        return f32157d.booleanValue();
    }

    public static boolean b(Context context) {
        Resources resources = context.getResources();
        if (resources == null) {
            return false;
        }
        if (f32155b == null) {
            f32155b = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || a(resources));
        }
        return f32155b.booleanValue();
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f32160g == null) {
            f32160g = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return f32160g.booleanValue();
    }
}
