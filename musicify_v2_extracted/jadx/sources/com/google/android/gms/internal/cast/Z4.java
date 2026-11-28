package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z4 extends K6 implements j7 {
    private static final Z4 zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private P6 zzf = p7.f53245e;

    static {
        Z4 z10 = new Z4();
        zzg = z10;
        K6.j(Z4.class, z10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", C4366b5.class});
        }
        if (i11 == 3) {
            return new Z4();
        }
        if (i11 == 4) {
            return new Y4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
