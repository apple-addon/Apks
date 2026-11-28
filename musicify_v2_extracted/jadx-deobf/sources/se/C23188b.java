package se;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: se.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23188b {

    /* JADX INFO: renamed from: a */
    public static Boolean f77410a;

    /* JADX INFO: renamed from: b */
    public static Boolean f77411b;

    /* JADX INFO: renamed from: c */
    public static Boolean f77412c;

    /* JADX INFO: renamed from: d */
    public static Boolean f77413d;

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public static boolean m29487a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f77410a == null) {
            f77410a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f77410a.booleanValue();
        if (f77411b == null) {
            f77411b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f77411b.booleanValue();
    }
}
