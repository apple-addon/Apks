package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4836y0 extends AbstractC4802p1 implements M1 {
    private static final C4836y0 zzb;
    private int zzd;
    private G0 zze;
    private G0 zzf;
    private int zzg;

    static {
        C4836y0 c4836y0 = new C4836y0();
        zzb = c4836y0;
        AbstractC4802p1.e(C4836y0.class, c4836y0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", H0.f53959a});
        }
        if (i11 == 3) {
            return new C4836y0();
        }
        if (i11 == 4) {
            return new C4832x0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
