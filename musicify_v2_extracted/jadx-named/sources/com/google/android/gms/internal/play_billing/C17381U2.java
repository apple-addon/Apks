package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17381U2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17381U2 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C17381U2 c17381u2 = new C17381U2();
        zzb = c17381u2;
        AbstractC17479p1.m22127e(C17381U2.class, c17381u2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C17377T2.f55481a, "zzf"});
        }
        if (i11 == 3) {
            return new C17381U2();
        }
        if (i11 == 4) {
            return new C17373S2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
