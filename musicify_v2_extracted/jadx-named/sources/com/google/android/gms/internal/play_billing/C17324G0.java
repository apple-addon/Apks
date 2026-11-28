package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17324G0 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17324G0 zzb;
    private int zzd;
    private String zze = "";

    static {
        C17324G0 c17324g0 = new C17324G0();
        zzb = c17324g0;
        AbstractC17479p1.m22127e(C17324G0.class, c17324g0);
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
            return new C17324G0();
        }
        if (i11 == 4) {
            return new C17320F0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
