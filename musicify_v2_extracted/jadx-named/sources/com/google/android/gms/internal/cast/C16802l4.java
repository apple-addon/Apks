package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.l4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16802l4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16802l4 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C16802l4 c16802l4 = new C16802l4();
        zzf = c16802l4;
        AbstractC16578K6.m20415j(C16802l4.class, c16802l4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C16802l4();
        }
        if (i11 == 4) {
            return new C16793k4(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
