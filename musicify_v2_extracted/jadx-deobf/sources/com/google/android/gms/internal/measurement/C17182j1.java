package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17182j1 extends AbstractC17254t3<C17182j1, a> implements InterfaceC17080V3 {
    private static final C17182j1 zzc;
    private static volatile InterfaceC17108Z3<C17182j1> zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private InterfaceC16948C3<C17189k1> zzh = C17132c4.f55146e;
    private boolean zzi;
    private C17196l1 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17182j1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17182j1.zzc);
        }
    }

    static {
        C17182j1 c17182j1 = new C17182j1();
        zzc = c17182j1;
        AbstractC17254t3.m21718n(C17182j1.class, c17182j1);
    }

    /* JADX INFO: renamed from: v */
    public static void m21535v(C17182j1 c17182j1, int i10, C17189k1 c17189k1) {
        InterfaceC16948C3<C17189k1> interfaceC16948C3 = c17182j1.zzh;
        if (!interfaceC16948C3.mo20758c()) {
            c17182j1.zzh = interfaceC16948C3.mo20759l(interfaceC16948C3.size() << 1);
        }
        c17182j1.zzh.set(i10, c17189k1);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21536w(C17182j1 c17182j1, String str) {
        c17182j1.zze |= 2;
        c17182j1.zzg = str;
    }

    /* JADX INFO: renamed from: y */
    public static a m21537y() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: A */
    public final C17196l1 m21539A() {
        C17196l1 c17196l1 = this.zzj;
        return c17196l1 == null ? C17196l1.m21573u() : c17196l1;
    }

    /* JADX INFO: renamed from: B */
    public final String m21540B() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC16948C3 m21541C() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m21542D() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m21543E() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m21544F() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m21545G() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m21546H() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m21547I() {
        return (this.zze & 64) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17168h1.f55211a[i10 - 1]) {
            case 1:
                return new C17182j1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", C17189k1.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17182j1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17182j1.class) {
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
    public final int m21548t() {
        return this.zzh.size();
    }

    /* JADX INFO: renamed from: u */
    public final C17189k1 m21549u(int i10) {
        return this.zzh.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public final int m21550x() {
        return this.zzf;
    }
}
