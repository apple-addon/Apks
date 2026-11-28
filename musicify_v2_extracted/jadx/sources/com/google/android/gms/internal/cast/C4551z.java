package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4551z extends K6 implements j7 {
    private static final C4551z zzd;
    private P6 zzb = p7.f53245e;

    static {
        C4551z c4551z = new C4551z();
        zzd = c4551z;
        K6.j(C4551z.class, c4551z);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", B.class});
        }
        if (i11 == 3) {
            return new C4551z();
        }
        if (i11 == 4) {
            return new C4543y(zzd);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }
}
