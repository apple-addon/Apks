package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements L0.s, Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f11356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f11357b;

    public /* synthetic */ u(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f11356a = r1
            r0.f11357b = r2
            r0.<init>()
            return
    }

    @Override // L0.s
    public java.lang.Object a(L0.w r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object r0 = r0.f11356a
            oi.p r0 = (p308oi.p) r0
            java.lang.Object r0 = r0.invoke(r1, r2)
            return r0
    }

    @Override // Rf.s
    public /* bridge */ /* synthetic */ java.lang.Object o() {
            r2 = this;
            java.lang.Object r0 = r2.f11356a
            Rf.p r0 = (Rf.p) r0
            java.lang.Object r0 = r0.o()
            java.lang.Object r2 = r2.f11357b
            Rf.p r2 = (Rf.p) r2
            java.lang.Object r2 = r2.o()
            Mf.g r1 = new Mf.g
            Mf.p r0 = (Mf.p) r0
            Mf.t r2 = (Mf.t) r2
            r1.<init>(r0, r2)
            return r1
    }
}
