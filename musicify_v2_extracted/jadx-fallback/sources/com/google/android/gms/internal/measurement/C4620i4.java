package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4620i4 extends com.google.android.gms.internal.measurement.C4606g4 {
    @Override // com.google.android.gms.internal.measurement.C4606g4
    public final void h() {
            r3 = this;
            boolean r0 = r3.f53759d
            if (r0 != 0) goto L35
            int r0 = r3.f53757b
            r1 = 0
            if (r0 > 0) goto L28
            java.util.Set r0 = r3.f()
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L18
            goto L35
        L18:
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            com.google.android.gms.internal.measurement.o3 r3 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r3
            r3.d()
            throw r1
        L28:
            r0 = 0
            com.google.android.gms.internal.measurement.j4 r3 = r3.b(r0)
            java.lang.Comparable r3 = r3.f53789a
            com.google.android.gms.internal.measurement.o3 r3 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r3
            r3.d()
            throw r1
        L35:
            super.h()
            return
    }
}
