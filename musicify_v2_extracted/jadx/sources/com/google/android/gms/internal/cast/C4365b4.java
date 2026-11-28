package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4365b4 extends K6 implements j7 {
    private static final C4365b4 zzk;
    private int zzb;
    private P6 zzd = p7.f53245e;
    private boolean zze;
    private boolean zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;

    static {
        C4365b4 c4365b4 = new C4365b4();
        zzk = c4365b4;
        K6.j(C4365b4.class, c4365b4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u0006ဂ\u0004\u0007ဇ\u0005", new Object[]{"zzb", "zzd", O3.class, "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C4365b4();
        }
        if (i11 == 4) {
            return new C4357a4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
