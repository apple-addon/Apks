package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F6 implements com.google.android.gms.internal.cast.h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.F6 f52906a = null;

    static {
            com.google.android.gms.internal.cast.F6 r0 = new com.google.android.gms.internal.cast.F6
            r0.<init>()
            com.google.android.gms.internal.cast.F6.f52906a = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final boolean b(java.lang.Class r1) {
            r0 = this;
            java.lang.Class<com.google.android.gms.internal.cast.K6> r0 = com.google.android.gms.internal.cast.K6.class
            boolean r0 = r0.isAssignableFrom(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final com.google.android.gms.internal.cast.g7 c(java.lang.Class r3) {
            r2 = this;
            java.lang.Class<com.google.android.gms.internal.cast.K6> r2 = com.google.android.gms.internal.cast.K6.class
            boolean r0 = r2.isAssignableFrom(r3)
            if (r0 == 0) goto L2a
            java.lang.Class r2 = r3.asSubclass(r2)     // Catch: java.lang.Exception -> L19
            com.google.android.gms.internal.cast.K6 r2 = com.google.android.gms.internal.cast.K6.i(r2)     // Catch: java.lang.Exception -> L19
            r0 = 3
            r1 = 0
            java.lang.Object r2 = r2.l(r0, r1)     // Catch: java.lang.Exception -> L19
            com.google.android.gms.internal.cast.g7 r2 = (com.google.android.gms.internal.cast.g7) r2     // Catch: java.lang.Exception -> L19
            return r2
        L19:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r3 = r3.getName()
            java.lang.String r1 = "Unable to get message info for "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r2)
            throw r0
        L2a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.getName()
            java.lang.String r0 = "Unsupported message type: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
    }
}
