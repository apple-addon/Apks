package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N4 extends K6 implements j7 {
    private static final N4 zze;
    private int zzb;
    private int zzd;

    static {
        N4 n10 = new N4();
        zze = n10;
        K6.j(N4.class, n10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", C4546y2.f53375b});
        }
        if (i11 == 3) {
            return new N4();
        }
        if (i11 == 4) {
            return new L4(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        throw null;
    }
}
