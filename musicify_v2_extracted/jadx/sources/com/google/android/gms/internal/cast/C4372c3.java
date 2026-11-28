package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4372c3 extends K6 implements j7 {
    private static final C4372c3 zzs;
    private int zzb;
    private H3 zzd;
    private boolean zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private V4 zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;

    static {
        C4372c3 c4372c3 = new C4372c3();
        zzs = c4372c3;
        K6.j(C4372c3.class, c4372c3);
    }

    public static C4364b3 p() {
        return (C4364b3) zzs.f();
    }

    public static C4364b3 q(C4372c3 c4372c3) {
        H6 h6F = zzs.f();
        K6 k10 = h6F.f52921a;
        if (!k10.equals(c4372c3)) {
            if (!h6F.f52922b.m()) {
                K6 k11 = (K6) k10.l(4, null);
                o7.f53234c.a(k11.getClass()).c(k11, h6F.f52922b);
                h6F.f52922b = k11;
            }
            K6 k12 = h6F.f52922b;
            o7.f53234c.a(k12.getClass()).c(k12, c4372c3);
        }
        return (C4364b3) h6F;
    }

    public static C4372c3 r() {
        return zzs;
    }

    public final /* synthetic */ void A(int i10) {
        this.zzb |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        this.zzq = i10;
    }

    public final /* synthetic */ void B(boolean z10) {
        this.zzb |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.zzr = z10;
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzs, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", C4495s.f53277b, "zzi", I1.f52926a, "zzj", "zzk", "zzl", "zzm", W1.f53023a, "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new C4372c3();
        }
        if (i11 == 4) {
            return new C4364b3(zzs);
        }
        if (i11 == 5) {
            return zzs;
        }
        throw null;
    }

    public final /* synthetic */ void s(H3 h3) {
        this.zzd = h3;
        this.zzb |= 1;
    }

    public final /* synthetic */ void t(boolean z10) {
        this.zzb |= 2;
        this.zze = z10;
    }

    public final /* synthetic */ void u(long j10) {
        this.zzb |= 4;
        this.zzf = j10;
    }

    public final /* synthetic */ void v(int i10) {
        this.zzb |= 64;
        this.zzj = i10;
    }

    public final /* synthetic */ void w(int i10) {
        this.zzb |= 128;
        this.zzk = i10;
    }

    public final /* synthetic */ void x(int i10) {
        this.zzb |= 1024;
        this.zzn = i10;
    }

    public final /* synthetic */ void y(boolean z10) {
        this.zzb |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        this.zzo = z10;
    }

    public final /* synthetic */ void z(int i10) {
        this.zzb |= 4096;
        this.zzp = i10;
    }
}
