package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H1 extends K6 implements j7 {
    private static final H1 zzj;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private D1 zzh;
    private int zzi;

    static {
        H1 h3 = new H1();
        zzj = h3;
        K6.j(H1.class, h3);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006᠌\u0005", new Object[]{"zzb", "zzd", "zze", C4464o.f53221b, "zzf", "zzg", "zzh", "zzi", G1.f52908a});
        }
        if (i11 == 3) {
            return new H1();
        }
        if (i11 == 4) {
            return new E1(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }
}
