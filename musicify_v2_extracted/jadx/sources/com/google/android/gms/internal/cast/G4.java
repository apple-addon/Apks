package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G4 extends K6 implements j7 {
    private static final G4 zzg;
    private int zzb;
    private P6 zzd;
    private P6 zze;
    private C4382d5 zzf;

    static {
        G4 g10 = new G4();
        zzg = g10;
        K6.j(G4.class, g10);
    }

    public G4() {
        p7 p7Var = p7.f53245e;
        this.zzd = p7Var;
        this.zze = p7Var;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzb", "zzd", C4509t5.class, "zze", F3.class, "zzf"});
        }
        if (i11 == 3) {
            return new G4();
        }
        if (i11 == 4) {
            return new F4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
