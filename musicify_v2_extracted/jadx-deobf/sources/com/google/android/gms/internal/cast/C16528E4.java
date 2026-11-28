package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.E4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16528E4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16528E4 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C16528E4 c16528e4 = new C16528E4();
        zzg = c16528e4;
        AbstractC16578K6.m20415j(C16528E4.class, c16528e4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", C16818n2.f54653a, "zzf"});
        }
        if (i11 == 3) {
            return new C16528E4();
        }
        if (i11 == 4) {
            return new C16520D4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
