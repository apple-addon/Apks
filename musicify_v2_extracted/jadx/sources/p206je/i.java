package p206je;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p423ue.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f61158b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f61159c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final AtomicBoolean f61157a = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f61160d = new AtomicBoolean();

    public static boolean a(Context context) {
        if (!f61159c) {
            try {
                PackageInfo packageInfoB = c.a(context).b(134217792, "com.google.android.gms");
                j.a(context);
                if (packageInfoB == null || j.c(packageInfoB, false) || !j.c(packageInfoB, true)) {
                    f61158b = false;
                } else {
                    f61158b = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } finally {
                f61159c = true;
            }
        }
        return f61158b || !"user".equals(Build.TYPE);
    }

    public static boolean b(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", C.ROLE_FLAG_EASY_TO_READ).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }
}
