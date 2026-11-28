package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y extends kotlin.jvm.internal.A implements p445vi.o {
    @Override // kotlin.jvm.internal.AbstractC5259c
    public final p445vi.c computeReflected() {
            r1 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.o r1 = r0.h(r1)
            return r1
    }

    @Override // p445vi.l
    public final /* bridge */ /* synthetic */ vi.l.b getGetter() {
            r0 = this;
            vi.o$a r0 = r0.getGetter()
            return r0
    }

    @Override // p445vi.l
    public final vi.o.a getGetter() {
            r0 = this;
            vi.l r0 = r0.getReflected()
            vi.o r0 = (p445vi.o) r0
            vi.o$a r0 = r0.getGetter()
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            kotlin.jvm.internal.z r0 = (kotlin.jvm.internal.z) r0
            vi.o$a r0 = r0.getGetter()
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }
}
