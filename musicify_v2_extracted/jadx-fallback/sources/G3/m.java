package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements G3.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G3.m f4612c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.String, byte[]> f4614b;

    static {
            G3.m r0 = new G3.m
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.<init>(r1)
            G3.m.f4612c = r0
            return
    }

    public m() {
            r1 = this;
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.<init>(r0)
            return
    }

    public m(java.util.Map<java.lang.String, byte[]> r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            r0.f4614b = r1
            return
    }

    public static boolean c(java.util.Map<java.lang.String, byte[]> r3, java.util.Map<java.lang.String, byte[]> r4) {
            int r0 = r3.size()
            int r1 = r4.size()
            r2 = 0
            if (r0 == r1) goto Lc
            return r2
        Lc:
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            byte[] r1 = (byte[]) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.Object r0 = r4.get(r0)
            byte[] r0 = (byte[]) r0
            boolean r0 = java.util.Arrays.equals(r1, r0)
            if (r0 != 0) goto L14
            return r2
        L37:
            r3 = 1
            return r3
    }

    public final G3.m b(G3.l r8) {
            r7 = this;
            java.util.HashMap r0 = new java.util.HashMap
            java.util.Map<java.lang.String, byte[]> r1 = r7.f4614b
            r0.<init>(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.ArrayList r3 = r8.f4611b
            r2.<init>(r3)
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r3 = 0
        L13:
            int r4 = r2.size()
            if (r3 >= r4) goto L23
            java.lang.Object r4 = r2.get(r3)
            r0.remove(r4)
            int r3 = r3 + 1
            goto L13
        L23:
            java.util.HashMap r2 = new java.util.HashMap
            java.util.HashMap r8 = r8.f4610a
            r2.<init>(r8)
            java.util.Set r8 = r2.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L32:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L51
            java.lang.Object r3 = r8.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getValue()
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L32
            byte[] r4 = (byte[]) r4
            int r5 = r4.length
            byte[] r4 = java.util.Arrays.copyOf(r4, r5)
            r3.setValue(r4)
            goto L32
        L51:
            java.util.Map r8 = java.util.Collections.unmodifiableMap(r2)
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L5d:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto La9
            java.lang.Object r2 = r8.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof java.lang.Long
            if (r4 == 0) goto L8c
            r4 = 8
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.lang.Long r2 = (java.lang.Long) r2
            long r5 = r2.longValue()
            java.nio.ByteBuffer r2 = r4.putLong(r5)
            byte[] r2 = r2.array()
            goto L9f
        L8c:
            boolean r4 = r2 instanceof java.lang.String
            if (r4 == 0) goto L99
            java.lang.String r2 = (java.lang.String) r2
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r4)
            goto L9f
        L99:
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto La3
            byte[] r2 = (byte[]) r2
        L9f:
            r0.put(r3, r2)
            goto L5d
        La3:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        La9:
            boolean r8 = c(r1, r0)
            if (r8 == 0) goto Lb0
            return r7
        Lb0:
            G3.m r7 = new G3.m
            r7.<init>(r0)
            return r7
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<G3.m> r1 = G3.m.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            G3.m r3 = (G3.m) r3
            java.util.Map<java.lang.String, byte[]> r3 = r3.f4614b
            java.util.Map<java.lang.String, byte[]> r2 = r2.f4614b
            boolean r2 = c(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f4613a
            if (r0 != 0) goto L34
            java.util.Map<java.lang.String, byte[]> r0 = r4.f4614b
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        Lf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            java.lang.Object r2 = r2.getValue()
            byte[] r2 = (byte[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            r2 = r2 ^ r3
            int r1 = r1 + r2
            goto Lf
        L32:
            r4.f4613a = r1
        L34:
            int r4 = r4.f4613a
            return r4
    }
}
