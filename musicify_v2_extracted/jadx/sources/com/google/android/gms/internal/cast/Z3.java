package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z3 extends K6 implements j7 {
    private static final Z3 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        Z3 z10 = new Z3();
        zzg = z10;
        K6.j(Z3.class, z10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", Z1.f53047a, "zze", "zzf"});
        }
        if (i11 == 3) {
            return new Z3();
        }
        if (i11 == 4) {
            return new Y3(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
