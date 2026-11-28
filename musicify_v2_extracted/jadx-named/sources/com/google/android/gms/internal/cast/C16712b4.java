package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16712b4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16712b4 zzk;
    private int zzb;
    private InterfaceC16618P6 zzd = C16841p7.f54684e;
    private boolean zze;
    private boolean zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;

    static {
        C16712b4 c16712b4 = new C16712b4();
        zzk = c16712b4;
        AbstractC16578K6.m20415j(C16712b4.class, c16712b4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u0006ဂ\u0004\u0007ဇ\u0005", new Object[]{"zzb", "zzd", C16607O3.class, "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C16712b4();
        }
        if (i11 == 4) {
            return new C16703a4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
