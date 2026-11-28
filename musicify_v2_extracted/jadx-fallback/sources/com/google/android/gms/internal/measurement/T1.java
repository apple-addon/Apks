package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.T1, com.google.android.gms.internal.measurement.T1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.T1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.T1> zzd;
    private int zze;
    private long zzf;
    private java.lang.String zzg;
    private java.lang.String zzh;
    private long zzi;
    private float zzj;
    private double zzk;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.T1, com.google.android.gms.internal.measurement.T1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.T1 r0 = com.google.android.gms.internal.measurement.T1.G()
                r1.<init>(r0)
                return
        }
    }

    static {
            com.google.android.gms.internal.measurement.T1 r0 = new com.google.android.gms.internal.measurement.T1
            r0.<init>()
            com.google.android.gms.internal.measurement.T1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.T1> r1 = com.google.android.gms.internal.measurement.T1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public T1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzg = r0
            r1.zzh = r0
            return
    }

    public static /* synthetic */ void A(com.google.android.gms.internal.measurement.T1 r1, long r2) {
            int r0 = r1.zze
            r0 = r0 | 1
            r1.zze = r0
            r1.zzf = r2
            return
    }

    public static /* synthetic */ void B(com.google.android.gms.internal.measurement.T1 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zze
            r0 = r0 | 4
            r1.zze = r0
            r1.zzh = r2
            return
    }

    public static /* synthetic */ void D(com.google.android.gms.internal.measurement.T1 r1) {
            int r0 = r1.zze
            r0 = r0 & (-5)
            r1.zze = r0
            com.google.android.gms.internal.measurement.T1 r0 = com.google.android.gms.internal.measurement.T1.zzc
            java.lang.String r0 = r0.zzh
            r1.zzh = r0
            return
    }

    public static com.google.android.gms.internal.measurement.T1.a F() {
            com.google.android.gms.internal.measurement.T1 r0 = com.google.android.gms.internal.measurement.T1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            com.google.android.gms.internal.measurement.T1$a r0 = (com.google.android.gms.internal.measurement.T1.a) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.T1 G() {
            com.google.android.gms.internal.measurement.T1 r0 = com.google.android.gms.internal.measurement.T1.zzc
            return r0
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.measurement.T1 r1, double r2) {
            int r0 = r1.zze
            r0 = r0 | 32
            r1.zze = r0
            r1.zzk = r2
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.measurement.T1 r1, long r2) {
            int r0 = r1.zze
            r0 = r0 | 8
            r1.zze = r0
            r1.zzi = r2
            return
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.measurement.T1 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zze
            r0 = r0 | 2
            r1.zze = r0
            r1.zzg = r2
            return
    }

    public static /* synthetic */ void x(com.google.android.gms.internal.measurement.T1 r2) {
            int r0 = r2.zze
            r0 = r0 & (-33)
            r2.zze = r0
            r0 = 0
            r2.zzk = r0
            return
    }

    public static /* synthetic */ void z(com.google.android.gms.internal.measurement.T1 r2) {
            int r0 = r2.zze
            r0 = r0 & (-9)
            r2.zze = r0
            r0 = 0
            r2.zzi = r0
            return
    }

    public final long C() {
            r2 = this;
            long r0 = r2.zzi
            return r0
    }

    public final long E() {
            r2 = this;
            long r0 = r2.zzf
            return r0
    }

    public final java.lang.String H() {
            r0 = this;
            java.lang.String r0 = r0.zzg
            return r0
    }

    public final java.lang.String I() {
            r0 = this;
            java.lang.String r0 = r0.zzh
            return r0
    }

    public final boolean J() {
            r0 = this;
            int r0 = r0.zze
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final boolean K() {
            r0 = this;
            int r0 = r0.zze
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final boolean L() {
            r0 = this;
            int r0 = r0.zze
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final boolean M() {
            r1 = this;
            int r1 = r1.zze
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    public final boolean N() {
            r0 = this;
            int r0 = r0.zze
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r8) {
            r7 = this;
            int[] r7 = com.google.android.gms.internal.measurement.D1.f53423a
            r0 = 1
            int r8 = r8 - r0
            r7 = r7[r8]
            switch(r7) {
                case 1: goto L51;
                case 2: goto L4b;
                case 3: goto L2f;
                case 4: goto L2c;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r7 = 0
            throw r7
        Lb:
            java.lang.Byte r7 = java.lang.Byte.valueOf(r0)
            return r7
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.T1> r7 = com.google.android.gms.internal.measurement.T1.zzd
            if (r7 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.T1> r8 = com.google.android.gms.internal.measurement.T1.class
            monitor-enter(r8)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.T1> r7 = com.google.android.gms.internal.measurement.T1.zzd     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r7 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.T1.zzd = r7     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            r7 = r0
            goto L29
        L27:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L24
            return r7
        L29:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L24
            throw r7
        L2b:
            return r7
        L2c:
            com.google.android.gms.internal.measurement.T1 r7 = com.google.android.gms.internal.measurement.T1.zzc
            return r7
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            java.lang.String r2 = "zzg"
            java.lang.String r3 = "zzh"
            java.lang.String r4 = "zzi"
            java.lang.String r5 = "zzj"
            java.lang.String r6 = "zzk"
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            java.lang.String r8 = "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005"
            com.google.android.gms.internal.measurement.T1 r0 = com.google.android.gms.internal.measurement.T1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r8, r7)
            return r1
        L4b:
            com.google.android.gms.internal.measurement.T1$a r7 = new com.google.android.gms.internal.measurement.T1$a
            r7.<init>()
            return r7
        L51:
            com.google.android.gms.internal.measurement.T1 r7 = new com.google.android.gms.internal.measurement.T1
            r7.<init>()
            return r7
    }

    public final double t() {
            r2 = this;
            double r0 = r2.zzk
            return r0
    }

    public final float y() {
            r0 = this;
            float r0 = r0.zzj
            return r0
    }
}
