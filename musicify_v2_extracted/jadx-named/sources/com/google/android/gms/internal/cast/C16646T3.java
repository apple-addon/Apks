package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.T3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16646T3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16646T3 zzi;
    private int zzb;
    private Object zze;
    private int zzf;
    private int zzd = 0;
    private String zzg = "";
    private InterfaceC16618P6 zzh = C16841p7.f54684e;

    static {
        C16646T3 c16646t3 = new C16646T3();
        zzi = c16646t3;
        AbstractC16578K6.m20415j(C16646T3.class, c16646t3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzi, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003\u001b\u0004<\u0000\u0005<\u0000", new Object[]{"zze", "zzd", "zzb", "zzf", C16660V1.f54455b, "zzg", "zzh", C16865s4.class, C16920y5.class, C16911x5.class});
        }
        if (i11 == 3) {
            return new C16646T3();
        }
        if (i11 == 4) {
            return new C16638S3(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }
}
