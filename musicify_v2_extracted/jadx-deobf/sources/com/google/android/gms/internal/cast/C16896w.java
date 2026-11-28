package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16896w extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16896w zzg;
    private InterfaceC16618P6 zzb;
    private InterfaceC16618P6 zzd;
    private InterfaceC16618P6 zze;
    private InterfaceC16618P6 zzf;

    static {
        C16896w c16896w = new C16896w();
        zzg = c16896w;
        AbstractC16578K6.m20415j(C16896w.class, c16896w);
    }

    public C16896w() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzb = c16841p7;
        this.zzd = c16841p7;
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
            return new C16850q7(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zzb", C16878u.class, "zzd", C16842q.class, "zze", C16878u.class, "zzf", C16842q.class});
        }
        if (i11 == 3) {
            return new C16896w();
        }
        if (i11 == 4) {
            return new C16887v(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
