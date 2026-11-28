package p108ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p108ei.e, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p108ei.f f57341a = null;
    private static final long serialVersionUID = 0;

    static {
            ei.f r0 = new ei.f
            r0.<init>()
            p108ei.f.f57341a = r0
            return
    }

    private final java.lang.Object readResolve() {
            r0 = this;
            ei.f r0 = p108ei.f.f57341a
            return r0
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            return r1
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "EmptyCoroutineContext"
            return r0
    }
}
