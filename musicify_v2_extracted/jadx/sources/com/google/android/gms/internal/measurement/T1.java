package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T1 extends AbstractC4695t3<T1, a> implements V3 {
    private static final T1 zzc;
    private static volatile Z3<T1> zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<T1, a> implements V3 {
        public a() {
            super(T1.zzc);
        }
    }

    static {
        T1 t9 = new T1();
        zzc = t9;
        AbstractC4695t3.n(T1.class, t9);
    }

    public static /* synthetic */ void A(T1 t9, long j10) {
        t9.zze |= 1;
        t9.zzf = j10;
    }

    public static /* synthetic */ void B(T1 t9, String str) {
        str.getClass();
        t9.zze |= 4;
        t9.zzh = str;
    }

    public static /* synthetic */ void D(T1 t9) {
        t9.zze &= -5;
        t9.zzh = zzc.zzh;
    }

    public static a F() {
        return zzc.o();
    }

    public static /* synthetic */ void u(T1 t9, double d10) {
        t9.zze |= 32;
        t9.zzk = d10;
    }

    public static /* synthetic */ void v(T1 t9, long j10) {
        t9.zze |= 8;
        t9.zzi = j10;
    }

    public static /* synthetic */ void w(T1 t9, String str) {
        str.getClass();
        t9.zze |= 2;
        t9.zzg = str;
    }

    public static /* synthetic */ void x(T1 t9) {
        t9.zze &= -33;
        t9.zzk = 0.0d;
    }

    public static /* synthetic */ void z(T1 t9) {
        t9.zze &= -9;
        t9.zzi = 0L;
    }

    public final long C() {
        return this.zzi;
    }

    public final long E() {
        return this.zzf;
    }

    public final String H() {
        return this.zzg;
    }

    public final String I() {
        return this.zzh;
    }

    public final boolean J() {
        return (this.zze & 32) != 0;
    }

    public final boolean K() {
        return (this.zze & 16) != 0;
    }

    public final boolean L() {
        return (this.zze & 8) != 0;
    }

    public final boolean M() {
        return (this.zze & 1) != 0;
    }

    public final boolean N() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new T1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                Z3<T1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (T1.class) {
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

    public final double t() {
        return this.zzk;
    }

    public final float y() {
        return this.zzj;
    }
}
