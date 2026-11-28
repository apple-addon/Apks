package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.B2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17306B2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17306B2 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        C17306B2 c17306b2 = new C17306B2();
        zzb = c17306b2;
        AbstractC17479p1.m22127e(C17306B2.class, c17306b2);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m21781t(C17306B2 c17306b2, int i10) {
        c17306b2.zzd |= 1;
        c17306b2.zze = i10;
    }

    /* JADX INFO: renamed from: u */
    public static C17519y2 m21782u() {
        return (C17519y2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21783v(C17306B2 c17306b2, String str) {
        c17306b2.zzd |= 8;
        c17306b2.zzh = str;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21784w(C17306B2 c17306b2, String str) {
        str.getClass();
        c17306b2.zzd |= 2;
        c17306b2.zzf = str;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21785x(C17306B2 c17306b2, int i10) {
        c17306b2.zzd |= 32;
        c17306b2.zzj = i10;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m21786y(C17306B2 c17306b2, int i10) {
        c17306b2.zzd |= 16;
        c17306b2.zzi = i10;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m21787z(C17306B2 c17306b2, EnumC17302A2 enumC17302A2) {
        c17306b2.zzg = enumC17302A2.mo21775a();
        c17306b2.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", C17523z2.f55632a, "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C17306B2();
        }
        if (i11 == 4) {
            return new C17519y2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
