package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4445l4 extends K6 implements j7 {
    private static final C4445l4 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C4445l4 c4445l4 = new C4445l4();
        zzf = c4445l4;
        K6.j(C4445l4.class, c4445l4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C4445l4();
        }
        if (i11 == 4) {
            return new C4437k4(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
