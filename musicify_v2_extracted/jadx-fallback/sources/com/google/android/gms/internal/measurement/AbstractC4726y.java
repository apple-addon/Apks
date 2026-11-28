package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4726y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f53929a;

    public AbstractC4726y() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f53929a = r0
            return
    }

    public abstract com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r1, com.google.android.gms.internal.measurement.C4646m2 r2, java.util.ArrayList r3);

    public final void b(java.lang.String r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f53929a
            com.google.android.gms.internal.measurement.T r0 = com.google.android.gms.internal.measurement.C4735z1.b(r2)
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L18
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Command not implemented: "
            java.lang.String r2 = A.b.e(r0, r2)
            r1.<init>(r2)
            throw r1
        L18:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Command not supported"
            r1.<init>(r2)
            throw r1
    }
}
