package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<T> implements p506z0.I1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p506z0.D, T> f85895a;

    public K(p308oi.l<? super p506z0.D, ? extends T> r1) {
            r0 = this;
            r0.<init>()
            r0.f85895a = r1
            return
    }

    @Override // p506z0.I1
    public final T a(p506z0.J0 r1) {
            r0 = this;
            oi.l<z0.D, T> r0 = r0.f85895a
            java.lang.Object r0 = r0.invoke(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p506z0.K
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.K r4 = (p506z0.K) r4
            oi.l<z0.D, T> r3 = r3.f85895a
            oi.l<z0.D, T> r4 = r4.f85895a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<z0.D, T> r0 = r0.f85895a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComputedValueHolder(compute="
            r0.<init>(r1)
            oi.l<z0.D, T> r2 = r2.f85895a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
