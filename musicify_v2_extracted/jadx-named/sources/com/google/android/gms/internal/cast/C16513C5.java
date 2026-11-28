package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.C5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16513C5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16513C5 zzj;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private long zzi;
    private InterfaceC16602N6 zzf = C16586L6.f54384e;
    private InterfaceC16618P6 zzh = C16841p7.f54684e;

    static {
        C16513C5 c16513c5 = new C16513C5();
        zzj = c16513c5;
        AbstractC16578K6.m20415j(C16513C5.class, c16513c5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzj, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ࠞ\u0005᠌\u0002\u0006\u001b\u0007ဂ\u0003", new Object[]{"zzb", "zzd", C16582L2.f54382a, "zze", C16660V1.f54454a, "zzf", C16574K2.f54380a, "zzg", C16605O1.f54397a, "zzh", C16497A5.class, "zzi"});
        }
        if (i11 == 3) {
            return new C16513C5();
        }
        if (i11 == 4) {
            return new C16505B5(zzj);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }
}
