package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.C1093a<java.lang.String, android.net.Uri> f53424a = null;

    static {
            F.a r0 = new F.a
            r0.<init>()
            com.google.android.gms.internal.measurement.D2.f53424a = r0
            return
    }

    public static synchronized android.net.Uri a(java.lang.String r5) {
            java.lang.Class<com.google.android.gms.internal.measurement.D2> r0 = com.google.android.gms.internal.measurement.D2.class
            monitor-enter(r0)
            F.a<java.lang.String, android.net.Uri> r1 = com.google.android.gms.internal.measurement.D2.f53424a     // Catch: java.lang.Throwable -> L27
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L27
            android.net.Uri r2 = (android.net.Uri) r2     // Catch: java.lang.Throwable -> L27
            if (r2 != 0) goto L29
            java.lang.String r2 = android.net.Uri.encode(r5)     // Catch: java.lang.Throwable -> L27
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L27
            java.lang.String r4 = "content://com.google.android.gms.phenotype/"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L27
            r3.append(r2)     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L27
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L27
            r1.put(r5, r2)     // Catch: java.lang.Throwable -> L27
            goto L29
        L27:
            r5 = move-exception
            goto L2b
        L29:
            monitor-exit(r0)
            return r2
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r5
    }
}
