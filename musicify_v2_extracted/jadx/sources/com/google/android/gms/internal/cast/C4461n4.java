package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4461n4 extends K6 implements j7 {
    private static final C4461n4 zzg;
    private int zzb;
    private int zzd;
    private long zze;
    private int zzf;

    static {
        C4461n4 c4461n4 = new C4461n4();
        zzg = c4461n4;
        K6.j(C4461n4.class, c4461n4);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C4427j2.f53173a, "zze", "zzf", J1.f52935a});
        }
        if (i11 == 3) {
            return new C4461n4();
        }
        if (i11 == 4) {
            return new C4453m4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
