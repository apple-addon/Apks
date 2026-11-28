package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17503u2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17503u2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private C17306B2 zzh;
    private int zzi;

    static {
        C17503u2 c17503u2 = new C17503u2();
        zzb = c17503u2;
        AbstractC17479p1.m22127e(C17503u2.class, c17503u2);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m22159A(C17503u2 c17503u2, C17306B2 c17306b2) {
        c17503u2.zzh = c17306b2;
        c17503u2.zzd |= 2;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m22160B(C17503u2 c17503u2, C17366Q2 c17366q2) {
        c17503u2.zzf = c17366q2;
        c17503u2.zze = 4;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m22161t(C17503u2 c17503u2, C17385V2 c17385v2) {
        c17503u2.zzf = c17385v2;
        c17503u2.zze = 7;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m22162u(C17503u2 c17503u2, C17456k3 c17456k3) {
        c17503u2.zzf = c17456k3;
        c17503u2.zze = 6;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m22163v(C17503u2 c17503u2, int i10) {
        c17503u2.zzg = i10 - 1;
        c17503u2.zzd |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static C17499t2 m22164w() {
        return (C17499t2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: x */
    public static C17503u2 m22165x(byte[] bArr) throws C17305B1 {
        return (C17503u2) AbstractC17479p1.m22130q(zzb, bArr);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m22166z(C17503u2 c17503u2, EnumC17322F2 enumC17322F2) {
        c17503u2.zzi = enumC17322F2.mo21775a();
        c17503u2.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C17507v2.f55620a, "zzh", C17366Q2.class, "zzi", C17318E2.f55392a, C17456k3.class, C17385V2.class});
        }
        if (i11 == 3) {
            return new C17503u2();
        }
        if (i11 == 4) {
            return new C17499t2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public final C17385V2 m22167y() {
        return this.zze == 7 ? (C17385V2) this.zzf : C17385V2.m21963t();
    }
}
