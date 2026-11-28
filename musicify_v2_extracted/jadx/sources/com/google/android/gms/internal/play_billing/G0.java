package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0 extends AbstractC4802p1 implements M1 {
    private static final G0 zzb;
    private int zzd;
    private String zze = "";

    static {
        G0 g10 = new G0();
        zzb = g10;
        AbstractC4802p1.e(G0.class, g10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new G0();
        }
        if (i11 == 4) {
            return new F0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
