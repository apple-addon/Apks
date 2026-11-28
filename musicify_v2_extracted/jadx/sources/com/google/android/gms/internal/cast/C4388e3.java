package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4388e3 extends K6 implements j7 {
    private static final C4388e3 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C4388e3 c4388e3 = new C4388e3();
        zzh = c4388e3;
        K6.j(C4388e3.class, c4388e3);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", C4371c2.f53092a, "zzg"});
        }
        if (i11 == 3) {
            return new C4388e3();
        }
        if (i11 == 4) {
            return new C4380d3(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
