package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4420i3 extends K6 implements j7 {
    private static final C4420i3 zzk;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;

    static {
        C4420i3 c4420i3 = new C4420i3();
        zzk = c4420i3;
        K6.j(C4420i3.class, c4420i3);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", C4483q2.f53253a, "zze", C4467o2.f53227a, "zzf", C4475p2.f53242a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C4420i3();
        }
        if (i11 == 4) {
            return new r(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
