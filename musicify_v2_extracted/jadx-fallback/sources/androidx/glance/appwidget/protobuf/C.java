package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends androidx.glance.appwidget.protobuf.D {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K> implements java.util.Map.Entry<K, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Map.Entry<K, androidx.glance.appwidget.protobuf.C> f31223a;

        @Override // java.util.Map.Entry
        public final K getKey() {
                r0 = this;
                java.util.Map$Entry<K, androidx.glance.appwidget.protobuf.C> r0 = r0.f31223a
                java.lang.Object r0 = r0.getKey()
                return r0
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object getValue() {
                r1 = this;
                java.util.Map$Entry<K, androidx.glance.appwidget.protobuf.C> r1 = r1.f31223a
                java.lang.Object r1 = r1.getValue()
                androidx.glance.appwidget.protobuf.C r1 = (androidx.glance.appwidget.protobuf.C) r1
                r0 = 0
                if (r1 != 0) goto Lc
                return r0
            Lc:
                androidx.glance.appwidget.protobuf.S r1 = r1.a(r0)
                return r1
        }

        @Override // java.util.Map.Entry
        public final java.lang.Object setValue(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.glance.appwidget.protobuf.S
                if (r0 == 0) goto L16
                java.util.Map$Entry<K, androidx.glance.appwidget.protobuf.C> r2 = r2.f31223a
                java.lang.Object r2 = r2.getValue()
                androidx.glance.appwidget.protobuf.C r2 = (androidx.glance.appwidget.protobuf.C) r2
                androidx.glance.appwidget.protobuf.S r3 = (androidx.glance.appwidget.protobuf.S) r3
                androidx.glance.appwidget.protobuf.S r0 = r2.f31225a
                r1 = 0
                r2.f31226b = r1
                r2.f31225a = r3
                return r0
            L16:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K> implements java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> f31224a;

        public b(java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> r1) {
                r0 = this;
                r0.<init>()
                r0.f31224a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f31224a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r1 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r1 = r1.f31224a
                java.lang.Object r1 = r1.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r0 = r1.getValue()
                boolean r0 = r0 instanceof androidx.glance.appwidget.protobuf.C
                if (r0 == 0) goto L18
                androidx.glance.appwidget.protobuf.C$a r0 = new androidx.glance.appwidget.protobuf.C$a
                r0.<init>()
                r0.f31223a = r1
                return r0
            L18:
                return r1
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f31224a
                r0.remove()
                return
        }
    }

    @Override // androidx.glance.appwidget.protobuf.D
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            androidx.glance.appwidget.protobuf.S r1 = r1.a(r0)
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.D
    public final int hashCode() {
            r1 = this;
            r0 = 0
            androidx.glance.appwidget.protobuf.S r1 = r1.a(r0)
            int r1 = r1.hashCode()
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            r0 = 0
            androidx.glance.appwidget.protobuf.S r1 = r1.a(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
