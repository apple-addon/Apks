package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4532w4 extends K6 implements j7 {
    private static final C4532w4 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;

    static {
        C4532w4 c4532w4 = new C4532w4();
        zzk = c4532w4;
        K6.j(C4532w4.class, c4532w4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            C4443l2 c4443l2 = C4443l2.f53188a;
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", c4443l2, "zzi", c4443l2, "zzj"});
        }
        if (i11 == 3) {
            return new C4532w4();
        }
        if (i11 == 4) {
            return new C4524v4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
