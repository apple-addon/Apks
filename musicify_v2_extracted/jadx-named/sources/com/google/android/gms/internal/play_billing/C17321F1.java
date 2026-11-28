package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17321F1 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17321F1 zzb;
    private InterfaceC17502u1 zzd = C17368R1.f55469e;

    static {
        C17321F1 c17321f1 = new C17321F1();
        zzb = c17321f1;
        AbstractC17479p1.m22127e(C17321F1.class, c17321f1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C17485q2.class});
        }
        if (i11 == 3) {
            return new C17321F1();
        }
        if (i11 == 4) {
            return new C17317E1(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
