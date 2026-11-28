package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.google.android.gms.internal.measurement.T3 f53464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.gms.internal.measurement.X2 f53465b;

    public J3() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int a() {
            r1 = this;
            com.google.android.gms.internal.measurement.X2 r0 = r1.f53465b
            if (r0 == 0) goto Lb
            com.google.android.gms.internal.measurement.X2 r1 = r1.f53465b
            int r1 = r1.r()
            return r1
        Lb:
            com.google.android.gms.internal.measurement.T3 r0 = r1.f53464a
            if (r0 == 0) goto L16
            com.google.android.gms.internal.measurement.T3 r1 = r1.f53464a
            int r1 = r1.c()
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final com.google.android.gms.internal.measurement.X2 b() {
            r1 = this;
            com.google.android.gms.internal.measurement.X2 r0 = r1.f53465b
            if (r0 == 0) goto L7
            com.google.android.gms.internal.measurement.X2 r1 = r1.f53465b
            return r1
        L7:
            monitor-enter(r1)
            com.google.android.gms.internal.measurement.X2 r0 = r1.f53465b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            com.google.android.gms.internal.measurement.X2 r0 = r1.f53465b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L10:
            r0 = move-exception
            goto L27
        L12:
            com.google.android.gms.internal.measurement.T3 r0 = r1.f53464a     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L1b
            com.google.android.gms.internal.measurement.c3 r0 = com.google.android.gms.internal.measurement.X2.f53652b     // Catch: java.lang.Throwable -> L10
            r1.f53465b = r0     // Catch: java.lang.Throwable -> L10
            goto L23
        L1b:
            com.google.android.gms.internal.measurement.T3 r0 = r1.f53464a     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.internal.measurement.c3 r0 = r0.e()     // Catch: java.lang.Throwable -> L10
            r1.f53465b = r0     // Catch: java.lang.Throwable -> L10
        L23:
            com.google.android.gms.internal.measurement.X2 r0 = r1.f53465b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public final com.google.android.gms.internal.measurement.T3 c(com.google.android.gms.internal.measurement.T3 r2) {
            r1 = this;
            com.google.android.gms.internal.measurement.T3 r0 = r1.f53464a
            if (r0 != 0) goto L1e
            monitor-enter(r1)
            com.google.android.gms.internal.measurement.T3 r0 = r1.f53464a     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            goto L1e
        Lb:
            r2 = move-exception
            goto L1c
        Ld:
            r1.f53464a = r2     // Catch: java.lang.Throwable -> Lb com.google.android.gms.internal.measurement.B3 -> L14
            com.google.android.gms.internal.measurement.c3 r0 = com.google.android.gms.internal.measurement.X2.f53652b     // Catch: java.lang.Throwable -> Lb com.google.android.gms.internal.measurement.B3 -> L14
            r1.f53465b = r0     // Catch: java.lang.Throwable -> Lb com.google.android.gms.internal.measurement.B3 -> L14
            goto L1a
        L14:
            r1.f53464a = r2     // Catch: java.lang.Throwable -> Lb
            com.google.android.gms.internal.measurement.c3 r2 = com.google.android.gms.internal.measurement.X2.f53652b     // Catch: java.lang.Throwable -> Lb
            r1.f53465b = r2     // Catch: java.lang.Throwable -> Lb
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            goto L1e
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r2
        L1e:
            com.google.android.gms.internal.measurement.T3 r1 = r1.f53464a
            return r1
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.J3
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            com.google.android.gms.internal.measurement.J3 r3 = (com.google.android.gms.internal.measurement.J3) r3
            com.google.android.gms.internal.measurement.T3 r0 = r2.f53464a
            com.google.android.gms.internal.measurement.T3 r1 = r3.f53464a
            if (r0 != 0) goto L21
            if (r1 != 0) goto L21
            com.google.android.gms.internal.measurement.X2 r2 = r2.b()
            com.google.android.gms.internal.measurement.X2 r3 = r3.b()
            boolean r2 = r2.equals(r3)
            return r2
        L21:
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L2a
            boolean r2 = r0.equals(r1)
            return r2
        L2a:
            if (r0 == 0) goto L39
            com.google.android.gms.internal.measurement.t3 r2 = r0.a()
            com.google.android.gms.internal.measurement.T3 r2 = r3.c(r2)
            boolean r2 = r0.equals(r2)
            return r2
        L39:
            com.google.android.gms.internal.measurement.t3 r3 = r1.a()
            com.google.android.gms.internal.measurement.T3 r2 = r2.c(r3)
            boolean r2 = r2.equals(r1)
            return r2
    }

    public int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }
}
