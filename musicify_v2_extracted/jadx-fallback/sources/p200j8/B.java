package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f60240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f60241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p200j8.K f60243d;

    public /* synthetic */ B(double r2, double r4, p200j8.K r6, int r7) {
            r1 = this;
            r0 = r7 & 4
            if (r0 == 0) goto L6
            r0 = 0
            goto L7
        L6:
            r0 = 1
        L7:
            r7 = r7 & 8
            if (r7 == 0) goto Ld
            j8.K r6 = p200j8.K.LOCALITY
        Ld:
            r7 = r6
            r6 = r0
            r1.<init>(r2, r4, r6, r7)
            return
    }

    public B(double r2, double r4, boolean r6, p200j8.K r7) {
            r1 = this;
            java.lang.String r0 = "placeType"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f60240a = r2
            r1.f60241b = r4
            r1.f60242c = r6
            r1.f60243d = r7
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p200j8.B
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            j8.B r8 = (p200j8.B) r8
            double r3 = r8.f60240a
            double r5 = r7.f60240a
            int r1 = java.lang.Double.compare(r5, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7.f60241b
            double r5 = r8.f60241b
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L22
            return r2
        L22:
            boolean r1 = r7.f60242c
            boolean r3 = r8.f60242c
            if (r1 == r3) goto L29
            return r2
        L29:
            j8.K r7 = r7.f60243d
            j8.K r8 = r8.f60243d
            if (r7 == r8) goto L30
            return r2
        L30:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            double r0 = r4.f60240a
            int r0 = java.lang.Double.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            double r2 = r4.f60241b
            int r2 = java.lang.Double.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f60242c
            int r0 = F9.j.b(r2, r1, r0)
            j8.K r4 = r4.f60243d
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LocationCoordinate(latitude="
            r0.<init>(r1)
            double r1 = r3.f60240a
            r0.append(r1)
            java.lang.String r1 = ", longitude="
            r0.append(r1)
            double r1 = r3.f60241b
            r0.append(r1)
            java.lang.String r1 = ", isNearby="
            r0.append(r1)
            boolean r1 = r3.f60242c
            r0.append(r1)
            java.lang.String r1 = ", placeType="
            r0.append(r1)
            j8.K r3 = r3.f60243d
            r0.append(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
