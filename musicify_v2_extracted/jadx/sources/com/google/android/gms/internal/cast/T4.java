package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T4 extends K6 implements j7 {
    private static final T4 zzl;
    private int zzb;
    private C4527w zzd;
    private P6 zze;
    private P6 zzf;
    private P6 zzg;
    private String zzh;
    private long zzi;
    private int zzj;
    private String zzk;

    static {
        T4 t9 = new T4();
        zzl = t9;
        K6.j(T4.class, t9);
    }

    public T4() {
        p7 p7Var = p7.f53245e;
        this.zze = p7Var;
        this.zzf = p7Var;
        this.zzg = p7Var;
        this.zzh = "";
        this.zzk = "";
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001ဉ\u0000\u0002\u001a\u0003\u001b\u0004\u001b\u0005ဈ\u0001\u0006ဂ\u0002\u0007᠌\u0003\bဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", C4356a3.class, "zzg", K4.class, "zzh", "zzi", "zzj", C4464o.f53222c, "zzk"});
        }
        if (i11 == 3) {
            return new T4();
        }
        if (i11 == 4) {
            return new S4(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
