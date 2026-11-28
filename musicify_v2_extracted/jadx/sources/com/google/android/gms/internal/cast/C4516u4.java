package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4516u4 extends K6 implements j7 {
    private static final C4516u4 zzg;
    private int zzb;
    private long zzd;
    private O6 zze;
    private O6 zzf;

    static {
        C4516u4 c4516u4 = new C4516u4();
        zzg = c4516u4;
        K6.j(C4516u4.class, c4516u4);
    }

    public C4516u4() {
        Z6 z10 = Z6.f53051e;
        this.zze = z10;
        this.zzf = z10;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C4516u4();
        }
        if (i11 == 4) {
            return new C4508t4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
