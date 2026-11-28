package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4590e2 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4590e2, com.google.android.gms.internal.measurement.C4590e2.b> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4590e2 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4590e2> zzd;
    private int zze;
    private int zzf;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.C4590e2> zzg;
    private java.lang.String zzh;
    private java.lang.String zzi;
    private boolean zzj;
    private double zzk;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.google.android.gms.internal.measurement.C4590e2.a> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        public static final com.google.android.gms.internal.measurement.C4590e2.a zza = null;
        public static final com.google.android.gms.internal.measurement.C4590e2.a zzb = null;
        public static final com.google.android.gms.internal.measurement.C4590e2.a zzc = null;
        public static final com.google.android.gms.internal.measurement.C4590e2.a zzd = null;
        public static final com.google.android.gms.internal.measurement.C4590e2.a zze = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.C4590e2.a[] zzf = null;
        private final int zzg;

        static {
                com.google.android.gms.internal.measurement.e2$a r0 = new com.google.android.gms.internal.measurement.e2$a
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.C4590e2.a.zza = r0
                com.google.android.gms.internal.measurement.e2$a r1 = new com.google.android.gms.internal.measurement.e2$a
                java.lang.String r2 = "STRING"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.C4590e2.a.zzb = r1
                com.google.android.gms.internal.measurement.e2$a r2 = new com.google.android.gms.internal.measurement.e2$a
                java.lang.String r3 = "NUMBER"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.android.gms.internal.measurement.C4590e2.a.zzc = r2
                com.google.android.gms.internal.measurement.e2$a r3 = new com.google.android.gms.internal.measurement.e2$a
                java.lang.String r4 = "BOOLEAN"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.android.gms.internal.measurement.C4590e2.a.zzd = r3
                com.google.android.gms.internal.measurement.e2$a r4 = new com.google.android.gms.internal.measurement.e2$a
                java.lang.String r5 = "STATEMENT"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.google.android.gms.internal.measurement.C4590e2.a.zze = r4
                com.google.android.gms.internal.measurement.e2$a[] r0 = new com.google.android.gms.internal.measurement.C4590e2.a[]{r0, r1, r2, r3, r4}
                com.google.android.gms.internal.measurement.C4590e2.a.zzf = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzg = r3
                return
        }

        public static com.google.android.gms.internal.measurement.C4590e2.a a(int r1) {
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
                com.google.android.gms.internal.measurement.e2$a r1 = com.google.android.gms.internal.measurement.C4590e2.a.zze
                return r1
            L13:
                com.google.android.gms.internal.measurement.e2$a r1 = com.google.android.gms.internal.measurement.C4590e2.a.zzd
                return r1
            L16:
                com.google.android.gms.internal.measurement.e2$a r1 = com.google.android.gms.internal.measurement.C4590e2.a.zzc
                return r1
            L19:
                com.google.android.gms.internal.measurement.e2$a r1 = com.google.android.gms.internal.measurement.C4590e2.a.zzb
                return r1
            L1c:
                com.google.android.gms.internal.measurement.e2$a r1 = com.google.android.gms.internal.measurement.C4590e2.a.zza
                return r1
        }

        public static com.google.android.gms.internal.measurement.C4590e2.a[] values() {
                com.google.android.gms.internal.measurement.e2$a[] r0 = com.google.android.gms.internal.measurement.C4590e2.a.zzf
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.e2$a[] r0 = (com.google.android.gms.internal.measurement.C4590e2.a[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.e2$a> r1 = com.google.android.gms.internal.measurement.C4590e2.a.class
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

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4590e2, com.google.android.gms.internal.measurement.C4590e2.b> implements com.google.android.gms.internal.measurement.V3 {
    }

    static {
            com.google.android.gms.internal.measurement.e2 r0 = new com.google.android.gms.internal.measurement.e2
            r0.<init>()
            com.google.android.gms.internal.measurement.C4590e2.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.e2> r1 = com.google.android.gms.internal.measurement.C4590e2.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4590e2() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzg = r0
            java.lang.String r0 = ""
            r1.zzh = r0
            r1.zzi = r0
            return
    }

    public final boolean A() {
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

    public final boolean B() {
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
    public final java.lang.Object l(int r10) {
            r9 = this;
            int[] r9 = com.google.android.gms.internal.measurement.C4597f2.f53739a
            r0 = 1
            int r10 = r10 - r0
            r9 = r9[r10]
            switch(r9) {
                case 1: goto L57;
                case 2: goto L4f;
                case 3: goto L2f;
                case 4: goto L2c;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r9 = 0
            throw r9
        Lb:
            java.lang.Byte r9 = java.lang.Byte.valueOf(r0)
            return r9
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.e2> r9 = com.google.android.gms.internal.measurement.C4590e2.zzd
            if (r9 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.e2> r10 = com.google.android.gms.internal.measurement.C4590e2.class
            monitor-enter(r10)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.e2> r9 = com.google.android.gms.internal.measurement.C4590e2.zzd     // Catch: java.lang.Throwable -> L24
            if (r9 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r9 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4590e2.zzd = r9     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            r9 = r0
            goto L29
        L27:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L24
            return r9
        L29:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L24
            throw r9
        L2b:
            return r9
        L2c:
            com.google.android.gms.internal.measurement.e2 r9 = com.google.android.gms.internal.measurement.C4590e2.zzc
            return r9
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            com.google.android.gms.internal.measurement.g2 r2 = com.google.android.gms.internal.measurement.C4604g2.f53753a
            java.lang.String r3 = "zzg"
            java.lang.Class<com.google.android.gms.internal.measurement.e2> r4 = com.google.android.gms.internal.measurement.C4590e2.class
            java.lang.String r5 = "zzh"
            java.lang.String r6 = "zzi"
            java.lang.String r7 = "zzj"
            java.lang.String r8 = "zzk"
            java.lang.Object[] r9 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            java.lang.String r10 = "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004"
            com.google.android.gms.internal.measurement.e2 r0 = com.google.android.gms.internal.measurement.C4590e2.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r10, r9)
            return r1
        L4f:
            com.google.android.gms.internal.measurement.e2$b r9 = new com.google.android.gms.internal.measurement.e2$b
            com.google.android.gms.internal.measurement.e2 r10 = com.google.android.gms.internal.measurement.C4590e2.zzc
            r9.<init>(r10)
            return r9
        L57:
            com.google.android.gms.internal.measurement.e2 r9 = new com.google.android.gms.internal.measurement.e2
            r9.<init>()
            return r9
    }

    public final double t() {
            r2 = this;
            double r0 = r2.zzk
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4590e2.a u() {
            r0 = this;
            int r0 = r0.zzf
            com.google.android.gms.internal.measurement.e2$a r0 = com.google.android.gms.internal.measurement.C4590e2.a.a(r0)
            if (r0 != 0) goto La
            com.google.android.gms.internal.measurement.e2$a r0 = com.google.android.gms.internal.measurement.C4590e2.a.zza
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
            java.lang.String r0 = r0.zzi
            return r0
    }

    public final java.util.List<com.google.android.gms.internal.measurement.C4590e2> x() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.e2> r0 = r0.zzg
            return r0
    }

    public final boolean y() {
            r0 = this;
            boolean r0 = r0.zzj
            return r0
    }

    public final boolean z() {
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
}
