package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.T4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16647T4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16647T4 zzl;
    private int zzb;
    private C16896w zzd;
    private InterfaceC16618P6 zze;
    private InterfaceC16618P6 zzf;
    private InterfaceC16618P6 zzg;
    private String zzh;
    private long zzi;
    private int zzj;
    private String zzk;

    static {
        C16647T4 c16647t4 = new C16647T4();
        zzl = c16647t4;
        AbstractC16578K6.m20415j(C16647T4.class, c16647t4);
    }

    public C16647T4() {
        C16841p7 c16841p7 = C16841p7.f54684e;
        this.zze = c16841p7;
        this.zzf = c16841p7;
        this.zzg = c16841p7;
        this.zzh = "";
        this.zzk = "";
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001ဉ\u0000\u0002\u001a\u0003\u001b\u0004\u001b\u0005ဈ\u0001\u0006ဂ\u0002\u0007᠌\u0003\bဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", C16702a3.class, "zzg", C16576K4.class, "zzh", "zzi", "zzj", C16824o.f54661c, "zzk"});
        }
        if (i11 == 3) {
            return new C16647T4();
        }
        if (i11 == 4) {
            return new C16639S4(zzl);
        }
        if (i11 == 5) {
            return zzl;
        }
        throw null;
    }
}
