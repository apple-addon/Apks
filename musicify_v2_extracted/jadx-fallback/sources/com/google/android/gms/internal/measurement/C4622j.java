package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4622j implements com.google.android.gms.internal.measurement.InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Double f53783a;

    public C4622j(java.lang.Double r3) {
            r2 = this;
            r2.<init>()
            if (r3 != 0) goto Le
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r3 = java.lang.Double.valueOf(r0)
            r2.f53783a = r3
            return
        Le:
            r2.f53783a = r3
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r1 = this;
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r1 = r1.f53783a
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r0 = this;
            java.lang.Double r0 = r0.f53783a
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r4 = this;
            java.lang.Double r4 = r4.f53783a
            double r0 = r4.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r0)
            if (r0 == 0) goto Lf
            java.lang.String r4 = "NaN"
            return r4
        Lf:
            double r0 = r4.doubleValue()
            boolean r0 = java.lang.Double.isInfinite(r0)
            if (r0 == 0) goto L29
            double r0 = r4.doubleValue()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L26
            java.lang.String r4 = "Infinity"
            return r4
        L26:
            java.lang.String r4 = "-Infinity"
            return r4
        L29:
            double r0 = r4.doubleValue()
            java.math.BigDecimal r4 = java.math.BigDecimal.valueOf(r0)
            int r0 = r4.signum()
            if (r0 != 0) goto L40
            java.math.BigDecimal r4 = new java.math.BigDecimal
            java.math.BigInteger r0 = java.math.BigInteger.ZERO
            r1 = 0
            r4.<init>(r0, r1)
            goto L44
        L40:
            java.math.BigDecimal r4 = r4.stripTrailingZeros()
        L44:
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            java.lang.String r1 = "0E0"
            r0.<init>(r1)
            java.math.RoundingMode r1 = java.math.RoundingMode.HALF_UP
            r0.setRoundingMode(r1)
            int r1 = r4.scale()
            if (r1 <= 0) goto L5d
            int r1 = r4.precision()
        L5a:
            int r1 = r1 + (-1)
            goto L62
        L5d:
            int r1 = r4.scale()
            goto L5a
        L62:
            r0.setMinimumFractionDigits(r1)
            java.lang.String r0 = r0.format(r4)
            java.lang.String r1 = "E"
            int r2 = r0.indexOf(r1)
            if (r2 <= 0) goto L9a
            int r2 = r2 + 1
            java.lang.String r2 = r0.substring(r2)
            int r2 = java.lang.Integer.parseInt(r2)
            if (r2 >= 0) goto L80
            r3 = -7
            if (r2 > r3) goto L86
        L80:
            if (r2 < 0) goto L8b
            r3 = 21
            if (r2 >= r3) goto L8b
        L86:
            java.lang.String r4 = r4.toPlainString()
            return r4
        L8b:
            java.lang.String r4 = "E-"
            java.lang.String r2 = "e-"
            java.lang.String r4 = r0.replace(r4, r2)
            java.lang.String r0 = "e+"
            java.lang.String r4 = r4.replace(r1, r0)
            return r4
        L9a:
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.C4622j
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.gms.internal.measurement.j r2 = (com.google.android.gms.internal.measurement.C4622j) r2
            java.lang.Double r1 = r1.f53783a
            java.lang.Double r2 = r2.f53783a
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r4 = this;
            java.lang.Double r4 = r4.f53783a
            double r0 = r4.doubleValue()
            boolean r0 = java.lang.Double.isNaN(r0)
            if (r0 != 0) goto L18
            double r0 = r4.doubleValue()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            r4 = 1
            goto L19
        L18:
            r4 = 0
        L19:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Double r0 = r0.f53783a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r2, com.google.android.gms.internal.measurement.C4646m2 r3, java.util.ArrayList r4) {
            r1 = this;
            java.lang.String r3 = "toString"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L12
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r1.e()
            r2.<init>(r1)
            return r2
        L12:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.e()
            java.lang.String r4 = "."
            java.lang.String r0 = " is not a function."
            java.lang.String r1 = I3.C1283d.d(r1, r4, r2, r0)
            r3.<init>(r1)
            throw r3
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.e()
            return r0
    }
}
