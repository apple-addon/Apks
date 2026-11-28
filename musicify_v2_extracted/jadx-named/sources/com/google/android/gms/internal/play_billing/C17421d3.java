package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17421d3 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17421d3 zzb;
    private int zzd;
    private int zze;

    static {
        C17421d3 c17421d3 = new C17421d3();
        zzb = c17421d3;
        AbstractC17479p1.m22127e(C17421d3.class, c17421d3);
    }

    /* JADX INFO: renamed from: t */
    public static C17411b3 m22047t() {
        return (C17411b3) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m22048u(C17421d3 c17421d3, int i10) {
        c17421d3.zze = i10 - 1;
        c17421d3.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C17416c3.f55533a});
        }
        if (i11 == 3) {
            return new C17421d3();
        }
        if (i11 == 4) {
            return new C17411b3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
