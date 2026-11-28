package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> implements p020ai.k<T>, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p308oi.a<? extends T> f29116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.Object f29117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f29118c;

    public t(p308oi.a r2) {
            r1 = this;
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f29116a = r2
            ai.B r2 = p020ai.B.f29092a
            r1.f29117b = r2
            r1.f29118c = r1
            return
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
            r3 = this;
            java.lang.Object r0 = r3.f29117b
            ai.B r1 = p020ai.B.f29092a
            if (r0 == r1) goto L7
            return r0
        L7:
            java.lang.Object r0 = r3.f29118c
            monitor-enter(r0)
            java.lang.Object r2 = r3.f29117b     // Catch: java.lang.Throwable -> L1f
            if (r2 == r1) goto Lf
            goto L1d
        Lf:
            oi.a<? extends T> r1 = r3.f29116a     // Catch: java.lang.Throwable -> L1f
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r2 = r1.invoke()     // Catch: java.lang.Throwable -> L1f
            r3.f29117b = r2     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            r3.f29116a = r1     // Catch: java.lang.Throwable -> L1f
        L1d:
            monitor-exit(r0)
            return r2
        L1f:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
            r1 = this;
            java.lang.Object r1 = r1.f29117b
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
