package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.y5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16920y5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16920y5 zzg;
    private int zzb;
    private String zzd = "";
    private int zze;
    private C16865s4 zzf;

    static {
        C16920y5 c16920y5 = new C16920y5();
        zzg = c16920y5;
        AbstractC16578K6.m20415j(C16920y5.class, c16920y5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", C16636S1.f54421b, "zzf"});
        }
        if (i11 == 3) {
            return new C16920y5();
        }
        if (i11 == 4) {
            return new C16525E1(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
