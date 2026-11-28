package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4617i1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4617i1, com.google.android.gms.internal.measurement.C4617i1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4617i1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4617i1> zzd;
    private int zze;
    private int zzf;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.C4645m1> zzg;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.C4624j1> zzh;
    private boolean zzi;
    private boolean zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4617i1, com.google.android.gms.internal.measurement.C4617i1.a> implements com.google.android.gms.internal.measurement.V3 {
        public a() {
                r1 = this;
                com.google.android.gms.internal.measurement.i1 r0 = com.google.android.gms.internal.measurement.C4617i1.A()
                r1.<init>(r0)
                return
        }
    }

    static {
            com.google.android.gms.internal.measurement.i1 r0 = new com.google.android.gms.internal.measurement.i1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4617i1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.i1> r1 = com.google.android.gms.internal.measurement.C4617i1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4617i1() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzg = r0
            r1.zzh = r0
            return
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.C4617i1 A() {
            com.google.android.gms.internal.measurement.i1 r0 = com.google.android.gms.internal.measurement.C4617i1.zzc
            return r0
    }

    public static void v(com.google.android.gms.internal.measurement.C4617i1 r2, int r3, com.google.android.gms.internal.measurement.C4624j1 r4) {
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.j1> r0 = r2.zzh
            boolean r1 = r0.c()
            if (r1 != 0) goto L14
            int r1 = r0.size()
            int r1 = r1 << 1
            com.google.android.gms.internal.measurement.C3 r0 = r0.l(r1)
            r2.zzh = r0
        L14:
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.j1> r2 = r2.zzh
            r2.set(r3, r4)
            return
    }

    public static void w(com.google.android.gms.internal.measurement.C4617i1 r2, int r3, com.google.android.gms.internal.measurement.C4645m1 r4) {
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.m1> r0 = r2.zzg
            boolean r1 = r0.c()
            if (r1 != 0) goto L14
            int r1 = r0.size()
            int r1 = r1 << 1
            com.google.android.gms.internal.measurement.C3 r0 = r0.l(r1)
            r2.zzg = r0
        L14:
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.m1> r2 = r2.zzg
            r2.set(r3, r4)
            return
    }

    public final java.util.List<com.google.android.gms.internal.measurement.C4624j1> B() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.j1> r0 = r0.zzh
            return r0
    }

    public final java.util.List<com.google.android.gms.internal.measurement.C4645m1> C() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.m1> r0 = r0.zzg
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
    public final java.lang.Object l(int r9) {
            r8 = this;
            int[] r8 = com.google.android.gms.internal.measurement.C4610h1.f53767a
            r0 = 1
            int r9 = r9 - r0
            r8 = r8[r9]
            switch(r8) {
                case 1: goto L53;
                case 2: goto L4d;
                case 3: goto L2f;
                case 4: goto L2c;
                case 5: goto L10;
                case 6: goto Lb;
                default: goto L9;
            }
        L9:
            r8 = 0
            throw r8
        Lb:
            java.lang.Byte r8 = java.lang.Byte.valueOf(r0)
            return r8
        L10:
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.i1> r8 = com.google.android.gms.internal.measurement.C4617i1.zzd
            if (r8 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.i1> r9 = com.google.android.gms.internal.measurement.C4617i1.class
            monitor-enter(r9)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.i1> r8 = com.google.android.gms.internal.measurement.C4617i1.zzd     // Catch: java.lang.Throwable -> L24
            if (r8 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r8 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4617i1.zzd = r8     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            r8 = r0
            goto L29
        L27:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L24
            return r8
        L29:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L24
            throw r8
        L2b:
            return r8
        L2c:
            com.google.android.gms.internal.measurement.i1 r8 = com.google.android.gms.internal.measurement.C4617i1.zzc
            return r8
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            java.lang.String r2 = "zzg"
            java.lang.Class<com.google.android.gms.internal.measurement.m1> r3 = com.google.android.gms.internal.measurement.C4645m1.class
            java.lang.String r4 = "zzh"
            java.lang.Class<com.google.android.gms.internal.measurement.j1> r5 = com.google.android.gms.internal.measurement.C4624j1.class
            java.lang.String r6 = "zzi"
            java.lang.String r7 = "zzj"
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            java.lang.String r9 = "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002"
            com.google.android.gms.internal.measurement.i1 r0 = com.google.android.gms.internal.measurement.C4617i1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r9, r8)
            return r1
        L4d:
            com.google.android.gms.internal.measurement.i1$a r8 = new com.google.android.gms.internal.measurement.i1$a
            r8.<init>()
            return r8
        L53:
            com.google.android.gms.internal.measurement.i1 r8 = new com.google.android.gms.internal.measurement.i1
            r8.<init>()
            return r8
    }

    public final int t() {
            r0 = this;
            int r0 = r0.zzf
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4624j1 u(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.j1> r0 = r0.zzh
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.j1 r0 = (com.google.android.gms.internal.measurement.C4624j1) r0
            return r0
    }

    public final int x() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.j1> r0 = r0.zzh
            int r0 = r0.size()
            return r0
    }

    public final com.google.android.gms.internal.measurement.C4645m1 y(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.m1> r0 = r0.zzg
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.m1 r0 = (com.google.android.gms.internal.measurement.C4645m1) r0
            return r0
    }

    public final int z() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.m1> r0 = r0.zzg
            int r0 = r0.size()
            return r0
    }
}
