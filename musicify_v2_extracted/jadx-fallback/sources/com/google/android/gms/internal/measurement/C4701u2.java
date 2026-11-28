package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4701u2 implements com.google.android.gms.internal.measurement.A2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.b0<java.lang.String, F.b0<java.lang.String, java.lang.String>> f53891a;

    public C4701u2(F.b0<java.lang.String, F.b0<java.lang.String, java.lang.String>> r1) {
            r0 = this;
            r0.<init>()
            r0.f53891a = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final java.lang.String a(android.net.Uri r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L10
            java.lang.String r2 = r2.toString()
            F.b0<java.lang.String, F.b0<java.lang.String, java.lang.String>> r1 = r1.f53891a
            java.lang.Object r1 = r1.get(r2)
            F.b0 r1 = (F.b0) r1
            goto L11
        L10:
            r1 = r0
        L11:
            if (r1 != 0) goto L14
            return r0
        L14:
            if (r3 == 0) goto L1a
            java.lang.String r4 = A.c.d(r3, r4)
        L1a:
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }
}
