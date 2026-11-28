package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4396f3 extends K6 implements j7 {
    private static final C4396f3 zzd;
    private P6 zzb = p7.f53245e;

    static {
        C4396f3 c4396f3 = new C4396f3();
        zzd = c4396f3;
        K6.j(C4396f3.class, c4396f3);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new C4396f3();
        }
        if (i11 == 4) {
            return new C4456n(zzd);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }
}
