package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 extends com.google.protobuf.E0<java.lang.Object, java.lang.Object> {
    @Override // com.google.protobuf.E0
    public final void h() {
            r3 = this;
            boolean r0 = r3.f55653d
            if (r0 != 0) goto L5b
            r0 = 0
        L5:
            java.util.List<com.google.protobuf.E0<K, V>$d> r1 = r3.f55651b
            int r1 = r1.size()
            if (r0 >= r1) goto L2d
            java.util.Map$Entry r1 = r3.c(r0)
            java.lang.Object r2 = r1.getKey()
            com.google.protobuf.D$c r2 = (com.google.protobuf.D.c) r2
            boolean r2 = r2.i()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r1.setValue(r2)
        L2a:
            int r0 = r0 + 1
            goto L5
        L2d:
            java.lang.Iterable r0 = r3.d()
            java.util.Iterator r0 = r0.iterator()
        L35:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.protobuf.D$c r2 = (com.google.protobuf.D.c) r2
            boolean r2 = r2.i()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r1.setValue(r2)
            goto L35
        L5b:
            super.h()
            return
    }

    @Override // com.google.protobuf.E0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Object r0 = r0.i(r1, r2)
            return r0
    }
}
