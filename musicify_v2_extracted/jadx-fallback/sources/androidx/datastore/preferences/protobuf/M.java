package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements androidx.datastore.preferences.protobuf.L {
    @Override // androidx.datastore.preferences.protobuf.L
    public final androidx.datastore.preferences.protobuf.K a(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            androidx.datastore.preferences.protobuf.K r1 = (androidx.datastore.preferences.protobuf.K) r1
            androidx.datastore.preferences.protobuf.K r2 = (androidx.datastore.preferences.protobuf.K) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1e
            boolean r0 = r1.f30620a
            if (r0 != 0) goto L12
            androidx.datastore.preferences.protobuf.K r1 = r1.c()
        L12:
            r1.b()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1e
            r1.putAll(r2)
        L1e:
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final androidx.datastore.preferences.protobuf.J.a<?, ?> b(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.J r1 = (androidx.datastore.preferences.protobuf.J) r1
            androidx.datastore.preferences.protobuf.J$a<K, V> r0 = r1.f30615a
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final androidx.datastore.preferences.protobuf.K c(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.K r1 = (androidx.datastore.preferences.protobuf.K) r1
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final androidx.datastore.preferences.protobuf.K d(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.K r1 = (androidx.datastore.preferences.protobuf.K) r1
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final java.lang.Object e(java.lang.Object r2) {
            r1 = this;
            r1 = r2
            androidx.datastore.preferences.protobuf.K r1 = (androidx.datastore.preferences.protobuf.K) r1
            r0 = 0
            r1.f30620a = r0
            return r2
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final int f(java.lang.Object r5, int r6, java.lang.Object r7) {
            r4 = this;
            androidx.datastore.preferences.protobuf.K r5 = (androidx.datastore.preferences.protobuf.K) r5
            androidx.datastore.preferences.protobuf.J r7 = (androidx.datastore.preferences.protobuf.J) r7
            boolean r4 = r5.isEmpty()
            r0 = 0
            if (r4 == 0) goto Lc
            return r0
        Lc:
            java.util.Set r4 = r5.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L14:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3d
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r1 = r5.getKey()
            java.lang.Object r5 = r5.getValue()
            r7.getClass()
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r6)
            androidx.datastore.preferences.protobuf.J$a<K, V> r3 = r7.f30615a
            int r5 = androidx.datastore.preferences.protobuf.J.a(r3, r1, r5)
            int r1 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            int r1 = r1 + r5
            int r1 = r1 + r2
            int r0 = r0 + r1
            goto L14
        L3d:
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final boolean g(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.K r1 = (androidx.datastore.preferences.protobuf.K) r1
            boolean r0 = r1.f30620a
            r0 = r0 ^ 1
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final androidx.datastore.preferences.protobuf.K h() {
            r0 = this;
            androidx.datastore.preferences.protobuf.K<?, ?> r0 = androidx.datastore.preferences.protobuf.K.f30619b
            androidx.datastore.preferences.protobuf.K r0 = r0.c()
            return r0
    }
}
