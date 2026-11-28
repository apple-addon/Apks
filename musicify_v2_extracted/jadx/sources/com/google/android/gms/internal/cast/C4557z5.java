package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4557z5 extends K6 implements j7 {
    private static final C4557z5 zzl;
    private int zzb;
    private int zzd;
    private int zze;
    private P6 zzf;
    private P6 zzg;
    private int zzh;
    private N6 zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C4557z5 c4557z5 = new C4557z5();
        zzl = c4557z5;
        K6.j(C4557z5.class, c4557z5);
    }

    public C4557z5() {
        p7 p7Var = p7.f53245e;
        this.zzf = p7Var;
        this.zzg = p7Var;
        this.zzi = L6.f52948e;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            I2 i12 = I2.f52927a;
            return new q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002\u0006ࠬ\u0007ဇ\u0003\bဇ\u0004", new Object[]{"zzb", "zzd", i12, "zze", J2.f52936a, "zzf", H3.class, "zzg", H3.class, "zzh", V1.f53018a, "zzi", i12, "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C4557z5();
        }
        if (i11 == 4) {
            return new C4380d3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
