package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17415c2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17415c2 zzb;
    private C17333I1 zzd = C17333I1.f55408b;

    static {
        C17415c2 c17415c2 = new C17415c2();
        zzb = c17415c2;
        AbstractC17479p1.m22127e(C17415c2.class, c17415c2);
    }

    /* JADX INFO: renamed from: t */
    public static C17405a2 m22033t() {
        return (C17405a2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: u */
    public static C17333I1 m22034u(C17415c2 c17415c2) {
        C17333I1 c17333i1 = c17415c2.zzd;
        if (!c17333i1.f55409a) {
            c17415c2.zzd = c17333i1.m21824a();
        }
        return c17415c2.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzd", C17410b2.f55524a});
        }
        if (i11 == 3) {
            return new C17415c2();
        }
        if (i11 == 4) {
            return new C17405a2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
