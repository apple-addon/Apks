package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.N2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17354N2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17354N2 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C17354N2 c17354n2 = new C17354N2();
        zzb = c17354n2;
        AbstractC17479p1.m22127e(C17354N2.class, c17354n2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C17354N2();
        }
        if (i11 == 4) {
            return new C17350M2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
