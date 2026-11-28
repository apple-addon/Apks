package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16928z5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16928z5 zzl;
    private int zzb;
    private int zzd;
    private int zze;
    private InterfaceC16618P6 zzf;
    private InterfaceC16618P6 zzg;
    private int zzh;
    private InterfaceC16602N6 zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C16928z5 c16928z5 = new C16928z5();
        zzl = c16928z5;
        AbstractC16578K6.m20415j(C16928z5.class, c16928z5);
    }

    public C16928z5() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzf = c16841p7;
        this.zzg = c16841p7;
        this.zzi = C16586L6.f54384e;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            C16558I2 c16558i2 = C16558I2.f54363a;
            return new C16850q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002\u0006ࠬ\u0007ဇ\u0003\bဇ\u0004", new Object[]{"zzb", "zzd", c16558i2, "zze", C16566J2.f54372a, "zzf", C16551H3.class, "zzg", C16551H3.class, "zzh", C16660V1.f54454a, "zzi", c16558i2, "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C16928z5();
        }
        if (i11 == 4) {
            return new C16729d3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
