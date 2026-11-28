package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16747f3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16747f3 zzd;
    private InterfaceC16618P6 zzb = C16841p7.f54684e;

    static {
        C16747f3 c16747f3 = new C16747f3();
        zzd = c16747f3;
        AbstractC16578K6.m20415j(C16747f3.class, c16747f3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new C16747f3();
        }
        if (i11 == 4) {
            return new C16815n(zzd);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }
}
