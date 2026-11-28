package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4828w0 extends AbstractC4802p1 implements M1 {
    private static final C4828w0 zzb;
    private int zzd;
    private String zze = "";

    static {
        C4828w0 c4828w0 = new C4828w0();
        zzb = c4828w0;
        AbstractC4802p1.e(C4828w0.class, c4828w0);
    }

    public static C4828w0 t(byte[] bArr) throws B1 {
        return (C4828w0) AbstractC4802p1.q(zzb, bArr);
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
            return new C4828w0();
        }
        if (i11 == 4) {
            return new C4824v0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    public final String u() {
        return this.zze;
    }
}
