package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class W6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.i7 f53025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.AbstractC4502s6 f53026b;

    public W6() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int a() {
            r1 = this;
            com.google.android.gms.internal.cast.s6 r0 = r1.f53026b
            if (r0 == 0) goto Lc
            com.google.android.gms.internal.cast.s6 r1 = r1.f53026b
            com.google.android.gms.internal.cast.r6 r1 = (com.google.android.gms.internal.cast.C4494r6) r1
            byte[] r1 = r1.f53275c
            int r1 = r1.length
            return r1
        Lc:
            com.google.android.gms.internal.cast.i7 r0 = r1.f53025a
            if (r0 == 0) goto L17
            com.google.android.gms.internal.cast.i7 r1 = r1.f53025a
            int r1 = r1.a()
            return r1
        L17:
            r1 = 0
            return r1
    }

    public final com.google.android.gms.internal.cast.AbstractC4502s6 b() {
            r1 = this;
            com.google.android.gms.internal.cast.s6 r0 = r1.f53026b
            if (r0 == 0) goto L7
            com.google.android.gms.internal.cast.s6 r1 = r1.f53026b
            return r1
        L7:
            monitor-enter(r1)
            com.google.android.gms.internal.cast.s6 r0 = r1.f53026b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            com.google.android.gms.internal.cast.s6 r0 = r1.f53026b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L10:
            r0 = move-exception
            goto L27
        L12:
            com.google.android.gms.internal.cast.i7 r0 = r1.f53025a     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L1b
            com.google.android.gms.internal.cast.r6 r0 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b     // Catch: java.lang.Throwable -> L10
            r1.f53026b = r0     // Catch: java.lang.Throwable -> L10
            goto L23
        L1b:
            com.google.android.gms.internal.cast.i7 r0 = r1.f53025a     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.internal.cast.r6 r0 = r0.c()     // Catch: java.lang.Throwable -> L10
            r1.f53026b = r0     // Catch: java.lang.Throwable -> L10
        L23:
            com.google.android.gms.internal.cast.s6 r0 = r1.f53026b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            return r0
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public final void c(com.google.android.gms.internal.cast.i7 r2) {
            r1 = this;
            com.google.android.gms.internal.cast.i7 r0 = r1.f53025a
            if (r0 == 0) goto L5
            goto L15
        L5:
            monitor-enter(r1)
            com.google.android.gms.internal.cast.i7 r0 = r1.f53025a     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r2 = move-exception
            goto L16
        Le:
            r1.f53025a = r2     // Catch: java.lang.Throwable -> Lc
            com.google.android.gms.internal.cast.r6 r2 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b     // Catch: java.lang.Throwable -> Lc
            r1.f53026b = r2     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
        L15:
            return
        L16:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.W6
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            com.google.android.gms.internal.cast.W6 r3 = (com.google.android.gms.internal.cast.W6) r3
            com.google.android.gms.internal.cast.i7 r0 = r2.f53025a
            com.google.android.gms.internal.cast.i7 r1 = r3.f53025a
            if (r0 != 0) goto L22
            if (r1 == 0) goto L15
            goto L22
        L15:
            com.google.android.gms.internal.cast.s6 r2 = r2.b()
            com.google.android.gms.internal.cast.s6 r3 = r3.b()
            boolean r2 = r2.equals(r3)
            return r2
        L22:
            if (r0 == 0) goto L2c
            if (r1 != 0) goto L27
            goto L2c
        L27:
            boolean r2 = r0.equals(r1)
            return r2
        L2c:
            if (r0 == 0) goto L3c
            com.google.android.gms.internal.cast.K6 r2 = r0.o()
            r3.c(r2)
            com.google.android.gms.internal.cast.i7 r2 = r3.f53025a
            boolean r2 = r0.equals(r2)
            return r2
        L3c:
            com.google.android.gms.internal.cast.K6 r3 = r1.o()
            r2.c(r3)
            com.google.android.gms.internal.cast.i7 r2 = r2.f53025a
            boolean r2 = r2.equals(r1)
            return r2
    }

    public int hashCode() {
            r0 = this;
            r0 = 1
            return r0
    }
}
