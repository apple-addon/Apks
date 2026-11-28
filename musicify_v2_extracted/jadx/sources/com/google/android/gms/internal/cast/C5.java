package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5 extends K6 implements j7 {
    private static final C5 zzj;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private long zzi;
    private N6 zzf = L6.f52948e;
    private P6 zzh = p7.f53245e;

    static {
        C5 c10 = new C5();
        zzj = c10;
        K6.j(C5.class, c10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzj, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ࠞ\u0005᠌\u0002\u0006\u001b\u0007ဂ\u0003", new Object[]{"zzb", "zzd", L2.f52946a, "zze", V1.f53018a, "zzf", K2.f52944a, "zzg", O1.f52961a, "zzh", A5.class, "zzi"});
        }
        if (i11 == 3) {
            return new C5();
        }
        if (i11 == 4) {
            return new B5(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }
}
