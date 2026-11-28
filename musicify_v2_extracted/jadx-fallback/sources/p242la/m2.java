package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f64076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f64077b;

    public m2(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f64076a = r1
            r0.f64077b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p242la.m2
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            la.m2 r5 = (p242la.m2) r5
            java.lang.String r1 = r5.f64076a
            java.lang.String r3 = r4.f64076a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.f64077b
            java.lang.String r5 = r5.f64077b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            java.lang.String r1 = r2.f64076a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r2.f64077b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UberHeaderArtwork(url="
            r0.<init>(r1)
            java.lang.String r1 = r2.f64076a
            r0.append(r1)
            java.lang.String r1 = ", cropCode="
            r0.append(r1)
            java.lang.String r2 = r2.f64077b
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
