package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements p308oi.l<U0.d, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R1.i f16406a;

    public h(R1.i r1) {
            r0 = this;
            r0.f16406a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(U0.d r4) {
            r3 = this;
            U0.d r4 = (U0.d) r4
            R1.i r3 = r3.f16406a
            boolean r0 = r3.f14366H
            if (r0 == 0) goto L16
            Nj.G r0 = r3.f2()
            R1.g r1 = new R1.g
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L16:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
