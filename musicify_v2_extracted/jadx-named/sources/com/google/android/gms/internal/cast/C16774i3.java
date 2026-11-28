package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16774i3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16774i3 zzk;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;

    static {
        C16774i3 c16774i3 = new C16774i3();
        zzk = c16774i3;
        AbstractC16578K6.m20415j(C16774i3.class, c16774i3);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", C16845q2.f54692a, "zze", C16827o2.f54666a, "zzf", C16836p2.f54681a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C16774i3();
        }
        if (i11 == 4) {
            return new C16851r(zzk);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }
}
