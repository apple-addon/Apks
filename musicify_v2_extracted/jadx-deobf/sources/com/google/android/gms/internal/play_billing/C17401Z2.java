package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17401Z2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17401Z2 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC17502u1 zze = C17368R1.f55469e;
    private String zzg = "";

    static {
        C17401Z2 c17401z2 = new C17401Z2();
        zzb = c17401z2;
        AbstractC17479p1.m22127e(C17401Z2.class, c17401z2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C17401Z2();
        }
        if (i11 == 4) {
            return new C17397Y2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
