package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U2 extends AbstractC4802p1 implements M1 {
    private static final U2 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        U2 u9 = new U2();
        zzb = u9;
        AbstractC4802p1.e(U2.class, u9);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", T2.f54036a, "zzf"});
        }
        if (i11 == 3) {
            return new U2();
        }
        if (i11 == 4) {
            return new S2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
