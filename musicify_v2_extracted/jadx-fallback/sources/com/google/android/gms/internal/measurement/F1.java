package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.F1, com.google.android.gms.internal.measurement.F1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.F1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.F1> zzd;
    private int zze;
    private java.lang.String zzf;
    private java.lang.String zzg;
    private java.lang.String zzh;
    private java.lang.String zzi;
    private java.lang.String zzj;
    private java.lang.String zzk;
    private java.lang.String zzl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.F1, com.google.android.gms.internal.measurement.F1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    static {
            com.google.android.gms.internal.measurement.F1 r0 = new com.google.android.gms.internal.measurement.F1
            r0.<init>()
            com.google.android.gms.internal.measurement.F1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.F1> r1 = com.google.android.gms.internal.measurement.F1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public F1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzf = r0
            r1.zzg = r0
            r1.zzh = r0
            r1.zzi = r0
            r1.zzj = r0
            r1.zzk = r0
            r1.zzl = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r9) {
            r8 = this;
            int[] r8 = com.google.android.gms.internal.measurement.D1.f53423a
            r0 = 1
            int r9 = r9 - r0
            r8 = r8[r9]
            switch(r8) {
                case 1: goto L55;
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.F1> r8 = com.google.android.gms.internal.measurement.F1.zzd
            if (r8 != 0) goto L2b
            java.lang.Class<com.google.android.gms.internal.measurement.F1> r9 = com.google.android.gms.internal.measurement.F1.class
            monitor-enter(r9)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.F1> r8 = com.google.android.gms.internal.measurement.F1.zzd     // Catch: java.lang.Throwable -> L24
            if (r8 != 0) goto L27
            com.google.android.gms.internal.measurement.t3$a r8 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.F1.zzd = r8     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.F1 r8 = com.google.android.gms.internal.measurement.F1.zzc
            return r8
        L2f:
            java.lang.String r0 = "zze"
            java.lang.String r1 = "zzf"
            java.lang.String r2 = "zzg"
            java.lang.String r3 = "zzh"
            java.lang.String r4 = "zzi"
            java.lang.String r5 = "zzj"
            java.lang.String r6 = "zzk"
            java.lang.String r7 = "zzl"
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            java.lang.String r9 = "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006"
            com.google.android.gms.internal.measurement.F1 r0 = com.google.android.gms.internal.measurement.F1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r9, r8)
            return r1
        L4d:
            com.google.android.gms.internal.measurement.F1$a r8 = new com.google.android.gms.internal.measurement.F1$a
            com.google.android.gms.internal.measurement.F1 r9 = com.google.android.gms.internal.measurement.F1.zzc
            r8.<init>(r9)
            return r8
        L55:
            com.google.android.gms.internal.measurement.F1 r8 = new com.google.android.gms.internal.measurement.F1
            r8.<init>()
            return r8
    }
}
