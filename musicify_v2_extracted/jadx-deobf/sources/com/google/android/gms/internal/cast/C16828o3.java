package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16828o3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16828o3 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C16828o3 c16828o3 = new C16828o3();
        zzf = c16828o3;
        AbstractC16578K6.m20415j(C16828o3.class, c16828o3);
    }

    /* JADX INFO: renamed from: p */
    public static C16819n3 m20629p() {
        return (C16819n3) zzf.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzb", "zzd", C16494A2.f54302a, "zze"});
        }
        if (i11 == 3) {
            return new C16828o3();
        }
        if (i11 == 4) {
            return new C16819n3(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20630q(int i10) {
        this.zzb |= 2;
        this.zze = i10;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m20631r(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }
}
