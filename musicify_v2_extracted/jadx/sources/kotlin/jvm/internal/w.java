package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends A implements p445vi.n {
    public w() {
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.c computeReflected() {
        return G.f62970a.g(this);
    }

    @Override // p445vi.n
    public Object getDelegate(Object obj) {
        return ((p445vi.n) getReflected()).getDelegate(obj);
    }

    @Override // p308oi.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public w(Object obj) {
        super(obj);
    }

    @Override // p445vi.l
    public vi.n.a getGetter() {
        return ((p445vi.n) getReflected()).getGetter();
    }

    public w(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
