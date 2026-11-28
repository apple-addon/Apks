package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4822u2 extends AbstractC4802p1 implements M1 {
    private static final C4822u2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private B2 zzh;
    private int zzi;

    static {
        C4822u2 c4822u2 = new C4822u2();
        zzb = c4822u2;
        AbstractC4802p1.e(C4822u2.class, c4822u2);
    }

    public static /* synthetic */ void A(C4822u2 c4822u2, B2 b10) {
        c4822u2.zzh = b10;
        c4822u2.zzd |= 2;
    }

    public static /* synthetic */ void B(C4822u2 c4822u2, Q2 q2) {
        c4822u2.zzf = q2;
        c4822u2.zze = 4;
    }

    public static /* synthetic */ void t(C4822u2 c4822u2, V2 v9) {
        c4822u2.zzf = v9;
        c4822u2.zze = 7;
    }

    public static /* synthetic */ void u(C4822u2 c4822u2, k3 k3Var) {
        c4822u2.zzf = k3Var;
        c4822u2.zze = 6;
    }

    public static /* synthetic */ void v(C4822u2 c4822u2, int i10) {
        c4822u2.zzg = i10 - 1;
        c4822u2.zzd |= 1;
    }

    public static C4818t2 w() {
        return (C4818t2) zzb.j();
    }

    public static C4822u2 x(byte[] bArr) throws B1 {
        return (C4822u2) AbstractC4802p1.q(zzb, bArr);
    }

    public static /* synthetic */ void z(C4822u2 c4822u2, F2 f10) {
        c4822u2.zzi = f10.a();
        c4822u2.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C4826v2.f54175a, "zzh", Q2.class, "zzi", E2.f53947a, k3.class, V2.class});
        }
        if (i11 == 3) {
            return new C4822u2();
        }
        if (i11 == 4) {
            return new C4818t2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    public final V2 y() {
        return this.zze == 7 ? (V2) this.zzf : V2.t();
    }
}
