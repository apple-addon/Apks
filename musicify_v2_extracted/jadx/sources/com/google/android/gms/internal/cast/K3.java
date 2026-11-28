package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K3 extends K6 implements j7 {
    private static final K3 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private P6 zzg = p7.f53245e;

    static {
        K3 k10 = new K3();
        zzh = k10;
        K6.j(K3.class, k10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", J3.class});
        }
        if (i11 == 3) {
            return new K3();
        }
        if (i11 == 4) {
            return new A(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
