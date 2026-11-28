package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4745b0 extends com.google.android.gms.internal.play_billing.Z {
    @Override // com.google.android.gms.internal.play_billing.Z
    public final com.google.android.gms.internal.play_billing.W a(com.google.android.gms.internal.play_billing.Y r1, com.google.android.gms.internal.play_billing.W r2) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.play_billing.W r0 = r1.f54098b     // Catch: java.lang.Throwable -> L8
            if (r0 == r2) goto La
            r1.f54098b = r2     // Catch: java.lang.Throwable -> L8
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

    @Override // com.google.android.gms.internal.play_billing.Z
    public final com.google.android.gms.internal.play_billing.C4753d0 b(com.google.android.gms.internal.play_billing.Y r2) {
            r1 = this;
            com.google.android.gms.internal.play_billing.d0 r1 = com.google.android.gms.internal.play_billing.C4753d0.f54089c
            monitor-enter(r2)
            com.google.android.gms.internal.play_billing.d0 r0 = r2.f54099c     // Catch: java.lang.Throwable -> La
            if (r0 == r1) goto Lc
            r2.f54099c = r1     // Catch: java.lang.Throwable -> La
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

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void c(com.google.android.gms.internal.play_billing.C4753d0 r1, com.google.android.gms.internal.play_billing.C4753d0 r2) {
            r0 = this;
            r1.f54091b = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void d(com.google.android.gms.internal.play_billing.C4753d0 r1, java.lang.Thread r2) {
            r0 = this;
            r1.f54090a = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean e(com.google.android.gms.internal.play_billing.Y r1, com.google.android.gms.internal.play_billing.W r2, com.google.android.gms.internal.play_billing.W r3) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.play_billing.W r0 = r1.f54098b     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f54098b = r3     // Catch: java.lang.Throwable -> La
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

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean f(com.google.android.gms.internal.play_billing.AbstractC4757e0 r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f54097a     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f54097a = r3     // Catch: java.lang.Throwable -> La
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

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean g(com.google.android.gms.internal.play_billing.AbstractC4757e0 r1, com.google.android.gms.internal.play_billing.C4753d0 r2, com.google.android.gms.internal.play_billing.C4753d0 r3) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.play_billing.d0 r0 = r1.f54099c     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f54099c = r3     // Catch: java.lang.Throwable -> La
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
