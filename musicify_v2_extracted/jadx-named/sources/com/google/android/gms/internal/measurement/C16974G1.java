package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16974G1 extends AbstractC17254t3<C16974G1, a> implements InterfaceC17080V3 {
    private static final C16974G1 zzc;
    private static volatile InterfaceC17108Z3<C16974G1> zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C16974G1, a> implements InterfaceC17080V3 {
        public a() {
            super(C16974G1.zzc);
        }

        /* JADX INFO: renamed from: m */
        public final void m20815m(boolean z10) {
            m21727k();
            C16974G1.m20802u((C16974G1) this.f55330b, z10);
        }

        /* JADX INFO: renamed from: n */
        public final void m20816n(boolean z10) {
            m21727k();
            C16974G1.m20804w((C16974G1) this.f55330b, z10);
        }

        /* JADX INFO: renamed from: o */
        public final void m20817o(boolean z10) {
            m21727k();
            C16974G1.m20806y((C16974G1) this.f55330b, z10);
        }

        /* JADX INFO: renamed from: p */
        public final void m20818p(boolean z10) {
            m21727k();
            C16974G1.m20807z((C16974G1) this.f55330b, z10);
        }

        /* JADX INFO: renamed from: q */
        public final void m20819q(boolean z10) {
            m21727k();
            C16974G1.m20798B((C16974G1) this.f55330b, z10);
        }

        /* JADX INFO: renamed from: r */
        public final void m20820r(boolean z10) {
            m21727k();
            C16974G1.m20799D((C16974G1) this.f55330b, z10);
        }

        /* JADX INFO: renamed from: s */
        public final void m20821s(boolean z10) {
            m21727k();
            C16974G1.m20800F((C16974G1) this.f55330b, z10);
        }
    }

    static {
        C16974G1 c16974g1 = new C16974G1();
        zzc = c16974g1;
        AbstractC17254t3.m21718n(C16974G1.class, c16974g1);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m20798B(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 2;
        c16974g1.zzg = z10;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m20799D(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 4;
        c16974g1.zzh = z10;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m20800F(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 8;
        c16974g1.zzi = z10;
    }

    /* JADX INFO: renamed from: t */
    public static a m20801t() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m20802u(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 32;
        c16974g1.zzk = z10;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m20804w(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 16;
        c16974g1.zzj = z10;
    }

    /* JADX INFO: renamed from: x */
    public static C16974G1 m20805x() {
        return zzc;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m20806y(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 1;
        c16974g1.zzf = z10;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m20807z(C16974G1 c16974g1, boolean z10) {
        c16974g1.zze |= 64;
        c16974g1.zzl = z10;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m20808A() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m20809C() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m20810E() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m20811G() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m20812H() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m20813I() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m20814J() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C16974G1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C16974G1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C16974G1.class) {
                    try {
                        aVar = zzd;
                        if (aVar == null) {
                            aVar = new AbstractC17254t3.a(5);
                            zzd = aVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return aVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }
}
