package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16893v5 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16893v5 zzf;
    private int zzb;
    private long zzd;
    private boolean zze;

    static {
        C16893v5 c16893v5 = new C16893v5();
        zzf = c16893v5;
        AbstractC16578K6.m20415j(C16893v5.class, c16893v5);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C16893v5();
        }
        if (i11 == 4) {
            return new C16661V2(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
