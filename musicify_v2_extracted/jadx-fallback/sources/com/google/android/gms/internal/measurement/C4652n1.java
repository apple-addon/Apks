package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4652n1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4652n1, com.google.android.gms.internal.measurement.C4652n1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4652n1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4652n1> zzd;
    private int zze;
    private int zzf;
    private java.lang.String zzg;
    private boolean zzh;
    private com.google.android.gms.internal.measurement.C3<java.lang.String> zzi;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4652n1, com.google.android.gms.internal.measurement.C4652n1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.google.android.gms.internal.measurement.C4652n1.b> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        public static final com.google.android.gms.internal.measurement.C4652n1.b zza = null;
        public static final com.google.android.gms.internal.measurement.C4652n1.b zzb = null;
        public static final com.google.android.gms.internal.measurement.C4652n1.b zzc = null;
        public static final com.google.android.gms.internal.measurement.C4652n1.b zzd = null;
        public static final com.google.android.gms.internal.measurement.C4652n1.b zze = null;
        public static final com.google.android.gms.internal.measurement.C4652n1.b zzf = null;
        public static final com.google.android.gms.internal.measurement.C4652n1.b zzg = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.C4652n1.b[] zzh = null;
        private final int zzi;

        static {
                com.google.android.gms.internal.measurement.n1$b r0 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r1 = "UNKNOWN_MATCH_TYPE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.C4652n1.b.zza = r0
                com.google.android.gms.internal.measurement.n1$b r1 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r2 = "REGEXP"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.C4652n1.b.zzb = r1
                com.google.android.gms.internal.measurement.n1$b r2 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r3 = "BEGINS_WITH"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.android.gms.internal.measurement.C4652n1.b.zzc = r2
                com.google.android.gms.internal.measurement.n1$b r3 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r4 = "ENDS_WITH"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.android.gms.internal.measurement.C4652n1.b.zzd = r3
                com.google.android.gms.internal.measurement.n1$b r4 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r5 = "PARTIAL"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.google.android.gms.internal.measurement.C4652n1.b.zze = r4
                com.google.android.gms.internal.measurement.n1$b r5 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r6 = "EXACT"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.google.android.gms.internal.measurement.C4652n1.b.zzf = r5
                com.google.android.gms.internal.measurement.n1$b r6 = new com.google.android.gms.internal.measurement.n1$b
                java.lang.String r7 = "IN_LIST"
                r8 = 6
                r6.<init>(r7, r8, r8)
                com.google.android.gms.internal.measurement.C4652n1.b.zzg = r6
                com.google.android.gms.internal.measurement.n1$b[] r0 = new com.google.android.gms.internal.measurement.C4652n1.b[]{r0, r1, r2, r3, r4, r5, r6}
                com.google.android.gms.internal.measurement.C4652n1.b.zzh = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzi = r3
                return
        }

        public static com.google.android.gms.internal.measurement.C4652n1.b[] values() {
                com.google.android.gms.internal.measurement.n1$b[] r0 = com.google.android.gms.internal.measurement.C4652n1.b.zzh
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.n1$b[] r0 = (com.google.android.gms.internal.measurement.C4652n1.b[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.n1$b> r1 = com.google.android.gms.internal.measurement.C4652n1.b.class
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                r1 = 64
                r0.append(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " number="
                r0.append(r1)
                int r1 = r2.zzi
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
            com.google.android.gms.internal.measurement.n1 r0 = new com.google.android.gms.internal.measurement.n1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4652n1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.n1> r1 = com.google.android.gms.internal.measurement.C4652n1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4652n1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzg = r0
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzi = r0
            return
    }

    public static com.google.android.gms.internal.measurement.C4652n1 v() {
            com.google.android.gms.internal.measurement.n1 r0 = com.google.android.gms.internal.measurement.C4652n1.zzc
            return r0
    }

    public final boolean A() {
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

    public final boolean B() {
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
    public final java.lang.Object l(int r7) {
            r6 = this;
            int[] r6 = com.google.android.gms.internal.measurement.C4610h1.f53767a
            r0 = 1
            int r7 = r7 - r0
            r6 = r6[r7]
            switch(r6) {
                case 1: goto L51;
                case 2: goto L49;
                case 3: goto L2f;
                case 4: goto L2c;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r6 = 0
            throw r6
        Lb:
            java.lang.Byte r6 = java.lang.Byte.valueOf(r0)
            return r6
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.n1> r6 = com.google.android.gms.internal.measurement.C4652n1.zzd
            if (r6 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.n1> r7 = com.google.android.gms.internal.measurement.C4652n1.class
            monitor-enter(r7)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.n1> r6 = com.google.android.gms.internal.measurement.C4652n1.zzd     // Catch: java.lang.Throwable -> L24
            if (r6 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r6 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4652n1.zzd = r6     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            r6 = r0
            goto L29
        L27:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L24
            return r6
        L29:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L24
            throw r6
        L2b:
            return r6
        L2c:
            com.google.android.gms.internal.measurement.n1 r6 = com.google.android.gms.internal.measurement.C4652n1.zzc
            return r6
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            com.google.android.gms.internal.measurement.p1 r2 = com.google.android.gms.internal.measurement.C4666p1.f53840a
            java.lang.String r3 = "zzg"
            java.lang.String r4 = "zzh"
            java.lang.String r5 = "zzi"
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            java.lang.String r7 = "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a"
            com.google.android.gms.internal.measurement.n1 r0 = com.google.android.gms.internal.measurement.C4652n1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r7, r6)
            return r1
        L49:
            com.google.android.gms.internal.measurement.n1$a r6 = new com.google.android.gms.internal.measurement.n1$a
            com.google.android.gms.internal.measurement.n1 r7 = com.google.android.gms.internal.measurement.C4652n1.zzc
            r6.<init>(r7)
            return r6
        L51:
            com.google.android.gms.internal.measurement.n1 r6 = new com.google.android.gms.internal.measurement.n1
            r6.<init>()
            return r6
    }

    public final int t() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<java.lang.String> r0 = r0.zzi
            int r0 = r0.size()
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4652n1.b u() {
            r0 = this;
            int r0 = r0.zzf
            switch(r0) {
                case 0: goto L19;
                case 1: goto L16;
                case 2: goto L13;
                case 3: goto L10;
                case 4: goto Ld;
                case 5: goto La;
                case 6: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 0
            goto L1b
        L7:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zzg
            goto L1b
        La:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zzf
            goto L1b
        Ld:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zze
            goto L1b
        L10:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zzd
            goto L1b
        L13:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zzc
            goto L1b
        L16:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zzb
            goto L1b
        L19:
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zza
        L1b:
            if (r0 != 0) goto L1f
            com.google.android.gms.internal.measurement.n1$b r0 = com.google.android.gms.internal.measurement.C4652n1.b.zza
        L1f:
            return r0
    }

    public final java.lang.String w() {
            r0 = this;
            java.lang.String r0 = r0.zzg
            return r0
    }

    public final java.util.List<java.lang.String> x() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<java.lang.String> r0 = r0.zzi
            return r0
    }

    public final boolean y() {
            r0 = this;
            boolean r0 = r0.zzh
            return r0
    }

    public final boolean z() {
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
}
