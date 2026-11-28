package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16713b5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16713b5 zzh;
    private int zzb;
    private String zzd = "";
    private InterfaceC16618P6 zze;
    private InterfaceC16618P6 zzf;
    private boolean zzg;

    static {
        C16713b5 c16713b5 = new C16713b5();
        zzh = c16713b5;
        AbstractC16578K6.m20415j(C16713b5.class, c16713b5);
    }

    public C16713b5() {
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
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzb", "zzd", "zze", C16694Z3.class, "zzf", C16551H3.class, "zzg"});
        }
        if (i11 == 3) {
            return new C16713b5();
        }
        if (i11 == 4) {
            return new C16704a5(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
