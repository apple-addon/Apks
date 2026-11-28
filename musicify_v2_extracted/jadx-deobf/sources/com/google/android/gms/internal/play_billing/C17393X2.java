package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.X2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17393X2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17393X2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C17346L2 zzg;
    private C17354N2 zzh;

    static {
        C17393X2 c17393x2 = new C17393X2();
        zzb = c17393x2;
        AbstractC17479p1.m22127e(C17393X2.class, c17393x2);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m21990A(C17393X2 c17393x2, C17346L2 c17346l2) {
        c17346l2.getClass();
        c17393x2.zzg = c17346l2;
        c17393x2.zzd |= 1;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m21991t(C17393X2 c17393x2, C17431f3 c17431f3) {
        c17393x2.zzf = c17431f3;
        c17393x2.zze = 8;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21992u(C17393X2 c17393x2, C17446i3 c17446i3) {
        c17393x2.zzf = c17446i3;
        c17393x2.zze = 4;
    }

    /* JADX INFO: renamed from: v */
    public static C17389W2 m21993v() {
        return (C17389W2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21994w(C17393X2 c17393x2, C17503u2 c17503u2) {
        c17393x2.zzf = c17503u2;
        c17393x2.zze = 2;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21995x(C17393X2 c17393x2, C17515x2 c17515x2) {
        c17393x2.zzf = c17515x2;
        c17393x2.zze = 3;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m21996y(C17393X2 c17393x2, C17314D2 c17314d2) {
        c17314d2.getClass();
        c17393x2.zzf = c17314d2;
        c17393x2.zze = 7;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m21997z(C17393X2 c17393x2, C17338J2 c17338j2) {
        c17393x2.zzf = c17338j2;
        c17393x2.zze = 5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C17503u2.class, C17515x2.class, C17446i3.class, C17338J2.class, "zzh", C17314D2.class, C17431f3.class});
        }
        if (i11 == 3) {
            return new C17393X2();
        }
        if (i11 == 4) {
            return new C17389W2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
