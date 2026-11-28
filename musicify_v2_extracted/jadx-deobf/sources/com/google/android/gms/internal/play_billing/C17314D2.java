package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.D2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17314D2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17314D2 zzb;

    static {
        C17314D2 c17314d2 = new C17314D2();
        zzb = c17314d2;
        AbstractC17479p1.m22127e(C17314D2.class, c17314d2);
    }

    /* JADX INFO: renamed from: t */
    public static C17314D2 m21807t() {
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
            return new C17372S1(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C17314D2();
        }
        if (i11 == 4) {
            return new C17310C2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
