package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.E1 f34415a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.Boolean f34416b;

    static {
            N5.U r0 = new N5.U
            r1 = 1
            r0.<init>(r1)
            z0.E1 r1 = new z0.E1
            r1.<init>(r0)
            p024b0.V.f34415a = r1
            return
    }

    public static final void a(p507z1.C7015c r9, p507z1.X r10, D1.f.a r11, java.util.List<p507z1.C7015c.d<p507z1.A>> r12, p506z0.InterfaceC6988n r13, int r14) {
            z0.E1 r0 = p024b0.V.f34415a
            java.lang.Object r0 = r13.y(r0)
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            if (r0 == 0) goto L91
            java.lang.String r1 = r9.f86347b
            int r1 = r1.length()
            boolean r1 = b(r1)
            if (r1 == 0) goto L91
            r1 = -518761746(0xffffffffe11452ee, float:-1.7100586E20)
            r13.P(r1)
            z0.E1 r1 = p312p1.C5675o0.f67971n
            java.lang.Object r1 = r13.y(r1)
            r4 = r1
            O1.n r4 = (O1.n) r4
            z0.E1 r1 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r13.y(r1)
            r7 = r1
            O1.c r7 = (O1.c) r7
            r1 = r14 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 0
            r3 = 1
            r5 = 32
            if (r1 <= r5) goto L3e
            boolean r1 = r13.O(r10)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            if (r1 != 0) goto L42
        L3e:
            r1 = r14 & 48
            if (r1 != r5) goto L44
        L42:
            r1 = r3
            goto L45
        L44:
            r1 = r2
        L45:
            int r5 = r4.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            boolean r5 = r13.e(r5)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r1 = r1 | r5
            boolean r5 = r13.C(r12)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r1 = r1 | r5
            r5 = r14 & 14
            r5 = r5 ^ 6
            r6 = 4
            if (r5 <= r6) goto L60
            boolean r5 = r13.O(r9)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            if (r5 != 0) goto L64
        L60:
            r14 = r14 & 6
            if (r14 != r6) goto L65
        L64:
            r2 = r3
        L65:
            r14 = r1 | r2
            boolean r1 = r13.O(r7)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r14 = r14 | r1
            boolean r1 = r13.C(r11)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r14 = r14 | r1
            java.lang.Object r1 = r13.A()     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            if (r14 != 0) goto L7b
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            if (r1 != r14) goto L88
        L7b:
            b0.T r2 = new b0.T     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r6 = r9
            r3 = r10
            r8 = r11
            r5 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r13.t(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r1 = r2
        L88:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
            r0.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L8d
        L8d:
            r13.J()
            return
        L91:
            r9 = -523310345(0xffffffffe0ceeaf7, float:-1.1928001E20)
            r13.P(r9)
            r13.J()
            return
    }

    public static final boolean b(int r3) {
            r0 = 8
            r1 = 0
            if (r3 < r0) goto L2e
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r3 >= r0) goto L2e
            java.lang.Boolean r3 = p024b0.V.f34416b
            r0 = 1
            if (r3 != 0) goto L22
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            int r3 = r3.availableProcessors()
            r2 = 4
            if (r3 < r2) goto L1b
            r3 = r0
            goto L1c
        L1b:
            r3 = r1
        L1c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            p024b0.V.f34416b = r3
        L22:
            java.lang.Boolean r3 = p024b0.V.f34416b
            kotlin.jvm.internal.l.d(r3)
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L2e
            return r0
        L2e:
            return r1
    }
}
