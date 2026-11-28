package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f24720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f24721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f24722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f24723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f24724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f24725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f24726g;

    public /* synthetic */ p(double r16, double r18, double r20, double r22, double r24) {
            r15 = this;
            r13 = 0
            r11 = 0
            r0 = r15
            r1 = r16
            r3 = r18
            r5 = r20
            r7 = r22
            r9 = r24
            r0.<init>(r1, r3, r5, r7, r9, r11, r13)
            return
    }

    public p(double r1, double r3, double r5, double r7, double r9, double r11, double r13) {
            r0 = this;
            r0.<init>()
            r0.f24720a = r1
            r0.f24721b = r3
            r0.f24722c = r5
            r0.f24723d = r7
            r0.f24724e = r9
            r0.f24725f = r11
            r0.f24726g = r13
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto Lc2
            boolean r0 = java.lang.Double.isNaN(r5)
            if (r0 != 0) goto Lc2
            boolean r0 = java.lang.Double.isNaN(r7)
            if (r0 != 0) goto Lc2
            boolean r0 = java.lang.Double.isNaN(r9)
            if (r0 != 0) goto Lc2
            boolean r0 = java.lang.Double.isNaN(r11)
            if (r0 != 0) goto Lc2
            boolean r0 = java.lang.Double.isNaN(r13)
            if (r0 != 0) goto Lc2
            boolean r0 = java.lang.Double.isNaN(r1)
            if (r0 != 0) goto Lc2
            r5 = -4611686018427387904(0xc000000000000000, double:-2.0)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L42
            goto L48
        L42:
            r5 = -4609434218613702656(0xc008000000000000, double:-3.0)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L49
        L48:
            return
        L49:
            r5 = 0
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 < 0) goto Lae
            r11 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 > 0) goto Lae
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 != 0) goto L6a
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L62
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 == 0) goto L62
            goto L6a
        L62:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Parameter a or g is zero, the transfer function is constant"
            r0.<init>(r1)
            throw r0
        L6a:
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 < 0) goto L7b
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L73
            goto L7b
        L73:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Parameter c is zero, the transfer function is constant"
            r0.<init>(r1)
            throw r0
        L7b:
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L80
            goto L84
        L80:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L91
        L84:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L89
            goto L91
        L89:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Parameter a or g is zero, and c is zero, the transfer function is constant"
            r0.<init>(r1)
            throw r0
        L91:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto La6
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto L9e
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 < 0) goto L9e
            return
        L9e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The transfer function must be positive or increasing"
            r0.<init>(r1)
            throw r0
        La6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The transfer function must be increasing"
            r0.<init>(r1)
            throw r0
        Lae:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Parameter d must be in the range [0..1], was "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lc2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Parameters cannot be NaN"
            r0.<init>(r1)
            throw r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof W0.p
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            W0.p r8 = (W0.p) r8
            double r3 = r8.f24720a
            double r5 = r7.f24720a
            int r1 = java.lang.Double.compare(r5, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7.f24721b
            double r5 = r8.f24721b
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L22
            return r2
        L22:
            double r3 = r7.f24722c
            double r5 = r8.f24722c
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            double r3 = r7.f24723d
            double r5 = r8.f24723d
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L38
            return r2
        L38:
            double r3 = r7.f24724e
            double r5 = r8.f24724e
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L43
            return r2
        L43:
            double r3 = r7.f24725f
            double r5 = r8.f24725f
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L4e
            return r2
        L4e:
            double r3 = r7.f24726g
            double r7 = r8.f24726g
            int r7 = java.lang.Double.compare(r3, r7)
            if (r7 == 0) goto L59
            return r2
        L59:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            double r0 = r4.f24720a
            int r0 = java.lang.Double.hashCode(r0)
            int r0 = r0 * 31
            double r1 = r4.f24721b
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f24722c
            int r0 = java.lang.Double.hashCode(r2)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r4.f24723d
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f24724e
            int r0 = java.lang.Double.hashCode(r2)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r4.f24725f
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f24726g
            int r4 = java.lang.Double.hashCode(r2)
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransferParameters(gamma="
            r0.<init>(r1)
            double r1 = r3.f24720a
            r0.append(r1)
            java.lang.String r1 = ", a="
            r0.append(r1)
            double r1 = r3.f24721b
            r0.append(r1)
            java.lang.String r1 = ", b="
            r0.append(r1)
            double r1 = r3.f24722c
            r0.append(r1)
            java.lang.String r1 = ", c="
            r0.append(r1)
            double r1 = r3.f24723d
            r0.append(r1)
            java.lang.String r1 = ", d="
            r0.append(r1)
            double r1 = r3.f24724e
            r0.append(r1)
            java.lang.String r1 = ", e="
            r0.append(r1)
            double r1 = r3.f24725f
            r0.append(r1)
            java.lang.String r1 = ", f="
            r0.append(r1)
            double r1 = r3.f24726g
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
