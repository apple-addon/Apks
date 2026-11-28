package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16622Q2 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16622Q2 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private InterfaceC16602N6 zzf = C16586L6.f54384e;

    static {
        C16622Q2 c16622q2 = new C16622Q2();
        zzg = c16622q2;
        AbstractC16578K6.m20415j(C16622Q2.class, c16622q2);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zzb", "zzd", "zze", "zzf", C16590M2.f54388a});
        }
        if (i11 == 3) {
            return new C16622Q2();
        }
        if (i11 == 4) {
            return new C16614P2(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
