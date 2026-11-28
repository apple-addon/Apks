package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H3 extends K6 implements j7 {
    private static final H3 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        H3 h3 = new H3();
        zzf = h3;
        K6.j(H3.class, h3);
    }

    public static G3 p() {
        return (G3) zzf.f();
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
            return new H3();
        }
        if (i11 == 4) {
            return new G3(zzf);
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
}
