package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.X4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16679X4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16679X4 zzk;
    private int zzb;
    private C16551H3 zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private InterfaceC16618P6 zzj = C16841p7.f54684e;

    static {
        C16679X4 c16679x4 = new C16679X4();
        zzk = c16679x4;
        AbstractC16578K6.m20415j(C16679X4.class, c16679x4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzb", "zzd", "zze", C16863s2.f54725a, "zzf", C16854r2.f54713a, "zzg", C16660V1.f54454a, "zzh", C16565J1.f54371a, "zzi", "zzj", C16551H3.class});
        }
        if (i11 == 3) {
            return new C16679X4();
        }
        if (i11 == 4) {
            return new C16671W4(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
