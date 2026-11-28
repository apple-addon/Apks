package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.P1, com.google.android.gms.internal.measurement.P1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.P1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.P1> zzd;
    private int zze;
    private int zzf;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.K1> zzg;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.P1, com.google.android.gms.internal.measurement.P1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.google.android.gms.internal.measurement.P1.b> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
        private static final com.google.android.gms.internal.measurement.P1.b zza = null;
        private static final com.google.android.gms.internal.measurement.P1.b zzb = null;
        private static final /* synthetic */ com.google.android.gms.internal.measurement.P1.b[] zzc = null;
        private final int zzd;

        static {
                com.google.android.gms.internal.measurement.P1$b r0 = new com.google.android.gms.internal.measurement.P1$b
                java.lang.String r1 = "RADS"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.google.android.gms.internal.measurement.P1.b.zza = r0
                com.google.android.gms.internal.measurement.P1$b r1 = new com.google.android.gms.internal.measurement.P1$b
                java.lang.String r2 = "PROVISIONING"
                r4 = 2
                r1.<init>(r2, r3, r4)
                com.google.android.gms.internal.measurement.P1.b.zzb = r1
                com.google.android.gms.internal.measurement.P1$b[] r0 = new com.google.android.gms.internal.measurement.P1.b[]{r0, r1}
                com.google.android.gms.internal.measurement.P1.b.zzc = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzd = r3
                return
        }

        public static com.google.android.gms.internal.measurement.P1.b a(int r1) {
                r0 = 1
                if (r1 == r0) goto Lb
                r0 = 2
                if (r1 == r0) goto L8
                r1 = 0
                return r1
            L8:
                com.google.android.gms.internal.measurement.P1$b r1 = com.google.android.gms.internal.measurement.P1.b.zzb
                return r1
            Lb:
                com.google.android.gms.internal.measurement.P1$b r1 = com.google.android.gms.internal.measurement.P1.b.zza
                return r1
        }

        public static com.google.android.gms.internal.measurement.P1.b[] values() {
                com.google.android.gms.internal.measurement.P1$b[] r0 = com.google.android.gms.internal.measurement.P1.b.zzc
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.P1$b[] r0 = (com.google.android.gms.internal.measurement.P1.b[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "<"
                r0.<init>(r1)
                java.lang.Class<com.google.android.gms.internal.measurement.P1$b> r1 = com.google.android.gms.internal.measurement.P1.b.class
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
            com.google.android.gms.internal.measurement.P1 r0 = new com.google.android.gms.internal.measurement.P1
            r0.<init>()
            com.google.android.gms.internal.measurement.P1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.P1> r1 = com.google.android.gms.internal.measurement.P1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public P1() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.zzf = r0
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzg = r0
            return
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.P1 t() {
            com.google.android.gms.internal.measurement.P1 r0 = com.google.android.gms.internal.measurement.P1.zzc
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
                case 1: goto L50;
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.P1> r3 = com.google.android.gms.internal.measurement.P1.zzd
            if (r3 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.P1> r4 = com.google.android.gms.internal.measurement.P1.class
            monitor-enter(r4)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.P1> r3 = com.google.android.gms.internal.measurement.P1.zzd     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r3 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.P1.zzd = r3     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.P1 r3 = com.google.android.gms.internal.measurement.P1.zzc
            return r3
        L2e:
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzf"
            com.google.android.gms.internal.measurement.X1 r0 = com.google.android.gms.internal.measurement.X1.f53651a
            java.lang.String r1 = "zzg"
            java.lang.Class<com.google.android.gms.internal.measurement.K1> r2 = com.google.android.gms.internal.measurement.K1.class
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0, r1, r2}
            java.lang.String r4 = "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b"
            com.google.android.gms.internal.measurement.P1 r0 = com.google.android.gms.internal.measurement.P1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r4, r3)
            return r1
        L46:
            com.google.android.gms.internal.measurement.P1$a r3 = new com.google.android.gms.internal.measurement.P1$a
            com.google.android.gms.internal.measurement.P1 r4 = t()
            r3.<init>(r4)
            return r3
        L50:
            com.google.android.gms.internal.measurement.P1 r3 = new com.google.android.gms.internal.measurement.P1
            r3.<init>()
            return r3
    }
}
