package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4728y1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4728y1, com.google.android.gms.internal.measurement.C4728y1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4728y1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4728y1> zzd;
    private int zze;
    private java.lang.String zzf;
    private java.lang.String zzg;
    private java.lang.String zzh;
    private int zzi;
    private java.lang.String zzj;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4728y1, com.google.android.gms.internal.measurement.C4728y1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    static {
            com.google.android.gms.internal.measurement.y1 r0 = new com.google.android.gms.internal.measurement.y1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4728y1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.y1> r1 = com.google.android.gms.internal.measurement.C4728y1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4728y1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzf = r0
            r1.zzg = r0
            r1.zzh = r0
            r1.zzj = r0
            return
    }

    public static com.google.android.gms.internal.measurement.C4728y1 u() {
            com.google.android.gms.internal.measurement.y1 r0 = com.google.android.gms.internal.measurement.C4728y1.zzc
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r7) {
            r6 = this;
            int[] r6 = com.google.android.gms.internal.measurement.A1.f53386a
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.y1> r6 = com.google.android.gms.internal.measurement.C4728y1.zzd
            if (r6 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.y1> r7 = com.google.android.gms.internal.measurement.C4728y1.class
            monitor-enter(r7)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.y1> r6 = com.google.android.gms.internal.measurement.C4728y1.zzd     // Catch: java.lang.Throwable -> L24
            if (r6 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r6 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4728y1.zzd = r6     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.y1 r6 = com.google.android.gms.internal.measurement.C4728y1.zzc
            return r6
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            java.lang.String r2 = "zzg"
            java.lang.String r3 = "zzh"
            java.lang.String r4 = "zzi"
            java.lang.String r5 = "zzj"
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            java.lang.String r7 = "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004"
            com.google.android.gms.internal.measurement.y1 r0 = com.google.android.gms.internal.measurement.C4728y1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r7, r6)
            return r1
        L49:
            com.google.android.gms.internal.measurement.y1$a r6 = new com.google.android.gms.internal.measurement.y1$a
            com.google.android.gms.internal.measurement.y1 r7 = com.google.android.gms.internal.measurement.C4728y1.zzc
            r6.<init>(r7)
            return r6
        L51:
            com.google.android.gms.internal.measurement.y1 r6 = new com.google.android.gms.internal.measurement.y1
            r6.<init>()
            return r6
    }

    public final int t() {
            r0 = this;
            int r0 = r0.zzi
            return r0
    }

    public final java.lang.String v() {
            r0 = this;
            java.lang.String r0 = r0.zzg
            return r0
    }

    public final java.lang.String w() {
            r0 = this;
            java.lang.String r0 = r0.zzj
            return r0
    }

    public final java.lang.String x() {
            r0 = this;
            java.lang.String r0 = r0.zzf
            return r0
    }
}
