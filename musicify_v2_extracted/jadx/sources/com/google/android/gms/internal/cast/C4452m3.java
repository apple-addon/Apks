package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4452m3 extends K6 implements j7 {
    private static final C4452m3 zzi;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        C4452m3 c4452m3 = new C4452m3();
        zzi = c4452m3;
        K6.j(C4452m3.class, c4452m3);
    }

    public static C4444l3 p() {
        return (C4444l3) zzi.f();
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzb", "zzd", C4554z2.f53378a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C4452m3();
        }
        if (i11 == 4) {
            return new C4444l3(zzi);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }

    public final /* synthetic */ void q(int i10) {
        this.zzb |= 2;
        this.zze = i10;
    }

    public final /* synthetic */ void r(int i10) {
        this.zzb |= 4;
        this.zzf = i10;
    }

    public final /* synthetic */ void s(int i10) {
        this.zzb |= 8;
        this.zzg = i10;
    }

    public final /* synthetic */ void t(int i10) {
        this.zzb |= 16;
        this.zzh = i10;
    }

    public final /* synthetic */ void u(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }
}
