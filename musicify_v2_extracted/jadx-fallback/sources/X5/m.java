package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X5.n f25833a;

    public m(X5.n r2) {
            r1 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            r1.f25833a = r2
            r1.<init>(r0)
            return
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
            r2 = this;
            X5.n r2 = r2.f25833a
            D1.v r2 = r2.f25838e
            if (r2 == 0) goto Ld
            r3 = 0
            r0 = 6
            java.lang.String r1 = "RealImageLoader"
            r2.h(r1, r0, r3, r4)
        Ld:
            return
    }
}
