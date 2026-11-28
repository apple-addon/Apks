package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.HashMap f53393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.N f53394b;

    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r4, com.google.android.gms.internal.measurement.InterfaceC4671q r5) {
            r3 = this;
            com.google.android.gms.internal.measurement.C4735z1.g(r4)
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4691t
            if (r0 == 0) goto L23
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C4691t) r5
            java.util.ArrayList<com.google.android.gms.internal.measurement.q> r0 = r5.f53882b
            java.util.HashMap r1 = r3.f53393a
            java.lang.String r5 = r5.f53881a
            boolean r2 = r1.containsKey(r5)
            if (r2 == 0) goto L1c
            java.lang.Object r3 = r1.get(r5)
            com.google.android.gms.internal.measurement.y r3 = (com.google.android.gms.internal.measurement.AbstractC4726y) r3
            goto L1e
        L1c:
            com.google.android.gms.internal.measurement.N r3 = r3.f53394b
        L1e:
            com.google.android.gms.internal.measurement.q r3 = r3.a(r5, r4, r0)
            return r3
        L23:
            return r5
    }

    public final void b(com.google.android.gms.internal.measurement.AbstractC4726y r4) {
            r3 = this;
            java.util.ArrayList r0 = r4.f53929a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.T r1 = (com.google.android.gms.internal.measurement.T) r1
            java.lang.String r1 = r1.toString()
            java.util.HashMap r2 = r3.f53393a
            r2.put(r1, r4)
            goto L6
        L1c:
            return
    }
}
