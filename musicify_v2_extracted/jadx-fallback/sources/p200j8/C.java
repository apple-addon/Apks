package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p200j8.B f60244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f60245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f60246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f60247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f60248e;

    public C(p200j8.B r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = "coordinate"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "displayName"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "subtitle"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f60244a = r2
            r1.f60245b = r3
            r1.f60246c = r4
            r1.f60247d = r5
            r1.f60248e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p200j8.C
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            j8.C r5 = (p200j8.C) r5
            j8.B r1 = r5.f60244a
            j8.B r3 = r4.f60244a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f60245b
            java.lang.String r3 = r5.f60245b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f60246c
            java.lang.String r3 = r5.f60246c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f60247d
            java.lang.String r3 = r5.f60247d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r4 = r4.f60248e
            java.lang.String r5 = r5.f60248e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            j8.B r0 = r3.f60244a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f60245b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f60246c
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f60247d
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f60248e
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LocationOption(coordinate="
            r0.<init>(r1)
            j8.B r1 = r2.f60244a
            r0.append(r1)
            java.lang.String r1 = ", geoHash="
            r0.append(r1)
            java.lang.String r1 = r2.f60245b
            r0.append(r1)
            java.lang.String r1 = ", displayName="
            r0.append(r1)
            java.lang.String r1 = r2.f60246c
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f60247d
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r2 = r2.f60248e
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
