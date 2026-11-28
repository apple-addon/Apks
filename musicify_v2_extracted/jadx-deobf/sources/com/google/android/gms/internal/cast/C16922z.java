package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16922z extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16922z zzd;
    private InterfaceC16618P6 zzb = C16841p7.f54684e;

    static {
        C16922z c16922z = new C16922z();
        zzd = c16922z;
        AbstractC16578K6.m20415j(C16922z.class, c16922z);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C16499B.class});
        }
        if (i11 == 3) {
            return new C16922z();
        }
        if (i11 == 4) {
            return new C16914y(zzd);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }
}
