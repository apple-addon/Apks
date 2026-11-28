package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16846q3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16846q3 zzi;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private long zzh;

    static {
        C16846q3 c16846q3 = new C16846q3();
        zzi = c16846q3;
        AbstractC16578K6.m20415j(C16846q3.class, c16846q3);
    }

    /* JADX INFO: renamed from: p */
    public static C16837p3 m20637p() {
        return (C16837p3) zzi.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", C16502B2.f54306a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C16846q3();
        }
        if (i11 == 4) {
            return new C16837p3(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20638q(int i10) {
        this.zzb |= 2;
        this.zze = i10;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m20639r(int i10) {
        this.zzb |= 4;
        this.zzf = i10;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m20640s(boolean z10) {
        this.zzb |= 8;
        this.zzg = z10;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m20641t(long j10) {
        this.zzb |= 16;
        this.zzh = j10;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m20642u(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }
}
