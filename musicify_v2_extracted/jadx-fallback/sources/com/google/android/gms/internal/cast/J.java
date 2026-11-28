package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends p060ce.AbstractC3212l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p060ce.C3203c f52932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.Z f52933e;

    public J(android.content.Context r4, p060ce.C3203c r5, com.google.android.gms.internal.cast.Z r6) {
            r3 = this;
            java.util.ArrayList r0 = r5.f37245b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            boolean r0 = r0.isEmpty()
            java.lang.String r1 = r5.f37244a
            if (r0 == 0) goto L13
            java.lang.String r0 = p038be.C3117f.a(r1)
            goto L28
        L13:
            java.util.ArrayList r0 = r5.f37245b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            if (r1 == 0) goto L38
            if (r0 == 0) goto L30
            be.m0 r2 = new be.m0
            java.util.List r0 = (java.util.List) r0
            r2.<init>(r1, r0)
            java.lang.String r0 = r2.a()
        L28:
            r3.<init>(r4, r0)
            r3.f52932d = r5
            r3.f52933e = r6
            return
        L30:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "namespaces cannot be null"
            r3.<init>(r4)
            throw r3
        L38:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "applicationId cannot be null"
            r3.<init>(r4)
            throw r3
    }

    @Override // p060ce.AbstractC3212l
    public final p060ce.C3205e a(java.lang.String r8) {
            r7 = this;
            ce.e r0 = new ce.e
            ee.r r6 = new ee.r
            android.content.Context r1 = r7.f37274a
            ce.c r4 = r7.f52932d
            com.google.android.gms.internal.cast.Z r5 = r7.f52933e
            r6.<init>(r1, r4, r5)
            android.content.Context r1 = r7.f37274a
            java.lang.String r2 = r7.f37275b
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p060ce.AbstractC3212l
    public final boolean b() {
            r0 = this;
            ce.c r0 = r0.f52932d
            boolean r0 = r0.f37248e
            return r0
    }
}
