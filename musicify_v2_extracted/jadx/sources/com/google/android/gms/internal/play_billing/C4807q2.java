package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4807q2 extends AbstractC4802p1 implements M1 {
    private static final C4807q2 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        C4807q2 c4807q2 = new C4807q2();
        zzb = c4807q2;
        AbstractC4802p1.e(C4807q2.class, c4807q2);
    }

    public static C4803p2 t() {
        return (C4803p2) zzb.j();
    }

    public static C4807q2 u() {
        return zzb;
    }

    public static /* synthetic */ void v(C4807q2 c4807q2, String str) {
        str.getClass();
        c4807q2.zzd = 3;
        c4807q2.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", C4751c2.class, F1.class});
        }
        if (i11 == 3) {
            return new C4807q2();
        }
        if (i11 == 4) {
            return new C4803p2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
