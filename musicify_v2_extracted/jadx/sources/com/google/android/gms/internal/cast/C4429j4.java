package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4429j4 extends K6 implements j7 {
    private static final C4429j4 zzk;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private boolean zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        C4429j4 c4429j4 = new C4429j4();
        zzk = c4429j4;
        K6.j(C4429j4.class, c4429j4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C4387e2.f53120a, "zzh", C4411h2.f53148a, "zzi", C4403g2.f53140a, "zzj", C4419i2.f53163a});
        }
        if (i11 == 3) {
            return new C4429j4();
        }
        if (i11 == 4) {
            return new C4421i4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
