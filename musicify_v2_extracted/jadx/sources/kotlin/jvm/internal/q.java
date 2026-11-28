package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends s implements p445vi.j {
    @Override // kotlin.jvm.internal.AbstractC5259c
    public final p445vi.c computeReflected() {
        return G.f62970a.e(this);
    }

    @Override // p445vi.n
    public final Object getDelegate(Object obj) {
        return ((p445vi.j) getReflected()).getDelegate(obj);
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        return ((r) this).get(obj);
    }

    @Override // p445vi.h
    public final vi.j.a e() {
        return ((p445vi.j) getReflected()).e();
    }

    @Override // p445vi.l
    public final vi.n.a getGetter() {
        return ((p445vi.j) getReflected()).getGetter();
    }
}
