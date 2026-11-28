package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4517u5 extends K6 implements j7 {
    private static final C4517u5 zzh;
    private int zzb;
    private int zzd;
    private P6 zze;
    private P6 zzf;
    private int zzg;

    static {
        C4517u5 c4517u5 = new C4517u5();
        zzh = c4517u5;
        K6.j(C4517u5.class, c4517u5);
    }

    public C4517u5() {
        p7 p7Var = p7.f53245e;
        this.zze = p7Var;
        this.zzf = p7Var;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzb", "zzd", H2.f52919a, "zze", A4.class, "zzf", A4.class, "zzg"});
        }
        if (i11 == 3) {
            return new C4517u5();
        }
        if (i11 == 4) {
            return new P2(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
