package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N3 implements com.google.android.gms.internal.measurement.R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.R3[] f53561a;

    @Override // com.google.android.gms.internal.measurement.R3
    public final boolean b(java.lang.Class<?> r5) {
            r4 = this;
            com.google.android.gms.internal.measurement.R3[] r4 = r4.f53561a
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L14
            r3 = r4[r2]
            boolean r3 = r3.b(r5)
            if (r3 == 0) goto L11
            r4 = 1
            return r4
        L11:
            int r2 = r2 + 1
            goto L5
        L14:
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public final com.google.android.gms.internal.measurement.S3 c(java.lang.Class<?> r5) {
            r4 = this;
            com.google.android.gms.internal.measurement.R3[] r4 = r4.f53561a
            int r0 = r4.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L16
            r2 = r4[r1]
            boolean r3 = r2.b(r5)
            if (r3 == 0) goto L13
            com.google.android.gms.internal.measurement.S3 r4 = r2.c(r5)
            return r4
        L13:
            int r1 = r1 + 1
            goto L4
        L16:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r5 = r5.getName()
            java.lang.String r0 = "No factory is available for message type: "
            java.lang.String r5 = r0.concat(r5)
            r4.<init>(r5)
            throw r4
    }
}
