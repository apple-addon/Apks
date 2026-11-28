package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D2 extends AbstractC4802p1 implements M1 {
    private static final D2 zzb;

    static {
        D2 d10 = new D2();
        zzb = d10;
        AbstractC4802p1.e(D2.class, d10);
    }

    public static D2 t() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new D2();
        }
        if (i11 == 4) {
            return new C2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
