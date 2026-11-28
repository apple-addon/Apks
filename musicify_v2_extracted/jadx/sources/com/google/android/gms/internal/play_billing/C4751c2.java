package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4751c2 extends AbstractC4802p1 implements M1 {
    private static final C4751c2 zzb;
    private I1 zzd = I1.f53963b;

    static {
        C4751c2 c4751c2 = new C4751c2();
        zzb = c4751c2;
        AbstractC4802p1.e(C4751c2.class, c4751c2);
    }

    public static C4743a2 t() {
        return (C4743a2) zzb.j();
    }

    public static I1 u(C4751c2 c4751c2) {
        I1 i10 = c4751c2.zzd;
        if (!i10.f53964a) {
            c4751c2.zzd = i10.a();
        }
        return c4751c2.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzd", C4747b2.f54079a});
        }
        if (i11 == 3) {
            return new C4751c2();
        }
        if (i11 == 4) {
            return new C4743a2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
