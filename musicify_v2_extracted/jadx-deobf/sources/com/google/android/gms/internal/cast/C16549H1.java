package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16549H1 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16549H1 zzj;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private C16517D1 zzh;
    private int zzi;

    static {
        C16549H1 c16549h1 = new C16549H1();
        zzj = c16549h1;
        AbstractC16578K6.m20415j(C16549H1.class, c16549h1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006᠌\u0005", new Object[]{"zzb", "zzd", "zze", C16824o.f54660b, "zzf", "zzg", "zzh", "zzi", C16541G1.f54344a});
        }
        if (i11 == 3) {
            return new C16549H1();
        }
        if (i11 == 4) {
            return new C16525E1(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }
}
