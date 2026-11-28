package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16499B extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16499B zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private int zzf;

    static {
        C16499B c16499b = new C16499B();
        zzg = c16499b;
        AbstractC16578K6.m20415j(C16499B.class, c16499b);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C16499B();
        }
        if (i11 == 4) {
            return new C16491A(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
