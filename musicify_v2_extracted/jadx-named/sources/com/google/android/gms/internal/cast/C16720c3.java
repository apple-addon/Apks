package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.c3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16720c3 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16720c3 zzs;
    private int zzb;
    private C16551H3 zzd;
    private boolean zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private C16663V4 zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;

    static {
        C16720c3 c16720c3 = new C16720c3();
        zzs = c16720c3;
        AbstractC16578K6.m20415j(C16720c3.class, c16720c3);
    }

    /* JADX INFO: renamed from: p */
    public static C16711b3 m20502p() {
        return (C16711b3) zzs.m20420f();
    }

    /* JADX INFO: renamed from: q */
    public static C16711b3 m20503q(C16720c3 c16720c3) {
        C16554H6 c16554h6M20420f = zzs.m20420f();
        AbstractC16578K6 abstractC16578K6 = c16554h6M20420f.f54357a;
        if (!abstractC16578K6.equals(c16720c3)) {
            if (!c16554h6M20420f.f54358b.m20423m()) {
                AbstractC16578K6 abstractC16578K7 = (AbstractC16578K6) abstractC16578K6.mo20368l(4, null);
                C16832o7.f54673c.m20632a(abstractC16578K7.getClass()).mo20605c(abstractC16578K7, c16554h6M20420f.f54358b);
                c16554h6M20420f.f54358b = abstractC16578K7;
            }
            AbstractC16578K6 abstractC16578K8 = c16554h6M20420f.f54358b;
            C16832o7.f54673c.m20632a(abstractC16578K8.getClass()).mo20605c(abstractC16578K8, c16720c3);
        }
        return (C16711b3) c16554h6M20420f;
    }

    /* JADX INFO: renamed from: r */
    public static C16720c3 m20504r() {
        return zzs;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m20505A(int i10) {
        this.zzb |= C16311C.ROLE_FLAG_EASY_TO_READ;
        this.zzq = i10;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m20506B(boolean z10) {
        this.zzb |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.zzr = z10;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzs, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", C16860s.f54717b, "zzi", C16557I1.f54362a, "zzj", "zzk", "zzl", "zzm", C16668W1.f54459a, "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new C16720c3();
        }
        if (i11 == 4) {
            return new C16711b3(zzs);
        }
        if (i11 == 5) {
            return zzs;
        }
        throw null;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m20507s(C16551H3 c16551h3) {
        this.zzd = c16551h3;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m20508t(boolean z10) {
        this.zzb |= 2;
        this.zze = z10;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m20509u(long j10) {
        this.zzb |= 4;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m20510v(int i10) {
        this.zzb |= 64;
        this.zzj = i10;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m20511w(int i10) {
        this.zzb |= 128;
        this.zzk = i10;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m20512x(int i10) {
        this.zzb |= 1024;
        this.zzn = i10;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m20513y(boolean z10) {
        this.zzb |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        this.zzo = z10;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m20514z(int i10) {
        this.zzb |= 4096;
        this.zzp = i10;
    }
}
