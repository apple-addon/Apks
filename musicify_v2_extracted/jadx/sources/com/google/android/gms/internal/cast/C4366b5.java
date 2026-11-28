package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4366b5 extends K6 implements j7 {
    private static final C4366b5 zzh;
    private int zzb;
    private String zzd = "";
    private P6 zze;
    private P6 zzf;
    private boolean zzg;

    static {
        C4366b5 c4366b5 = new C4366b5();
        zzh = c4366b5;
        K6.j(C4366b5.class, c4366b5);
    }

    public C4366b5() {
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
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzb", "zzd", "zze", Z3.class, "zzf", H3.class, "zzg"});
        }
        if (i11 == 3) {
            return new C4366b5();
        }
        if (i11 == 4) {
            return new C4358a5(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
