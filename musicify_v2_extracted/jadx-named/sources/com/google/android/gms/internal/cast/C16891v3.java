package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16891v3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16891v3 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C16891v3 c16891v3 = new C16891v3();
        zzh = c16891v3;
        AbstractC16578K6.m20415j(C16891v3.class, c16891v3);
    }

    /* JADX INFO: renamed from: p */
    public static C16882u3 m20707p() {
        return (C16882u3) zzh.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", C16510C2.f54312a, "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C16891v3();
        }
        if (i11 == 4) {
            return new C16882u3(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20708q(int i10) {
        this.zzb |= 2;
        this.zze = i10;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m20709r(int i10) {
        this.zzb |= 4;
        this.zzf = i10;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m20710s(int i10) {
        this.zzb |= 8;
        this.zzg = i10;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m20711t(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }
}
