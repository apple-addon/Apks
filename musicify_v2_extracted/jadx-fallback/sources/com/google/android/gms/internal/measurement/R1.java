package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.R1, com.google.android.gms.internal.measurement.R1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.R1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.R1> zzd;
    private int zze;
    private int zzf;
    private com.google.android.gms.internal.measurement.InterfaceC4737z3 zzg;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.R1, com.google.android.gms.internal.measurement.R1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.R1 r0 = com.google.android.gms.internal.measurement.R1.z()
                r1.<init>(r0)
                return
        }
    }

    static {
            com.google.android.gms.internal.measurement.R1 r0 = new com.google.android.gms.internal.measurement.R1
            r0.<init>()
            com.google.android.gms.internal.measurement.R1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.R1> r1 = com.google.android.gms.internal.measurement.R1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public R1() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.L3 r0 = com.google.android.gms.internal.measurement.L3.f53548e
            r1.zzg = r0
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.measurement.R1 r1, int r2) {
            int r0 = r1.zze
            r0 = r0 | 1
            r1.zze = r0
            r1.zzf = r2
            return
    }

    public static void w(com.google.android.gms.internal.measurement.R1 r2, java.util.List r3) {
            com.google.android.gms.internal.measurement.z3 r0 = r2.zzg
            r1 = r0
            com.google.android.gms.internal.measurement.S2 r1 = (com.google.android.gms.internal.measurement.S2) r1
            boolean r1 = r1.f53597a
            if (r1 != 0) goto L17
            int r1 = r0.size()
            int r1 = r1 << 1
            com.google.android.gms.internal.measurement.L3 r0 = (com.google.android.gms.internal.measurement.L3) r0
            com.google.android.gms.internal.measurement.L3 r0 = r0.f(r1)
            r2.zzg = r0
        L17:
            com.google.android.gms.internal.measurement.z3 r2 = r2.zzg
            com.google.android.gms.internal.measurement.Q2.g(r3, r2)
            return
    }

    public static com.google.android.gms.internal.measurement.R1.a y() {
            com.google.android.gms.internal.measurement.R1 r0 = com.google.android.gms.internal.measurement.R1.zzc
            com.google.android.gms.internal.measurement.t3$b r0 = r0.o()
            com.google.android.gms.internal.measurement.R1$a r0 = (com.google.android.gms.internal.measurement.R1.a) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.R1 z() {
            com.google.android.gms.internal.measurement.R1 r0 = com.google.android.gms.internal.measurement.R1.zzc
            return r0
    }

    public final java.util.List<java.lang.Long> A() {
            r0 = this;
            com.google.android.gms.internal.measurement.z3 r0 = r0.zzg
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
    public final java.lang.Object l(int r3) {
            r2 = this;
            int[] r2 = com.google.android.gms.internal.measurement.D1.f53423a
            r0 = 1
            int r3 = r3 - r0
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L48;
                case 2: goto L42;
                case 3: goto L2e;
                case 4: goto L2b;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r2 = 0
            throw r2
        Lb:
            java.lang.Byte r2 = java.lang.Byte.valueOf(r0)
            return r2
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.R1> r2 = com.google.android.gms.internal.measurement.R1.zzd
            if (r2 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.R1> r3 = com.google.android.gms.internal.measurement.R1.class
            monitor-enter(r3)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.R1> r2 = com.google.android.gms.internal.measurement.R1.zzd     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r2 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.R1.zzd = r2     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r2 = move-exception
            goto L28
        L26:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            return r2
        L28:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r2
        L2a:
            return r2
        L2b:
            com.google.android.gms.internal.measurement.R1 r2 = com.google.android.gms.internal.measurement.R1.zzc
            return r2
        L2e:
            java.lang.String r2 = "zze"
            java.lang.String r3 = "zzf"
            java.lang.String r0 = "zzg"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014"
            com.google.android.gms.internal.measurement.R1 r0 = com.google.android.gms.internal.measurement.R1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r3, r2)
            return r1
        L42:
            com.google.android.gms.internal.measurement.R1$a r2 = new com.google.android.gms.internal.measurement.R1$a
            r2.<init>()
            return r2
        L48:
            com.google.android.gms.internal.measurement.R1 r2 = new com.google.android.gms.internal.measurement.R1
            r2.<init>()
            return r2
    }

    public final int t() {
            r0 = this;
            com.google.android.gms.internal.measurement.z3 r0 = r0.zzg
            int r0 = r0.size()
            return r0
    }

    public final long u(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.z3 r0 = r0.zzg
            com.google.android.gms.internal.measurement.L3 r0 = (com.google.android.gms.internal.measurement.L3) r0
            long r0 = r0.e(r1)
            return r0
    }

    public final int x() {
            r0 = this;
            int r0 = r0.zzf
            return r0
    }
}
