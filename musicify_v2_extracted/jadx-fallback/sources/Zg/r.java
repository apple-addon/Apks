package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static java.util.ArrayList a(android.content.Context r7) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            android.content.pm.ApplicationInfo r0 = r7.getApplicationInfo()
            int r0 = r0.uid
            android.content.pm.ApplicationInfo r1 = r7.getApplicationInfo()
            java.lang.String r1 = r1.processName
            java.lang.String r2 = "activity"
            java.lang.Object r7 = r7.getSystemService(r2)
            boolean r2 = r7 instanceof android.app.ActivityManager
            r3 = 0
            if (r2 == 0) goto L1f
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7
            goto L20
        L1f:
            r7 = r3
        L20:
            if (r7 == 0) goto L26
            java.util.List r3 = r7.getRunningAppProcesses()
        L26:
            if (r3 != 0) goto L2a
            bi.x r3 = p042bi.x.f36258a
        L2a:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r7 = p042bi.v.Z(r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r7 = r7.iterator()
        L39:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r7.next()
            r4 = r3
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
            int r4 = r4.uid
            if (r4 != r0) goto L39
            r2.add(r3)
            goto L39
        L4e:
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r2, r0)
            r7.<init>(r0)
            java.util.Iterator r0 = r2.iterator()
        L5d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L83
            java.lang.Object r2 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            Zg.q r3 = new Zg.q
            java.lang.String r4 = r2.processName
            java.lang.String r5 = "runningAppProcessInfo.processName"
            kotlin.jvm.internal.l.f(r4, r5)
            int r5 = r2.pid
            int r6 = r2.importance
            java.lang.String r2 = r2.processName
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            r3.<init>(r4, r5, r6, r2)
            r7.add(r3)
            goto L5d
        L83:
            return r7
    }
}
