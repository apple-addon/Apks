package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4412h3 extends K6 implements j7 {
    private static final C4412h3 zze;
    private int zzb;
    private int zzd;

    static {
        C4412h3 c4412h3 = new C4412h3();
        zze = c4412h3;
        K6.j(C4412h3.class, c4412h3);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", L1.f52945a});
        }
        if (i11 == 3) {
            return new C4412h3();
        }
        if (i11 == 4) {
            return new C4404g3(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        throw null;
    }
}
