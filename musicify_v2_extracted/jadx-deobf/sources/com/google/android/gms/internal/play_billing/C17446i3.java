package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17446i3 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17446i3 zzb;
    private int zzd;
    private int zze;

    static {
        C17446i3 c17446i3 = new C17446i3();
        zzb = c17446i3;
        AbstractC17479p1.m22127e(C17446i3.class, c17446i3);
    }

    /* JADX INFO: renamed from: t */
    public static C17446i3 m22082t() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C17441h3.f55558a});
        }
        if (i11 == 3) {
            return new C17446i3();
        }
        if (i11 == 4) {
            return new C17436g3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
