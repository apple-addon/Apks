package p674hd;

/* JADX INFO: renamed from: hd.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18927I extends AbstractC18925G<Object> {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final Class<?> f60753a;

    public AbstractC18927I() {
        throw null;
    }

    public AbstractC18927I(Class<?> cls) {
        this.f60753a = cls;
    }

    @Override // p674hd.AbstractC18925G
    /* JADX INFO: renamed from: a */
    public boolean mo25133a(AbstractC18925G<?> abstractC18925G) {
        return abstractC18925G.getClass() == getClass() && abstractC18925G.mo25136d() == this.f60753a;
    }

    @Override // p674hd.AbstractC18925G
    /* JADX INFO: renamed from: d */
    public final Class<?> mo25136d() {
        return this.f60753a;
    }
}
