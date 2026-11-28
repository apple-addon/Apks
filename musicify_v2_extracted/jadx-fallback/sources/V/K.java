package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.P f23037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V.A f23040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V.S f23041e;

    public K(V.P r1, int r2, int r3, V.A r4, V.S r5) {
            r0 = this;
            r0.<init>()
            r0.f23037a = r1
            r0.f23038b = r2
            r0.f23039c = r3
            r0.f23040d = r4
            r0.f23041e = r5
            return
    }

    public final long a(int r3, int r4) {
            r2 = this;
            V.P r2 = r2.f23037a
            java.lang.Object r0 = r2.f23050a
            int[] r0 = (int[]) r0
            r1 = 1
            if (r4 != r1) goto Lc
            r2 = r0[r3]
            goto L1b
        Lc:
            int r4 = r4 + r3
            int r4 = r4 - r1
            java.io.Serializable r2 = r2.f23051b
            int[] r2 = (int[]) r2
            r1 = r2[r4]
            r4 = r0[r4]
            int r1 = r1 + r4
            r2 = r2[r3]
            int r2 = r1 - r2
        L1b:
            r3 = 0
            if (r2 >= 0) goto L1f
            r2 = r3
        L1f:
            if (r2 < 0) goto L22
            goto L27
        L22:
            java.lang.String r4 = "width must be >= 0"
            O1.i.a(r4)
        L27:
            r4 = 2147483647(0x7fffffff, float:NaN)
            long r2 = O1.b.h(r2, r2, r3, r4)
            return r2
    }

    public abstract V.J b(int r1, V.I[] r2, java.util.List<V.C2512c> r3, int r4);

    public final V.J c(int r13) {
            r12 = this;
            V.S r0 = r12.f23041e
            V.S$c r0 = r0.b(r13)
            java.lang.Object r1 = r0.f23066b
            int r2 = r1.size()
            r3 = 0
            int r0 = r0.f23065a
            if (r2 == 0) goto L1c
            int r4 = r0 + r2
            int r5 = r12.f23038b
            if (r4 != r5) goto L18
            goto L1c
        L18:
            int r4 = r12.f23039c
            r9 = r4
            goto L1d
        L1c:
            r9 = r3
        L1d:
            V.I[] r4 = new V.I[r2]
            r7 = r3
        L20:
            if (r3 >= r2) goto L3f
            java.lang.Object r5 = r1.get(r3)
            V.c r5 = (V.C2512c) r5
            long r5 = r5.f23115a
            int r8 = (int) r5
            long r10 = r12.a(r7, r8)
            int r6 = r0 + r3
            V.A r5 = r12.f23040d
            V.I r5 = r5.C(r6, r7, r8, r9, r10)
            int r7 = r7 + r8
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r4[r3] = r5
            int r3 = r3 + 1
            goto L20
        L3f:
            V.J r12 = r12.b(r13, r4, r1, r9)
            return r12
    }
}
