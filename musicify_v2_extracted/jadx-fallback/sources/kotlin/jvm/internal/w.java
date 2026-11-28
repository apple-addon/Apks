package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends kotlin.jvm.internal.A implements p445vi.n {
    public w() {
            r0 = this;
            r0.<init>()
            return
    }

    public w(java.lang.Object r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public w(java.lang.Object r1, java.lang.Class r2, java.lang.String r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.c computeReflected() {
            r1 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.n r1 = r0.g(r1)
            return r1
    }

    @Override // p445vi.n
    public java.lang.Object getDelegate(java.lang.Object r1) {
            r0 = this;
            vi.l r0 = r0.getReflected()
            vi.n r0 = (p445vi.n) r0
            java.lang.Object r0 = r0.getDelegate(r1)
            return r0
    }

    @Override // p445vi.l
    public /* bridge */ /* synthetic */ vi.l.b getGetter() {
            r0 = this;
            vi.n$a r0 = r0.getGetter()
            return r0
    }

    @Override // p445vi.l
    public vi.n.a getGetter() {
            r0 = this;
            vi.l r0 = r0.getReflected()
            vi.n r0 = (p445vi.n) r0
            vi.n$a r0 = r0.getGetter()
            return r0
    }

    @Override // p308oi.l
    public java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            return r0
    }
}
