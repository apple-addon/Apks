package p400tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends java.lang.RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f76213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f76214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f76215d;

    public g(int r3, java.lang.Integer r4, java.lang.String r5, java.lang.String r6, int r7) {
            r2 = this;
            r0 = r7 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r7 & 4
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r7 = r7 & 8
            if (r7 == 0) goto L10
            r6 = r1
        L10:
            java.lang.String r7 = "HTTP "
            java.lang.String r7 = F9.c.a(r3, r7)
            r2.<init>(r7)
            r2.f76212a = r3
            r2.f76213b = r4
            r2.f76214c = r5
            r2.f76215d = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p400tb.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            tb.g r5 = (p400tb.g) r5
            int r1 = r5.f76212a
            int r3 = r4.f76212a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.Integer r1 = r4.f76213b
            java.lang.Integer r3 = r5.f76213b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.f76214c
            java.lang.String r3 = r5.f76214c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r4 = r4.f76215d
            java.lang.String r5 = r5.f76215d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f76212a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            r1 = 0
            java.lang.Integer r2 = r3.f76213b
            if (r2 != 0) goto Lf
            r2 = r1
            goto L13
        Lf:
            int r2 = r2.hashCode()
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.f76214c
            if (r2 != 0) goto L1c
            r2 = r1
            goto L20
        L1c:
            int r2 = r2.hashCode()
        L20:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.f76215d
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r1 = r3.hashCode()
        L2c:
            int r0 = r0 + r1
            return r0
    }

    @Override // java.lang.Throwable
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StatusCodeException(statusCode="
            r0.<init>(r1)
            int r1 = r2.f76212a
            r0.append(r1)
            java.lang.String r1 = ", errorNumber="
            r0.append(r1)
            java.lang.Integer r1 = r2.f76213b
            r0.append(r1)
            java.lang.String r1 = ", responseBody="
            r0.append(r1)
            java.lang.String r1 = r2.f76214c
            r0.append(r1)
            java.lang.String r1 = ", contentType="
            r0.append(r1)
            java.lang.String r2 = r2.f76215d
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
