package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16926z3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16926z3 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C16926z3 c16926z3 = new C16926z3();
        zzf = c16926z3;
        AbstractC16578K6.m20415j(C16926z3.class, c16926z3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C16926z3();
        }
        if (i11 == 4) {
            return new C16918y3(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
