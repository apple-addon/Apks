package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.V3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16662V3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16662V3 zzl;
    private int zzb;
    private C16646T3 zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private C16920y5 zzh;
    private C16911x5 zzi;
    private int zzj;
    private C16893v5 zzk;

    static {
        C16662V3 c16662v3 = new C16662V3();
        zzl = c16662v3;
        AbstractC16578K6.m20415j(C16662V3.class, c16662v3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007᠌\u0006\bဉ\u0007", new Object[]{"zzb", "zzd", "zze", C16493A1.f54301b, "zzf", "zzg", "zzh", "zzi", "zzj", C16652U1.f54444b, "zzk"});
        }
        if (i11 == 3) {
            return new C16662V3();
        }
        if (i11 == 4) {
            return new C16654U3(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
