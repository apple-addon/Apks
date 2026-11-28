package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.O3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16607O3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16607O3 zzl;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private C16513C5 zzg;
    private boolean zzh;
    private long zzj;
    private long zzk;
    private String zzd = "";
    private InterfaceC16602N6 zzi = C16586L6.f54384e;

    static {
        C16607O3 c16607o3 = new C16607O3();
        zzl = c16607o3;
        AbstractC16578K6.m20415j(C16607O3.class, c16607o3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zzd", "zze", "zzg", "zzh", "zzi", C16574K2.f54380a, "zzf", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C16607O3();
        }
        if (i11 == 4) {
            return new C16599N3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
