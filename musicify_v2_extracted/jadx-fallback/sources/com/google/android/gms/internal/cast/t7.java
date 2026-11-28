package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t7 extends com.google.android.gms.internal.cast.x7 {
    public t7() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.f53370c = r0
            r1.f53373f = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.x7
    public final void a() {
            r3 = this;
            boolean r0 = r3.f53371d
            if (r0 != 0) goto L35
            int r0 = r3.f53369b
            r1 = 0
            if (r0 > 0) goto L28
            java.util.Set r0 = r3.c()
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L18
            goto L35
        L18:
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            com.google.android.gms.internal.cast.B6 r3 = (com.google.android.gms.internal.cast.B6) r3
            r3.f()
            throw r1
        L28:
            r0 = 0
            com.google.android.gms.internal.cast.u7 r3 = r3.b(r0)
            java.lang.Comparable r3 = r3.f53328a
            com.google.android.gms.internal.cast.B6 r3 = (com.google.android.gms.internal.cast.B6) r3
            r3.f()
            throw r1
        L35:
            super.a()
            return
    }
}
