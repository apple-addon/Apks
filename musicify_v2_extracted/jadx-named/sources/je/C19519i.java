package je;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.exoplayer2.C16311C;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p899ue.C23514c;

/* JADX INFO: renamed from: je.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19519i {

    /* JADX INFO: renamed from: b */
    public static boolean f62747b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f62748c = false;

    /* JADX INFO: renamed from: a */
    @Deprecated
    public static final AtomicBoolean f62746a = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    public static final AtomicBoolean f62749d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static boolean m25891a(Context context) {
        if (!f62748c) {
            try {
                PackageInfo packageInfoM29836b = C23514c.m29838a(context).m29836b(134217792, "com.google.android.gms");
                C19520j.m25893a(context);
                if (packageInfoM29836b == null || C19520j.m25894c(packageInfoM29836b, false) || !C19520j.m25894c(packageInfoM29836b, true)) {
                    f62747b = false;
                } else {
                    f62747b = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } finally {
                f62748c = true;
            }
        }
        return f62747b || !"user".equals(Build.TYPE);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25892b(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", C16311C.ROLE_FLAG_EASY_TO_READ).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }
}
