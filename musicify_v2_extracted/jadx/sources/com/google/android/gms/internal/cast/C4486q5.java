package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4486q5 extends K6 implements j7 {
    private static final C4486q5 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private P6 zzf;
    private P6 zzg;
    private boolean zzh;

    static {
        C4486q5 c4486q5 = new C4486q5();
        zzi = c4486q5;
        K6.j(C4486q5.class, c4486q5);
    }

    public C4486q5() {
        p7 p7Var = p7.f53245e;
        this.zzf = p7Var;
        this.zzg = p7Var;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003\u001b\u0004\u001b\u0005ဇ\u0002", new Object[]{"zzb", "zzd", C4546y2.f53374a, "zze", "zzf", C4446l5.class, "zzg", C4470o5.class, "zzh"});
        }
        if (i11 == 3) {
            return new C4486q5();
        }
        if (i11 == 4) {
            return new C4478p5(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }
}
