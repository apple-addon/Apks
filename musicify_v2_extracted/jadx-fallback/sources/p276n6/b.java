package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final <T> java.util.List<T> a(java.util.List<? extends T> r2) {
            int r0 = r2.size()
            if (r0 == 0) goto L1e
            r1 = 1
            if (r0 == r1) goto L15
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Collection r2 = (java.util.Collection) r2
            r0.<init>(r2)
            java.util.List r2 = java.util.Collections.unmodifiableList(r0)
            return r2
        L15:
            java.lang.Object r2 = p042bi.v.b0(r2)
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L1e:
            bi.x r2 = p042bi.x.f36258a
            return r2
    }

    public static final <K, V> java.util.Map<K, V> b(java.util.Map<K, ? extends V> r2) {
            int r0 = r2.size()
            if (r0 == 0) goto L2c
            r1 = 1
            if (r0 == r1) goto L13
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r2)
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r0)
            return r2
        L13:
            java.util.Set r2 = r2.entrySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r2 = p042bi.v.a0(r2)
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = java.util.Collections.singletonMap(r0, r2)
            return r2
        L2c:
            bi.y r2 = p042bi.y.f36259a
            return r2
    }
}
