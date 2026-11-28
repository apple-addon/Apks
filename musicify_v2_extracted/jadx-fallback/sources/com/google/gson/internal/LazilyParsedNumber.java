package com.google.gson.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LazilyParsedNumber extends java.lang.Number {
    private final java.lang.String value;

    public LazilyParsedNumber(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    private void readObject(java.io.ObjectInputStream r1) throws java.io.IOException {
            r0 = this;
            java.io.InvalidObjectException r0 = new java.io.InvalidObjectException
            java.lang.String r1 = "Deserialization is unsupported"
            r0.<init>(r1)
            throw r0
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
            r1 = this;
            java.math.BigDecimal r0 = new java.math.BigDecimal
            java.lang.String r1 = r1.value
            r0.<init>(r1)
            return r0
    }

    @Override // java.lang.Number
    public double doubleValue() {
            r2 = this;
            java.lang.String r2 = r2.value
            double r0 = java.lang.Double.parseDouble(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.google.gson.internal.LazilyParsedNumber
            r2 = 0
            if (r1 == 0) goto L1a
            com.google.gson.internal.LazilyParsedNumber r4 = (com.google.gson.internal.LazilyParsedNumber) r4
            java.lang.String r3 = r3.value
            java.lang.String r4 = r4.value
            if (r3 == r4) goto L19
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L18
            goto L19
        L18:
            return r2
        L19:
            return r0
        L1a:
            return r2
    }

    @Override // java.lang.Number
    public float floatValue() {
            r0 = this;
            java.lang.String r0 = r0.value
            float r0 = java.lang.Float.parseFloat(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.value
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.lang.Number
    public int intValue() {
            r2 = this;
            java.lang.String r0 = r2.value     // Catch: java.lang.NumberFormatException -> L7
            int r2 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L7
            return r2
        L7:
            java.lang.String r0 = r2.value     // Catch: java.lang.NumberFormatException -> Lf
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> Lf
            int r2 = (int) r0
            return r2
        Lf:
            java.math.BigDecimal r0 = new java.math.BigDecimal
            java.lang.String r2 = r2.value
            r0.<init>(r2)
            int r2 = r0.intValue()
            return r2
    }

    @Override // java.lang.Number
    public long longValue() {
            r2 = this;
            java.lang.String r0 = r2.value     // Catch: java.lang.NumberFormatException -> L7
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L7
            return r0
        L7:
            java.math.BigDecimal r0 = new java.math.BigDecimal
            java.lang.String r2 = r2.value
            r0.<init>(r2)
            long r0 = r0.longValue()
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }
}
