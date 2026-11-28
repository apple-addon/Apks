package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.M3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16591M3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16591M3 zzm;
    private int zzb;
    private boolean zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private C16847q4 zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;

    static {
        C16591M3 c16591m3 = new C16591M3();
        zzm = c16591m3;
        AbstractC16578K6.m20415j(C16591M3.class, c16591m3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ဇ\u0006\b᠌\u0007\tင\b", new Object[]{"zzb", "zzd", "zze", C16660V1.f54454a, "zzf", C16676X1.f54466a, "zzg", C16869t.f54730b, "zzh", "zzi", C16668W1.f54459a, "zzj", "zzk", C16907x1.f54804b, "zzl"});
        }
        if (i11 == 3) {
            return new C16591M3();
        }
        if (i11 == 4) {
            return new C16583L3(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        throw null;
    }
}
