package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17308C0 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17308C0 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C17308C0 c17308c0 = new C17308C0();
        zzb = c17308c0;
        AbstractC17479p1.m22127e(C17308C0.class, c17308c0);
    }

    /* JADX INFO: renamed from: u */
    public static C17308C0 m21797u(byte[] bArr) throws C17305B1 {
        return (C17308C0) AbstractC17479p1.m22130q(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C17308C0();
        }
        if (i11 == 4) {
            return new C17304B0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public final int m21798t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final String m21799v() {
        return this.zzf;
    }
}
