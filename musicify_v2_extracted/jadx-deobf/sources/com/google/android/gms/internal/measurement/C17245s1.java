package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17245s1 extends AbstractC17254t3<C17245s1, a> implements InterfaceC17080V3 {
    private static final C17245s1 zzc;
    private static volatile InterfaceC17108Z3<C17245s1> zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17245s1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17245s1.zzc);
        }

        /* JADX INFO: renamed from: m */
        public final String m21685m() {
            return ((C17245s1) this.f55330b).m21681w();
        }
    }

    static {
        C17245s1 c17245s1 = new C17245s1();
        zzc = c17245s1;
        AbstractC17254t3.m21718n(C17245s1.class, c17245s1);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21676u(C17245s1 c17245s1, String str) {
        str.getClass();
        c17245s1.zze |= 1;
        c17245s1.zzf = str;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21678A() {
        return (this.zze & 4) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21679B() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C16932A1.f54827a[i10 - 1]) {
            case 1:
                return new C17245s1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17245s1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17245s1.class) {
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
    public final int m21680t() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: w */
    public final String m21681w() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m21682x() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m21683y() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21684z() {
        return (this.zze & 2) != 0;
    }
}
