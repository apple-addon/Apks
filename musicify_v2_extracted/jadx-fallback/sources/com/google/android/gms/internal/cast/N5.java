package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N5 extends com.google.android.gms.internal.cast.L5 {
    @Override // com.google.android.gms.internal.cast.L5
    public final void a(com.google.android.gms.internal.cast.S5 r1, java.lang.Thread r2) {
            r0 = this;
            r1.f52987a = r2
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void b(com.google.android.gms.internal.cast.S5 r1, com.google.android.gms.internal.cast.S5 r2) {
            r0 = this;
            r1.f52988b = r2
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean c(com.google.android.gms.internal.cast.T5 r1, com.google.android.gms.internal.cast.S5 r2, com.google.android.gms.internal.cast.S5 r3) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.cast.S5 r0 = r1.f52998d     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f52998d = r3     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            r0 = 1
            return r0
        La:
            r0 = move-exception
            goto Lf
        Lc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            r0 = 0
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean d(com.google.android.gms.internal.cast.K5 r1, com.google.android.gms.internal.cast.I5 r2, com.google.android.gms.internal.cast.I5 r3) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.cast.I5 r0 = r1.f52997c     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f52997c = r3     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            r0 = 1
            return r0
        La:
            r0 = move-exception
            goto Lf
        Lc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            r0 = 0
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final com.google.android.gms.internal.cast.S5 e(com.google.android.gms.internal.cast.K5 r2) {
            r1 = this;
            com.google.android.gms.internal.cast.S5 r1 = com.google.android.gms.internal.cast.S5.f52986c
            monitor-enter(r2)
            com.google.android.gms.internal.cast.S5 r0 = r2.f52998d     // Catch: java.lang.Throwable -> La
            if (r0 == r1) goto Lc
            r2.f52998d = r1     // Catch: java.lang.Throwable -> La
            goto Lc
        La:
            r1 = move-exception
            goto Le
        Lc:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            return r0
        Le:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r1
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final com.google.android.gms.internal.cast.I5 f(com.google.android.gms.internal.cast.K5 r1, com.google.android.gms.internal.cast.I5 r2) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.cast.I5 r0 = r1.f52997c     // Catch: java.lang.Throwable -> L8
            if (r0 == r2) goto La
            r1.f52997c = r2     // Catch: java.lang.Throwable -> L8
            goto La
        L8:
            r0 = move-exception
            goto Lc
        La:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return r0
        Lc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean g(com.google.android.gms.internal.cast.T5 r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f52996b     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f52996b = r3     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            r0 = 1
            return r0
        La:
            r0 = move-exception
            goto Lf
        Lc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            r0 = 0
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
