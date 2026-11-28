package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4356a3 extends K6 implements j7 {
    private static final C4356a3 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C4356a3 c4356a3 = new C4356a3();
        zzf = c4356a3;
        K6.j(C4356a3.class, c4356a3);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C4356a3();
        }
        if (i11 == 4) {
            return new E1(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
