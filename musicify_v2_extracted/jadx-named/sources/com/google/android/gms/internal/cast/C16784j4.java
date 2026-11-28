package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.j4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16784j4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16784j4 zzk;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private boolean zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        C16784j4 c16784j4 = new C16784j4();
        zzk = c16784j4;
        AbstractC16578K6.m20415j(C16784j4.class, c16784j4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C16737e2.f54559a, "zzh", C16764h2.f54587a, "zzi", C16755g2.f54579a, "zzj", C16773i2.f54602a});
        }
        if (i11 == 3) {
            return new C16784j4();
        }
        if (i11 == 4) {
            return new C16775i4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
