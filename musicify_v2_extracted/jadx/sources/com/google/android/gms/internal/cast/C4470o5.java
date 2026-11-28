package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4470o5 extends K6 implements j7 {
    private static final C4470o5 zzi;
    private int zzb;
    private int zzd;
    private long zze;
    private P6 zzf;
    private P6 zzg;
    private P6 zzh;

    static {
        C4470o5 c4470o5 = new C4470o5();
        zzi = c4470o5;
        K6.j(C4470o5.class, c4470o5);
    }

    public C4470o5() {
        p7 p7Var = p7.f53245e;
        this.zzf = p7Var;
        this.zzg = p7Var;
        this.zzh = p7Var;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003\u001b\u0004\u001b\u0005\u001b", new Object[]{"zzb", "zzd", C4538x2.f53364a, "zze", "zzf", C4398f5.class, "zzg", C4452m3.class, "zzh", C4446l5.class});
        }
        if (i11 == 3) {
            return new C4470o5();
        }
        if (i11 == 4) {
            return new C4454m5(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }
}
