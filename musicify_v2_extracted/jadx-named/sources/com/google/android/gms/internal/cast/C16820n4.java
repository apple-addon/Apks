package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16820n4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16820n4 zzg;
    private int zzb;
    private int zzd;
    private long zze;
    private int zzf;

    static {
        C16820n4 c16820n4 = new C16820n4();
        zzg = c16820n4;
        AbstractC16578K6.m20415j(C16820n4.class, c16820n4);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C16782j2.f54612a, "zze", "zzf", C16565J1.f54371a});
        }
        if (i11 == 3) {
            return new C16820n4();
        }
        if (i11 == 4) {
            return new C16811m4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
