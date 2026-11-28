package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.N1, com.google.android.gms.internal.measurement.N1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.N1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.N1> zzd;
    private int zze;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> zzf;
    private java.lang.String zzg;
    private java.lang.String zzh;
    private int zzi;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.N1, com.google.android.gms.internal.measurement.N1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.N1 r0 = com.google.android.gms.internal.measurement.N1.D()
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.google.android.gms.internal.measurement.N1.b> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        private static final com.google.android.gms.internal.measurement.N1.b zza = null;
        private static final com.google.android.gms.internal.measurement.N1.b zzb = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.N1.b[] zzc = null;
        private final int zzd;

        static {
                com.google.android.gms.internal.measurement.N1$b r0 = new com.google.android.gms.internal.measurement.N1$b
                java.lang.String r1 = "SDK"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.google.android.gms.internal.measurement.N1.b.zza = r0
                com.google.android.gms.internal.measurement.N1$b r1 = new com.google.android.gms.internal.measurement.N1$b
                java.lang.String r2 = "SGTM"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.google.android.gms.internal.measurement.N1.b.zzb = r1
                com.google.android.gms.internal.measurement.N1$b[] r0 = new com.google.android.gms.internal.measurement.N1.b[]{r0, r1}
                com.google.android.gms.internal.measurement.N1.b.zzc = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzd = r3
                return
        }

        public static com.google.android.gms.internal.measurement.N1.b a(int r1) {
                if (r1 == 0) goto La
                r0 = 1
                if (r1 == r0) goto L7
                r1 = 0
                return r1
            L7:
                com.google.android.gms.internal.measurement.N1$b r1 = com.google.android.gms.internal.measurement.N1.b.zzb
                return r1
            La:
                com.google.android.gms.internal.measurement.N1$b r1 = com.google.android.gms.internal.measurement.N1.b.zza
                return r1
        }

        public static com.google.android.gms.internal.measurement.N1.b[] values() {
                com.google.android.gms.internal.measurement.N1$b[] r0 = com.google.android.gms.internal.measurement.N1.b.zzc
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.N1$b[] r0 = (com.google.android.gms.internal.measurement.N1.b[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.N1$b> r1 = com.google.android.gms.internal.measurement.N1.b.class
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                r1 = 64
                r0.append(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " number="
                r0.append(r1)
                int r1 = r2.zzd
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
            com.google.android.gms.internal.measurement.N1 r0 = new com.google.android.gms.internal.measurement.N1
            r0.<init>()
            com.google.android.gms.internal.measurement.N1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.N1> r1 = com.google.android.gms.internal.measurement.N1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public N1() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzf = r0
            java.lang.String r0 = ""
            r1.zzg = r0
            r1.zzh = r0
            return
    }

    public static void A(com.google.android.gms.internal.measurement.N1 r1) {
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzf = r0
            return
    }

    public static /* synthetic */ void B(com.google.android.gms.internal.measurement.N1 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zze
            r0 = r0 | 2
            r1.zze = r0
            r1.zzh = r2
            return
    }

    public static com.google.android.gms.internal.measurement.N1.a C() {
            com.google.android.gms.internal.measurement.N1 r0 = com.google.android.gms.internal.measurement.N1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            com.google.android.gms.internal.measurement.N1$a r0 = (com.google.android.gms.internal.measurement.N1.a) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.N1 D() {
            com.google.android.gms.internal.measurement.N1 r0 = com.google.android.gms.internal.measurement.N1.zzc
            return r0
    }

    public static com.google.android.gms.internal.measurement.N1.a u(com.google.android.gms.internal.measurement.N1 r1) {
            com.google.android.gms.internal.measurement.N1 r0 = com.google.android.gms.internal.measurement.N1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            r0.h(r1)
            com.google.android.gms.internal.measurement.N1$a r0 = (com.google.android.gms.internal.measurement.N1.a) r0
            return r0
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.measurement.N1 r0, int r1, com.google.android.gms.internal.measurement.O1 r2) {
            r0.J()
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r0.zzf
            r0.set(r1, r2)
            return
    }

    public static /* synthetic */ void x(com.google.android.gms.internal.measurement.N1 r0, com.google.android.gms.internal.measurement.O1 r1) {
            r0.J()
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r0.zzf
            r0.add(r1)
            return
    }

    public static /* synthetic */ void y(com.google.android.gms.internal.measurement.N1 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zze
            r0 = r0 | 1
            r1.zze = r0
            r1.zzg = r2
            return
    }

    public static /* synthetic */ void z(com.google.android.gms.internal.measurement.N1 r0, java.util.ArrayList r1) {
            r0.J()
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r0.zzf
            com.google.android.gms.internal.measurement.Q2.g(r1, r0)
            return
    }

    public final java.lang.String E() {
            r0 = this;
            java.lang.String r0 = r0.zzg
            return r0
    }

    public final java.lang.String F() {
            r0 = this;
            java.lang.String r0 = r0.zzh
            return r0
    }

    public final java.util.List<com.google.android.gms.internal.measurement.O1> G() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r0.zzf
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
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final void J() {
            r2 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r2.zzf
            boolean r1 = r0.c()
            if (r1 != 0) goto L14
            int r1 = r0.size()
            int r1 = r1 << 1
            com.google.android.gms.internal.measurement.C3 r0 = r0.l(r1)
            r2.zzf = r0
        L14:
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.N1> r7 = com.google.android.gms.internal.measurement.N1.zzd
            if (r7 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.N1> r8 = com.google.android.gms.internal.measurement.N1.class
            monitor-enter(r8)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.N1> r7 = com.google.android.gms.internal.measurement.N1.zzd     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r7 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.N1.zzd = r7     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.N1 r7 = com.google.android.gms.internal.measurement.N1.zzc
            return r7
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            java.lang.Class<com.google.android.gms.internal.measurement.O1> r2 = com.google.android.gms.internal.measurement.O1.class
            java.lang.String r3 = "zzg"
            java.lang.String r4 = "zzh"
            java.lang.String r5 = "zzi"
            com.google.android.gms.internal.measurement.W1 r6 = com.google.android.gms.internal.measurement.W1.f53629a
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            java.lang.String r8 = "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002"
            com.google.android.gms.internal.measurement.N1 r0 = com.google.android.gms.internal.measurement.N1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r8, r7)
            return r1
        L4b:
            com.google.android.gms.internal.measurement.N1$a r7 = new com.google.android.gms.internal.measurement.N1$a
            r7.<init>()
            return r7
        L51:
            com.google.android.gms.internal.measurement.N1 r7 = new com.google.android.gms.internal.measurement.N1
            r7.<init>()
            return r7
    }

    public final int t() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r0.zzf
            int r0 = r0.size()
            return r0
    }

    public final com.google.android.gms.internal.measurement.O1 v(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.O1> r0 = r0.zzf
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            return r0
    }
}
