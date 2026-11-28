package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4631k1 extends AbstractC4695t3<C4631k1, a> implements V3 {
    private static final C4631k1 zzc;
    private static volatile Z3<C4631k1> zzd;
    private int zze;
    private C4652n1 zzf;
    private C4638l1 zzg;
    private boolean zzh;
    private String zzi = "";

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4631k1, a> implements V3 {
        public a() {
            super(C4631k1.zzc);
        }
    }

    static {
        C4631k1 c4631k1 = new C4631k1();
        zzc = c4631k1;
        AbstractC4695t3.n(C4631k1.class, c4631k1);
    }

    public static /* synthetic */ void u(C4631k1 c4631k1, String str) {
        c4631k1.zze |= 8;
        c4631k1.zzi = str;
    }

    public static C4631k1 v() {
        return zzc;
    }

    public final boolean A() {
        return (this.zze & 4) != 0;
    }

    public final boolean B() {
        return (this.zze & 2) != 0;
    }

    public final boolean C() {
        return (this.zze & 8) != 0;
    }

    public final boolean D() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4610h1.f53767a[i10 - 1]) {
            case 1:
                return new C4631k1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                Z3<C4631k1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4631k1.class) {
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

    public final C4638l1 w() {
        C4638l1 c4638l1 = this.zzg;
        return c4638l1 == null ? C4638l1.u() : c4638l1;
    }

    public final C4652n1 x() {
        C4652n1 c4652n1 = this.zzf;
        return c4652n1 == null ? C4652n1.v() : c4652n1;
    }

    public final String y() {
        return this.zzi;
    }

    public final boolean z() {
        return this.zzh;
    }
}
