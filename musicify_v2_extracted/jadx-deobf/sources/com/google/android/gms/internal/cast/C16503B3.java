package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.B3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16503B3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16503B3 zzm;
    private int zzb;
    private long zze;
    private long zzf;
    private int zzh;
    private boolean zzi;
    private long zzk;
    private long zzl;
    private String zzd = "";
    private InterfaceC16618P6 zzg = C16841p7.f54684e;
    private String zzj = "";

    static {
        C16503B3 c16503b3 = new C16503B3();
        zzm = c16503b3;
        AbstractC16578K6.m20415j(C16503B3.class, c16503b3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004\u001b\u0005င\u0003\u0006ဇ\u0004\u0007ဈ\u0005\bဂ\u0006\tဂ\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C16926z3.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new C16503B3();
        }
        if (i11 == 4) {
            return new C16495A3(zzm);
        }
        if (i11 == 5) {
            return zzm;
        }
        throw null;
    }
}
