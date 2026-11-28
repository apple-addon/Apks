package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f36209b;

    public A(int r1, T r2) {
            r0 = this;
            r0.<init>()
            r0.f36208a = r1
            r0.f36209b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p042bi.A
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            bi.A r5 = (p042bi.A) r5
            int r1 = r5.f36208a
            int r3 = r4.f36208a
            if (r3 == r1) goto L13
            return r2
        L13:
            T r4 = r4.f36209b
            T r5 = r5.f36209b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f36208a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            T r1 = r1.f36209b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IndexedValue(index="
            r0.<init>(r1)
            int r1 = r2.f36208a
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            T r2 = r2.f36209b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
