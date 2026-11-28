package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V2 extends AbstractC4802p1 implements M1 {
    private static final V2 zzb;
    private int zzd;
    private InterfaceC4821u1 zze = R1.f54024e;
    private String zzf = "";
    private boolean zzg;

    static {
        V2 v9 = new V2();
        zzb = v9;
        AbstractC4802p1.e(V2.class, v9);
    }

    public static V2 t() {
        return zzb;
    }

    public static /* synthetic */ void u(V2 v9, boolean z10) {
        v9.zzd |= 2;
        v9.zzg = z10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", U2.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new V2();
        }
        if (i11 == 4) {
            return new R2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
