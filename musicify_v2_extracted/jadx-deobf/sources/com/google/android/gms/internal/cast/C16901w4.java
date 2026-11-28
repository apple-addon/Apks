package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16901w4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16901w4 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;

    static {
        C16901w4 c16901w4 = new C16901w4();
        zzk = c16901w4;
        AbstractC16578K6.m20415j(C16901w4.class, c16901w4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            C16800l2 c16800l2 = C16800l2.f54627a;
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", c16800l2, "zzi", c16800l2, "zzj"});
        }
        if (i11 == 3) {
            return new C16901w4();
        }
        if (i11 == 4) {
            return new C16892v4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
