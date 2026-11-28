package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Z4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16695Z4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16695Z4 zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private InterfaceC16618P6 zzf = C16841p7.f54684e;

    static {
        C16695Z4 c16695z4 = new C16695Z4();
        zzg = c16695z4;
        AbstractC16578K6.m20415j(C16695Z4.class, c16695z4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", C16713b5.class});
        }
        if (i11 == 3) {
            return new C16695Z4();
        }
        if (i11 == 4) {
            return new C16687Y4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
