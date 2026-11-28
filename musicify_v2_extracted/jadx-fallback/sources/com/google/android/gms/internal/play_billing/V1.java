package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V1 extends com.google.android.gms.internal.play_billing.Z1 {
    public V1() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.f54067c = r0
            r1.f54070f = r0
            return
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final void a() {
            r3 = this;
            boolean r0 = r3.f54068d
            if (r0 != 0) goto L33
            int r0 = r3.f54066b
            r1 = 0
            if (r0 > 0) goto L28
            java.util.Set r0 = r3.b()
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L18
            goto L33
        L18:
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            com.google.android.gms.internal.play_billing.g1 r3 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r3
            r3.d()
            throw r1
        L28:
            r0 = 0
            com.google.android.gms.internal.play_billing.W1 r3 = r3.d(r0)
            com.google.android.gms.internal.play_billing.g1 r3 = r3.f54052a
            r3.d()
            throw r1
        L33:
            super.a()
            return
    }
}
