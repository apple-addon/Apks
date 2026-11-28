package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i3 extends AbstractC4802p1 implements M1 {
    private static final i3 zzb;
    private int zzd;
    private int zze;

    static {
        i3 i3Var = new i3();
        zzb = i3Var;
        AbstractC4802p1.e(i3.class, i3Var);
    }

    public static i3 t() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", h3.f54113a});
        }
        if (i11 == 3) {
            return new i3();
        }
        if (i11 == 4) {
            return new g3(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
