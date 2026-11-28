package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k3 extends AbstractC4802p1 implements M1 {
    private static final k3 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        k3 k3Var = new k3();
        zzb = k3Var;
        AbstractC4802p1.e(k3.class, k3Var);
    }

    public static j3 t() {
        return (j3) zzb.j();
    }

    public static /* synthetic */ void u(k3 k3Var, boolean z10) {
        k3Var.zzd |= 8;
        k3Var.zzh = z10;
    }

    public static /* synthetic */ void v(k3 k3Var) {
        k3Var.zzd |= 16;
        k3Var.zzi = 0;
    }

    public static /* synthetic */ void w(k3 k3Var, long j10) {
        k3Var.zzd |= 4;
        k3Var.zzg = j10;
    }

    public static /* synthetic */ void x(k3 k3Var, int i10) {
        k3Var.zzd |= 32;
        k3Var.zzj = i10;
    }

    public static /* synthetic */ void y(k3 k3Var) {
        k3Var.zzd |= 2;
        k3Var.zzf = true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new k3();
        }
        if (i11 == 4) {
            return new j3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
