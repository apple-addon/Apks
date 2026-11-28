package com.google.android.gms.internal.play_billing;

import android.os.Build;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17346L2 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17346L2 zzb;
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
        C17346L2 c17346l2 = new C17346L2();
        zzb = c17346l2;
        AbstractC17479p1.m22127e(C17346L2.class, c17346l2);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m21850A(C17346L2 c17346l2) {
        c17346l2.zzd |= 64;
        c17346l2.zzk = false;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m21851B(C17346L2 c17346l2) {
        c17346l2.zzd |= 1;
        c17346l2.zze = "9.1.0";
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m21852C(C17346L2 c17346l2, String str) {
        c17346l2.zzd |= 2;
        c17346l2.zzf = str;
    }

    /* JADX INFO: renamed from: D */
    public static C17342K2 m21853D() {
        return (C17342K2) zzb.m22135j();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m21854E(C17346L2 c17346l2, int i10) {
        c17346l2.zzd |= 128;
        c17346l2.zzl = i10;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m21855F(C17346L2 c17346l2, int i10) {
        c17346l2.zzd |= 256;
        c17346l2.zzm = i10;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m21856G(C17346L2 c17346l2, int i10) {
        c17346l2.zzd |= 8;
        c17346l2.zzh = i10;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m21857H(C17346L2 c17346l2, long j10) {
        c17346l2.zzd |= 16;
        c17346l2.zzi = j10;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m21858I(C17346L2 c17346l2, long j10) {
        c17346l2.zzd |= 32;
        c17346l2.zzj = j10;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m21859t(C17346L2 c17346l2) {
        c17346l2.zzd |= 512;
        c17346l2.zzn = 926300087L;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21860u(C17346L2 c17346l2, String str) {
        str.getClass();
        c17346l2.zzd |= 4;
        c17346l2.zzg = str;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21861v(C17346L2 c17346l2) {
        String str = Build.BRAND;
        str.getClass();
        c17346l2.zzd |= 1024;
        c17346l2.zzo = str;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m21862w(C17346L2 c17346l2) {
        String str = Build.FINGERPRINT;
        str.getClass();
        c17346l2.zzd |= C16311C.ROLE_FLAG_EASY_TO_READ;
        c17346l2.zzr = str;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21863x(C17346L2 c17346l2) {
        String str = Build.MANUFACTURER;
        str.getClass();
        c17346l2.zzd |= 4096;
        c17346l2.zzq = str;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m21864y(C17346L2 c17346l2) {
        String str = Build.MODEL;
        str.getClass();
        c17346l2.zzd |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        c17346l2.zzp = str;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m21865z(C17346L2 c17346l2, int i10) {
        c17346l2.zzd |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        c17346l2.zzs = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i11 == 3) {
            return new C17346L2();
        }
        if (i11 == 4) {
            return new C17342K2(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
