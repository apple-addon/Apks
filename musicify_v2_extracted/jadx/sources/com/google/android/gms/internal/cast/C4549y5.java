package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4549y5 extends K6 implements j7 {
    private static final C4549y5 zzg;
    private int zzb;
    private String zzd = "";
    private int zze;
    private C4500s4 zzf;

    static {
        C4549y5 c4549y5 = new C4549y5();
        zzg = c4549y5;
        K6.j(C4549y5.class, c4549y5);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", S1.f52985b, "zzf"});
        }
        if (i11 == 3) {
            return new C4549y5();
        }
        if (i11 == 4) {
            return new E1(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
