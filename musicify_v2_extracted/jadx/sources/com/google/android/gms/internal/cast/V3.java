package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V3 extends K6 implements j7 {
    private static final V3 zzl;
    private int zzb;
    private T3 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private C4549y5 zzh;
    private C4541x5 zzi;
    private int zzj;
    private C4525v5 zzk;

    static {
        V3 v9 = new V3();
        zzl = v9;
        K6.j(V3.class, v9);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007᠌\u0006\bဉ\u0007", new Object[]{"zzb", "zzd", "zze", A1.f52865b, "zzf", "zzg", "zzh", "zzi", "zzj", U1.f53008b, "zzk"});
        }
        if (i11 == 3) {
            return new V3();
        }
        if (i11 == 4) {
            return new U3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
