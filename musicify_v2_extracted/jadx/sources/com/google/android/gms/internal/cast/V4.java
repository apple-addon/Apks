package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V4 extends K6 implements j7 {
    private static final V4 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        V4 v9 = new V4();
        zzf = v9;
        K6.j(V4.class, v9);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            C4483q2 c4483q2 = C4483q2.f53253a;
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", c4483q2, "zze", c4483q2});
        }
        if (i11 == 3) {
            return new V4();
        }
        if (i11 == 4) {
            return new U4(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
