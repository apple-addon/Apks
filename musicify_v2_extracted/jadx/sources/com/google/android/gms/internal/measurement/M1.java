package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M1 extends AbstractC4695t3<M1, a> implements V3 {
    private static final M1 zzc;
    private static volatile Z3<M1> zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private F1 zzh;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4695t3.b<M1, a> implements V3 {
    }

    static {
        M1 m10 = new M1();
        zzc = m10;
        AbstractC4695t3.n(M1.class, m10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final Object l(int i10) {
        Z3 aVar;
        switch (D1.f53423a[i10 - 1]) {
            case 1:
                return new M1();
            case 2:
                return new a(zzc);
            case 3:
                return new C4592e4(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                Z3<M1> z10 = zzd;
                if (z10 != null) {
                    return z10;
                }
                synchronized (M1.class) {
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
}
