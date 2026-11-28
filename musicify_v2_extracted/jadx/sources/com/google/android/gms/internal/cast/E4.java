package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E4 extends K6 implements j7 {
    private static final E4 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        E4 e10 = new E4();
        zzg = e10;
        K6.j(E4.class, e10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", C4459n2.f53214a, "zzf"});
        }
        if (i11 == 3) {
            return new E4();
        }
        if (i11 == 4) {
            return new D4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
