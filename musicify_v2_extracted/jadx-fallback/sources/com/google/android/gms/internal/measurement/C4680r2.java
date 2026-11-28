package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4680r2 extends com.google.android.gms.internal.measurement.M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f53871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> f53872b;

    public C4680r2(android.content.Context r1, Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> r2) {
            r0 = this;
            r0.<init>()
            r0.f53871a = r1
            r0.f53872b = r2
            return
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final android.content.Context a() {
            r0 = this;
            android.content.Context r0 = r0.f53871a
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> b() {
            r0 = this;
            Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> r0 = r0.f53872b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2a
        L3:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.M2
            if (r0 == 0) goto L2c
            com.google.android.gms.internal.measurement.M2 r3 = (com.google.android.gms.internal.measurement.M2) r3
            android.content.Context r0 = r3.a()
            android.content.Context r1 = r2.f53871a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> r2 = r2.f53872b
            if (r2 != 0) goto L20
            Tf.r r2 = r3.b()
            if (r2 != 0) goto L2c
            goto L2a
        L20:
            Tf.r r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2c
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            android.content.Context r0 = r2.f53871a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> r2 = r2.f53872b
            if (r2 != 0) goto L11
            r2 = 0
            goto L15
        L11:
            int r2 = r2.hashCode()
        L15:
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r4 = this;
            android.content.Context r0 = r4.f53871a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> r4 = r4.f53872b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "FlagsContext{context="
            java.lang.String r2 = ", hermeticFileOverrides="
            java.lang.String r3 = "}"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
