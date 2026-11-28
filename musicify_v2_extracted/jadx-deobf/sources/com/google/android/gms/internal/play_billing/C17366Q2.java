package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17366Q2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17366Q2 zzb;
    private int zzd;
    private int zze;

    static {
        C17366Q2 c17366q2 = new C17366Q2();
        zzb = c17366q2;
        AbstractC17479p1.m22127e(C17366Q2.class, c17366q2);
    }

    /* JADX INFO: renamed from: t */
    public static C17358O2 m21922t() {
        return (C17358O2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21923u(C17366Q2 c17366q2, int i10) {
        c17366q2.zze = i10 - 1;
        c17366q2.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C17362P2.f55458a});
        }
        if (i11 == 3) {
            return new C17366Q2();
        }
        if (i11 == 4) {
            return new C17358O2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
