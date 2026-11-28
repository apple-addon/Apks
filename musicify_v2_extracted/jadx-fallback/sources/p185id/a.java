package p185id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends com.fasterxml.jackson.core.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f59778e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p226kd.c f59781d;

    static {
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.WRITE_NUMBERS_AS_STRINGS
            int r0 = r0.g()
            com.fasterxml.jackson.core.f$b r1 = com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII
            int r1 = r1.g()
            r0 = r0 | r1
            com.fasterxml.jackson.core.f$b r1 = com.fasterxml.jackson.core.f.b.STRICT_DUPLICATE_DETECTION
            int r1 = r1.g()
            r0 = r0 | r1
            p185id.a.f59778e = r0
            return
    }

    public final java.lang.String D0(java.math.BigDecimal r4) throws java.io.IOException {
            r3 = this;
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.WRITE_BIGDECIMAL_AS_PLAIN
            int r1 = r3.f59779b
            boolean r0 = r0.e(r1)
            if (r0 == 0) goto L36
            int r0 = r4.scale()
            r1 = -9999(0xffffffffffffd8f1, float:NaN)
            r2 = 9999(0x270f, float:1.4012E-41)
            if (r0 < r1) goto L1b
            if (r0 > r2) goto L1b
            java.lang.String r3 = r4.toPlainString()
            return r3
        L1b:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0, r1}
            java.lang.String r0 = "Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]"
            java.lang.String r4 = java.lang.String.format(r0, r4)
            r3.a(r4)
            r3 = 0
            throw r3
        L36:
            java.lang.String r3 = r4.toString()
            return r3
    }

    public abstract void L0(java.lang.String r1) throws java.io.IOException;

    public final boolean M0(com.fasterxml.jackson.core.f.b r1) {
            r0 = this;
            int r0 = r0.f59779b
            int r1 = r1.g()
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.fasterxml.jackson.core.f
    public final p226kd.c c() {
            r0 = this;
            kd.c r0 = r0.f59781d
            return r0
    }

    @Override // com.fasterxml.jackson.core.f
    public final void d0(java.lang.String r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "write raw value"
            r1.L0(r0)
            r1.L(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void h(java.lang.Object r1) {
            r0 = this;
            kd.c r0 = r0.f59781d
            r0.f62832g = r1
            return
    }
}
