package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N2 extends AbstractC4802p1 implements M1 {
    private static final N2 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        N2 n10 = new N2();
        zzb = n10;
        AbstractC4802p1.e(N2.class, n10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new N2();
        }
        if (i11 == 4) {
            return new M2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
