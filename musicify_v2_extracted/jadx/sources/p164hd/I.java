package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class I extends G<Object> {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f59193a;

    public I() {
        throw null;
    }

    public I(Class<?> cls) {
        this.f59193a = cls;
    }

    @Override // p164hd.G
    public boolean a(G<?> g10) {
        return g10.getClass() == getClass() && g10.d() == this.f59193a;
    }

    @Override // p164hd.G
    public final Class<?> d() {
        return this.f59193a;
    }
}
