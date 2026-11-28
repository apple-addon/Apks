package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4645m1 extends AbstractC4695t3<C4645m1, a> implements V3 {
    private static final C4645m1 zzc;
    private static volatile Z3<C4645m1> zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private C4631k1 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<C4645m1, a> implements V3 {
        public a() {
            super(C4645m1.zzc);
        }
    }

    static {
        C4645m1 c4645m1 = new C4645m1();
        zzc = c4645m1;
        AbstractC4695t3.n(C4645m1.class, c4645m1);
    }

    public static /* synthetic */ void u(C4645m1 c4645m1, String str) {
        c4645m1.zze |= 2;
        c4645m1.zzg = str;
    }

    public static a w() {
        return zzc.o();
    }

    public final boolean A() {
        return this.zzj;
    }

    public final boolean B() {
        return this.zzk;
    }

    public final boolean C() {
        return (this.zze & 1) != 0;
    }

    public final boolean D() {
        return (this.zze & 32) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (C4610h1.f53767a[i10 - 1]) {
            case 1:
                return new C4645m1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                Z3<C4645m1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (C4645m1.class) {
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

    public final int t() {
        return this.zzf;
    }

    public final C4631k1 v() {
        C4631k1 c4631k1 = this.zzh;
        return c4631k1 == null ? C4631k1.v() : c4631k1;
    }

    public final String y() {
        return this.zzg;
    }

    public final boolean z() {
        return this.zzi;
    }
}
