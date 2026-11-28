package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.D5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16521D5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16521D5 zzh;
    private int zzb;
    private String zzd = "";
    private long zze;
    private long zzf;
    private C16529E5 zzg;

    static {
        C16521D5 c16521d5 = new C16521D5();
        zzh = c16521d5;
        AbstractC16578K6.m20415j(C16521D5.class, c16521d5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C16521D5();
        }
        if (i11 == 4) {
            return new C16756g3(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }
}
