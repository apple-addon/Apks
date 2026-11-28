package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16884u5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16884u5 zzh;
    private int zzb;
    private int zzd;
    private InterfaceC16618P6 zze;
    private InterfaceC16618P6 zzf;
    private int zzg;

    static {
        C16884u5 c16884u5 = new C16884u5();
        zzh = c16884u5;
        AbstractC16578K6.m20415j(C16884u5.class, c16884u5);
    }

    public C16884u5() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zze = c16841p7;
        this.zzf = c16841p7;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzb", "zzd", C16550H2.f54355a, "zze", C16496A4.class, "zzf", C16496A4.class, "zzg"});
        }
        if (i11 == 3) {
            return new C16884u5();
        }
        if (i11 == 4) {
            return new C16614P2(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
