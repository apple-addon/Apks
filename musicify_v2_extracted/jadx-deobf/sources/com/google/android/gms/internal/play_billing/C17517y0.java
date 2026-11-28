package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17517y0 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17517y0 zzb;
    private int zzd;
    private C17324G0 zze;
    private C17324G0 zzf;
    private int zzg;

    static {
        C17517y0 c17517y0 = new C17517y0();
        zzb = c17517y0;
        AbstractC17479p1.m22127e(C17517y0.class, c17517y0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", C17328H0.f55404a});
        }
        if (i11 == 3) {
            return new C17517y0();
        }
        if (i11 == 4) {
            return new C17513x0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
