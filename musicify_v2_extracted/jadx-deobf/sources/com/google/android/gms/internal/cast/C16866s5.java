package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16866s5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16866s5 zze;
    private int zzb;
    private String zzd = "";

    static {
        C16866s5 c16866s5 = new C16866s5();
        zze = c16866s5;
        AbstractC16578K6.m20415j(C16866s5.class, c16866s5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i11 == 3) {
            return new C16866s5();
        }
        if (i11 == 4) {
            return new C16857r5(zze);
        }
        if (i11 == 5) {
            return zze;
        }
        throw null;
    }
}
