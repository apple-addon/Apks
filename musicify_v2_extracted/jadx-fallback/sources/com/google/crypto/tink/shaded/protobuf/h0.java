package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends com.google.crypto.tink.shaded.protobuf.i0<java.lang.Object, java.lang.Object> {
    @Override // com.google.crypto.tink.shaded.protobuf.i0
    public final void h() {
            r2 = this;
            boolean r0 = r2.f55462d
            if (r0 != 0) goto L3b
            r0 = 0
        L5:
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r1 = r2.f55460b
            int r1 = r1.size()
            if (r0 >= r1) goto L1d
            java.util.Map$Entry r1 = r2.c(r0)
            java.lang.Object r1 = r1.getKey()
            com.google.crypto.tink.shaded.protobuf.s$b r1 = (com.google.crypto.tink.shaded.protobuf.C4867s.b) r1
            r1.getClass()
            int r0 = r0 + 1
            goto L5
        L1d:
            java.lang.Iterable r0 = r2.d()
            java.util.Iterator r0 = r0.iterator()
        L25:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            com.google.crypto.tink.shaded.protobuf.s$b r1 = (com.google.crypto.tink.shaded.protobuf.C4867s.b) r1
            r1.getClass()
            goto L25
        L3b:
            super.h()
            return
    }
}
