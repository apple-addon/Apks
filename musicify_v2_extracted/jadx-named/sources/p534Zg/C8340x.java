package p534Zg;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import java.util.Iterator;
import kg.C19945f;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0711q0;
import p229Kg.C3317d;
import se.C23192f;

/* JADX INFO: renamed from: Zg.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8340x {

    /* JADX INFO: renamed from: a */
    public static final C8340x f28982a = new C8340x();

    /* JADX INFO: renamed from: b */
    public static final C0711q0 f28983b;

    static {
        C3317d c3317d = new C3317d();
        c3317d.mo4746a(C8339w.class, C8323g.f28914a);
        c3317d.mo4746a(C8308D.class, C8324h.f28918a);
        c3317d.mo4746a(C8326j.class, C8321e.f28905a);
        c3317d.mo4746a(C8318b.class, C8320d.f28898a);
        c3317d.mo4746a(C8317a.class, C8319c.f28891a);
        c3317d.mo4746a(C8333q.class, C8322f.f28909a);
        c3317d.f11142d = true;
        f28983b = new C0711q0(c3317d);
    }

    /* JADX INFO: renamed from: a */
    public static C8318b m10868a(C19945f c19945f) throws PackageManager.NameNotFoundException {
        Object next;
        String processName;
        c19945f.m26416a();
        Context context = c19945f.f64510a;
        C19981l.m26524f(context, "firebaseApp.applicationContext");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = String.valueOf(packageInfo.getLongVersionCode());
        c19945f.m26416a();
        String str = c19945f.f64512c.f64524b;
        C19981l.m26524f(str, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        C19981l.m26524f(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        C19981l.m26524f(RELEASE, "RELEASE");
        EnumC8332p enumC8332p = EnumC8332p.LOG_ENVIRONMENT_PROD;
        C19981l.m26524f(packageName, "packageName");
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        C19981l.m26524f(MANUFACTURER, "MANUFACTURER");
        c19945f.m26416a();
        int iMyPid = Process.myPid();
        Iterator it = C8334r.m10865a(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C8333q) next).f28944b != iMyPid);
        C8333q c8333q = (C8333q) next;
        if (c8333q == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                processName = Process.myProcessName();
                C19981l.m26524f(processName, "myProcessName()");
            } else {
                processName = Application.getProcessName();
                if (processName == null && (processName = C23192f.m29490a()) == null) {
                    processName = "";
                }
            }
            c8333q = new C8333q(processName, iMyPid, 0, false);
        }
        c19945f.m26416a();
        return new C8318b(str, enumC8332p, new C8317a(packageName, str2, strValueOf, c8333q, C8334r.m10865a(context)));
    }
}
