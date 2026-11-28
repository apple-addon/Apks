package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.K3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16575K3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16575K3 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC16618P6 zzg = C16841p7.f54684e;

    static {
        C16575K3 c16575k3 = new C16575K3();
        zzh = c16575k3;
        AbstractC16578K6.m20415j(C16575K3.class, c16575k3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C16567J3.class});
        }
        if (i11 == 3) {
            return new C16575K3();
        }
        if (i11 == 4) {
            return new C16491A(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
