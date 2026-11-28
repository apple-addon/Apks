package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4721x1 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4721x1, com.google.android.gms.internal.measurement.C4721x1.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4721x1 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4721x1> zzd;
    private int zze;
    private java.lang.String zzf;
    private java.lang.String zzg;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4721x1, com.google.android.gms.internal.measurement.C4721x1.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    static {
            com.google.android.gms.internal.measurement.x1 r0 = new com.google.android.gms.internal.measurement.x1
            r0.<init>()
            com.google.android.gms.internal.measurement.C4721x1.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.x1> r1 = com.google.android.gms.internal.measurement.C4721x1.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4721x1() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzf = r0
            r1.zzg = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r3) {
            r2 = this;
            int[] r2 = com.google.android.gms.internal.measurement.A1.f53386a
            r0 = 1
            int r3 = r3 - r0
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L4a;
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.x1> r2 = com.google.android.gms.internal.measurement.C4721x1.zzd
            if (r2 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.x1> r3 = com.google.android.gms.internal.measurement.C4721x1.class
            monitor-enter(r3)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.x1> r2 = com.google.android.gms.internal.measurement.C4721x1.zzd     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r2 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4721x1.zzd = r2     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.x1 r2 = com.google.android.gms.internal.measurement.C4721x1.zzc
            return r2
        L2e:
            java.lang.String r2 = "zze"
            java.lang.String r3 = "zzf"
            java.lang.String r0 = "zzg"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001"
            com.google.android.gms.internal.measurement.x1 r0 = com.google.android.gms.internal.measurement.C4721x1.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r3, r2)
            return r1
        L42:
            com.google.android.gms.internal.measurement.x1$a r2 = new com.google.android.gms.internal.measurement.x1$a
            com.google.android.gms.internal.measurement.x1 r3 = com.google.android.gms.internal.measurement.C4721x1.zzc
            r2.<init>(r3)
            return r2
        L4a:
            com.google.android.gms.internal.measurement.x1 r2 = new com.google.android.gms.internal.measurement.x1
            r2.<init>()
            return r2
    }

    public final java.lang.String t() {
            r0 = this;
            java.lang.String r0 = r0.zzf
            return r0
    }

    public final java.lang.String u() {
            r0 = this;
            java.lang.String r0 = r0.zzg
            return r0
    }
}
