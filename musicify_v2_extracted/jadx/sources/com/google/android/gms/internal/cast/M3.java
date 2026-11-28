package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M3 extends K6 implements j7 {
    private static final M3 zzm;
    private int zzb;
    private boolean zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private C4485q4 zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;

    static {
        M3 m10 = new M3();
        zzm = m10;
        K6.j(M3.class, m10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ဇ\u0006\b᠌\u0007\tင\b", new Object[]{"zzb", "zzd", "zze", V1.f53018a, "zzf", X1.f53030a, "zzg", C4503t.f53290b, "zzh", "zzi", W1.f53023a, "zzj", "zzk", C4537x1.f53363b, "zzl"});
        }
        if (i11 == 3) {
            return new M3();
        }
        if (i11 == 4) {
            return new L3(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        throw null;
    }
}
