package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s<T> implements p020ai.k<T>, java.io.Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<p020ai.s<?>, java.lang.Object> f29113c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile p308oi.a<? extends T> f29114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.Object f29115b;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "b"
            java.lang.Class<ai.s> r2 = p020ai.s.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            p020ai.s.f29113c = r0
            return
    }

    public s() {
            r0 = this;
            r0 = 0
            throw r0
    }

    private final java.lang.Object writeReplace() {
            r1 = this;
            ai.g r0 = new ai.g
            java.lang.Object r1 = r1.getValue()
            r0.<init>(r1)
            return r0
    }

    @Override // p020ai.k
    public final T getValue() {
            r4 = this;
            java.lang.Object r0 = r4.f29115b
            ai.B r1 = p020ai.B.f29092a
            if (r0 == r1) goto L7
            return r0
        L7:
            oi.a<? extends T> r0 = r4.f29114a
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.invoke()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater<ai.s<?>, java.lang.Object> r2 = p020ai.s.f29113c
        L11:
            boolean r3 = r2.compareAndSet(r4, r1, r0)
            if (r3 == 0) goto L1b
            r1 = 0
            r4.f29114a = r1
            return r0
        L1b:
            java.lang.Object r3 = r2.get(r4)
            if (r3 == r1) goto L11
        L21:
            java.lang.Object r4 = r4.f29115b
            return r4
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
            r1 = this;
            java.lang.Object r1 = r1.f29115b
            ai.B r0 = p020ai.B.f29092a
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            return r1
        Lf:
            java.lang.String r1 = "Lazy value not initialized yet."
            return r1
    }
}
