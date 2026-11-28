package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f3 extends AbstractC4802p1 implements M1 {
    private static final f3 zzb;
    private int zzd;
    private B2 zze;
    private long zzf;

    static {
        f3 f3Var = new f3();
        zzb = f3Var;
        AbstractC4802p1.e(f3.class, f3Var);
    }

    public static e3 t() {
        return (e3) zzb.j();
    }

    public static /* synthetic */ void u(f3 f3Var, B2 b10) {
        f3Var.zze = b10;
        f3Var.zzd |= 1;
    }

    public static /* synthetic */ void v(f3 f3Var, long j10) {
        f3Var.zzd |= 2;
        f3Var.zzf = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new f3();
        }
        if (i11 == 4) {
            return new e3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
