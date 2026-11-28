package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends Nj.C implements Nj.P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.P f22956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f22957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f22958d;

    public r(Nj.C r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2 instanceof Nj.P
            if (r0 == 0) goto Lb
            r0 = r2
            Nj.P r0 = (Nj.P) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto L10
            Nj.P r0 = Nj.M.f13573a
        L10:
            r1.f22956b = r0
            r1.f22957c = r2
            r1.f22958d = r3
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Nj.C r0 = r0.f22957c
            r0.c0(r1, r2)
            return
    }

    @Override // Nj.P
    public final Nj.InterfaceC1688a0 h(long r1, java.lang.Runnable r3, p108ei.e r4) {
            r0 = this;
            Nj.P r0 = r0.f22956b
            Nj.a0 r0 = r0.h(r1, r3, r4)
            return r0
    }

    @Override // Nj.C
    public final void l0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Nj.C r0 = r0.f22957c
            r0.l0(r1, r2)
            return
    }

    @Override // Nj.P
    public final void n(long r1, Nj.C1709l r3) {
            r0 = this;
            Nj.P r0 = r0.f22956b
            r0.n(r1, r3)
            return
    }

    @Override // Nj.C
    public final boolean o0(p108ei.e r1) {
            r0 = this;
            Nj.C r0 = r0.f22957c
            boolean r0 = r0.o0(r1)
            return r0
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f22958d
            return r0
    }
}
