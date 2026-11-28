package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16842q extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16842q zzg;
    private int zzb;
    private C16922z zzd;
    private int zze;
    private int zzf;

    static {
        C16842q c16842q = new C16842q();
        zzg = c16842q;
        AbstractC16578K6.m20415j(C16842q.class, c16842q);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", "zze", C16833p.f54676a, "zzf", C16824o.f54659a});
        }
        if (i11 == 3) {
            return new C16842q();
        }
        if (i11 == 4) {
            return new C16815n(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
