package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4511u extends K6 implements j7 {
    private static final C4511u zzg;
    private int zzb;
    private double zzd;
    private int zze;
    private int zzf;

    static {
        C4511u c4511u = new C4511u();
        zzg = c4511u;
        K6.j(C4511u.class, c4511u);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001က\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", "zze", C4503t.f53289a, "zzf", C4495s.f53276a});
        }
        if (i11 == 3) {
            return new C4511u();
        }
        if (i11 == 4) {
            return new r(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
