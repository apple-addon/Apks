package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 extends AbstractC4802p1 implements M1 {
    private static final E0 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        E0 e10 = new E0();
        zzb = e10;
        AbstractC4802p1.e(E0.class, e10);
    }

    public static D0 t() {
        return (D0) zzb.j();
    }

    public static /* synthetic */ void u(E0 e10, String str) {
        e10.zzd |= 4;
        e10.zzg = str;
    }

    public static /* synthetic */ void v(E0 e10, String str) {
        str.getClass();
        e10.zzd |= 16;
        e10.zzi = str;
    }

    public static /* synthetic */ void w(E0 e10, String str) {
        str.getClass();
        e10.zzd |= 32;
        e10.zzj = str;
    }

    public static /* synthetic */ void x(E0 e10) {
        e10.zzd |= 8;
        e10.zzh = "9.1.0";
    }

    public static /* synthetic */ void y(E0 e10) {
        e10.zzd |= 1;
        e10.zze = 24;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new E0();
        }
        if (i11 == 4) {
            return new D0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
