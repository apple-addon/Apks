package sg;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p978yg.AbstractC25403F;
import p978yg.C25424t;

/* JADX INFO: renamed from: sg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23203g {

    /* JADX INFO: renamed from: a */
    public static final C23203g f77432a = new C23203g();

    /* JADX INFO: renamed from: a */
    public static C25424t m29496a(C23203g c23203g, String str, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        c23203g.getClass();
        C25424t.a aVar = new C25424t.a();
        aVar.f87496a = str;
        aVar.f87497b = i10;
        byte b10 = (byte) (aVar.f87500e | 1);
        aVar.f87498c = i11;
        aVar.f87499d = false;
        aVar.f87500e = (byte) (((byte) (b10 | 2)) | 4);
        return aVar.m31566a();
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m29497b(Context context) {
        C19981l.m26525g(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = C10085x.f36819a;
        }
        ArrayList arrayListM14444Z = C10083v.m14444Z(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListM14444Z) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i10) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            C25424t.a aVar = new C25424t.a();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            aVar.f87496a = str2;
            aVar.f87497b = runningAppProcessInfo.pid;
            byte b10 = (byte) (aVar.f87500e | 1);
            aVar.f87498c = runningAppProcessInfo.importance;
            aVar.f87500e = (byte) (b10 | 2);
            aVar.f87499d = C19981l.m26521c(str2, str);
            aVar.f87500e = (byte) (aVar.f87500e | 4);
            arrayList2.add(aVar.m31566a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.d.a.c m29498c(Context context) {
        Object next;
        String processName;
        C19981l.m26525g(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = m29497b(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AbstractC25403F.e.d.a.c) next).mo31538b() != iMyPid);
        AbstractC25403F.e.d.a.c cVar = (AbstractC25403F.e.d.a.c) next;
        if (cVar != null) {
            return cVar;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            processName = Process.myProcessName();
            C19981l.m26524f(processName, "{\n      Process.myProcessName()\n    }");
        } else {
            processName = Application.getProcessName();
            if (processName == null) {
                processName = "";
            }
        }
        return m29496a(this, processName, iMyPid, 0, 12);
    }
}
