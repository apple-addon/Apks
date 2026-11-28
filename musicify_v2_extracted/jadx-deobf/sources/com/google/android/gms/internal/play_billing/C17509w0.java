package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17509w0 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17509w0 zzb;
    private int zzd;
    private String zze = "";

    static {
        C17509w0 c17509w0 = new C17509w0();
        zzb = c17509w0;
        AbstractC17479p1.m22127e(C17509w0.class, c17509w0);
    }

    /* JADX INFO: renamed from: t */
    public static C17509w0 m22169t(byte[] bArr) throws C17305B1 {
        return (C17509w0) AbstractC17479p1.m22130q(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C17509w0();
        }
        if (i11 == 4) {
            return new C17505v0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public final String m22170u() {
        return this.zze;
    }
}
