package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d3 extends AbstractC4802p1 implements M1 {
    private static final d3 zzb;
    private int zzd;
    private int zze;

    static {
        d3 d3Var = new d3();
        zzb = d3Var;
        AbstractC4802p1.e(d3.class, d3Var);
    }

    public static b3 t() {
        return (b3) zzb.j();
    }

    public static /* synthetic */ void u(d3 d3Var, int i10) {
        d3Var.zze = i10 - 1;
        d3Var.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", c3.f54088a});
        }
        if (i11 == 3) {
            return new d3();
        }
        if (i11 == 4) {
            return new b3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
