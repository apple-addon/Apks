package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K4 extends K6 implements j7 {
    private static final K4 zzr;
    private int zzb;
    private N4 zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private String zzh = "";
    private int zzi;
    private int zzj;
    private int zzk;
    private long zzl;
    private I4 zzm;
    private long zzn;
    private P4 zzo;
    private R4 zzp;
    private int zzq;

    static {
        K4 k10 = new K4();
        zzr = k10;
        K6.j(K4.class, k10);
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzr, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ဈ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tဂ\b\nဉ\t\u000bဂ\n\fဉ\u000b\rဉ\f\u000e᠌\r", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", C4522v2.f53346b});
        }
        if (i11 == 3) {
            return new K4();
        }
        if (i11 == 4) {
            return new J4(zzr);
        }
        if (i11 == 5) {
            return zzr;
        }
        throw null;
    }
}
