package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements java.io.Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String[] f437e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p303od.g[] f438f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ad.m f439g = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String[] f440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p303od.g[] f441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String[] f442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f443d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<?> f444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p303od.g[] f445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f446c;

        public a(java.lang.Class<?> r1, p303od.g[] r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f444a = r1
                r0.f445b = r2
                r0.f446c = r3
                return
        }

        public final boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r7 != r6) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 != 0) goto L8
                return r1
            L8:
                java.lang.Class r2 = r7.getClass()
                java.lang.Class<Ad.m$a> r3 = Ad.m.a.class
                if (r2 == r3) goto L11
                return r1
            L11:
                Ad.m$a r7 = (Ad.m.a) r7
                int r2 = r6.f446c
                int r3 = r7.f446c
                if (r2 != r3) goto L39
                java.lang.Class<?> r2 = r6.f444a
                java.lang.Class<?> r3 = r7.f444a
                if (r2 != r3) goto L39
                od.g[] r6 = r6.f445b
                int r2 = r6.length
                od.g[] r7 = r7.f445b
                int r3 = r7.length
                if (r2 != r3) goto L39
                r3 = r1
            L28:
                if (r3 >= r2) goto L38
                r4 = r6[r3]
                r5 = r7[r3]
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L35
                return r1
            L35:
                int r3 = r3 + 1
                goto L28
            L38:
                return r0
            L39:
                return r1
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f446c
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                java.lang.Class<?> r1 = r1.f444a
                java.lang.String r1 = r1.getName()
                java.lang.String r0 = "<>"
                java.lang.String r1 = r1.concat(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f447a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f448b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f449c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f450d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f451e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f452f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f453g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final java.lang.reflect.TypeVariable<?>[] f454h = null;

        static {
                java.lang.Class<java.util.AbstractList> r0 = java.util.AbstractList.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f447a = r0
                java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f448b = r0
                java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f449c = r0
                java.lang.Class<java.util.List> r0 = java.util.List.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f450d = r0
                java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f451e = r0
                java.lang.Class<java.util.Map> r0 = java.util.Map.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f452f = r0
                java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f453g = r0
                java.lang.Class<java.util.LinkedHashMap> r0 = java.util.LinkedHashMap.class
                java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
                Ad.m.b.f454h = r0
                return
        }
    }

    static {
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            Ad.m.f437e = r1
            od.g[] r0 = new p303od.g[r0]
            Ad.m.f438f = r0
            Ad.m r2 = new Ad.m
            r3 = 0
            r2.<init>(r1, r0, r3)
            Ad.m.f439g = r2
            return
    }

    public m(java.lang.String[] r3, p303od.g[] r4, java.lang.String[] r5) {
            r2 = this;
            r2.<init>()
            if (r3 != 0) goto L7
            java.lang.String[] r3 = Ad.m.f437e
        L7:
            r2.f440a = r3
            if (r4 != 0) goto Ld
            od.g[] r4 = Ad.m.f438f
        Ld:
            r2.f441b = r4
            int r0 = r3.length
            int r1 = r4.length
            if (r0 != r1) goto L27
            int r3 = r4.length
            r4 = 1
            r0 = 0
        L16:
            if (r0 >= r3) goto L22
            od.g[] r1 = r2.f441b
            r1 = r1[r0]
            int r1 = r1.f67371c
            int r4 = r4 + r1
            int r0 = r0 + 1
            goto L16
        L22:
            r2.f442c = r5
            r2.f443d = r4
            return
        L27:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Mismatching names ("
            r5.<init>(r0)
            int r3 = r3.length
            r5.append(r3)
            java.lang.String r3 = "), types ("
            r5.append(r3)
            int r3 = r4.length
            java.lang.String r4 = ")"
            java.lang.String r3 = G8.m.b(r3, r4, r5)
            r2.<init>(r3)
            throw r2
    }

    public static Ad.m a(java.lang.Class<?> r4, p303od.g r5) {
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            if (r4 != r0) goto L7
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f448b
            goto L29
        L7:
            java.lang.Class<java.util.List> r0 = java.util.List.class
            if (r4 != r0) goto Le
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f450d
            goto L29
        Le:
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            if (r4 != r0) goto L15
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f451e
            goto L29
        L15:
            java.lang.Class<java.util.AbstractList> r0 = java.util.AbstractList.class
            if (r4 != r0) goto L1c
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f447a
            goto L29
        L1c:
            java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
            if (r4 != r0) goto L23
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f449c
            goto L29
        L23:
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f447a
            java.lang.reflect.TypeVariable[] r0 = r4.getTypeParameters()
        L29:
            r1 = 0
            if (r0 != 0) goto L2e
            r2 = r1
            goto L2f
        L2e:
            int r2 = r0.length
        L2f:
            r3 = 1
            if (r2 != r3) goto L47
            Ad.m r4 = new Ad.m
            r0 = r0[r1]
            java.lang.String r0 = r0.getName()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            od.g[] r5 = new p303od.g[]{r5}
            r1 = 0
            r4.<init>(r0, r5, r1)
            return r4
        L47:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot create TypeBindings for class "
            r0.<init>(r1)
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = " with 1 type parameter: class expects "
            r0.append(r4)
            r0.append(r2)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            throw r5
    }

    public static Ad.m b(java.lang.Class<?> r4, p303od.g r5, p303od.g r6) {
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            if (r4 != r0) goto L7
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f452f
            goto L1b
        L7:
            java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
            if (r4 != r0) goto Le
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f453g
            goto L1b
        Le:
            java.lang.Class<java.util.LinkedHashMap> r0 = java.util.LinkedHashMap.class
            if (r4 != r0) goto L15
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f454h
            goto L1b
        L15:
            java.lang.reflect.TypeVariable<?>[] r0 = Ad.m.b.f447a
            java.lang.reflect.TypeVariable[] r0 = r4.getTypeParameters()
        L1b:
            r1 = 0
            if (r0 != 0) goto L20
            r2 = r1
            goto L21
        L20:
            int r2 = r0.length
        L21:
            r3 = 2
            if (r2 != r3) goto L40
            Ad.m r4 = new Ad.m
            r1 = r0[r1]
            java.lang.String r1 = r1.getName()
            r2 = 1
            r0 = r0[r2]
            java.lang.String r0 = r0.getName()
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            od.g[] r5 = new p303od.g[]{r5, r6}
            r6 = 0
            r4.<init>(r0, r5, r6)
            return r4
        L40:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot create TypeBindings for class "
            r6.<init>(r0)
            java.lang.String r4 = r4.getName()
            r6.append(r4)
            java.lang.String r4 = " with 2 type parameters: class expects "
            r6.append(r4)
            r6.append(r2)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
    }

    public static Ad.m c(java.lang.Class<?> r6, p303od.g[] r7) {
            int r0 = r7.length
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L6b
            r3 = 2
            if (r0 == r3) goto L62
            java.lang.reflect.TypeVariable[] r0 = r6.getTypeParameters()
            if (r0 == 0) goto L22
            int r3 = r0.length
            if (r3 != 0) goto L12
            goto L22
        L12:
            int r3 = r0.length
            java.lang.String[] r4 = new java.lang.String[r3]
        L15:
            if (r1 >= r3) goto L24
            r5 = r0[r1]
            java.lang.String r5 = r5.getName()
            r4[r1] = r5
            int r1 = r1 + 1
            goto L15
        L22:
            java.lang.String[] r4 = Ad.m.f437e
        L24:
            int r0 = r4.length
            int r1 = r7.length
            if (r0 == r1) goto L5b
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Cannot create TypeBindings for class "
            r1.<init>(r3)
            java.lang.String r3 = " with "
            J3.I.b(r6, r1, r3)
            int r6 = r7.length
            r1.append(r6)
            java.lang.String r6 = " type parameter"
            r1.append(r6)
            int r6 = r7.length
            if (r6 != r2) goto L45
            java.lang.String r6 = ""
            goto L47
        L45:
            java.lang.String r6 = "s"
        L47:
            r1.append(r6)
            java.lang.String r6 = ": class expects "
            r1.append(r6)
            int r6 = r4.length
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
        L5b:
            Ad.m r6 = new Ad.m
            r0 = 0
            r6.<init>(r4, r7, r0)
            return r6
        L62:
            r0 = r7[r1]
            r7 = r7[r2]
            Ad.m r6 = b(r6, r0, r7)
            return r6
        L6b:
            r7 = r7[r1]
            Ad.m r6 = a(r6, r7)
            return r6
    }

    public final java.util.List<p303od.g> d() {
            r1 = this;
            od.g[] r1 = r1.f441b
            int r0 = r1.length
            if (r0 != 0) goto L8
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
        L8:
            java.util.List r1 = java.util.Arrays.asList(r1)
            return r1
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            java.lang.Class<Ad.m> r1 = Ad.m.class
            boolean r1 = Bd.g.k(r1, r7)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            Ad.m r7 = (Ad.m) r7
            od.g[] r6 = r6.f441b
            int r1 = r6.length
            od.g[] r7 = r7.f441b
            int r3 = r7.length
            if (r1 == r3) goto L19
            return r2
        L19:
            r3 = r2
        L1a:
            if (r3 >= r1) goto L2a
            r4 = r7[r3]
            r5 = r6[r3]
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L27
            return r2
        L27:
            int r3 = r3 + 1
            goto L1a
        L2a:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f443d
            return r0
    }

    public java.lang.Object readResolve() {
            r1 = this;
            java.lang.String[] r0 = r1.f440a
            if (r0 == 0) goto L9
            int r0 = r0.length
            if (r0 != 0) goto L8
            goto L9
        L8:
            return r1
        L9:
            Ad.m r1 = Ad.m.f439g
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            od.g[] r6 = r6.f441b
            int r0 = r6.length
            if (r0 != 0) goto L8
            java.lang.String r6 = "<>"
            return r6
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<"
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L30
            if (r2 <= 0) goto L1a
            r3 = 44
            r0.append(r3)
        L1a:
            r3 = r6[r2]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r5 = 40
            r4.<init>(r5)
            r3.m1(r4)
            java.lang.String r3 = r4.toString()
            r0.append(r3)
            int r2 = r2 + 1
            goto L11
        L30:
            r6 = 62
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
