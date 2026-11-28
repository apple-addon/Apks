package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4 extends K6 implements j7 {
    private static final C4 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private String zzg = "";
    private String zzj = "";

    static {
        C4 c10 = new C4();
        zzk = c10;
        K6.j(C4.class, c10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004ဈ\u0003\u0005င\u0004\u0006င\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C4();
        }
        if (i11 == 4) {
            return new B4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
