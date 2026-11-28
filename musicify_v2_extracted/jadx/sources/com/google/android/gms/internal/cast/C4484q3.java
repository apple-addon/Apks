package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4484q3 extends K6 implements j7 {
    private static final C4484q3 zzi;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private long zzh;

    static {
        C4484q3 c4484q3 = new C4484q3();
        zzi = c4484q3;
        K6.j(C4484q3.class, c4484q3);
    }

    public static C4476p3 p() {
        return (C4476p3) zzi.f();
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzi, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", B2.f52870a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C4484q3();
        }
        if (i11 == 4) {
            return new C4476p3(zzi);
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

    public final /* synthetic */ void s(boolean z10) {
        this.zzb |= 8;
        this.zzg = z10;
    }

    public final /* synthetic */ void t(long j10) {
        this.zzb |= 16;
        this.zzh = j10;
    }

    public final /* synthetic */ void u(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }
}
