package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16865s4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16865s4 zzh;
    private int zzb;
    private float zze;
    private int zzg;
    private String zzd = "";
    private InterfaceC16594M6 zzf = C16530E6.f54329e;

    static {
        C16865s4 c16865s4 = new C16865s4();
        zzh = c16865s4;
        AbstractC16578K6.m20415j(C16865s4.class, c16865s4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003$\u0004င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C16865s4();
        }
        if (i11 == 4) {
            return new C16856r4(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
