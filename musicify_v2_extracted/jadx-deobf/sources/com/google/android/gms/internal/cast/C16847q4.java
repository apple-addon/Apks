package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16847q4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16847q4 zzk;
    private int zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;

    static {
        C16847q4 c16847q4 = new C16847q4();
        zzk = c16847q4;
        AbstractC16578K6.m20415j(C16847q4.class, c16847q4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006ဆ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", C16791k2.f54621a, "zzf", "zzg", "zzh", C16636S1.f54420a, "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C16847q4();
        }
        if (i11 == 4) {
            return new C16838p4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
