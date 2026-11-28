package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4702u3 implements com.google.android.gms.internal.measurement.R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4702u3 f53892a = null;

    static {
            com.google.android.gms.internal.measurement.u3 r0 = new com.google.android.gms.internal.measurement.u3
            r0.<init>()
            com.google.android.gms.internal.measurement.C4702u3.f53892a = r0
            return
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public final boolean b(java.lang.Class<?> r1) {
            r0 = this;
            java.lang.Class<com.google.android.gms.internal.measurement.t3> r0 = com.google.android.gms.internal.measurement.AbstractC4695t3.class
            boolean r0 = r0.isAssignableFrom(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public final com.google.android.gms.internal.measurement.S3 c(java.lang.Class<?> r3) {
            r2 = this;
            java.lang.Class<com.google.android.gms.internal.measurement.t3> r2 = com.google.android.gms.internal.measurement.AbstractC4695t3.class
            boolean r0 = r2.isAssignableFrom(r3)
            if (r0 == 0) goto L29
            java.lang.Class r2 = r3.asSubclass(r2)     // Catch: java.lang.Exception -> L18
            com.google.android.gms.internal.measurement.t3 r2 = com.google.android.gms.internal.measurement.AbstractC4695t3.k(r2)     // Catch: java.lang.Exception -> L18
            r0 = 3
            java.lang.Object r2 = r2.l(r0)     // Catch: java.lang.Exception -> L18
            com.google.android.gms.internal.measurement.S3 r2 = (com.google.android.gms.internal.measurement.S3) r2     // Catch: java.lang.Exception -> L18
            return r2
        L18:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = "Unable to get message info for "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r2)
            throw r0
        L29:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.getName()
            java.lang.String r0 = "Unsupported message type: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
    }
}
