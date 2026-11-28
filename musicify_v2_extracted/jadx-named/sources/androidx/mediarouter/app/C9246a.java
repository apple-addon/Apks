package androidx.mediarouter.app;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: renamed from: androidx.mediarouter.app.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9246a {

    /* JADX INFO: renamed from: a */
    public static Boolean f32639a;

    /* JADX INFO: renamed from: b */
    public static Boolean f32640b;

    /* JADX INFO: renamed from: c */
    public static Boolean f32641c;

    /* JADX INFO: renamed from: d */
    public static Boolean f32642d;

    /* JADX INFO: renamed from: e */
    public static Boolean f32643e;

    /* JADX INFO: renamed from: f */
    public static Boolean f32644f;

    /* JADX INFO: renamed from: g */
    public static Boolean f32645g;

    /* JADX INFO: renamed from: a */
    public static boolean m13051a(Resources resources) {
        boolean z10 = false;
        if (resources == null) {
            return false;
        }
        if (f32642d == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z10 = true;
            }
            f32642d = Boolean.valueOf(z10);
        }
        return f32642d.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13052b(Context context) {
        Resources resources = context.getResources();
        if (resources == null) {
            return false;
        }
        if (f32640b == null) {
            f32640b = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || m13051a(resources));
        }
        return f32640b.booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m13053c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f32645g == null) {
            f32645g = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return f32645g.booleanValue();
    }
}
