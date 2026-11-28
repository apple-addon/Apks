package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16517D1 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16517D1 zzp;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;

    static {
        C16517D1 c16517d1 = new C16517D1();
        zzp = c16517d1;
        AbstractC16578K6.m20415j(C16517D1.class, c16517d1);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzp, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007\tင\b\nင\t\u000bင\n\fဇ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", C16924z1.f54818a, "zzg", C16493A1.f54300a, "zzh", C16907x1.f54803a, "zzi", C16501B1.f54305a, "zzj", C16509C1.f54311a, "zzk", C16898w1.f54795a, "zzl", "zzm", "zzn", "zzo"});
        }
        if (i11 == 3) {
            return new C16517D1();
        }
        if (i11 == 4) {
            return new C16916y1(zzp);
        }
        if (i11 == 5) {
            return zzp;
        }
        throw null;
    }
}
