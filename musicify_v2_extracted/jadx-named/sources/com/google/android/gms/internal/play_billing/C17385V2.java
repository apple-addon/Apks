package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17385V2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17385V2 zzb;
    private int zzd;
    private InterfaceC17502u1 zze = C17368R1.f55469e;
    private String zzf = "";
    private boolean zzg;

    static {
        C17385V2 c17385v2 = new C17385V2();
        zzb = c17385v2;
        AbstractC17479p1.m22127e(C17385V2.class, c17385v2);
    }

    /* JADX INFO: renamed from: t */
    public static C17385V2 m21963t() {
        return zzb;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21964u(C17385V2 c17385v2, boolean z10) {
        c17385v2.zzd |= 2;
        c17385v2.zzg = z10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C17381U2.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C17385V2();
        }
        if (i11 == 4) {
            return new C17369R2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
