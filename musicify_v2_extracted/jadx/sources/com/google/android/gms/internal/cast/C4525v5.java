package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4525v5 extends K6 implements j7 {
    private static final C4525v5 zzf;
    private int zzb;
    private long zzd;
    private boolean zze;

    static {
        C4525v5 c4525v5 = new C4525v5();
        zzf = c4525v5;
        K6.j(C4525v5.class, c4525v5);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C4525v5();
        }
        if (i11 == 4) {
            return new V2(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
