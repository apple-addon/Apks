package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F<T> implements p020ai.k<T>, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p308oi.a<? extends T> f29097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f29098b;

    private final java.lang.Object writeReplace() {
            r1 = this;
            ai.g r0 = new ai.g
            java.lang.Object r1 = r1.getValue()
            r0.<init>(r1)
            return r0
    }

    @Override // p020ai.k
    public final T getValue() {
            r2 = this;
            java.lang.Object r0 = r2.f29098b
            ai.B r1 = p020ai.B.f29092a
            if (r0 != r1) goto L14
            oi.a<? extends T> r0 = r2.f29097a
            kotlin.jvm.internal.l.d(r0)
            java.lang.Object r0 = r0.invoke()
            r2.f29098b = r0
            r0 = 0
            r2.f29097a = r0
        L14:
            java.lang.Object r2 = r2.f29098b
            return r2
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
            r1 = this;
            java.lang.Object r1 = r1.f29098b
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
