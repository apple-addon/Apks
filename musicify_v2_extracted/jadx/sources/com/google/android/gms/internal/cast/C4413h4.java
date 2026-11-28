package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4413h4 extends K6 implements j7 {
    private static final C4413h4 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        C4413h4 c4413h4 = new C4413h4();
        zzh = c4413h4;
        K6.j(C4413h4.class, c4413h4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C4379d2.f53113a, "zze", "zzf", O2.f52962a});
        }
        if (i11 == 3) {
            return new C4413h4();
        }
        if (i11 == 4) {
            return new C4405g4(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        this.zzg = k10 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
