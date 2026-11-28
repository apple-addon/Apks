package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16911x5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16911x5 zzf;
    private int zzb;
    private int zzd;
    private C16865s4 zze;

    static {
        C16911x5 c16911x5 = new C16911x5();
        zzf = c16911x5;
        AbstractC16578K6.m20415j(C16911x5.class, c16911x5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", C16644T1.f54427b, "zze"});
        }
        if (i11 == 3) {
            return new C16911x5();
        }
        if (i11 == 4) {
            return new C16902w5(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
