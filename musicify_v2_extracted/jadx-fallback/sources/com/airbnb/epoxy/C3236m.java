package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3236m implements com.airbnb.epoxy.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f37502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f37503b;

    @Override // com.airbnb.epoxy.k0
    public final void b(java.lang.String r5) {
            r4 = this;
            long r0 = r4.f37502a
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L11
            long r0 = java.lang.System.nanoTime()
            r4.f37502a = r0
            r4.f37503b = r5
            return
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Timer was already started"
            r4.<init>(r5)
            throw r4
    }

    @Override // com.airbnb.epoxy.k0
    public final void stop() {
            r6 = this;
            long r0 = r6.f37502a
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L32
            long r0 = java.lang.System.nanoTime()
            long r4 = r6.f37502a
            long r0 = r0 - r4
            float r0 = (float) r0
            r1 = 1232348160(0x49742400, float:1000000.0)
            float r0 = r0 / r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r6.f37503b
            java.lang.String r5 = ": %.3fms"
            java.lang.String r1 = J3.B.a(r1, r4, r5)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String.format(r1, r0)
            r6.f37502a = r2
            r0 = 0
            r6.f37503b = r0
            return
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Timer was not started"
            r6.<init>(r0)
            throw r6
    }
}
