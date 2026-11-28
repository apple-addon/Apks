package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16766h4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16766h4 zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        C16766h4 c16766h4 = new C16766h4();
        zzh = c16766h4;
        AbstractC16578K6.m20415j(C16766h4.class, c16766h4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C16728d2.f54552a, "zze", "zzf", C16606O2.f54398a});
        }
        if (i11 == 3) {
            return new C16766h4();
        }
        if (i11 == 4) {
            return new C16757g4(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        this.zzg = abstractC16578K6 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
