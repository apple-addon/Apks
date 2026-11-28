package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16738e3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16738e3 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C16738e3 c16738e3 = new C16738e3();
        zzh = c16738e3;
        AbstractC16578K6.m20415j(C16738e3.class, c16738e3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", C16719c2.f54531a, "zzg"});
        }
        if (i11 == 3) {
            return new C16738e3();
        }
        if (i11 == 4) {
            return new C16729d3(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
