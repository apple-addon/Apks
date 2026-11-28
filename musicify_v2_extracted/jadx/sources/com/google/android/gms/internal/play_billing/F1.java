package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F1 extends AbstractC4802p1 implements M1 {
    private static final F1 zzb;
    private InterfaceC4821u1 zzd = R1.f54024e;

    static {
        F1 f10 = new F1();
        zzb = f10;
        AbstractC4802p1.e(F1.class, f10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C4807q2.class});
        }
        if (i11 == 3) {
            return new F1();
        }
        if (i11 == 4) {
            return new E1(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
