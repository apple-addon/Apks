package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q2 extends K6 implements j7 {
    private static final Q2 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private N6 zzf = L6.f52948e;

    static {
        Q2 q2 = new Q2();
        zzg = q2;
        K6.j(Q2.class, q2);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zzb", "zzd", "zze", "zzf", M2.f52952a});
        }
        if (i11 == 3) {
            return new Q2();
        }
        if (i11 == 4) {
            return new P2(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
