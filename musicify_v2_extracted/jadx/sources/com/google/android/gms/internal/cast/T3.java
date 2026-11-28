package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T3 extends K6 implements j7 {
    private static final T3 zzi;
    private int zzb;
    private Object zze;
    private int zzf;
    private int zzd = 0;
    private String zzg = "";
    private P6 zzh = p7.f53245e;

    static {
        T3 t9 = new T3();
        zzi = t9;
        K6.j(T3.class, t9);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzi, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003\u001b\u0004<\u0000\u0005<\u0000", new Object[]{"zze", "zzd", "zzb", "zzf", V1.f53019b, "zzg", "zzh", C4500s4.class, C4549y5.class, C4541x5.class});
        }
        if (i11 == 3) {
            return new T3();
        }
        if (i11 == 4) {
            return new S3(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }
}
