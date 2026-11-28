package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17189k1 extends AbstractC17254t3<C17189k1, a> implements InterfaceC17080V3 {
    private static final C17189k1 zzc;
    private static volatile InterfaceC17108Z3<C17189k1> zzd;
    private int zze;
    private C17210n1 zzf;
    private C17196l1 zzg;
    private boolean zzh;
    private String zzi = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17189k1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17189k1.zzc);
        }
    }

    static {
        C17189k1 c17189k1 = new C17189k1();
        zzc = c17189k1;
        AbstractC17254t3.m21718n(C17189k1.class, c17189k1);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21559u(C17189k1 c17189k1, String str) {
        c17189k1.zze |= 8;
        c17189k1.zzi = str;
    }

    /* JADX INFO: renamed from: v */
    public static C17189k1 m21560v() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21561A() {
        return (this.zze & 4) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21562B() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m21563C() {
        return (this.zze & 8) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m21564D() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17168h1.f55211a[i10 - 1]) {
            case 1:
                return new C17189k1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17189k1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17189k1.class) {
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

    /* JADX INFO: renamed from: w */
    public final C17196l1 m21565w() {
        C17196l1 c17196l1 = this.zzg;
        return c17196l1 == null ? C17196l1.m21573u() : c17196l1;
    }

    /* JADX INFO: renamed from: x */
    public final C17210n1 m21566x() {
        C17210n1 c17210n1 = this.zzf;
        return c17210n1 == null ? C17210n1.m21612v() : c17210n1;
    }

    /* JADX INFO: renamed from: y */
    public final String m21567y() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21568z() {
        return this.zzh;
    }
}
