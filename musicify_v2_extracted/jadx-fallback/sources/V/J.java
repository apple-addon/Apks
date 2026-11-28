package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V.I[] f23031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V.P f23032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f23033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23036g;

    public J(int r2, V.I[] r3, V.P r4, java.util.List r5, int r6) {
            r1 = this;
            r1.<init>()
            r1.f23030a = r2
            r1.f23031b = r3
            r1.f23032c = r4
            r1.f23033d = r5
            r1.f23034e = r6
            int r2 = r3.length
            r4 = 0
            r5 = r4
            r6 = r5
        L11:
            if (r5 >= r2) goto L1e
            r0 = r3[r5]
            int r0 = r0.f23021o
            int r6 = java.lang.Math.max(r6, r0)
            int r5 = r5 + 1
            goto L11
        L1e:
            r1.f23035f = r6
            int r2 = r1.f23034e
            int r6 = r6 + r2
            if (r6 >= 0) goto L26
            goto L27
        L26:
            r4 = r6
        L27:
            r1.f23036g = r4
            return
    }

    public final V.I[] a(int r13, int r14, int r15) {
            r12 = this;
            V.I[] r0 = r12.f23031b
            int r1 = r0.length
            r2 = 0
            r3 = r2
            r10 = r3
        L6:
            if (r2 >= r1) goto L2f
            r4 = r0[r2]
            int r11 = r3 + 1
            java.lang.Object r5 = r12.f23033d
            java.lang.Object r3 = r5.get(r3)
            V.c r3 = (V.C2512c) r3
            long r5 = r3.f23115a
            int r3 = (int) r5
            V.P r5 = r12.f23032c
            java.io.Serializable r5 = r5.f23051b
            int[] r5 = (int[]) r5
            r6 = r5[r10]
            int r9 = r12.f23030a
            r5 = r13
            r7 = r14
            r8 = r15
            r4.q(r5, r6, r7, r8, r9, r10)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            int r10 = r10 + r3
            int r2 = r2 + 1
            r13 = r5
            r3 = r11
            goto L6
        L2f:
            return r0
    }
}
