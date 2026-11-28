package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E1 extends AbstractC4695t3<E1, a> implements V3 {
    private static final E1 zzc;
    private static volatile Z3<E1> zzd;
    private int zze;
    private long zzi;
    private long zzm;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<E1, a> implements V3 {
        public a() {
            super(E1.zzc);
        }
    }

    static {
        E1 e10 = new E1();
        zzc = e10;
        AbstractC4695t3.n(E1.class, e10);
    }

    public static /* synthetic */ void A(E1 e10, String str) {
        e10.zze |= 2;
        e10.zzg = str;
    }

    public static /* synthetic */ void B(E1 e10) {
        e10.zze &= -2;
        e10.zzf = zzc.zzf;
    }

    public static /* synthetic */ void C(E1 e10, String str) {
        e10.zze |= 1;
        e10.zzf = str;
    }

    public static a D() {
        return zzc.o();
    }

    public static /* synthetic */ void F(E1 e10) {
        e10.zze &= -65;
        e10.zzl = zzc.zzl;
    }

    public static /* synthetic */ void G(E1 e10, String str) {
        e10.zze |= 64;
        e10.zzl = str;
    }

    public static E1 H() {
        return zzc;
    }

    public static /* synthetic */ void I(E1 e10) {
        e10.zze &= -33;
        e10.zzk = zzc.zzk;
    }

    public static /* synthetic */ void J(E1 e10, String str) {
        e10.zze |= 32;
        e10.zzk = str;
    }

    public static /* synthetic */ void L(E1 e10) {
        e10.zze &= -17;
        e10.zzj = zzc.zzj;
    }

    public static /* synthetic */ void M(E1 e10, String str) {
        e10.zze |= 16;
        e10.zzj = str;
    }

    public static /* synthetic */ void u(E1 e10) {
        e10.zze &= -5;
        e10.zzh = zzc.zzh;
    }

    public static /* synthetic */ void v(E1 e10, long j10) {
        e10.zze |= 8;
        e10.zzi = j10;
    }

    public static /* synthetic */ void w(E1 e10, String str) {
        e10.zze |= 4;
        e10.zzh = str;
    }

    public static /* synthetic */ void y(E1 e10) {
        e10.zze &= -3;
        e10.zzg = zzc.zzg;
    }

    public static /* synthetic */ void z(E1 e10, long j10) {
        e10.zze |= 128;
        e10.zzm = j10;
    }

    public final String K() {
        return this.zzh;
    }

    public final String N() {
        return this.zzg;
    }

    public final String O() {
        return this.zzf;
    }

    public final String P() {
        return this.zzl;
    }

    public final String Q() {
        return this.zzk;
    }

    public final String R() {
        return this.zzj;
    }

    public final boolean S() {
        return (this.zze & 4) != 0;
    }

    public final boolean T() {
        return (this.zze & 2) != 0;
    }

    public final boolean U() {
        return (this.zze & 1) != 0;
    }

    public final boolean V() {
        return (this.zze & 8) != 0;
    }

    public final boolean W() {
        return (this.zze & 128) != 0;
    }

    public final boolean X() {
        return (this.zze & 64) != 0;
    }

    public final boolean Y() {
        return (this.zze & 32) != 0;
    }

    public final boolean Z() {
        return (this.zze & 16) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new E1();
            case 2:
                return new a();
            case 3:
                return new C4592e4(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                Z3<E1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (E1.class) {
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

    public final long t() {
        return this.zzi;
    }

    public final long x() {
        return this.zzm;
    }
}
