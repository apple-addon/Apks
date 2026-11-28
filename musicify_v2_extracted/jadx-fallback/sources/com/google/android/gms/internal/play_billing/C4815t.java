package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4815t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.AbstractC4827w f54167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f54170d;

    public C4815t(com.google.android.gms.internal.play_billing.AbstractC4827w r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            r0.f54167a = r1
            return
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "ticker"
            r0.<init>(r1)
            throw r0
    }

    public final void a() {
            r2 = this;
            boolean r0 = r2.f54168b
            if (r0 != 0) goto L10
            r0 = 1
            r2.f54168b = r0
            com.google.android.gms.internal.play_billing.w r0 = r2.f54167a
            long r0 = r0.a()
            r2.f54170d = r0
            return
        L10:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "This stopwatch is already running."
            r2.<init>(r0)
            throw r2
    }

    public final java.lang.String toString() {
            r7 = this;
            boolean r0 = r7.f54168b
            if (r0 == 0) goto L11
            com.google.android.gms.internal.play_billing.w r0 = r7.f54167a
            long r0 = r0.a()
            long r2 = r7.f54170d
            long r0 = r0 - r2
            long r2 = r7.f54169c
            long r0 = r0 + r2
            goto L13
        L11:
            long r0 = r7.f54169c
        L13:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.DAYS
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r3 = r7.convert(r0, r2)
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L22
            goto L5a
        L22:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.HOURS
            long r3 = r7.convert(r0, r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L2d
            goto L5a
        L2d:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MINUTES
            long r3 = r7.convert(r0, r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L38
            goto L5a
        L38:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
            long r3 = r7.convert(r0, r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L43
            goto L5a
        L43:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r7.convert(r0, r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L4e
            goto L5a
        L4e:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MICROSECONDS
            long r3 = r7.convert(r0, r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L59
            goto L5a
        L59:
            r7 = r2
        L5a:
            double r0 = (double) r0
            r3 = 1
            long r2 = r2.convert(r3, r7)
            double r2 = (double) r2
            java.util.Locale r4 = java.util.Locale.ROOT
            double r0 = r0 / r2
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "%.4g"
            java.lang.String r0 = java.lang.String.format(r4, r1, r0)
            int[] r1 = com.google.android.gms.internal.play_billing.C4811s.f54164a
            int r7 = r7.ordinal()
            r7 = r1[r7]
            switch(r7) {
                case 1: goto L96;
                case 2: goto L93;
                case 3: goto L90;
                case 4: goto L8d;
                case 5: goto L8a;
                case 6: goto L87;
                case 7: goto L84;
                default: goto L7e;
            }
        L7e:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L84:
            java.lang.String r7 = "d"
            goto L98
        L87:
            java.lang.String r7 = "h"
            goto L98
        L8a:
            java.lang.String r7 = "min"
            goto L98
        L8d:
            java.lang.String r7 = "s"
            goto L98
        L90:
            java.lang.String r7 = "ms"
            goto L98
        L93:
            java.lang.String r7 = "μs"
            goto L98
        L96:
            java.lang.String r7 = "ns"
        L98:
            java.lang.String r1 = " "
            java.lang.String r7 = J3.C1334e.a(r0, r1, r7)
            return r7
    }
}
