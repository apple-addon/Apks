package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z2 extends AbstractC4802p1 implements M1 {
    private static final Z2 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC4821u1 zze = R1.f54024e;
    private String zzg = "";

    static {
        Z2 z10 = new Z2();
        zzb = z10;
        AbstractC4802p1.e(Z2.class, z10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new Z2();
        }
        if (i11 == 4) {
            return new Y2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
