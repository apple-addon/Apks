package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4631k1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4631k1, com.google.android.gms.internal.measurement.C4631k1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4631k1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4631k1> zzd;
    private int zze;
    private com.google.android.gms.internal.measurement.C4652n1 zzf;
    private com.google.android.gms.internal.measurement.C4638l1 zzg;
    private boolean zzh;
    private java.lang.String zzi;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4631k1, com.google.android.gms.internal.measurement.C4631k1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.k1 r0 = com.google.android.gms.internal.measurement.C4631k1.t()
                r1.<init>(r0)
                return
        }
    }

    static {
            com.google.android.gms.internal.measurement.k1 r0 = new com.google.android.gms.internal.measurement.k1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4631k1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.k1> r1 = com.google.android.gms.internal.measurement.C4631k1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4631k1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzi = r0
            return
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.C4631k1 t() {
            com.google.android.gms.internal.measurement.k1 r0 = com.google.android.gms.internal.measurement.C4631k1.zzc
            return r0
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.measurement.C4631k1 r1, java.lang.String r2) {
            int r0 = r1.zze
            r0 = r0 | 8
            r1.zze = r0
            r1.zzi = r2
            return
    }

    public static com.google.android.gms.internal.measurement.C4631k1 v() {
            com.google.android.gms.internal.measurement.k1 r0 = com.google.android.gms.internal.measurement.C4631k1.zzc
            return r0
    }

    public final boolean A() {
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

    public final boolean B() {
            r0 = this;
            int r0 = r0.zze
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final boolean C() {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r4) {
            r3 = this;
            int[] r3 = com.google.android.gms.internal.measurement.C4610h1.f53767a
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.k1> r3 = com.google.android.gms.internal.measurement.C4631k1.zzd
            if (r3 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.k1> r4 = com.google.android.gms.internal.measurement.C4631k1.class
            monitor-enter(r4)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.k1> r3 = com.google.android.gms.internal.measurement.C4631k1.zzd     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r3 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4631k1.zzd = r3     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.k1 r3 = com.google.android.gms.internal.measurement.C4631k1.zzc
            return r3
        L2e:
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzf"
            java.lang.String r0 = "zzg"
            java.lang.String r1 = "zzh"
            java.lang.String r2 = "zzi"
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0, r1, r2}
            java.lang.String r4 = "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003"
            com.google.android.gms.internal.measurement.k1 r0 = com.google.android.gms.internal.measurement.C4631k1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r4, r3)
            return r1
        L46:
            com.google.android.gms.internal.measurement.k1$a r3 = new com.google.android.gms.internal.measurement.k1$a
            r3.<init>()
            return r3
        L4c:
            com.google.android.gms.internal.measurement.k1 r3 = new com.google.android.gms.internal.measurement.k1
            r3.<init>()
            return r3
    }

    public final com.google.android.gms.internal.measurement.C4638l1 w() {
            r0 = this;
            com.google.android.gms.internal.measurement.l1 r0 = r0.zzg
            if (r0 != 0) goto L8
            com.google.android.gms.internal.measurement.l1 r0 = com.google.android.gms.internal.measurement.C4638l1.u()
        L8:
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4652n1 x() {
            r0 = this;
            com.google.android.gms.internal.measurement.n1 r0 = r0.zzf
            if (r0 != 0) goto L8
            com.google.android.gms.internal.measurement.n1 r0 = com.google.android.gms.internal.measurement.C4652n1.v()
        L8:
            return r0
    }

    public final java.lang.String y() {
            r0 = this;
            java.lang.String r0 = r0.zzi
            return r0
    }

    public final boolean z() {
            r0 = this;
            boolean r0 = r0.zzh
            return r0
    }
}
