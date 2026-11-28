package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17203m1 extends AbstractC17254t3<C17203m1, a> implements InterfaceC17080V3 {
    private static final C17203m1 zzc;
    private static volatile InterfaceC17108Z3<C17203m1> zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private C17189k1 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17203m1, a> implements InterfaceC17080V3 {
        public a() {
            super(C17203m1.zzc);
        }
    }

    static {
        C17203m1 c17203m1 = new C17203m1();
        zzc = c17203m1;
        AbstractC17254t3.m21718n(C17203m1.class, c17203m1);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21588u(C17203m1 c17203m1, String str) {
        c17203m1.zze |= 2;
        c17203m1.zzg = str;
    }

    /* JADX INFO: renamed from: w */
    public static a m21589w() {
        return zzc.m21719o();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21591A() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21592B() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m21593C() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m21594D() {
        return (this.zze & 32) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17168h1.f55211a[i10 - 1]) {
            case 1:
                return new C17203m1();
            case 2:
                return new a();
            case 3:
                return new C17148e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17203m1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17203m1.class) {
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
    public final int m21595t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final C17189k1 m21596v() {
        C17189k1 c17189k1 = this.zzh;
        return c17189k1 == null ? C17189k1.m21560v() : c17189k1;
    }

    /* JADX INFO: renamed from: y */
    public final String m21597y() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21598z() {
        return this.zzi;
    }
}
