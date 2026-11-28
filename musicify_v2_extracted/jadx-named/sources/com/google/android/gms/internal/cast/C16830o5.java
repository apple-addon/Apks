package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16830o5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16830o5 zzi;
    private int zzb;
    private int zzd;
    private long zze;
    private InterfaceC16618P6 zzf;
    private InterfaceC16618P6 zzg;
    private InterfaceC16618P6 zzh;

    static {
        C16830o5 c16830o5 = new C16830o5();
        zzi = c16830o5;
        AbstractC16578K6.m20415j(C16830o5.class, c16830o5);
    }

    public C16830o5() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzf = c16841p7;
        this.zzg = c16841p7;
        this.zzh = c16841p7;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003\u001b\u0004\u001b\u0005\u001b", new Object[]{"zzb", "zzd", C16908x2.f54805a, "zze", "zzf", C16749f5.class, "zzg", C16810m3.class, "zzh", C16803l5.class});
        }
        if (i11 == 3) {
            return new C16830o5();
        }
        if (i11 == 4) {
            return new C16812m5(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }
}
