package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z0 implements com.google.android.gms.internal.cast.Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4354a1 f53044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.Y0 f53045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f53046c;

    public Z0() {
            r2 = this;
            com.google.android.gms.internal.cast.c2 r0 = com.google.android.gms.internal.cast.C4371c2.f53093b
            r2.<init>()
            com.google.android.gms.internal.cast.a1 r1 = new com.google.android.gms.internal.cast.a1
            r1.<init>()
            r2.f53044a = r1
            r2.f53045b = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.Y0
    public final java.lang.Object a() {
            r3 = this;
            com.google.android.gms.internal.cast.Y0 r0 = r3.f53045b
            com.google.android.gms.internal.cast.B2 r1 = com.google.android.gms.internal.cast.B2.f52871b
            if (r0 == r1) goto L1f
            com.google.android.gms.internal.cast.a1 r0 = r3.f53044a
            monitor-enter(r0)
            com.google.android.gms.internal.cast.Y0 r2 = r3.f53045b     // Catch: java.lang.Throwable -> L19
            if (r2 == r1) goto L1b
            com.google.android.gms.internal.cast.Y0 r2 = r3.f53045b     // Catch: java.lang.Throwable -> L19
            java.lang.Object r2 = r2.a()     // Catch: java.lang.Throwable -> L19
            r3.f53046c = r2     // Catch: java.lang.Throwable -> L19
            r3.f53045b = r1     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return r2
        L19:
            r3 = move-exception
            goto L1d
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1f
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        L1f:
            java.lang.Object r3 = r3.f53046c
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            com.google.android.gms.internal.cast.Y0 r0 = r3.f53045b
            com.google.android.gms.internal.cast.B2 r1 = com.google.android.gms.internal.cast.B2.f52871b
            if (r0 != r1) goto L1f
            java.lang.Object r3 = r3.f53046c
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 25
            r1.<init>(r0)
            java.lang.String r0 = "<supplier that returned "
            java.lang.String r2 = ">"
            java.lang.String r0 = F9.k.c(r1, r0, r3, r2)
        L1f:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 19
            r1.<init>(r0)
            java.lang.String r0 = "Suppliers.memoize("
            java.lang.String r2 = ")"
            java.lang.String r3 = F9.k.c(r1, r0, r3, r2)
            return r3
    }
}
