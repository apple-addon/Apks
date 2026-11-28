package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.A5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16497A5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16497A5 zzg;
    private int zzb;
    private int zzd;
    private long zze;
    private long zzf;

    static {
        C16497A5 c16497a5 = new C16497A5();
        zzg = c16497a5;
        AbstractC16578K6.m20415j(C16497A5.class, c16497a5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zzd", C16582L2.f54382a, "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C16497A5();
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
