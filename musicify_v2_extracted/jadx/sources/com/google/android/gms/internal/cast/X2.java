package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X2 extends K6 implements j7 {
    private static final X2 zzk;
    private int zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private boolean zzg;
    private P6 zzh;
    private P6 zzi;
    private String zzj;

    static {
        X2 x10 = new X2();
        zzk = x10;
        K6.j(X2.class, x10);
    }

    public X2() {
        p7 p7Var = p7.f53245e;
        this.zzh = p7Var;
        this.zzi = p7Var;
        this.zzj = "";
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzb", "zzd", C4472p.f53238b, "zze", "zzf", V1.f53018a, "zzg", "zzh", A4.class, "zzi", A4.class, "zzj"});
        }
        if (i11 == 3) {
            return new X2();
        }
        if (i11 == 4) {
            return new V2(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
