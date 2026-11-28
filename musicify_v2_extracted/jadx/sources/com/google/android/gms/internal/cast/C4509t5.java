package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4509t5 extends K6 implements j7 {
    private static final C4509t5 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private U2 zzf;

    static {
        C4509t5 c4509t5 = new C4509t5();
        zzg = c4509t5;
        K6.j(C4509t5.class, c4509t5);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", M4.f52954b, "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C4509t5();
        }
        if (i11 == 4) {
            return new C4545y1(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
