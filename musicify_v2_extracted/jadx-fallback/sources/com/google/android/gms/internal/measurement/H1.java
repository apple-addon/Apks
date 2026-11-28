package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.H1, com.google.android.gms.internal.measurement.H1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.H1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.H1> zzd;
    private int zze;
    private int zzf;
    private com.google.android.gms.internal.measurement.Q1 zzg;
    private com.google.android.gms.internal.measurement.Q1 zzh;
    private boolean zzi;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.H1, com.google.android.gms.internal.measurement.H1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.H1 r0 = com.google.android.gms.internal.measurement.H1.z()
                r1.<init>(r0)
                return
        }
    }

    static {
            com.google.android.gms.internal.measurement.H1 r0 = new com.google.android.gms.internal.measurement.H1
            r0.<init>()
            com.google.android.gms.internal.measurement.H1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.H1> r1 = com.google.android.gms.internal.measurement.H1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public H1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.measurement.H1 r1, int r2) {
            int r0 = r1.zze
            r0 = r0 | 1
            r1.zze = r0
            r1.zzf = r2
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.measurement.H1 r0, com.google.android.gms.internal.measurement.Q1 r1) {
            r0.zzg = r1
            int r1 = r0.zze
            r1 = r1 | 2
            r0.zze = r1
            return
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.measurement.H1 r1, boolean r2) {
            int r0 = r1.zze
            r0 = r0 | 8
            r1.zze = r0
            r1.zzi = r2
            return
    }

    public static com.google.android.gms.internal.measurement.H1.a x() {
            com.google.android.gms.internal.measurement.H1 r0 = com.google.android.gms.internal.measurement.H1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            com.google.android.gms.internal.measurement.H1$a r0 = (com.google.android.gms.internal.measurement.H1.a) r0
            return r0
    }

    public static /* synthetic */ void y(com.google.android.gms.internal.measurement.H1 r0, com.google.android.gms.internal.measurement.Q1 r1) {
            r1.getClass()
            r0.zzh = r1
            int r1 = r0.zze
            r1 = r1 | 4
            r0.zze = r1
            return
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.H1 z() {
            com.google.android.gms.internal.measurement.H1 r0 = com.google.android.gms.internal.measurement.H1.zzc
            return r0
    }

    public final com.google.android.gms.internal.measurement.Q1 A() {
            r0 = this;
            com.google.android.gms.internal.measurement.Q1 r0 = r0.zzg
            if (r0 != 0) goto L8
            com.google.android.gms.internal.measurement.Q1 r0 = com.google.android.gms.internal.measurement.Q1.H()
        L8:
            return r0
    }

    public final com.google.android.gms.internal.measurement.Q1 B() {
            r0 = this;
            com.google.android.gms.internal.measurement.Q1 r0 = r0.zzh
            if (r0 != 0) goto L8
            com.google.android.gms.internal.measurement.Q1 r0 = com.google.android.gms.internal.measurement.Q1.H()
        L8:
            return r0
    }

    public final boolean C() {
            r0 = this;
            boolean r0 = r0.zzi
            return r0
    }

    public final boolean D() {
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

    public final boolean E() {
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

    public final boolean F() {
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
    public final java.lang.Object l(int r4) {
            r3 = this;
            int[] r3 = com.google.android.gms.internal.measurement.D1.f53423a
            r0 = 1
            int r4 = r4 - r0
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L4c;
                case 2: goto L46;
                case 3: goto L2e;
                case 4: goto L2b;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r3 = 0
            throw r3
        Lb:
            java.lang.Byte r3 = java.lang.Byte.valueOf(r0)
            return r3
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.H1> r3 = com.google.android.gms.internal.measurement.H1.zzd
            if (r3 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.H1> r4 = com.google.android.gms.internal.measurement.H1.class
            monitor-enter(r4)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.H1> r3 = com.google.android.gms.internal.measurement.H1.zzd     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r3 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.H1.zzd = r3     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r3 = move-exception
            goto L28
        L26:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            return r3
        L28:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            throw r3
        L2a:
            return r3
        L2b:
            com.google.android.gms.internal.measurement.H1 r3 = com.google.android.gms.internal.measurement.H1.zzc
            return r3
        L2e:
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzf"
            java.lang.String r0 = "zzg"
            java.lang.String r1 = "zzh"
            java.lang.String r2 = "zzi"
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0, r1, r2}
            java.lang.String r4 = "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003"
            com.google.android.gms.internal.measurement.H1 r0 = com.google.android.gms.internal.measurement.H1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r4, r3)
            return r1
        L46:
            com.google.android.gms.internal.measurement.H1$a r3 = new com.google.android.gms.internal.measurement.H1$a
            r3.<init>()
            return r3
        L4c:
            com.google.android.gms.internal.measurement.H1 r3 = new com.google.android.gms.internal.measurement.H1
            r3.<init>()
            return r3
    }

    public final int t() {
            r0 = this;
            int r0 = r0.zzf
            return r0
    }
}
