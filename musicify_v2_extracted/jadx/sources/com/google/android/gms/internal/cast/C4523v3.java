package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4523v3 extends K6 implements j7 {
    private static final C4523v3 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        C4523v3 c4523v3 = new C4523v3();
        zzh = c4523v3;
        K6.j(C4523v3.class, c4523v3);
    }

    public static C4515u3 p() {
        return (C4515u3) zzh.f();
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", C2.f52876a, "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C4523v3();
        }
        if (i11 == 4) {
            return new C4515u3(zzh);
        }
        if (i11 == 5) {
            return zzh;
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
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }
}
