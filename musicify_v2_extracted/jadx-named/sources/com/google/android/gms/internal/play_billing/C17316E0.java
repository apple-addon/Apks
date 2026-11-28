package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17316E0 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17316E0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        C17316E0 c17316e0 = new C17316E0();
        zzb = c17316e0;
        AbstractC17479p1.m22127e(C17316E0.class, c17316e0);
    }

    /* JADX INFO: renamed from: t */
    public static C17312D0 m21809t() {
        return (C17312D0) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21810u(C17316E0 c17316e0, String str) {
        c17316e0.zzd |= 4;
        c17316e0.zzg = str;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21811v(C17316E0 c17316e0, String str) {
        str.getClass();
        c17316e0.zzd |= 16;
        c17316e0.zzi = str;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21812w(C17316E0 c17316e0, String str) {
        str.getClass();
        c17316e0.zzd |= 32;
        c17316e0.zzj = str;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21813x(C17316E0 c17316e0) {
        c17316e0.zzd |= 8;
        c17316e0.zzh = "9.1.0";
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m21814y(C17316E0 c17316e0) {
        c17316e0.zzd |= 1;
        c17316e0.zze = 24;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C17316E0();
        }
        if (i11 == 4) {
            return new C17312D0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
