package Zg;

import Ck.q0;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f28575a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q0 f28576b;

    static {
        Kg.d dVar = new Kg.d();
        dVar.a(w.class, C2815g.f28507a);
        dVar.a(D.class, C2816h.f28511a);
        dVar.a(C2818j.class, C2813e.f28498a);
        dVar.a(C2810b.class, C2812d.f28491a);
        dVar.a(C2809a.class, C2811c.f28484a);
        dVar.a(q.class, C2814f.f28502a);
        dVar.f11017d = true;
        f28576b = new q0(dVar);
    }

    public static C2810b a(p229kg.f fVar) throws PackageManager.NameNotFoundException {
        Object next;
        String processName;
        fVar.a();
        Context context = fVar.f62893a;
        kotlin.jvm.internal.l.f(context, "firebaseApp.applicationContext");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = String.valueOf(packageInfo.getLongVersionCode());
        fVar.a();
        String str = fVar.f62895c.f62907b;
        kotlin.jvm.internal.l.f(str, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.l.f(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.l.f(RELEASE, "RELEASE");
        p pVar = p.LOG_ENVIRONMENT_PROD;
        kotlin.jvm.internal.l.f(packageName, "packageName");
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.l.f(MANUFACTURER, "MANUFACTURER");
        fVar.a();
        int iMyPid = Process.myPid();
        Iterator it = r.a(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((q) next).f28537b != iMyPid);
        q qVar = (q) next;
        if (qVar == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                processName = Process.myProcessName();
                kotlin.jvm.internal.l.f(processName, "myProcessName()");
            } else {
                processName = Application.getProcessName();
                if (processName == null && (processName = p384se.f.a()) == null) {
                    processName = "";
                }
            }
            qVar = new q(processName, iMyPid, 0, false);
        }
        fVar.a();
        return new C2810b(str, pVar, new C2809a(packageName, str2, strValueOf, qVar, r.a(context)));
    }
}
