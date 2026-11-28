package Nj;

/* JADX INFO: renamed from: Nj.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1696e0 extends Nj.C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f13616e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p042bi.C3148l<Nj.W<?>> f13619d;

    public AbstractC1696e0() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void A0(Nj.W<?> r2) {
            r1 = this;
            bi.l<Nj.W<?>> r0 = r1.f13619d
            if (r0 != 0) goto Lb
            bi.l r0 = new bi.l
            r0.<init>()
            r1.f13619d = r0
        Lb:
            r0.addLast(r2)
            return
    }

    public final void D0(boolean r5) {
            r4 = this;
            long r0 = r4.f13617b
            if (r5 == 0) goto La
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            goto Lc
        La:
            r2 = 1
        Lc:
            long r2 = r2 + r0
            r4.f13617b = r2
            if (r5 != 0) goto L14
            r5 = 1
            r4.f13618c = r5
        L14:
            return
    }

    public long L0() {
            r2 = this;
            boolean r2 = r2.M0()
            if (r2 != 0) goto Lc
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final boolean M0() {
            r1 = this;
            bi.l<Nj.W<?>> r1 = r1.f13619d
            if (r1 != 0) goto L5
            goto L15
        L5:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            r1 = 0
            goto L11
        Ld:
            java.lang.Object r1 = r1.removeFirst()
        L11:
            Nj.W r1 = (Nj.W) r1
            if (r1 != 0) goto L17
        L15:
            r1 = 0
            return r1
        L17:
            r1.run()
            r1 = 1
            return r1
    }

    public void shutdown() {
            r0 = this;
            return
    }

    @Override // Nj.C
    public final Nj.C v0(int r1, java.lang.String r2) {
            r0 = this;
            G.b.f(r1)
            return r0
    }

    public final void z0(boolean r5) {
            r4 = this;
            long r0 = r4.f13617b
            if (r5 == 0) goto La
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            goto Lc
        La:
            r2 = 1
        Lc:
            long r0 = r0 - r2
            r4.f13617b = r0
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L16
            goto L1d
        L16:
            boolean r5 = r4.f13618c
            if (r5 == 0) goto L1d
            r4.shutdown()
        L1d:
            return
    }
}
