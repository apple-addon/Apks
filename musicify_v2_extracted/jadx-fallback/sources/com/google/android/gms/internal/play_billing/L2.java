package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L2 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.L2 zzb = null;
    private int zzd;
    private java.lang.String zze;
    private java.lang.String zzf;
    private java.lang.String zzg;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private java.lang.String zzo;
    private java.lang.String zzp;
    private java.lang.String zzq;
    private java.lang.String zzr;
    private int zzs;

    static {
            com.google.android.gms.internal.play_billing.L2 r0 = new com.google.android.gms.internal.play_billing.L2
            r0.<init>()
            com.google.android.gms.internal.play_billing.L2.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.L2> r1 = com.google.android.gms.internal.play_billing.L2.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public L2() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zze = r0
            r1.zzf = r0
            r1.zzg = r0
            r1.zzo = r0
            r1.zzp = r0
            r1.zzq = r0
            r1.zzr = r0
            return
    }

    public static /* synthetic */ void A(com.google.android.gms.internal.play_billing.L2 r1) {
            int r0 = r1.zzd
            r0 = r0 | 64
            r1.zzd = r0
            r0 = 0
            r1.zzk = r0
            return
    }

    public static /* synthetic */ void B(com.google.android.gms.internal.play_billing.L2 r1) {
            int r0 = r1.zzd
            r0 = r0 | 1
            r1.zzd = r0
            java.lang.String r0 = "9.1.0"
            r1.zze = r0
            return
    }

    public static /* synthetic */ void C(com.google.android.gms.internal.play_billing.L2 r1, java.lang.String r2) {
            int r0 = r1.zzd
            r0 = r0 | 2
            r1.zzd = r0
            r1.zzf = r2
            return
    }

    public static com.google.android.gms.internal.play_billing.K2 D() {
            com.google.android.gms.internal.play_billing.L2 r0 = com.google.android.gms.internal.play_billing.L2.zzb
            com.google.android.gms.internal.play_billing.l1 r0 = r0.j()
            com.google.android.gms.internal.play_billing.K2 r0 = (com.google.android.gms.internal.play_billing.K2) r0
            return r0
    }

    public static /* synthetic */ void E(com.google.android.gms.internal.play_billing.L2 r1, int r2) {
            int r0 = r1.zzd
            r0 = r0 | 128(0x80, float:1.8E-43)
            r1.zzd = r0
            r1.zzl = r2
            return
    }

    public static /* synthetic */ void F(com.google.android.gms.internal.play_billing.L2 r1, int r2) {
            int r0 = r1.zzd
            r0 = r0 | 256(0x100, float:3.59E-43)
            r1.zzd = r0
            r1.zzm = r2
            return
    }

    public static /* synthetic */ void G(com.google.android.gms.internal.play_billing.L2 r1, int r2) {
            int r0 = r1.zzd
            r0 = r0 | 8
            r1.zzd = r0
            r1.zzh = r2
            return
    }

    public static /* synthetic */ void H(com.google.android.gms.internal.play_billing.L2 r1, long r2) {
            int r0 = r1.zzd
            r0 = r0 | 16
            r1.zzd = r0
            r1.zzi = r2
            return
    }

    public static /* synthetic */ void I(com.google.android.gms.internal.play_billing.L2 r1, long r2) {
            int r0 = r1.zzd
            r0 = r0 | 32
            r1.zzd = r0
            r1.zzj = r2
            return
    }

    public static /* synthetic */ void t(com.google.android.gms.internal.play_billing.L2 r2) {
            int r0 = r2.zzd
            r0 = r0 | 512(0x200, float:7.17E-43)
            r2.zzd = r0
            r0 = 926300087(0x373637b7, double:4.576530507E-315)
            r2.zzn = r0
            return
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.play_billing.L2 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zzd
            r0 = r0 | 4
            r1.zzd = r0
            r1.zzg = r2
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.play_billing.L2 r2) {
            java.lang.String r0 = android.os.Build.BRAND
            r0.getClass()
            int r1 = r2.zzd
            r1 = r1 | 1024(0x400, float:1.435E-42)
            r2.zzd = r1
            r2.zzo = r0
            return
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.play_billing.L2 r2) {
            java.lang.String r0 = android.os.Build.FINGERPRINT
            r0.getClass()
            int r1 = r2.zzd
            r1 = r1 | 8192(0x2000, float:1.148E-41)
            r2.zzd = r1
            r2.zzr = r0
            return
    }

    public static /* synthetic */ void x(com.google.android.gms.internal.play_billing.L2 r2) {
            java.lang.String r0 = android.os.Build.MANUFACTURER
            r0.getClass()
            int r1 = r2.zzd
            r1 = r1 | 4096(0x1000, float:5.74E-42)
            r2.zzd = r1
            r2.zzq = r0
            return
    }

    public static /* synthetic */ void y(com.google.android.gms.internal.play_billing.L2 r2) {
            java.lang.String r0 = android.os.Build.MODEL
            r0.getClass()
            int r1 = r2.zzd
            r1 = r1 | 2048(0x800, float:2.87E-42)
            r2.zzd = r1
            r2.zzp = r0
            return
    }

    public static /* synthetic */ void z(com.google.android.gms.internal.play_billing.L2 r1, int r2) {
            int r0 = r1.zzd
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            r1.zzd = r0
            r1.zzs = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r18) {
            r17 = this;
            int r0 = r18 + (-1)
            if (r0 == 0) goto L51
            r1 = 2
            if (r0 == r1) goto L23
            r1 = 3
            if (r0 == r1) goto L1d
            r1 = 4
            if (r0 == r1) goto L15
            r1 = 5
            if (r0 != r1) goto L13
            com.google.android.gms.internal.play_billing.L2 r0 = com.google.android.gms.internal.play_billing.L2.zzb
            return r0
        L13:
            r0 = 0
            throw r0
        L15:
            com.google.android.gms.internal.play_billing.K2 r0 = new com.google.android.gms.internal.play_billing.K2
            com.google.android.gms.internal.play_billing.L2 r1 = com.google.android.gms.internal.play_billing.L2.zzb
            r0.<init>(r1)
            return r0
        L1d:
            com.google.android.gms.internal.play_billing.L2 r0 = new com.google.android.gms.internal.play_billing.L2
            r0.<init>()
            return r0
        L23:
            java.lang.String r13 = "zzp"
            java.lang.String r14 = "zzq"
            java.lang.String r1 = "zzd"
            java.lang.String r2 = "zze"
            java.lang.String r3 = "zzg"
            java.lang.String r4 = "zzh"
            java.lang.String r5 = "zzi"
            java.lang.String r6 = "zzf"
            java.lang.String r7 = "zzj"
            java.lang.String r8 = "zzk"
            java.lang.String r9 = "zzl"
            java.lang.String r10 = "zzm"
            java.lang.String r11 = "zzn"
            java.lang.String r12 = "zzo"
            java.lang.String r15 = "zzr"
            java.lang.String r16 = "zzs"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            com.google.android.gms.internal.play_billing.L2 r1 = com.google.android.gms.internal.play_billing.L2.zzb
            com.google.android.gms.internal.play_billing.S1 r2 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r3 = "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e"
            r2.<init>(r1, r3, r0)
            return r2
        L51:
            r0 = 1
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            return r0
    }
}
