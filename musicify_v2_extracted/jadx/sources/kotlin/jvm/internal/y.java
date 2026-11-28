package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y extends A implements p445vi.o {
    @Override // kotlin.jvm.internal.AbstractC5259c
    public final p445vi.c computeReflected() {
        return G.f62970a.h(this);
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        return ((z) this).getGetter().call(obj, obj2);
    }

    @Override // p445vi.l
    public final vi.o.a getGetter() {
        return ((p445vi.o) getReflected()).getGetter();
    }
}
