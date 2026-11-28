package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17263u5 implements InterfaceC17242r5 {

    /* JADX INFO: renamed from: a */
    public static final C16996J2 f55338a;

    /* JADX INFO: renamed from: b */
    public static final C16975G2 f55339b;

    /* JADX INFO: renamed from: c */
    public static final C16989I2 f55340c;

    /* JADX INFO: renamed from: d */
    public static final C16975G2 f55341d;

    /* JADX INFO: renamed from: e */
    public static final C16975G2 f55342e;

    /* JADX INFO: renamed from: f */
    public static final C17010L2 f55343f;

    static {
        C17003K2 c17003k2 = new C17003K2(C16954D2.m20761a("com.google.android.gms.measurement"), "", "", true, true);
        f55338a = c17003k2.m20885b("measurement.test.boolean_flag", false);
        f55339b = c17003k2.m20884a(-1L, "measurement.test.cached_long_flag");
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = AbstractC16947C2.f54852g;
        f55340c = new C16989I2(c17003k2, "measurement.test.double_flag", dValueOf);
        f55341d = c17003k2.m20884a(-2L, "measurement.test.int_flag");
        f55342e = c17003k2.m20884a(-1L, "measurement.test.long_flag");
        f55343f = c17003k2.m20886c("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17242r5
    /* JADX INFO: renamed from: a */
    public final double mo21670a() {
        return f55340c.m20753a().doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17242r5
    /* JADX INFO: renamed from: b */
    public final long mo21671b() {
        return f55339b.m20753a().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17242r5
    /* JADX INFO: renamed from: c */
    public final long mo21672c() {
        return f55341d.m20753a().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17242r5
    /* JADX INFO: renamed from: d */
    public final String mo21673d() {
        return f55343f.m20753a();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17242r5
    /* JADX INFO: renamed from: e */
    public final boolean mo21674e() {
        return f55338a.m20753a().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17242r5
    /* JADX INFO: renamed from: f */
    public final long mo21675f() {
        return f55342e.m20753a().longValue();
    }
}
