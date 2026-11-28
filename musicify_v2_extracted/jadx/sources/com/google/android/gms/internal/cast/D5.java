package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D5 extends K6 implements j7 {
    private static final D5 zzh;
    private int zzb;
    private String zzd = "";
    private long zze;
    private long zzf;
    private E5 zzg;

    static {
        D5 d10 = new D5();
        zzh = d10;
        K6.j(D5.class, d10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new D5();
        }
        if (i11 == 4) {
            return new C4404g3(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
