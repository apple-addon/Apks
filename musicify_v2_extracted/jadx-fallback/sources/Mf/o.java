package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends Rf.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12510b;

    public o(Mf.p r1, Ve.l r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f12510b = r1
            r0.<init>(r2)
            return
    }

    @Override // Rf.C
    public final void a(java.lang.Exception r3) {
            r2 = this;
            boolean r0 = r3 instanceof Rf.C2019e
            if (r0 != 0) goto L8
            super.a(r3)
            return
        L8:
            Mf.p r0 = r2.f12510b
            boolean r0 = Mf.p.c(r0)
            if (r0 == 0) goto L1a
            Mf.a r0 = new Mf.a
            r1 = -2
            r0.<init>(r1, r3)
            super.a(r0)
            return
        L1a:
            Mf.a r0 = new Mf.a
            r1 = -9
            r0.<init>(r1, r3)
            super.a(r0)
            return
    }
}
