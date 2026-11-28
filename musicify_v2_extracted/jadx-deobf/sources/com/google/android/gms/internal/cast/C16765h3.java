package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16765h3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16765h3 zze;
    private int zzb;
    private int zzd;

    static {
        C16765h3 c16765h3 = new C16765h3();
        zze = c16765h3;
        AbstractC16578K6.m20415j(C16765h3.class, c16765h3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", C16581L1.f54381a});
        }
        if (i11 == 3) {
            return new C16765h3();
        }
        if (i11 == 4) {
            return new C16756g3(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        throw null;
    }
}
