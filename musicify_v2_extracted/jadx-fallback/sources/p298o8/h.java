package p298o8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p298o8.a<T>> f67094b;

    public h(java.lang.String r2, java.util.List<? extends p298o8.a<T>> r3) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "operations"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f67093a = r2
            r1.f67094b = r3
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L1a
            return
        L1a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Revision must contain at least one operation"
            r1.<init>(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p298o8.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            o8.h r5 = (p298o8.h) r5
            java.lang.String r1 = r5.f67093a
            java.lang.String r3 = r4.f67093a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<o8.a<T>> r4 = r4.f67094b
            java.util.List<o8.a<T>> r5 = r5.f67094b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f67093a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.List<o8.a<T>> r1 = r1.f67094b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Revision(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f67093a
            r0.append(r1)
            java.lang.String r1 = ", operations="
            r0.append(r1)
            java.util.List<o8.a<T>> r2 = r2.f67094b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
