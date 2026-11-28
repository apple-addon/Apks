package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4704u5 implements com.google.android.gms.internal.measurement.InterfaceC4683r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.J2 f53893a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.G2 f53894b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.I2 f53895c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.G2 f53896d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.G2 f53897e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.L2 f53898f = null;

    static {
            java.lang.String r0 = "com.google.android.gms.measurement"
            android.net.Uri r2 = com.google.android.gms.internal.measurement.D2.a(r0)
            com.google.android.gms.internal.measurement.K2 r1 = new com.google.android.gms.internal.measurement.K2
            r6 = 1
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "measurement.test.boolean_flag"
            r2 = 0
            com.google.android.gms.internal.measurement.J2 r0 = r1.b(r0, r2)
            com.google.android.gms.internal.measurement.C4704u5.f53893a = r0
            java.lang.String r0 = "measurement.test.cached_long_flag"
            r2 = -1
            com.google.android.gms.internal.measurement.G2 r0 = r1.a(r2, r0)
            com.google.android.gms.internal.measurement.C4704u5.f53894b = r0
            r4 = -4609434218613702656(0xc008000000000000, double:-3.0)
            java.lang.Double r0 = java.lang.Double.valueOf(r4)
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C2.f53411g
            com.google.android.gms.internal.measurement.I2 r4 = new com.google.android.gms.internal.measurement.I2
            java.lang.String r5 = "measurement.test.double_flag"
            r4.<init>(r1, r5, r0)
            com.google.android.gms.internal.measurement.C4704u5.f53895c = r4
            java.lang.String r0 = "measurement.test.int_flag"
            r4 = -2
            com.google.android.gms.internal.measurement.G2 r0 = r1.a(r4, r0)
            com.google.android.gms.internal.measurement.C4704u5.f53896d = r0
            java.lang.String r0 = "measurement.test.long_flag"
            com.google.android.gms.internal.measurement.G2 r0 = r1.a(r2, r0)
            com.google.android.gms.internal.measurement.C4704u5.f53897e = r0
            java.lang.String r0 = "measurement.test.string_flag"
            java.lang.String r2 = "---"
            com.google.android.gms.internal.measurement.L2 r0 = r1.c(r0, r2)
            com.google.android.gms.internal.measurement.C4704u5.f53898f = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final double a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I2 r2 = com.google.android.gms.internal.measurement.C4704u5.f53895c
            java.lang.Object r2 = r2.a()
            java.lang.Double r2 = (java.lang.Double) r2
            double r0 = r2.doubleValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final long b() {
            r2 = this;
            com.google.android.gms.internal.measurement.G2 r2 = com.google.android.gms.internal.measurement.C4704u5.f53894b
            java.lang.Object r2 = r2.a()
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final long c() {
            r2 = this;
            com.google.android.gms.internal.measurement.G2 r2 = com.google.android.gms.internal.measurement.C4704u5.f53896d
            java.lang.Object r2 = r2.a()
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final java.lang.String d() {
            r0 = this;
            com.google.android.gms.internal.measurement.L2 r0 = com.google.android.gms.internal.measurement.C4704u5.f53898f
            java.lang.Object r0 = r0.a()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final boolean e() {
            r0 = this;
            com.google.android.gms.internal.measurement.J2 r0 = com.google.android.gms.internal.measurement.C4704u5.f53893a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final long f() {
            r2 = this;
            com.google.android.gms.internal.measurement.G2 r2 = com.google.android.gms.internal.measurement.C4704u5.f53897e
            java.lang.Object r2 = r2.a()
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            return r0
    }
}
