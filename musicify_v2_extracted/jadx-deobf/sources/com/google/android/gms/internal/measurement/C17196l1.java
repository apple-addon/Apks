package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17196l1 extends AbstractC17254t3<C17196l1, a> implements InterfaceC17080V3 {
    private static final C17196l1 zzc;
    private static volatile InterfaceC17108Z3<C17196l1> zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17254t3.b<C17196l1, a> implements InterfaceC17080V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC17289y3 {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);

        private final int zzg;

        b(int i10) {
            this.zzg = i10;
        }

        /* JADX INFO: renamed from: a */
        public static b m21584a(int i10) {
            if (i10 == 0) {
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i10 == 1) {
                return LESS_THAN;
            }
            if (i10 == 2) {
                return GREATER_THAN;
            }
            if (i10 == 3) {
                return EQUAL;
            }
            if (i10 != 4) {
                return null;
            }
            return BETWEEN;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
        }
    }

    static {
        C17196l1 c17196l1 = new C17196l1();
        zzc = c17196l1;
        AbstractC17254t3.m21718n(C17196l1.class, c17196l1);
    }

    /* JADX INFO: renamed from: u */
    public static C17196l1 m21573u() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m21574A() {
        return (this.zze & 4) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m21575B() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m21576C() {
        return (this.zze & 16) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m21577D() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17254t3
    /* JADX INFO: renamed from: l */
    public final Object mo20794l(int i10) {
        InterfaceC17108Z3 aVar;
        switch (C17168h1.f55211a[i10 - 1]) {
            case 1:
                return new C17196l1();
            case 2:
                return new a(zzc);
            case 3:
                return new C17148e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", C17217o1.f55273a, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                InterfaceC17108Z3<C17196l1> interfaceC17108Z3 = zzd;
                if (interfaceC17108Z3 != null) {
                    return interfaceC17108Z3;
                }
                synchronized (C17196l1.class) {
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
    public final b m21578t() {
        b bVarM21584a = b.m21584a(this.zzf);
        return bVarM21584a == null ? b.UNKNOWN_COMPARISON_TYPE : bVarM21584a;
    }

    /* JADX INFO: renamed from: v */
    public final String m21579v() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: w */
    public final String m21580w() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: x */
    public final String m21581x() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m21582y() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m21583z() {
        return (this.zze & 1) != 0;
    }
}
