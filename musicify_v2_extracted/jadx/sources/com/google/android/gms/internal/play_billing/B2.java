package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B2 extends AbstractC4802p1 implements M1 {
    private static final B2 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        B2 b10 = new B2();
        zzb = b10;
        AbstractC4802p1.e(B2.class, b10);
    }

    public static /* synthetic */ void t(B2 b10, int i10) {
        b10.zzd |= 1;
        b10.zze = i10;
    }

    public static C4838y2 u() {
        return (C4838y2) zzb.j();
    }

    public static /* synthetic */ void v(B2 b10, String str) {
        b10.zzd |= 8;
        b10.zzh = str;
    }

    public static /* synthetic */ void w(B2 b10, String str) {
        str.getClass();
        b10.zzd |= 2;
        b10.zzf = str;
    }

    public static /* synthetic */ void x(B2 b10, int i10) {
        b10.zzd |= 32;
        b10.zzj = i10;
    }

    public static /* synthetic */ void y(B2 b10, int i10) {
        b10.zzd |= 16;
        b10.zzi = i10;
    }

    public static /* synthetic */ void z(B2 b10, A2 a10) {
        b10.zzg = a10.a();
        b10.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", C4842z2.f54187a, "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new B2();
        }
        if (i11 == 4) {
            return new C4838y2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
