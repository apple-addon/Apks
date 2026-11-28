package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16878u extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16878u zzg;
    private int zzb;
    private double zzd;
    private int zze;
    private int zzf;

    static {
        C16878u c16878u = new C16878u();
        zzg = c16878u;
        AbstractC16578K6.m20415j(C16878u.class, c16878u);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001က\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", "zze", C16869t.f54729a, "zzf", C16860s.f54716a});
        }
        if (i11 == 3) {
            return new C16878u();
        }
        if (i11 == 4) {
            return new C16851r(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
