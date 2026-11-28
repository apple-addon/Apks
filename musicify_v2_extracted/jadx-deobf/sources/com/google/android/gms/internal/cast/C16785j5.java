package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.j5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16785j5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16785j5 zzo;
    private int zzb;
    private C16551H3 zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private long zzj;
    private long zzk;
    private int zzl;
    private int zzm;
    private String zzd = "";
    private InterfaceC16602N6 zzn = C16586L6.f54384e;

    static {
        C16785j5 c16785j5 = new C16785j5();
        zzo = c16785j5;
        AbstractC16578K6.m20415j(C16785j5.class, c16785j5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzo, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001ဉ\u0001\u0002ဇ\u0002\u0003ဇ\u0003\u0004ဇ\u0004\u0005ဂ\u0006\u0006ဂ\u0007\u0007င\b\bင\t\t'\nဈ\u0000\u000bဇ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzj", "zzk", "zzl", "zzm", "zzn", "zzd", "zzi"});
        }
        if (i11 == 3) {
            return new C16785j5();
        }
        if (i11 == 4) {
            return new C16776i5(zzo);
        }
        if (i11 == 5) {
            return zzo;
        }
        throw null;
    }
}
