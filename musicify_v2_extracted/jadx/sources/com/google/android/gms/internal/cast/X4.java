package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X4 extends K6 implements j7 {
    private static final X4 zzk;
    private int zzb;
    private H3 zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private P6 zzj = p7.f53245e;

    static {
        X4 x10 = new X4();
        zzk = x10;
        K6.j(X4.class, x10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzb", "zzd", "zze", C4498s2.f53285a, "zzf", C4490r2.f53273a, "zzg", V1.f53018a, "zzh", J1.f52935a, "zzi", "zzj", H3.class});
        }
        if (i11 == 3) {
            return new X4();
        }
        if (i11 == 4) {
            return new W4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
