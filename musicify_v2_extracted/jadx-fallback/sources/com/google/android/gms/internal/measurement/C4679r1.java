package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4679r1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4679r1, com.google.android.gms.internal.measurement.C4679r1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4679r1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4679r1> zzd;
    private int zze;
    private java.lang.String zzf;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.C4714w1> zzg;
    private boolean zzh;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4679r1, com.google.android.gms.internal.measurement.C4679r1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    static {
            com.google.android.gms.internal.measurement.r1 r0 = new com.google.android.gms.internal.measurement.r1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4679r1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.r1> r1 = com.google.android.gms.internal.measurement.C4679r1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4679r1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzf = r0
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zzg = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r4) {
            r3 = this;
            int[] r3 = com.google.android.gms.internal.measurement.A1.f53386a
            r0 = 1
            int r4 = r4 - r0
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L4e;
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.r1> r3 = com.google.android.gms.internal.measurement.C4679r1.zzd
            if (r3 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.r1> r4 = com.google.android.gms.internal.measurement.C4679r1.class
            monitor-enter(r4)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.r1> r3 = com.google.android.gms.internal.measurement.C4679r1.zzd     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r3 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4679r1.zzd = r3     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.r1 r3 = com.google.android.gms.internal.measurement.C4679r1.zzc
            return r3
        L2e:
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzf"
            java.lang.String r0 = "zzg"
            java.lang.Class<com.google.android.gms.internal.measurement.w1> r1 = com.google.android.gms.internal.measurement.C4714w1.class
            java.lang.String r2 = "zzh"
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0, r1, r2}
            java.lang.String r4 = "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001"
            com.google.android.gms.internal.measurement.r1 r0 = com.google.android.gms.internal.measurement.C4679r1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r4, r3)
            return r1
        L46:
            com.google.android.gms.internal.measurement.r1$a r3 = new com.google.android.gms.internal.measurement.r1$a
            com.google.android.gms.internal.measurement.r1 r4 = com.google.android.gms.internal.measurement.C4679r1.zzc
            r3.<init>(r4)
            return r3
        L4e:
            com.google.android.gms.internal.measurement.r1 r3 = new com.google.android.gms.internal.measurement.r1
            r3.<init>()
            return r3
    }

    public final java.lang.String t() {
            r0 = this;
            java.lang.String r0 = r0.zzf
            return r0
    }
}
