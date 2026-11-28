package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4480q extends K6 implements j7 {
    private static final C4480q zzg;
    private int zzb;
    private C4551z zzd;
    private int zze;
    private int zzf;

    static {
        C4480q c4480q = new C4480q();
        zzg = c4480q;
        K6.j(C4480q.class, c4480q);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", "zze", C4472p.f53237a, "zzf", C4464o.f53220a});
        }
        if (i11 == 3) {
            return new C4480q();
        }
        if (i11 == 4) {
            return new C4456n(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
