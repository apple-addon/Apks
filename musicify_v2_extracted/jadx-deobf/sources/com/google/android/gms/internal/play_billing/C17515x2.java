package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17515x2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17515x2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        C17515x2 c17515x2 = new C17515x2();
        zzb = c17515x2;
        AbstractC17479p1.m22127e(C17515x2.class, c17515x2);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m22171t(C17515x2 c17515x2, int i10) {
        c17515x2.zzg = i10 - 1;
        c17515x2.zzd |= 1;
    }

    /* JADX INFO: renamed from: u */
    public static C17511w2 m22172u() {
        return (C17511w2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m22173w(C17515x2 c17515x2, EnumC17322F2 enumC17322F2) {
        c17515x2.zzh = enumC17322F2.mo21775a();
        c17515x2.zzd |= 2;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m22174x(C17515x2 c17515x2, C17366Q2 c17366q2) {
        c17515x2.zzf = c17366q2;
        c17515x2.zze = 2;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m22175y(C17515x2 c17515x2, C17385V2 c17385v2) {
        c17515x2.zzf = c17385v2;
        c17515x2.zze = 4;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m22176z(C17515x2 c17515x2, C17456k3 c17456k3) {
        c17515x2.zzf = c17456k3;
        c17515x2.zze = 3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", C17507v2.f55620a, C17366Q2.class, C17456k3.class, C17385V2.class, "zzh", C17318E2.f55392a});
        }
        if (i11 == 3) {
            return new C17515x2();
        }
        if (i11 == 4) {
            return new C17511w2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public final C17385V2 m22177v() {
        return this.zze == 4 ? (C17385V2) this.zzf : C17385V2.m21963t();
    }
}
