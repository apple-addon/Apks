package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16693Z2 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16693Z2 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C16693Z2 c16693z2 = new C16693Z2();
        zzf = c16693z2;
        AbstractC16578K6.m20415j(C16693Z2.class, c16693z2);
    }

    /* JADX INFO: renamed from: p */
    public static C16685Y2 m20478p() {
        return (C16685Y2) zzf.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C16693Z2();
        }
        if (i11 == 4) {
            return new C16685Y2(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20479q(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m20480r(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }
}
