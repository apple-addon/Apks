package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16848q5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16848q5 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private InterfaceC16618P6 zzf;
    private InterfaceC16618P6 zzg;
    private boolean zzh;

    static {
        C16848q5 c16848q5 = new C16848q5();
        zzi = c16848q5;
        AbstractC16578K6.m20415j(C16848q5.class, c16848q5);
    }

    public C16848q5() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zzf = c16841p7;
        this.zzg = c16841p7;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003\u001b\u0004\u001b\u0005ဇ\u0002", new Object[]{"zzb", "zzd", C16917y2.f54815a, "zze", "zzf", C16803l5.class, "zzg", C16830o5.class, "zzh"});
        }
        if (i11 == 3) {
            return new C16848q5();
        }
        if (i11 == 4) {
            return new C16839p5(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }
}
