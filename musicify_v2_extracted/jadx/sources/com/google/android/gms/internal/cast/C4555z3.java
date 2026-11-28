package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4555z3 extends K6 implements j7 {
    private static final C4555z3 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C4555z3 c4555z3 = new C4555z3();
        zzf = c4555z3;
        K6.j(C4555z3.class, c4555z3);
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
            return new C4555z3();
        }
        if (i11 == 4) {
            return new C4547y3(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
