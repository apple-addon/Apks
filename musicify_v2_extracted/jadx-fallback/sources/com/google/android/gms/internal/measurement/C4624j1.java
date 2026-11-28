package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4624j1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4624j1, com.google.android.gms.internal.measurement.C4624j1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4624j1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4624j1> zzd;
    private int zze;
    private int zzf;
    private java.lang.String zzg;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.C4631k1> zzh;
    private boolean zzi;
    private com.google.android.gms.internal.measurement.C4638l1 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4624j1, com.google.android.gms.internal.measurement.C4624j1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.j1 r0 = com.google.android.gms.internal.measurement.C4624j1.z()
                r1.<init>(r0)
                return
        }
    }

    static {
            com.google.android.gms.internal.measurement.j1 r0 = new com.google.android.gms.internal.measurement.j1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4624j1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.j1> r1 = com.google.android.gms.internal.measurement.C4624j1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4624j1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzg = r0
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzh = r0
            return
    }

    public static void v(com.google.android.gms.internal.measurement.C4624j1 r2, int r3, com.google.android.gms.internal.measurement.C4631k1 r4) {
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.k1> r0 = r2.zzh
            boolean r1 = r0.c()
            if (r1 != 0) goto L14
            int r1 = r0.size()
            int r1 = r1 << 1
            com.google.android.gms.internal.measurement.C3 r0 = r0.l(r1)
            r2.zzh = r0
        L14:
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.k1> r2 = r2.zzh
            r2.set(r3, r4)
            return
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.measurement.C4624j1 r1, java.lang.String r2) {
            int r0 = r1.zze
            r0 = r0 | 2
            r1.zze = r0
            r1.zzg = r2
            return
    }

    public static com.google.android.gms.internal.measurement.C4624j1.a y() {
            com.google.android.gms.internal.measurement.j1 r0 = com.google.android.gms.internal.measurement.C4624j1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            com.google.android.gms.internal.measurement.j1$a r0 = (com.google.android.gms.internal.measurement.C4624j1.a) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.C4624j1 z() {
            com.google.android.gms.internal.measurement.j1 r0 = com.google.android.gms.internal.measurement.C4624j1.zzc
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4638l1 A() {
            r0 = this;
            com.google.android.gms.internal.measurement.l1 r0 = r0.zzj
            if (r0 != 0) goto L8
            com.google.android.gms.internal.measurement.l1 r0 = com.google.android.gms.internal.measurement.C4638l1.u()
        L8:
            return r0
    }

    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = r0.zzg
            return r0
    }

    public final com.google.android.gms.internal.measurement.C3 C() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.k1> r0 = r0.zzh
            return r0
    }

    public final boolean D() {
            r0 = this;
            boolean r0 = r0.zzk
            return r0
    }

    public final boolean E() {
            r0 = this;
            boolean r0 = r0.zzl
            return r0
    }

    public final boolean F() {
            r0 = this;
            boolean r0 = r0.zzm
            return r0
    }

    public final boolean G() {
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

    public final boolean H() {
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

    public final boolean I() {
            r0 = this;
            int r0 = r0.zze
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r11) {
            r10 = this;
            int[] r10 = com.google.android.gms.internal.measurement.C4610h1.f53767a
            r0 = 1
            int r11 = r11 - r0
            r10 = r10[r11]
            switch(r10) {
                case 1: goto L57;
                case 2: goto L51;
                case 3: goto L2f;
                case 4: goto L2c;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r10 = 0
            throw r10
        Lb:
            java.lang.Byte r10 = java.lang.Byte.valueOf(r0)
            return r10
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.j1> r10 = com.google.android.gms.internal.measurement.C4624j1.zzd
            if (r10 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.j1> r11 = com.google.android.gms.internal.measurement.C4624j1.class
            monitor-enter(r11)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.j1> r10 = com.google.android.gms.internal.measurement.C4624j1.zzd     // Catch: java.lang.Throwable -> L24
            if (r10 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r10 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4624j1.zzd = r10     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            r10 = r0
            goto L29
        L27:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L24
            return r10
        L29:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L24
            throw r10
        L2b:
            return r10
        L2c:
            com.google.android.gms.internal.measurement.j1 r10 = com.google.android.gms.internal.measurement.C4624j1.zzc
            return r10
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            java.lang.String r2 = "zzg"
            java.lang.String r3 = "zzh"
            java.lang.Class<com.google.android.gms.internal.measurement.k1> r4 = com.google.android.gms.internal.measurement.C4631k1.class
            java.lang.String r5 = "zzi"
            java.lang.String r6 = "zzj"
            java.lang.String r7 = "zzk"
            java.lang.String r8 = "zzl"
            java.lang.String r9 = "zzm"
            java.lang.Object[] r10 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            java.lang.String r11 = "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006"
            com.google.android.gms.internal.measurement.j1 r0 = com.google.android.gms.internal.measurement.C4624j1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r11, r10)
            return r1
        L51:
            com.google.android.gms.internal.measurement.j1$a r10 = new com.google.android.gms.internal.measurement.j1$a
            r10.<init>()
            return r10
        L57:
            com.google.android.gms.internal.measurement.j1 r10 = new com.google.android.gms.internal.measurement.j1
            r10.<init>()
            return r10
    }

    public final int t() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.k1> r0 = r0.zzh
            int r0 = r0.size()
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4631k1 u(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.k1> r0 = r0.zzh
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C4631k1) r0
            return r0
    }

    public final int x() {
            r0 = this;
            int r0 = r0.zzf
            return r0
    }
}
