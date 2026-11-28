package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends androidx.datastore.preferences.protobuf.i0<androidx.datastore.preferences.protobuf.C2845s.b<java.lang.Object>, java.lang.Object> {
    @Override // androidx.datastore.preferences.protobuf.i0
    public final void h() {
            r2 = this;
            boolean r0 = r2.f30694c
            if (r0 != 0) goto L3b
            r0 = 0
        L5:
            java.util.List<androidx.datastore.preferences.protobuf.i0<K, V>$c> r1 = r2.f30692a
            int r1 = r1.size()
            if (r0 >= r1) goto L1d
            java.util.Map$Entry r1 = r2.c(r0)
            java.lang.Object r1 = r1.getKey()
            androidx.datastore.preferences.protobuf.s$b r1 = (androidx.datastore.preferences.protobuf.C2845s.b) r1
            r1.getClass()
            int r0 = r0 + 1
            goto L5
        L1d:
            java.util.Set r0 = r2.d()
            java.util.Iterator r0 = r0.iterator()
        L25:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            androidx.datastore.preferences.protobuf.s$b r1 = (androidx.datastore.preferences.protobuf.C2845s.b) r1
            r1.getClass()
            goto L25
        L3b:
            super.h()
            return
    }

    @Override // androidx.datastore.preferences.protobuf.i0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Object r0 = r0.i(r1, r2)
            return r0
    }
}
