package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4638l1 extends AbstractC4695t3<C4638l1, a> implements V3 {
    private static final C4638l1 zzc;
    private static volatile Z3<C4638l1> zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4638l1, a> implements V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b implements InterfaceC4730y3 {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);

        private final int zzg;

        b(int i10) {
            this.zzg = i10;
        }

        public static b a(int i10) {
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
        C4638l1 c4638l1 = new C4638l1();
        zzc = c4638l1;
        AbstractC4695t3.n(C4638l1.class, c4638l1);
    }

    public static C4638l1 u() {
        return zzc;
    }

    public final boolean A() {
        return (this.zze & 4) != 0;
    }

    public final boolean B() {
        return (this.zze & 2) != 0;
    }

    public final boolean C() {
        return (this.zze & 16) != 0;
    }

    public final boolean D() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4610h1.f53767a[i10 - 1]) {
            case 1:
                return new C4638l1();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", C4659o1.f53829a, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                Z3<C4638l1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4638l1.class) {
                    try {
                        aVar = zzd;
                        if (aVar == null) {
                            aVar = new AbstractC4695t3.a(5);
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

    public final b t() {
        b bVarA = b.a(this.zzf);
        return bVarA == null ? b.UNKNOWN_COMPARISON_TYPE : bVarA;
    }

    public final String v() {
        return this.zzh;
    }

    public final String w() {
        return this.zzj;
    }

    public final String x() {
        return this.zzi;
    }

    public final boolean y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zze & 1) != 0;
    }
}
