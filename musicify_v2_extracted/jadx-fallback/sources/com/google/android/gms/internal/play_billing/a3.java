package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a3 extends com.google.android.gms.internal.play_billing.AbstractC4773i0 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final void a(com.google.android.gms.internal.play_billing.l3 r1, com.google.android.gms.internal.play_billing.l3 r2) {
            r0 = this;
            r1.f54130b = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final void b(com.google.android.gms.internal.play_billing.l3 r1, java.lang.Thread r2) {
            r0 = this;
            r1.f54129a = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean c(com.google.android.gms.internal.play_billing.m3 r1, com.google.android.gms.internal.play_billing.C4841z1 r2, com.google.android.gms.internal.play_billing.C4841z1 r3) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.play_billing.z1 r0 = r1.f54143b     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f54143b = r3     // Catch: java.lang.Throwable -> La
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean d(com.google.android.gms.internal.play_billing.m3 r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f54142a     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f54142a = r3     // Catch: java.lang.Throwable -> La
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC4773i0
    public final boolean e(com.google.android.gms.internal.play_billing.m3 r1, com.google.android.gms.internal.play_billing.l3 r2, com.google.android.gms.internal.play_billing.l3 r3) {
            r0 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.play_billing.l3 r0 = r1.f54144c     // Catch: java.lang.Throwable -> La
            if (r0 != r2) goto Lc
            r1.f54144c = r3     // Catch: java.lang.Throwable -> La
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
