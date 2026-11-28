package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16749f5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16749f5 zzm;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private int zzk;
    private boolean zzl;

    static {
        C16749f5 c16749f5 = new C16749f5();
        zzm = c16749f5;
        AbstractC16578K6.m20415j(C16749f5.class, c16749f5);
    }

    /* JADX INFO: renamed from: p */
    public static C16740e5 m20543p() {
        return (C16740e5) zzm.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\b᠌\u0007\tဇ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", C16573K1.f54379a, "zzl"});
        }
        if (i11 == 3) {
            return new C16749f5();
        }
        if (i11 == 4) {
            return new C16740e5(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20544q(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m20545r(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m20546s(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m20547t(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m20548u(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzh = str;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m20549v(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzi = str;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m20550w(int i10) {
        this.zzk = i10 - 1;
        this.zzb |= 128;
    }
}
