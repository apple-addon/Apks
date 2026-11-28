package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4569b2 extends com.google.android.gms.internal.measurement.AbstractC4695t3<com.google.android.gms.internal.measurement.C4569b2, com.google.android.gms.internal.measurement.C4569b2.a> implements com.google.android.gms.internal.measurement.V3 {
    private static final com.google.android.gms.internal.measurement.C4569b2 zzc = null;
    private static volatile com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.C4569b2> zzd;
    private com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.C4576c2> zze;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<com.google.android.gms.internal.measurement.C4569b2, com.google.android.gms.internal.measurement.C4569b2.a> implements com.google.android.gms.internal.measurement.V3 {
    }

    static {
            com.google.android.gms.internal.measurement.b2 r0 = new com.google.android.gms.internal.measurement.b2
            r0.<init>()
            com.google.android.gms.internal.measurement.C4569b2.zzc = r0
            java.lang.Class<com.google.android.gms.internal.measurement.b2> r1 = com.google.android.gms.internal.measurement.C4569b2.class
            com.google.android.gms.internal.measurement.AbstractC4695t3.n(r1, r0)
            return
    }

    public C4569b2() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.c4<java.lang.Object> r0 = com.google.android.gms.internal.measurement.C4578c4.f53702e
            r1.zze = r0
            return
    }

    public static com.google.android.gms.internal.measurement.C4569b2 u() {
            com.google.android.gms.internal.measurement.b2 r0 = com.google.android.gms.internal.measurement.C4569b2.zzc
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4695t3
    public final java.lang.Object l(int r3) {
            r2 = this;
            int[] r2 = com.google.android.gms.internal.measurement.C4597f2.f53739a
            r0 = 1
            int r3 = r3 - r0
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L48;
                case 2: goto L40;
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
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.b2> r2 = com.google.android.gms.internal.measurement.C4569b2.zzd
            if (r2 != 0) goto L2a
            java.lang.Class<com.google.android.gms.internal.measurement.b2> r3 = com.google.android.gms.internal.measurement.C4569b2.class
            monitor-enter(r3)
            com.google.android.gms.internal.measurement.Z3<com.google.android.gms.internal.measurement.b2> r2 = com.google.android.gms.internal.measurement.C4569b2.zzd     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            com.google.android.gms.internal.measurement.t3$a r2 = new com.google.android.gms.internal.measurement.t3$a     // Catch: java.lang.Throwable -> L24
            r0 = 5
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.C4569b2.zzd = r2     // Catch: java.lang.Throwable -> L24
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
            com.google.android.gms.internal.measurement.b2 r2 = com.google.android.gms.internal.measurement.C4569b2.zzc
            return r2
        L2e:
            java.lang.String r2 = "zze"
            java.lang.Class<com.google.android.gms.internal.measurement.c2> r3 = com.google.android.gms.internal.measurement.C4576c2.class
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b"
            com.google.android.gms.internal.measurement.b2 r0 = com.google.android.gms.internal.measurement.C4569b2.zzc
            com.google.android.gms.internal.measurement.e4 r1 = new com.google.android.gms.internal.measurement.e4
            r1.<init>(r0, r3, r2)
            return r1
        L40:
            com.google.android.gms.internal.measurement.b2$a r2 = new com.google.android.gms.internal.measurement.b2$a
            com.google.android.gms.internal.measurement.b2 r3 = com.google.android.gms.internal.measurement.C4569b2.zzc
            r2.<init>(r3)
            return r2
        L48:
            com.google.android.gms.internal.measurement.b2 r2 = new com.google.android.gms.internal.measurement.b2
            r2.<init>()
            return r2
    }

    public final int t() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.c2> r0 = r0.zze
            int r0 = r0.size()
            return r0
    }

    public final java.util.List<com.google.android.gms.internal.measurement.C4576c2> v() {
            r0 = this;
            com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.c2> r0 = r0.zze
            return r0
    }
}
