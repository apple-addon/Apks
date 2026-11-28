package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4638l1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4638l1, com.google.android.gms.internal.measurement.C4638l1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4638l1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4638l1> zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private java.lang.String zzh;
    private java.lang.String zzi;
    private java.lang.String zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4638l1, com.google.android.gms.internal.measurement.C4638l1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.google.android.gms.internal.measurement.C4638l1.b> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        public static final com.google.android.gms.internal.measurement.C4638l1.b zza = null;
        public static final com.google.android.gms.internal.measurement.C4638l1.b zzb = null;
        public static final com.google.android.gms.internal.measurement.C4638l1.b zzc = null;
        public static final com.google.android.gms.internal.measurement.C4638l1.b zzd = null;
        public static final com.google.android.gms.internal.measurement.C4638l1.b zze = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.C4638l1.b[] zzf = null;
        private final int zzg;

        static {
                com.google.android.gms.internal.measurement.l1$b r0 = new com.google.android.gms.internal.measurement.l1$b
                java.lang.String r1 = "UNKNOWN_COMPARISON_TYPE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.C4638l1.b.zza = r0
                com.google.android.gms.internal.measurement.l1$b r1 = new com.google.android.gms.internal.measurement.l1$b
                java.lang.String r2 = "LESS_THAN"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.C4638l1.b.zzb = r1
                com.google.android.gms.internal.measurement.l1$b r2 = new com.google.android.gms.internal.measurement.l1$b
                java.lang.String r3 = "GREATER_THAN"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.android.gms.internal.measurement.C4638l1.b.zzc = r2
                com.google.android.gms.internal.measurement.l1$b r3 = new com.google.android.gms.internal.measurement.l1$b
                java.lang.String r4 = "EQUAL"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.android.gms.internal.measurement.C4638l1.b.zzd = r3
                com.google.android.gms.internal.measurement.l1$b r4 = new com.google.android.gms.internal.measurement.l1$b
                java.lang.String r5 = "BETWEEN"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.google.android.gms.internal.measurement.C4638l1.b.zze = r4
                com.google.android.gms.internal.measurement.l1$b[] r0 = new com.google.android.gms.internal.measurement.C4638l1.b[]{r0, r1, r2, r3, r4}
                com.google.android.gms.internal.measurement.C4638l1.b.zzf = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzg = r3
                return
        }

        public static com.google.android.gms.internal.measurement.C4638l1.b a(int r1) {
                if (r1 == 0) goto L1c
                r0 = 1
                if (r1 == r0) goto L19
                r0 = 2
                if (r1 == r0) goto L16
                r0 = 3
                if (r1 == r0) goto L13
                r0 = 4
                if (r1 == r0) goto L10
                r1 = 0
                return r1
            L10:
                com.google.android.gms.internal.measurement.l1$b r1 = com.google.android.gms.internal.measurement.C4638l1.b.zze
                return r1
            L13:
                com.google.android.gms.internal.measurement.l1$b r1 = com.google.android.gms.internal.measurement.C4638l1.b.zzd
                return r1
            L16:
                com.google.android.gms.internal.measurement.l1$b r1 = com.google.android.gms.internal.measurement.C4638l1.b.zzc
                return r1
            L19:
                com.google.android.gms.internal.measurement.l1$b r1 = com.google.android.gms.internal.measurement.C4638l1.b.zzb
                return r1
            L1c:
                com.google.android.gms.internal.measurement.l1$b r1 = com.google.android.gms.internal.measurement.C4638l1.b.zza
                return r1
        }

        public static com.google.android.gms.internal.measurement.C4638l1.b[] values() {
                com.google.android.gms.internal.measurement.l1$b[] r0 = com.google.android.gms.internal.measurement.C4638l1.b.zzf
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.l1$b[] r0 = (com.google.android.gms.internal.measurement.C4638l1.b[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.l1$b> r1 = com.google.android.gms.internal.measurement.C4638l1.b.class
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                r1 = 64
                r0.append(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " number="
                r0.append(r1)
                int r1 = r2.zzg
                r0.append(r1)
                java.lang.String r1 = " name="
                r0.append(r1)
                java.lang.String r2 = r2.name()
                r0.append(r2)
                r2 = 62
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            com.google.android.gms.internal.measurement.l1 r0 = new com.google.android.gms.internal.measurement.l1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4638l1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.l1> r1 = com.google.android.gms.internal.measurement.C4638l1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4638l1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzh = r0
            r1.zzi = r0
            r1.zzj = r0
            return
    }

    public static com.google.android.gms.internal.measurement.C4638l1 u() {
            com.google.android.gms.internal.measurement.l1 r0 = com.google.android.gms.internal.measurement.C4638l1.zzc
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
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final boolean D() {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r8) {
            r7 = this;
            int[] r7 = com.google.android.gms.internal.measurement.C4610h1.f53767a
            r0 = 1
            int r8 = r8 - r0
            r7 = r7[r8]
            switch(r7) {
                case 1: goto L53;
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.l1> r7 = com.google.android.gms.internal.measurement.C4638l1.zzd
            if (r7 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.l1> r8 = com.google.android.gms.internal.measurement.C4638l1.class
            monitor-enter(r8)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.l1> r7 = com.google.android.gms.internal.measurement.C4638l1.zzd     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r7 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4638l1.zzd = r7     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.l1 r7 = com.google.android.gms.internal.measurement.C4638l1.zzc
            return r7
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            com.google.android.gms.internal.measurement.o1 r2 = com.google.android.gms.internal.measurement.C4659o1.f53829a
            java.lang.String r3 = "zzg"
            java.lang.String r4 = "zzh"
            java.lang.String r5 = "zzi"
            java.lang.String r6 = "zzj"
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            java.lang.String r8 = "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004"
            com.google.android.gms.internal.measurement.l1 r0 = com.google.android.gms.internal.measurement.C4638l1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r8, r7)
            return r1
        L4b:
            com.google.android.gms.internal.measurement.l1$a r7 = new com.google.android.gms.internal.measurement.l1$a
            com.google.android.gms.internal.measurement.l1 r8 = com.google.android.gms.internal.measurement.C4638l1.zzc
            r7.<init>(r8)
            return r7
        L53:
            com.google.android.gms.internal.measurement.l1 r7 = new com.google.android.gms.internal.measurement.l1
            r7.<init>()
            return r7
    }

    public final com.google.android.gms.internal.measurement.C4638l1.b t() {
            r0 = this;
            int r0 = r0.zzf
            com.google.android.gms.internal.measurement.l1$b r0 = com.google.android.gms.internal.measurement.C4638l1.b.a(r0)
            if (r0 != 0) goto La
            com.google.android.gms.internal.measurement.l1$b r0 = com.google.android.gms.internal.measurement.C4638l1.b.zza
        La:
            return r0
    }

    public final java.lang.String v() {
            r0 = this;
            java.lang.String r0 = r0.zzh
            return r0
    }

    public final java.lang.String w() {
            r0 = this;
            java.lang.String r0 = r0.zzj
            return r0
    }

    public final java.lang.String x() {
            r0 = this;
            java.lang.String r0 = r0.zzi
            return r0
    }

    public final boolean y() {
            r0 = this;
            boolean r0 = r0.zzg
            return r0
    }

    public final boolean z() {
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
}
