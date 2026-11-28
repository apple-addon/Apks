package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 extends AbstractC4802p1 implements M1 {
    private static final C0 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C0 c10 = new C0();
        zzb = c10;
        AbstractC4802p1.e(C0.class, c10);
    }

    public static C0 u(byte[] bArr) throws B1 {
        return (C0) AbstractC4802p1.q(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C0();
        }
        if (i11 == 4) {
            return new B0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int t() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }
}
