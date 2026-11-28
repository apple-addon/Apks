package p384se;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f75676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f75677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f75678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f75679d;

    @TargetApi(26)
    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f75676a == null) {
            f75676a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f75676a.booleanValue();
        if (f75677b == null) {
            f75677b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f75677b.booleanValue();
    }
}
