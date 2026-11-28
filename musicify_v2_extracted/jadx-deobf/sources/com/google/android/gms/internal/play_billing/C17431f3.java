package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17431f3 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17431f3 zzb;
    private int zzd;
    private C17306B2 zze;
    private long zzf;

    static {
        C17431f3 c17431f3 = new C17431f3();
        zzb = c17431f3;
        AbstractC17479p1.m22127e(C17431f3.class, c17431f3);
    }

    /* JADX INFO: renamed from: t */
    public static C17426e3 m22056t() {
        return (C17426e3) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m22057u(C17431f3 c17431f3, C17306B2 c17306b2) {
        c17431f3.zze = c17306b2;
        c17431f3.zzd |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m22058v(C17431f3 c17431f3, long j10) {
        c17431f3.zzd |= 2;
        c17431f3.zzf = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C17431f3();
        }
        if (i11 == 4) {
            return new C17426e3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
