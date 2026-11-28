package p385sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p385sg.g f75698a = null;

    static {
            sg.g r0 = new sg.g
            r0.<init>()
            p385sg.g.f75698a = r0
            return
    }

    public static p501yg.t a(p385sg.g r1, java.lang.String r2, int r3, int r4, int r5) {
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L6
            r4 = r0
        L6:
            r1.getClass()
            yg.t$a r1 = new yg.t$a
            r1.<init>()
            r1.f85595a = r2
            r1.f85596b = r3
            byte r2 = r1.f85599e
            r2 = r2 | 1
            byte r2 = (byte) r2
            r1.f85597c = r4
            r2 = r2 | 2
            byte r2 = (byte) r2
            r1.f85598d = r0
            r2 = r2 | 4
            byte r2 = (byte) r2
            r1.f85599e = r2
            yg.t r1 = r1.a()
            return r1
    }

    public static java.util.ArrayList b(android.content.Context r6) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            android.content.pm.ApplicationInfo r0 = r6.getApplicationInfo()
            int r0 = r0.uid
            android.content.pm.ApplicationInfo r1 = r6.getApplicationInfo()
            java.lang.String r1 = r1.processName
            java.lang.String r2 = "activity"
            java.lang.Object r6 = r6.getSystemService(r2)
            boolean r2 = r6 instanceof android.app.ActivityManager
            r3 = 0
            if (r2 == 0) goto L1f
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6
            goto L20
        L1f:
            r6 = r3
        L20:
            if (r6 == 0) goto L26
            java.util.List r3 = r6.getRunningAppProcesses()
        L26:
            if (r3 != 0) goto L2a
            bi.x r3 = p042bi.x.f36258a
        L2a:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r6 = p042bi.v.Z(r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r6 = r6.iterator()
        L39:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r6.next()
            r4 = r3
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
            int r4 = r4.uid
            if (r4 != r0) goto L39
            r2.add(r3)
            goto L39
        L4e:
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r2, r0)
            r6.<init>(r0)
            java.util.Iterator r0 = r2.iterator()
        L5d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto La3
            java.lang.Object r2 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            yg.t$a r3 = new yg.t$a
            r3.<init>()
            java.lang.String r4 = r2.processName
            if (r4 == 0) goto L9b
            r3.f85595a = r4
            int r5 = r2.pid
            r3.f85596b = r5
            byte r5 = r3.f85599e
            r5 = r5 | 1
            byte r5 = (byte) r5
            int r2 = r2.importance
            r3.f85597c = r2
            r2 = r5 | 2
            byte r2 = (byte) r2
            r3.f85599e = r2
            boolean r2 = kotlin.jvm.internal.l.c(r4, r1)
            r3.f85598d = r2
            byte r2 = r3.f85599e
            r2 = r2 | 4
            byte r2 = (byte) r2
            r3.f85599e = r2
            yg.t r2 = r3.a()
            r6.add(r2)
            goto L5d
        L9b:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r0 = "Null processName"
            r6.<init>(r0)
            throw r6
        La3:
            return r6
    }

    public final yg.F.e.d.a.c c(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = android.os.Process.myPid()
            java.util.ArrayList r4 = b(r4)
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r4.next()
            r2 = r1
            yg.F$e$d$a$c r2 = (yg.F.e.d.a.c) r2
            int r2 = r2.b()
            if (r2 != r0) goto L11
            goto L26
        L25:
            r1 = 0
        L26:
            yg.F$e$d$a$c r1 = (yg.F.e.d.a.c) r1
            if (r1 != 0) goto L4a
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r4 < r1) goto L3a
            java.lang.String r4 = p385sg.f.a()
            java.lang.String r1 = "{\n      Process.myProcessName()\n    }"
            kotlin.jvm.internal.l.f(r4, r1)
            goto L42
        L3a:
            java.lang.String r4 = android.app.Application.getProcessName()
            if (r4 != 0) goto L42
            java.lang.String r4 = ""
        L42:
            r1 = 12
            r2 = 0
            yg.t r3 = a(r3, r4, r0, r2, r1)
            return r3
        L4a:
            return r1
    }
}
