package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16731d5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16731d5 zze;
    private int zzb;
    private C16653U2 zzd;

    static {
        C16731d5 c16731d5 = new C16731d5();
        zze = c16731d5;
        AbstractC16578K6.m20415j(C16731d5.class, c16731d5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i11 == 3) {
            return new C16731d5();
        }
        if (i11 == 4) {
            return new C16722c5(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        throw null;
    }
}
