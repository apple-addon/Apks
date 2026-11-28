package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16883u4 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16883u4 zzg;
    private int zzb;
    private long zzd;
    private InterfaceC16610O6 zze;
    private InterfaceC16610O6 zzf;

    static {
        C16883u4 c16883u4 = new C16883u4();
        zzg = c16883u4;
        AbstractC16578K6.m20415j(C16883u4.class, c16883u4);
    }

    public C16883u4() {
        C16697Z6 c16697z6 = C16697Z6.f54488e;
        this.zze = c16697z6;
        this.zzf = c16697z6;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C16883u4();
        }
        if (i11 == 4) {
            return new C16874t4(zzg);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
