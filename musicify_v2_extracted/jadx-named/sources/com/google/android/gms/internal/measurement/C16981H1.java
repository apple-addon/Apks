package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16981H1 extends AbstractC17254t3<C16981H1, a> implements InterfaceC17080V3 {
    private static final C16981H1 zzc;
    private static volatile InterfaceC17108Z3<C16981H1> zzd;
    private int zze;
    private int zzf;
    private C17044Q1 zzg;
    private C17044Q1 zzh;
    private boolean zzi;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C16981H1, a> implements InterfaceC17080V3 {
        public a() {
            super(C16981H1.zzc);
        }
    }

    static {
        C16981H1 c16981h1 = new C16981H1();
        zzc = c16981h1;
        AbstractC17254t3.m21718n(C16981H1.class, c16981h1);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m20823u(C16981H1 c16981h1, int i10) {
        c16981h1.zze |= 1;
        c16981h1.zzf = i10;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m20824v(C16981H1 c16981h1, C17044Q1 c17044q1) {
        c16981h1.zzg = c17044q1;
        c16981h1.zze |= 2;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m20825w(C16981H1 c16981h1, boolean z10) {
        c16981h1.zze |= 8;
        c16981h1.zzi = z10;
    }

    /* JADX INFO: renamed from: x */
    public static a m20826x() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m20827y(C16981H1 c16981h1, C17044Q1 c17044q1) {
        c17044q1.getClass();
        c16981h1.zzh = c17044q1;
        c16981h1.zze |= 4;
    }

    /* JADX INFO: renamed from: A */
    public final C17044Q1 m20829A() {
        C17044Q1 c17044q1 = this.zzg;
        return c17044q1 == null ? C17044Q1.m21230H() : c17044q1;
    }

    /* JADX INFO: renamed from: B */
    public final C17044Q1 m20830B() {
        C17044Q1 c17044q1 = this.zzh;
        return c17044q1 == null ? C17044Q1.m21230H() : c17044q1;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m20831C() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m20832D() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m20833E() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m20834F() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16953D1.f54864a[i10 - 1]) {
            case 1:
                return new C16981H1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C16981H1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C16981H1.class) {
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

    /* JADX INFO: renamed from: t */
    public final int m20835t() {
        return this.zzf;
    }
}
