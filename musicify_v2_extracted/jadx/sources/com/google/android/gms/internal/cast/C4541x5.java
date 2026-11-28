package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4541x5 extends K6 implements j7 {
    private static final C4541x5 zzf;
    private int zzb;
    private int zzd;
    private C4500s4 zze;

    static {
        C4541x5 c4541x5 = new C4541x5();
        zzf = c4541x5;
        K6.j(C4541x5.class, c4541x5);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", T1.f52991b, "zze"});
        }
        if (i11 == 3) {
            return new C4541x5();
        }
        if (i11 == 4) {
            return new C4533w5(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
