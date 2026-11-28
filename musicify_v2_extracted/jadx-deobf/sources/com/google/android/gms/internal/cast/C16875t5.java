package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16875t5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16875t5 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private C16653U2 zzf;

    static {
        C16875t5 c16875t5 = new C16875t5();
        zzg = c16875t5;
        AbstractC16578K6.m20415j(C16875t5.class, c16875t5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", C16592M4.f54390b, "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C16875t5();
        }
        if (i11 == 4) {
            return new C16916y1(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
