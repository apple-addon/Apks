package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F3 extends K6 implements j7 {
    private static final F3 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private U2 zzf;

    static {
        F3 f10 = new F3();
        zzg = f10;
        K6.j(F3.class, f10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", T1.f52990a, "zze", "zzf"});
        }
        if (i11 == 3) {
            return new F3();
        }
        if (i11 == 4) {
            return new C4543y(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
