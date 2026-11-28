package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Q3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16623Q3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16623Q3 zzk;
    private int zzb;
    private int zzd;
    private int zze;
    private InterfaceC16602N6 zzf;
    private InterfaceC16602N6 zzg;
    private InterfaceC16618P6 zzh;
    private InterfaceC16618P6 zzi;
    private int zzj;

    static {
        C16623Q3 c16623q3 = new C16623Q3();
        zzk = c16623q3;
        AbstractC16578K6.m20415j(C16623Q3.class, c16623q3);
    }

    public C16623Q3() {
        C16586L6 c16586l6 = C16586L6.f54384e;
        this.zzf = c16586l6;
        this.zzg = c16586l6;
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzh = c16841p7;
        this.zzi = c16841p7;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzb", "zzd", "zze", C16692Z1.f54484a, "zzf", "zzg", "zzh", "zzi", "zzj", C16660V1.f54454a});
        }
        if (i11 == 3) {
            return new C16623Q3();
        }
        if (i11 == 4) {
            return new C16615P3(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
