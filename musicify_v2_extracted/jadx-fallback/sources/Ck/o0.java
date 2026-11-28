package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements Ck.InterfaceC1027l<U.InterfaceC2412l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U.InterfaceC2412l f2386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.D0 f2387b;

    public o0(U.InterfaceC2412l r1, O.D0 r2) {
            r0 = this;
            r0.<init>()
            r0.f2386a = r1
            r0.f2387b = r2
            return
    }

    @Override // Ck.InterfaceC1027l
    public final long a() {
            r7 = this;
            U.l r0 = r7.f2386a
            int r0 = r0.getSize()
            O.D0 r7 = r7.f2387b
            java.lang.String r1 = "orientation"
            kotlin.jvm.internal.l.g(r7, r1)
            int[] r1 = Ck.A0.a.f2199a
            int r7 = r7.ordinal()
            r7 = r1[r7]
            r1 = 1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            r5 = 0
            if (r7 == r1) goto L2f
            r1 = 2
            if (r7 != r1) goto L29
            long r0 = (long) r0
            long r0 = r0 << r4
            long r4 = (long) r5
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
        L29:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L2f:
            long r5 = (long) r5
            long r4 = r5 << r4
            long r0 = (long) r0
            long r0 = r0 & r2
            long r0 = r0 | r4
            return r0
    }

    @Override // Ck.InterfaceC1027l
    public final long d() {
            r2 = this;
            U.l r0 = r2.f2386a
            int r0 = r0.a()
            O.D0 r2 = r2.f2387b
            long r0 = Ck.A0.a(r2, r0)
            return r0
    }

    @Override // Ck.InterfaceC1027l
    public final U.InterfaceC2412l getData() {
            r0 = this;
            U.l r0 = r0.f2386a
            return r0
    }

    @Override // Ck.InterfaceC1027l
    public final int getIndex() {
            r0 = this;
            U.l r0 = r0.f2386a
            int r0 = r0.getIndex()
            return r0
    }

    @Override // Ck.InterfaceC1027l
    public final java.lang.Object getKey() {
            r0 = this;
            U.l r0 = r0.f2386a
            java.lang.Object r0 = r0.getKey()
            return r0
    }
}
