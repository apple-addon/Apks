package com.google.android.gms.internal.play_billing;

import android.os.Build;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L2 extends AbstractC4802p1 implements M1 {
    private static final L2 zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        L2 l10 = new L2();
        zzb = l10;
        AbstractC4802p1.e(L2.class, l10);
    }

    public static /* synthetic */ void A(L2 l10) {
        l10.zzd |= 64;
        l10.zzk = false;
    }

    public static /* synthetic */ void B(L2 l10) {
        l10.zzd |= 1;
        l10.zze = "9.1.0";
    }

    public static /* synthetic */ void C(L2 l10, String str) {
        l10.zzd |= 2;
        l10.zzf = str;
    }

    public static K2 D() {
        return (K2) zzb.j();
    }

    public static /* synthetic */ void E(L2 l10, int i10) {
        l10.zzd |= 128;
        l10.zzl = i10;
    }

    public static /* synthetic */ void F(L2 l10, int i10) {
        l10.zzd |= 256;
        l10.zzm = i10;
    }

    public static /* synthetic */ void G(L2 l10, int i10) {
        l10.zzd |= 8;
        l10.zzh = i10;
    }

    public static /* synthetic */ void H(L2 l10, long j10) {
        l10.zzd |= 16;
        l10.zzi = j10;
    }

    public static /* synthetic */ void I(L2 l10, long j10) {
        l10.zzd |= 32;
        l10.zzj = j10;
    }

    public static /* synthetic */ void t(L2 l10) {
        l10.zzd |= 512;
        l10.zzn = 926300087L;
    }

    public static /* synthetic */ void u(L2 l10, String str) {
        str.getClass();
        l10.zzd |= 4;
        l10.zzg = str;
    }

    public static /* synthetic */ void v(L2 l10) {
        String str = Build.BRAND;
        str.getClass();
        l10.zzd |= 1024;
        l10.zzo = str;
    }

    public static /* synthetic */ void w(L2 l10) {
        String str = Build.FINGERPRINT;
        str.getClass();
        l10.zzd |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        l10.zzr = str;
    }

    public static /* synthetic */ void x(L2 l10) {
        String str = Build.MANUFACTURER;
        str.getClass();
        l10.zzd |= 4096;
        l10.zzq = str;
    }

    public static /* synthetic */ void y(L2 l10) {
        String str = Build.MODEL;
        str.getClass();
        l10.zzd |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        l10.zzp = str;
    }

    public static /* synthetic */ void z(L2 l10, int i10) {
        l10.zzd |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        l10.zzs = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i11 == 3) {
            return new L2();
        }
        if (i11 == 4) {
            return new K2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
