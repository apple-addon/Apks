package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O3 extends K6 implements j7 {
    private static final O3 zzl;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private C5 zzg;
    private boolean zzh;
    private long zzj;
    private long zzk;
    private String zzd = "";
    private N6 zzi = L6.f52948e;

    static {
        O3 o10 = new O3();
        zzl = o10;
        K6.j(O3.class, o10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zzd", "zze", "zzg", "zzh", "zzi", K2.f52944a, "zzf", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new O3();
        }
        if (i11 == 4) {
            return new N3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
