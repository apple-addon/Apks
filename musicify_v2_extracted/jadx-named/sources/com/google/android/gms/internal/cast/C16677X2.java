package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.X2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16677X2 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16677X2 zzk;
    private int zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private boolean zzg;
    private InterfaceC16618P6 zzh;
    private InterfaceC16618P6 zzi;
    private String zzj;

    static {
        C16677X2 c16677x2 = new C16677X2();
        zzk = c16677x2;
        AbstractC16578K6.m20415j(C16677X2.class, c16677x2);
    }

    public C16677X2() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzh = c16841p7;
        this.zzi = c16841p7;
        this.zzj = "";
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzb", "zzd", C16833p.f54677b, "zze", "zzf", C16660V1.f54454a, "zzg", "zzh", C16496A4.class, "zzi", C16496A4.class, "zzj"});
        }
        if (i11 == 3) {
            return new C16677X2();
        }
        if (i11 == 4) {
            return new C16661V2(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
