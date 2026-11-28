package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z2 extends K6 implements j7 {
    private static final Z2 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        Z2 z10 = new Z2();
        zzf = z10;
        K6.j(Z2.class, z10);
    }

    public static Y2 p() {
        return (Y2) zzf.f();
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new Z2();
        }
        if (i11 == 4) {
            return new Y2(zzf);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    public final /* synthetic */ void q(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void r(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }
}
