package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f60238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f60239b;

    public A(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f60238a = r1
            r0.f60239b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p200j8.A
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            j8.A r5 = (p200j8.A) r5
            java.lang.String r1 = r5.f60238a
            java.lang.String r3 = r4.f60238a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.f60239b
            java.lang.String r5 = r5.f60239b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f60238a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f60239b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GenreOption(genreId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f60238a
            r0.append(r1)
            java.lang.String r1 = ", displayName="
            r0.append(r1)
            java.lang.String r2 = r2.f60239b
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
