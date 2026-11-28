package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.S1, com.google.android.gms.internal.measurement.S1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.S1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.S1> zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.S1, com.google.android.gms.internal.measurement.S1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.S1 r0 = com.google.android.gms.internal.measurement.S1.A()
                r1.<init>(r0)
                return
        }

        public final void m(com.google.android.gms.internal.measurement.S1.b r1) {
                r0 = this;
                r0.k()
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r0.f53885b
                com.google.android.gms.internal.measurement.S1 r0 = (com.google.android.gms.internal.measurement.S1) r0
                com.google.android.gms.internal.measurement.S1.u(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.google.android.gms.internal.measurement.S1.b> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        public static final com.google.android.gms.internal.measurement.S1.b zza = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzb = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzc = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzd = null;
        public static final com.google.android.gms.internal.measurement.S1.b zze = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzf = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzg = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzh = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzi = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzj = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzk = null;
        public static final com.google.android.gms.internal.measurement.S1.b zzl = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.S1.b[] zzm = null;
        private final int zzn;

        static {
                com.google.android.gms.internal.measurement.S1$b r0 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r1 = "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.S1.b.zza = r0
                com.google.android.gms.internal.measurement.S1$b r1 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r2 = "CLIENT_UPLOAD_ELIGIBLE"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.S1.b.zzb = r1
                com.google.android.gms.internal.measurement.S1$b r2 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r3 = "MEASUREMENT_SERVICE_NOT_ENABLED"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.android.gms.internal.measurement.S1.b.zzc = r2
                com.google.android.gms.internal.measurement.S1$b r3 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r4 = "ANDROID_TOO_OLD"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.android.gms.internal.measurement.S1.b.zzd = r3
                com.google.android.gms.internal.measurement.S1$b r4 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r5 = "NON_PLAY_MODE"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.google.android.gms.internal.measurement.S1.b.zze = r4
                com.google.android.gms.internal.measurement.S1$b r5 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r6 = "SDK_TOO_OLD"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.google.android.gms.internal.measurement.S1.b.zzf = r5
                com.google.android.gms.internal.measurement.S1$b r6 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r7 = "MISSING_JOB_SCHEDULER"
                r8 = 6
                r6.<init>(r7, r8, r8)
                com.google.android.gms.internal.measurement.S1.b.zzg = r6
                com.google.android.gms.internal.measurement.S1$b r7 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r8 = "NOT_ENABLED_IN_MANIFEST"
                r9 = 7
                r7.<init>(r8, r9, r9)
                com.google.android.gms.internal.measurement.S1.b.zzh = r7
                com.google.android.gms.internal.measurement.S1$b r8 = new com.google.android.gms.internal.measurement.S1$b
                java.lang.String r9 = "CLIENT_FLAG_OFF"
                r10 = 8
                r8.<init>(r9, r10, r10)
                com.google.android.gms.internal.measurement.S1.b.zzi = r8
                com.google.android.gms.internal.measurement.S1$b r9 = new com.google.android.gms.internal.measurement.S1$b
                r10 = 20
                java.lang.String r11 = "SERVICE_FLAG_OFF"
                r12 = 9
                r9.<init>(r11, r12, r10)
                com.google.android.gms.internal.measurement.S1.b.zzj = r9
                com.google.android.gms.internal.measurement.S1$b r10 = new com.google.android.gms.internal.measurement.S1$b
                r11 = 21
                java.lang.String r12 = "PINNED_TO_SERVICE_UPLOAD"
                r13 = 10
                r10.<init>(r12, r13, r11)
                com.google.android.gms.internal.measurement.S1.b.zzk = r10
                com.google.android.gms.internal.measurement.S1$b r11 = new com.google.android.gms.internal.measurement.S1$b
                r12 = 22
                java.lang.String r13 = "MISSING_SGTM_SERVER_URL"
                r14 = 11
                r11.<init>(r13, r14, r12)
                com.google.android.gms.internal.measurement.S1.b.zzl = r11
                com.google.android.gms.internal.measurement.S1$b[] r0 = new com.google.android.gms.internal.measurement.S1.b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
                com.google.android.gms.internal.measurement.S1.b.zzm = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzn = r3
                return
        }

        public static com.google.android.gms.internal.measurement.S1.b e(int r0) {
                switch(r0) {
                    case 0: goto L29;
                    case 1: goto L26;
                    case 2: goto L23;
                    case 3: goto L20;
                    case 4: goto L1d;
                    case 5: goto L1a;
                    case 6: goto L17;
                    case 7: goto L14;
                    case 8: goto L11;
                    default: goto L3;
                }
            L3:
                switch(r0) {
                    case 20: goto Le;
                    case 21: goto Lb;
                    case 22: goto L8;
                    default: goto L6;
                }
            L6:
                r0 = 0
                return r0
            L8:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzl
                return r0
            Lb:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzk
                return r0
            Le:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzj
                return r0
            L11:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzi
                return r0
            L14:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzh
                return r0
            L17:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzg
                return r0
            L1a:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzf
                return r0
            L1d:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zze
                return r0
            L20:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzd
                return r0
            L23:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzc
                return r0
            L26:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zzb
                return r0
            L29:
                com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zza
                return r0
        }

        public static com.google.android.gms.internal.measurement.S1.b[] values() {
                com.google.android.gms.internal.measurement.S1$b[] r0 = com.google.android.gms.internal.measurement.S1.b.zzm
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.S1$b[] r0 = (com.google.android.gms.internal.measurement.S1.b[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.zzn
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.S1$b> r1 = com.google.android.gms.internal.measurement.S1.b.class
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                r1 = 64
                r0.append(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " number="
                r0.append(r1)
                int r1 = r2.zzn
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

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.google.android.gms.internal.measurement.S1.c> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        public static final com.google.android.gms.internal.measurement.S1.c zza = null;
        public static final com.google.android.gms.internal.measurement.S1.c zzb = null;
        public static final com.google.android.gms.internal.measurement.S1.c zzc = null;
        public static final com.google.android.gms.internal.measurement.S1.c zzd = null;
        public static final com.google.android.gms.internal.measurement.S1.c zze = null;
        private static final com.google.android.gms.internal.measurement.S1.c zzf = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.S1.c[] zzg = null;
        private final int zzh;

        static {
                com.google.android.gms.internal.measurement.S1$c r0 = new com.google.android.gms.internal.measurement.S1$c
                java.lang.String r1 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.S1.c.zza = r0
                com.google.android.gms.internal.measurement.S1$c r1 = new com.google.android.gms.internal.measurement.S1$c
                java.lang.String r2 = "SERVICE_UPLOAD_ELIGIBLE"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.S1.c.zzb = r1
                com.google.android.gms.internal.measurement.S1$c r2 = new com.google.android.gms.internal.measurement.S1$c
                java.lang.String r3 = "NOT_IN_ROLLOUT"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.android.gms.internal.measurement.S1.c.zzc = r2
                com.google.android.gms.internal.measurement.S1$c r3 = new com.google.android.gms.internal.measurement.S1$c
                java.lang.String r4 = "MISSING_SGTM_SETTINGS"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.android.gms.internal.measurement.S1.c.zzd = r3
                com.google.android.gms.internal.measurement.S1$c r4 = new com.google.android.gms.internal.measurement.S1$c
                java.lang.String r5 = "MISSING_SGTM_PROXY_INFO"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.google.android.gms.internal.measurement.S1.c.zzf = r4
                com.google.android.gms.internal.measurement.S1$c r5 = new com.google.android.gms.internal.measurement.S1$c
                java.lang.String r6 = "NON_PLAY_MISSING_SGTM_SERVER_URL"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.google.android.gms.internal.measurement.S1.c.zze = r5
                com.google.android.gms.internal.measurement.S1$c[] r0 = new com.google.android.gms.internal.measurement.S1.c[]{r0, r1, r2, r3, r4, r5}
                com.google.android.gms.internal.measurement.S1.c.zzg = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzh = r3
                return
        }

        public static com.google.android.gms.internal.measurement.S1.c e(int r1) {
                if (r1 == 0) goto L22
                r0 = 1
                if (r1 == r0) goto L1f
                r0 = 2
                if (r1 == r0) goto L1c
                r0 = 3
                if (r1 == r0) goto L19
                r0 = 4
                if (r1 == r0) goto L16
                r0 = 5
                if (r1 == r0) goto L13
                r1 = 0
                return r1
            L13:
                com.google.android.gms.internal.measurement.S1$c r1 = com.google.android.gms.internal.measurement.S1.c.zze
                return r1
            L16:
                com.google.android.gms.internal.measurement.S1$c r1 = com.google.android.gms.internal.measurement.S1.c.zzf
                return r1
            L19:
                com.google.android.gms.internal.measurement.S1$c r1 = com.google.android.gms.internal.measurement.S1.c.zzd
                return r1
            L1c:
                com.google.android.gms.internal.measurement.S1$c r1 = com.google.android.gms.internal.measurement.S1.c.zzc
                return r1
            L1f:
                com.google.android.gms.internal.measurement.S1$c r1 = com.google.android.gms.internal.measurement.S1.c.zzb
                return r1
            L22:
                com.google.android.gms.internal.measurement.S1$c r1 = com.google.android.gms.internal.measurement.S1.c.zza
                return r1
        }

        public static com.google.android.gms.internal.measurement.S1.c[] values() {
                com.google.android.gms.internal.measurement.S1$c[] r0 = com.google.android.gms.internal.measurement.S1.c.zzg
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.S1$c[] r0 = (com.google.android.gms.internal.measurement.S1.c[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.zzh
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.S1$c> r1 = com.google.android.gms.internal.measurement.S1.c.class
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                r1 = 64
                r0.append(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " number="
                r0.append(r1)
                int r1 = r2.zzh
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

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.google.android.gms.internal.measurement.S1.d> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        public static final com.google.android.gms.internal.measurement.S1.d zza = null;
        public static final com.google.android.gms.internal.measurement.S1.d zzb = null;
        public static final com.google.android.gms.internal.measurement.S1.d zzc = null;
        public static final com.google.android.gms.internal.measurement.S1.d zzd = null;
        private static final com.google.android.gms.internal.measurement.S1.d zze = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.S1.d[] zzf = null;
        private final int zzg;

        static {
                com.google.android.gms.internal.measurement.S1$d r0 = new com.google.android.gms.internal.measurement.S1$d
                java.lang.String r1 = "UPLOAD_TYPE_UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.S1.d.zza = r0
                com.google.android.gms.internal.measurement.S1$d r1 = new com.google.android.gms.internal.measurement.S1$d
                java.lang.String r2 = "GA_UPLOAD"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.S1.d.zzb = r1
                com.google.android.gms.internal.measurement.S1$d r2 = new com.google.android.gms.internal.measurement.S1$d
                java.lang.String r3 = "SDK_CLIENT_UPLOAD"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.google.android.gms.internal.measurement.S1.d.zzc = r2
                com.google.android.gms.internal.measurement.S1$d r3 = new com.google.android.gms.internal.measurement.S1$d
                java.lang.String r4 = "PACKAGE_SERVICE_UPLOAD"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.google.android.gms.internal.measurement.S1.d.zze = r3
                com.google.android.gms.internal.measurement.S1$d r4 = new com.google.android.gms.internal.measurement.S1$d
                java.lang.String r5 = "SDK_SERVICE_UPLOAD"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.google.android.gms.internal.measurement.S1.d.zzd = r4
                com.google.android.gms.internal.measurement.S1$d[] r0 = new com.google.android.gms.internal.measurement.S1.d[]{r0, r1, r2, r3, r4}
                com.google.android.gms.internal.measurement.S1.d.zzf = r0
                return
        }

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzg = r3
                return
        }

        public static com.google.android.gms.internal.measurement.S1.d e(int r1) {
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
                com.google.android.gms.internal.measurement.S1$d r1 = com.google.android.gms.internal.measurement.S1.d.zzd
                return r1
            L13:
                com.google.android.gms.internal.measurement.S1$d r1 = com.google.android.gms.internal.measurement.S1.d.zze
                return r1
            L16:
                com.google.android.gms.internal.measurement.S1$d r1 = com.google.android.gms.internal.measurement.S1.d.zzc
                return r1
            L19:
                com.google.android.gms.internal.measurement.S1$d r1 = com.google.android.gms.internal.measurement.S1.d.zzb
                return r1
            L1c:
                com.google.android.gms.internal.measurement.S1$d r1 = com.google.android.gms.internal.measurement.S1.d.zza
                return r1
        }

        public static com.google.android.gms.internal.measurement.S1.d[] values() {
                com.google.android.gms.internal.measurement.S1$d[] r0 = com.google.android.gms.internal.measurement.S1.d.zzf
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.S1$d[] r0 = (com.google.android.gms.internal.measurement.S1.d[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.zzg
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.S1$d> r1 = com.google.android.gms.internal.measurement.S1.d.class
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
            com.google.android.gms.internal.measurement.S1 r0 = new com.google.android.gms.internal.measurement.S1
            r0.<init>()
            com.google.android.gms.internal.measurement.S1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.S1> r1 = com.google.android.gms.internal.measurement.S1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public S1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.S1 A() {
            com.google.android.gms.internal.measurement.S1 r0 = com.google.android.gms.internal.measurement.S1.zzc
            return r0
    }

    public static com.google.android.gms.internal.measurement.S1 B() {
            com.google.android.gms.internal.measurement.S1 r0 = com.google.android.gms.internal.measurement.S1.zzc
            return r0
    }

    public static com.google.android.gms.internal.measurement.S1.a t() {
            com.google.android.gms.internal.measurement.S1 r0 = com.google.android.gms.internal.measurement.S1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            com.google.android.gms.internal.measurement.S1$a r0 = (com.google.android.gms.internal.measurement.S1.a) r0
            return r0
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.measurement.S1 r0, com.google.android.gms.internal.measurement.S1.b r1) {
            int r1 = r1.a()
            r0.zzg = r1
            int r1 = r0.zze
            r1 = r1 | 2
            r0.zze = r1
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.measurement.S1 r0, com.google.android.gms.internal.measurement.S1.c r1) {
            int r1 = r1.a()
            r0.zzh = r1
            int r1 = r0.zze
            r1 = r1 | 4
            r0.zze = r1
            return
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.measurement.S1 r0, com.google.android.gms.internal.measurement.S1.d r1) {
            int r1 = r1.a()
            r0.zzf = r1
            int r1 = r0.zze
            r1 = r1 | 1
            r0.zze = r1
            return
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.S1> r7 = com.google.android.gms.internal.measurement.S1.zzd
            if (r7 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.S1> r8 = com.google.android.gms.internal.measurement.S1.class
            monitor-enter(r8)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.S1> r7 = com.google.android.gms.internal.measurement.S1.zzd     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r7 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.S1.zzd = r7     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.S1 r7 = com.google.android.gms.internal.measurement.S1.zzc
            return r7
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            com.google.android.gms.internal.measurement.a2 r2 = com.google.android.gms.internal.measurement.C4562a2.f53681a
            java.lang.String r3 = "zzg"
            com.google.android.gms.internal.measurement.Y1 r4 = com.google.android.gms.internal.measurement.Y1.f53661a
            java.lang.String r5 = "zzh"
            com.google.android.gms.internal.measurement.Z1 r6 = com.google.android.gms.internal.measurement.Z1.f53667a
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            java.lang.String r8 = "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002"
            com.google.android.gms.internal.measurement.S1 r0 = com.google.android.gms.internal.measurement.S1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r8, r7)
            return r1
        L4b:
            com.google.android.gms.internal.measurement.S1$a r7 = new com.google.android.gms.internal.measurement.S1$a
            r7.<init>()
            return r7
        L51:
            com.google.android.gms.internal.measurement.S1 r7 = new com.google.android.gms.internal.measurement.S1
            r7.<init>()
            return r7
    }

    public final com.google.android.gms.internal.measurement.S1.b x() {
            r0 = this;
            int r0 = r0.zzg
            com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.e(r0)
            if (r0 != 0) goto La
            com.google.android.gms.internal.measurement.S1$b r0 = com.google.android.gms.internal.measurement.S1.b.zza
        La:
            return r0
    }

    public final com.google.android.gms.internal.measurement.S1.c y() {
            r0 = this;
            int r0 = r0.zzh
            com.google.android.gms.internal.measurement.S1$c r0 = com.google.android.gms.internal.measurement.S1.c.e(r0)
            if (r0 != 0) goto La
            com.google.android.gms.internal.measurement.S1$c r0 = com.google.android.gms.internal.measurement.S1.c.zza
        La:
            return r0
    }

    public final com.google.android.gms.internal.measurement.S1.d z() {
            r0 = this;
            int r0 = r0.zzf
            com.google.android.gms.internal.measurement.S1$d r0 = com.google.android.gms.internal.measurement.S1.d.e(r0)
            if (r0 != 0) goto La
            com.google.android.gms.internal.measurement.S1$d r0 = com.google.android.gms.internal.measurement.S1.d.zza
        La:
            return r0
    }
}
