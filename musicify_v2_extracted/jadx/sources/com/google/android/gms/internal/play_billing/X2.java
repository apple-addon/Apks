package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X2 extends AbstractC4802p1 implements M1 {
    private static final X2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private L2 zzg;
    private N2 zzh;

    static {
        X2 x10 = new X2();
        zzb = x10;
        AbstractC4802p1.e(X2.class, x10);
    }

    public static /* synthetic */ void A(X2 x10, L2 l10) {
        l10.getClass();
        x10.zzg = l10;
        x10.zzd |= 1;
    }

    public static /* synthetic */ void t(X2 x10, f3 f3Var) {
        x10.zzf = f3Var;
        x10.zze = 8;
    }

    public static /* synthetic */ void u(X2 x10, i3 i3Var) {
        x10.zzf = i3Var;
        x10.zze = 4;
    }

    public static W2 v() {
        return (W2) zzb.j();
    }

    public static /* synthetic */ void w(X2 x10, C4822u2 c4822u2) {
        x10.zzf = c4822u2;
        x10.zze = 2;
    }

    public static /* synthetic */ void x(X2 x10, C4834x2 c4834x2) {
        x10.zzf = c4834x2;
        x10.zze = 3;
    }

    public static /* synthetic */ void y(X2 x10, D2 d10) {
        d10.getClass();
        x10.zzf = d10;
        x10.zze = 7;
    }

    public static /* synthetic */ void z(X2 x10, J2 j10) {
        x10.zzf = j10;
        x10.zze = 5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C4822u2.class, C4834x2.class, i3.class, J2.class, "zzh", D2.class, f3.class});
        }
        if (i11 == 3) {
            return new X2();
        }
        if (i11 == 4) {
            return new W2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
