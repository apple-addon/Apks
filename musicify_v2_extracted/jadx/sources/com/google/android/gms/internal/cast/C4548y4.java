package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4548y4 extends K6 implements j7 {
    private static final C4548y4 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C4548y4 c4548y4 = new C4548y4();
        zzg = c4548y4;
        K6.j(C4548y4.class, c4548y4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C4548y4();
        }
        if (i11 == 4) {
            return new C4540x4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
