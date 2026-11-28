package p534Zg;

import android.app.ActivityManager;
import android.content.Context;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Zg.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8334r {
    /* JADX INFO: renamed from: a */
    public static ArrayList m10865a(Context context) {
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
            String str2 = runningAppProcessInfo.processName;
            C19981l.m26524f(str2, "runningAppProcessInfo.processName");
            arrayList2.add(new C8333q(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, C19981l.m26521c(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }
}
