package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q2 extends AbstractC4802p1 implements M1 {
    private static final Q2 zzb;
    private int zzd;
    private int zze;

    static {
        Q2 q2 = new Q2();
        zzb = q2;
        AbstractC4802p1.e(Q2.class, q2);
    }

    public static O2 t() {
        return (O2) zzb.j();
    }

    public static /* synthetic */ void u(Q2 q2, int i10) {
        q2.zze = i10 - 1;
        q2.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", P2.f54013a});
        }
        if (i11 == 3) {
            return new Q2();
        }
        if (i11 == 4) {
            return new O2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
