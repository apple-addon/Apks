package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends K6 implements j7 {
    private static final B zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private int zzf;

    static {
        B b10 = new B();
        zzg = b10;
        K6.j(B.class, b10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new B();
        }
        if (i11 == 4) {
            return new A(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
