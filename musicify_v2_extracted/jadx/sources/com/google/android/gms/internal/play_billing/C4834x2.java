package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4834x2 extends AbstractC4802p1 implements M1 {
    private static final C4834x2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        C4834x2 c4834x2 = new C4834x2();
        zzb = c4834x2;
        AbstractC4802p1.e(C4834x2.class, c4834x2);
    }

    public static /* synthetic */ void t(C4834x2 c4834x2, int i10) {
        c4834x2.zzg = i10 - 1;
        c4834x2.zzd |= 1;
    }

    public static C4830w2 u() {
        return (C4830w2) zzb.j();
    }

    public static /* synthetic */ void w(C4834x2 c4834x2, F2 f10) {
        c4834x2.zzh = f10.a();
        c4834x2.zzd |= 2;
    }

    public static /* synthetic */ void x(C4834x2 c4834x2, Q2 q2) {
        c4834x2.zzf = q2;
        c4834x2.zze = 2;
    }

    public static /* synthetic */ void y(C4834x2 c4834x2, V2 v9) {
        c4834x2.zzf = v9;
        c4834x2.zze = 4;
    }

    public static /* synthetic */ void z(C4834x2 c4834x2, k3 k3Var) {
        c4834x2.zzf = k3Var;
        c4834x2.zze = 3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", C4826v2.f54175a, Q2.class, k3.class, V2.class, "zzh", E2.f53947a});
        }
        if (i11 == 3) {
            return new C4834x2();
        }
        if (i11 == 4) {
            return new C4830w2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    public final V2 v() {
        return this.zze == 4 ? (V2) this.zzf : V2.t();
    }
}
