package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4397f4 extends K6 implements j7 {
    private static final C4397f4 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C4397f4 c4397f4 = new C4397f4();
        zzf = c4397f4;
        K6.j(C4397f4.class, c4397f4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzb", "zzd", U1.f53007a, "zze"});
        }
        if (i11 == 3) {
            return new C4397f4();
        }
        if (i11 == 4) {
            return new C4389e4(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
