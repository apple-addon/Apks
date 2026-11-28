package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17456k3 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17456k3 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        C17456k3 c17456k3 = new C17456k3();
        zzb = c17456k3;
        AbstractC17479p1.m22127e(C17456k3.class, c17456k3);
    }

    /* JADX INFO: renamed from: t */
    public static C17451j3 m22104t() {
        return (C17451j3) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m22105u(C17456k3 c17456k3, boolean z10) {
        c17456k3.zzd |= 8;
        c17456k3.zzh = z10;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m22106v(C17456k3 c17456k3) {
        c17456k3.zzd |= 16;
        c17456k3.zzi = 0;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m22107w(C17456k3 c17456k3, long j10) {
        c17456k3.zzd |= 4;
        c17456k3.zzg = j10;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m22108x(C17456k3 c17456k3, int i10) {
        c17456k3.zzd |= 32;
        c17456k3.zzj = i10;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m22109y(C17456k3 c17456k3) {
        c17456k3.zzd |= 2;
        c17456k3.zzf = true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C17456k3();
        }
        if (i11 == 4) {
            return new C17451j3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
