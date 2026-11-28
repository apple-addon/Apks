package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4805q0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.C4812s0 f54157a;

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            java.lang.String r0 = "Timed out (timeout delayed by "
            com.google.android.gms.internal.play_billing.s0 r1 = r10.f54157a
            if (r1 != 0) goto L8
            goto Lda
        L8:
            com.google.android.gms.internal.play_billing.p0 r2 = r1.f54165h
            if (r2 == 0) goto Lda
            r3 = 0
            r10.f54157a = r3
            boolean r10 = r2.isDone()
            if (r10 == 0) goto L60
            java.lang.Object r10 = r1.f54097a
            if (r10 != 0) goto L54
            boolean r10 = r2.isDone()
            if (r10 == 0) goto L2f
            java.lang.Object r10 = com.google.android.gms.internal.play_billing.Y.g(r2)
            com.google.android.gms.internal.play_billing.Z r0 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r10 = r0.f(r1, r3, r10)
            if (r10 == 0) goto Lda
            com.google.android.gms.internal.play_billing.Y.j(r1)
            return
        L2f:
            com.google.android.gms.internal.play_billing.U r10 = new com.google.android.gms.internal.play_billing.U
            r10.<init>(r1, r2)
            com.google.android.gms.internal.play_billing.Z r0 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r0 = r0.f(r1, r3, r10)
            if (r0 == 0) goto L52
            com.google.android.gms.internal.play_billing.j0 r0 = com.google.android.gms.internal.play_billing.EnumC4777j0.zza     // Catch: java.lang.Throwable -> L42
            r2.p(r10, r0)     // Catch: java.lang.Throwable -> L42
            return
        L42:
            r0 = move-exception
            com.google.android.gms.internal.play_billing.V r2 = new com.google.android.gms.internal.play_billing.V     // Catch: java.lang.Throwable -> L49
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            com.google.android.gms.internal.play_billing.V r2 = com.google.android.gms.internal.play_billing.V.f54042b
        L4b:
            com.google.android.gms.internal.play_billing.Z r0 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            r0.f(r1, r10, r2)
            goto Lda
        L52:
            java.lang.Object r10 = r1.f54097a
        L54:
            boolean r0 = r10 instanceof com.google.android.gms.internal.play_billing.T
            if (r0 == 0) goto Lda
            com.google.android.gms.internal.play_billing.T r10 = (com.google.android.gms.internal.play_billing.T) r10
            boolean r10 = r10.f54033a
            r2.cancel(r10)
            return
        L60:
            r10 = 1
            java.util.concurrent.ScheduledFuture r4 = r1.f54166j     // Catch: java.lang.Throwable -> Lbe
            r1.f54166j = r3     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r5 = "Timed out"
            if (r4 == 0) goto L8d
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L8b
            long r6 = r4.getDelay(r6)     // Catch: java.lang.Throwable -> L8b
            long r6 = java.lang.Math.abs(r6)     // Catch: java.lang.Throwable -> L8b
            r8 = 10
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 <= 0) goto L8d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8b
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L8b
            r4.append(r6)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = " ms after scheduled time)"
            r4.append(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Throwable -> L8b
            goto L8d
        L8b:
            r0 = move-exception
            goto Lc0
        L8d:
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L8b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8b
            r4.<init>()     // Catch: java.lang.Throwable -> L8b
            r4.append(r5)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r6 = ": "
            r4.append(r6)     // Catch: java.lang.Throwable -> L8b
            r4.append(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L8b
            com.google.android.gms.internal.play_billing.r0 r4 = new com.google.android.gms.internal.play_billing.r0     // Catch: java.lang.Throwable -> Lbe
            r4.<init>(r0)     // Catch: java.lang.Throwable -> Lbe
            com.google.android.gms.internal.play_billing.V r0 = new com.google.android.gms.internal.play_billing.V     // Catch: java.lang.Throwable -> Lbe
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lbe
            com.google.android.gms.internal.play_billing.Z r4 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g     // Catch: java.lang.Throwable -> Lbe
            boolean r0 = r4.f(r1, r3, r0)     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto Lba
            com.google.android.gms.internal.play_billing.Y.j(r1)     // Catch: java.lang.Throwable -> Lbe
        Lba:
            r2.cancel(r10)
            return
        Lbe:
            r0 = move-exception
            goto Ld6
        Lc0:
            com.google.android.gms.internal.play_billing.r0 r4 = new com.google.android.gms.internal.play_billing.r0     // Catch: java.lang.Throwable -> Lbe
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lbe
            com.google.android.gms.internal.play_billing.V r5 = new com.google.android.gms.internal.play_billing.V     // Catch: java.lang.Throwable -> Lbe
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Lbe
            com.google.android.gms.internal.play_billing.Z r4 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g     // Catch: java.lang.Throwable -> Lbe
            boolean r3 = r4.f(r1, r3, r5)     // Catch: java.lang.Throwable -> Lbe
            if (r3 == 0) goto Ld5
            com.google.android.gms.internal.play_billing.Y.j(r1)     // Catch: java.lang.Throwable -> Lbe
        Ld5:
            throw r0     // Catch: java.lang.Throwable -> Lbe
        Ld6:
            r2.cancel(r10)
            throw r0
        Lda:
            return
    }
}
