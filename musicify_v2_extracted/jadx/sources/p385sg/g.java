package p385sg;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.p;
import p042bi.v;
import p042bi.x;
import p501yg.F;
import p501yg.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f75698a = new g();

    public static t a(g gVar, String str, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        gVar.getClass();
        t.a aVar = new t.a();
        aVar.f85595a = str;
        aVar.f85596b = i10;
        byte b10 = (byte) (aVar.f85599e | 1);
        aVar.f85597c = i11;
        aVar.f85598d = false;
        aVar.f85599e = (byte) (((byte) (b10 | 2)) | 4);
        return aVar.a();
    }

    public static ArrayList b(Context context) {
        l.g(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = x.f36258a;
        }
        ArrayList arrayListZ = v.Z(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListZ) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i10) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            t.a aVar = new t.a();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            aVar.f85595a = str2;
            aVar.f85596b = runningAppProcessInfo.pid;
            byte b10 = (byte) (aVar.f85599e | 1);
            aVar.f85597c = runningAppProcessInfo.importance;
            aVar.f85599e = (byte) (b10 | 2);
            aVar.f85598d = l.c(str2, str);
            aVar.f85599e = (byte) (aVar.f85599e | 4);
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    public final F.e.d.a.c c(Context context) {
        Object next;
        String processName;
        l.g(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = b(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((F.e.d.a.c) next).b() != iMyPid);
        F.e.d.a.c cVar = (F.e.d.a.c) next;
        if (cVar != null) {
            return cVar;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            processName = Process.myProcessName();
            l.f(processName, "{\n      Process.myProcessName()\n    }");
        } else {
            processName = Application.getProcessName();
            if (processName == null) {
                processName = "";
            }
        }
        return a(this, processName, iMyPid, 0, 12);
    }
}
