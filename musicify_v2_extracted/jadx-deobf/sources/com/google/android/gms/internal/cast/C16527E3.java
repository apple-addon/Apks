package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.E3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16527E3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16527E3 zzg;
    private int zzb;
    private int zzd = 0;
    private Object zze;
    private long zzf;

    static {
        C16527E3 c16527e3 = new C16527E3();
        zzg = c16527e3;
        AbstractC16578K6.m20415j(C16527E3.class, c16527e3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002:\u0000\u00035\u0000\u00048\u0000", new Object[]{"zze", "zzd", "zzb", "zzf"});
        }
        if (i11 == 3) {
            return new C16527E3();
        }
        if (i11 == 4) {
            return new C16519D3(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
