package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4500s4 extends K6 implements j7 {
    private static final C4500s4 zzh;
    private int zzb;
    private float zze;
    private int zzg;
    private String zzd = "";
    private M6 zzf = E6.f52893e;

    static {
        C4500s4 c4500s4 = new C4500s4();
        zzh = c4500s4;
        K6.j(C4500s4.class, c4500s4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003$\u0004င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C4500s4();
        }
        if (i11 == 4) {
            return new C4492r4(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
