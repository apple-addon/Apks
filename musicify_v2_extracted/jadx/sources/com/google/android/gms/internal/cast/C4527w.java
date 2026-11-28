package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4527w extends K6 implements j7 {
    private static final C4527w zzg;
    private P6 zzb;
    private P6 zzd;
    private P6 zze;
    private P6 zzf;

    static {
        C4527w c4527w = new C4527w();
        zzg = c4527w;
        K6.j(C4527w.class, c4527w);
    }

    public C4527w() {
        p7 p7Var = p7.f53245e;
        this.zzb = p7Var;
        this.zzd = p7Var;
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
            return new q7(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zzb", C4511u.class, "zzd", C4480q.class, "zze", C4511u.class, "zzf", C4480q.class});
        }
        if (i11 == 3) {
            return new C4527w();
        }
        if (i11 == 4) {
            return new C4519v(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
