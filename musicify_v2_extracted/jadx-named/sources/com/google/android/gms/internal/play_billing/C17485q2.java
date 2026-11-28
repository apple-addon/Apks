package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17485q2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17485q2 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        C17485q2 c17485q2 = new C17485q2();
        zzb = c17485q2;
        AbstractC17479p1.m22127e(C17485q2.class, c17485q2);
    }

    /* JADX INFO: renamed from: t */
    public static C17480p2 m22143t() {
        return (C17480p2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static C17485q2 m22144u() {
        return zzb;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m22145v(C17485q2 c17485q2, String str) {
        str.getClass();
        c17485q2.zzd = 3;
        c17485q2.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", C17415c2.class, C17321F1.class});
        }
        if (i11 == 3) {
            return new C17485q2();
        }
        if (i11 == 4) {
            return new C17480p2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
