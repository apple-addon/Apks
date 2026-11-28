package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A4 extends K6 implements j7 {
    private static final A4 zzf;
    private int zzb;
    private int zzd;
    private String zze = "";

    static {
        A4 a10 = new A4();
        zzf = a10;
        K6.j(A4.class, a10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new A4();
        }
        if (i11 == 4) {
            return new C4556z4(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
