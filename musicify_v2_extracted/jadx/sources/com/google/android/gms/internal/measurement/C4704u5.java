package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4704u5 implements InterfaceC4683r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J2 f53893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G2 f53894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I2 f53895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G2 f53896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G2 f53897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final L2 f53898f;

    static {
        K2 k10 = new K2(D2.a("com.google.android.gms.measurement"), "", "", true, true);
        f53893a = k10.b("measurement.test.boolean_flag", false);
        f53894b = k10.a(-1L, "measurement.test.cached_long_flag");
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = C2.f53411g;
        f53895c = new I2(k10, "measurement.test.double_flag", dValueOf);
        f53896d = k10.a(-2L, "measurement.test.int_flag");
        f53897e = k10.a(-1L, "measurement.test.long_flag");
        f53898f = k10.c("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final double a() {
        return f53895c.a().doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final long b() {
        return f53894b.a().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final long c() {
        return f53896d.a().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final String d() {
        return f53898f.a();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final boolean e() {
        return f53893a.a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4683r5
    public final long f() {
        return f53897e.a().longValue();
    }
}
