package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.reflect.Type[] f633a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f634b = true;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.reflect.GenericArrayType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Type f635a;

        public a(java.lang.reflect.Type r1) {
                r0 = this;
                r0.<init>()
                r0.f635a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.reflect.GenericArrayType
                if (r0 == 0) goto Le
                java.lang.reflect.GenericArrayType r2 = (java.lang.reflect.GenericArrayType) r2
                boolean r1 = Ak.K.b(r1, r2)
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // java.lang.reflect.GenericArrayType
        public final java.lang.reflect.Type getGenericComponentType() {
                r0 = this;
                java.lang.reflect.Type r0 = r0.f635a
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.reflect.Type r0 = r0.f635a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.reflect.Type r1 = r1.f635a
                java.lang.String r1 = Ak.K.o(r1)
                r0.append(r1)
                java.lang.String r1 = "[]"
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.lang.reflect.ParameterizedType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Type f636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Type f637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.reflect.Type[] f638c;

        public b(java.lang.reflect.Type r5, java.lang.reflect.Type r6, java.lang.reflect.Type... r7) {
                r4 = this;
                r4.<init>()
                boolean r0 = r6 instanceof java.lang.Class
                r1 = 0
                if (r0 == 0) goto L22
                r0 = 1
                if (r5 != 0) goto Ld
                r2 = r0
                goto Le
            Ld:
                r2 = r1
            Le:
                r3 = r6
                java.lang.Class r3 = (java.lang.Class) r3
                java.lang.Class r3 = r3.getEnclosingClass()
                if (r3 != 0) goto L18
                goto L19
            L18:
                r0 = r1
            L19:
                if (r2 != r0) goto L1c
                goto L22
            L1c:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                r4.<init>()
                throw r4
            L22:
                int r0 = r7.length
            L23:
                if (r1 >= r0) goto L32
                r2 = r7[r1]
                java.lang.String r3 = "typeArgument == null"
                java.util.Objects.requireNonNull(r2, r3)
                Ak.K.a(r2)
                int r1 = r1 + 1
                goto L23
            L32:
                r4.f636a = r5
                r4.f637b = r6
                java.lang.Object r5 = r7.clone()
                java.lang.reflect.Type[] r5 = (java.lang.reflect.Type[]) r5
                r4.f638c = r5
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.reflect.ParameterizedType
                if (r0 == 0) goto Le
                java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
                boolean r1 = Ak.K.b(r1, r2)
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // java.lang.reflect.ParameterizedType
        public final java.lang.reflect.Type[] getActualTypeArguments() {
                r0 = this;
                java.lang.reflect.Type[] r0 = r0.f638c
                java.lang.Object r0 = r0.clone()
                java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
                return r0
        }

        @Override // java.lang.reflect.ParameterizedType
        public final java.lang.reflect.Type getOwnerType() {
                r0 = this;
                java.lang.reflect.Type r0 = r0.f636a
                return r0
        }

        @Override // java.lang.reflect.ParameterizedType
        public final java.lang.reflect.Type getRawType() {
                r0 = this;
                java.lang.reflect.Type r0 = r0.f637b
                return r0
        }

        public final int hashCode() {
                r2 = this;
                java.lang.reflect.Type[] r0 = r2.f638c
                int r0 = java.util.Arrays.hashCode(r0)
                java.lang.reflect.Type r1 = r2.f637b
                int r1 = r1.hashCode()
                r0 = r0 ^ r1
                java.lang.reflect.Type r2 = r2.f636a
                if (r2 == 0) goto L16
                int r2 = r2.hashCode()
                goto L17
            L16:
                r2 = 0
            L17:
                r2 = r2 ^ r0
                return r2
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.reflect.Type[] r0 = r4.f638c
                int r1 = r0.length
                java.lang.reflect.Type r4 = r4.f637b
                if (r1 != 0) goto Lc
                java.lang.String r4 = Ak.K.o(r4)
                return r4
            Lc:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                int r2 = r0.length
                r3 = 1
                int r2 = r2 + r3
                int r2 = r2 * 30
                r1.<init>(r2)
                java.lang.String r4 = Ak.K.o(r4)
                r1.append(r4)
                java.lang.String r4 = "<"
                r1.append(r4)
                r4 = 0
                r4 = r0[r4]
                java.lang.String r4 = Ak.K.o(r4)
                r1.append(r4)
            L2c:
                int r4 = r0.length
                if (r3 >= r4) goto L40
                java.lang.String r4 = ", "
                r1.append(r4)
                r4 = r0[r3]
                java.lang.String r4 = Ak.K.o(r4)
                r1.append(r4)
                int r3 = r3 + 1
                goto L2c
            L40:
                java.lang.String r4 = ">"
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements java.lang.reflect.WildcardType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Type f639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Type f640b;

        public c(java.lang.reflect.Type[] r4, java.lang.reflect.Type[] r5) {
                r3 = this;
                r3.<init>()
                int r0 = r5.length
                r1 = 1
                if (r0 > r1) goto L43
                int r0 = r4.length
                if (r0 != r1) goto L3d
                int r0 = r5.length
                r2 = 0
                if (r0 != r1) goto L2b
                r0 = r5[r2]
                r0.getClass()
                r0 = r5[r2]
                Ak.K.a(r0)
                r4 = r4[r2]
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                if (r4 != r0) goto L25
                r4 = r5[r2]
                r3.f640b = r4
                r3.f639a = r0
                return
            L25:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                r3.<init>()
                throw r3
            L2b:
                r5 = r4[r2]
                r5.getClass()
                r5 = r4[r2]
                Ak.K.a(r5)
                r5 = 0
                r3.f640b = r5
                r4 = r4[r2]
                r3.f639a = r4
                return
            L3d:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                r3.<init>()
                throw r3
            L43:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                r3.<init>()
                throw r3
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.reflect.WildcardType
                if (r0 == 0) goto Le
                java.lang.reflect.WildcardType r2 = (java.lang.reflect.WildcardType) r2
                boolean r1 = Ak.K.b(r1, r2)
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // java.lang.reflect.WildcardType
        public final java.lang.reflect.Type[] getLowerBounds() {
                r2 = this;
                java.lang.reflect.Type r2 = r2.f640b
                if (r2 == 0) goto Lb
                r0 = 1
                java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
                r1 = 0
                r0[r1] = r2
                return r0
            Lb:
                java.lang.reflect.Type[] r2 = Ak.K.f633a
                return r2
        }

        @Override // java.lang.reflect.WildcardType
        public final java.lang.reflect.Type[] getUpperBounds() {
                r2 = this;
                java.lang.reflect.Type r2 = r2.f639a
                r0 = 1
                java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
                r1 = 0
                r0[r1] = r2
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.reflect.Type r0 = r1.f640b
                if (r0 == 0) goto Lb
                int r0 = r0.hashCode()
                int r0 = r0 + 31
                goto Lc
            Lb:
                r0 = 1
            Lc:
                java.lang.reflect.Type r1 = r1.f639a
                int r1 = r1.hashCode()
                int r1 = r1 + 31
                r1 = r1 ^ r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.reflect.Type r0 = r2.f640b
                if (r0 == 0) goto L17
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r1 = "? super "
                r2.<init>(r1)
                java.lang.String r0 = Ak.K.o(r0)
                r2.append(r0)
                java.lang.String r2 = r2.toString()
                return r2
            L17:
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                java.lang.reflect.Type r2 = r2.f639a
                if (r2 != r0) goto L20
                java.lang.String r2 = "?"
                return r2
            L20:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "? extends "
                r0.<init>(r1)
                java.lang.String r2 = Ak.K.o(r2)
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            r0 = 0
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
            Ak.K.f633a = r0
            return
    }

    public static void a(java.lang.reflect.Type r1) {
            boolean r0 = r1 instanceof java.lang.Class
            if (r0 == 0) goto L13
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r1 = r1.isPrimitive()
            if (r1 != 0) goto Ld
            goto L13
        Ld:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L13:
            return
    }

    public static boolean b(java.lang.reflect.Type r5, java.lang.reflect.Type r6) {
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof java.lang.Class
            if (r1 == 0) goto Ld
            boolean r5 = r5.equals(r6)
            return r5
        Ld:
            boolean r1 = r5 instanceof java.lang.reflect.ParameterizedType
            r2 = 0
            if (r1 == 0) goto L51
            boolean r1 = r6 instanceof java.lang.reflect.ParameterizedType
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.reflect.ParameterizedType r5 = (java.lang.reflect.ParameterizedType) r5
            java.lang.reflect.ParameterizedType r6 = (java.lang.reflect.ParameterizedType) r6
            java.lang.reflect.Type r1 = r5.getOwnerType()
            java.lang.reflect.Type r3 = r6.getOwnerType()
            if (r1 == r3) goto L30
            if (r1 == 0) goto L2e
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L2e
            goto L30
        L2e:
            r1 = r2
            goto L31
        L30:
            r1 = r0
        L31:
            java.lang.reflect.Type r3 = r5.getRawType()
            java.lang.reflect.Type r4 = r6.getRawType()
            boolean r3 = r3.equals(r4)
            java.lang.reflect.Type[] r5 = r5.getActualTypeArguments()
            java.lang.reflect.Type[] r6 = r6.getActualTypeArguments()
            boolean r5 = java.util.Arrays.equals(r5, r6)
            if (r1 == 0) goto L50
            if (r3 == 0) goto L50
            if (r5 == 0) goto L50
            return r0
        L50:
            return r2
        L51:
            boolean r1 = r5 instanceof java.lang.reflect.GenericArrayType
            if (r1 == 0) goto L6b
            boolean r0 = r6 instanceof java.lang.reflect.GenericArrayType
            if (r0 != 0) goto L5a
            return r2
        L5a:
            java.lang.reflect.GenericArrayType r5 = (java.lang.reflect.GenericArrayType) r5
            java.lang.reflect.GenericArrayType r6 = (java.lang.reflect.GenericArrayType) r6
            java.lang.reflect.Type r5 = r5.getGenericComponentType()
            java.lang.reflect.Type r6 = r6.getGenericComponentType()
            boolean r5 = b(r5, r6)
            return r5
        L6b:
            boolean r1 = r5 instanceof java.lang.reflect.WildcardType
            if (r1 == 0) goto L96
            boolean r1 = r6 instanceof java.lang.reflect.WildcardType
            if (r1 != 0) goto L74
            return r2
        L74:
            java.lang.reflect.WildcardType r5 = (java.lang.reflect.WildcardType) r5
            java.lang.reflect.WildcardType r6 = (java.lang.reflect.WildcardType) r6
            java.lang.reflect.Type[] r1 = r5.getUpperBounds()
            java.lang.reflect.Type[] r3 = r6.getUpperBounds()
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L95
            java.lang.reflect.Type[] r5 = r5.getLowerBounds()
            java.lang.reflect.Type[] r6 = r6.getLowerBounds()
            boolean r5 = java.util.Arrays.equals(r5, r6)
            if (r5 == 0) goto L95
            return r0
        L95:
            return r2
        L96:
            boolean r1 = r5 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto Lbc
            boolean r1 = r6 instanceof java.lang.reflect.TypeVariable
            if (r1 != 0) goto L9f
            return r2
        L9f:
            java.lang.reflect.TypeVariable r5 = (java.lang.reflect.TypeVariable) r5
            java.lang.reflect.TypeVariable r6 = (java.lang.reflect.TypeVariable) r6
            java.lang.reflect.GenericDeclaration r1 = r5.getGenericDeclaration()
            java.lang.reflect.GenericDeclaration r3 = r6.getGenericDeclaration()
            if (r1 != r3) goto Lbc
            java.lang.String r5 = r5.getName()
            java.lang.String r6 = r6.getName()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto Lbc
            return r0
        Lbc:
            return r2
    }

    public static java.lang.reflect.Type c(java.lang.reflect.Type r3, java.lang.Class<?> r4, java.lang.Class<?> r5) {
            if (r5 != r4) goto L3
            return r3
        L3:
            boolean r3 = r5.isInterface()
            if (r3 == 0) goto L32
            java.lang.Class[] r3 = r4.getInterfaces()
            int r0 = r3.length
            r1 = 0
        Lf:
            if (r1 >= r0) goto L32
            r2 = r3[r1]
            if (r2 != r5) goto L1c
            java.lang.reflect.Type[] r3 = r4.getGenericInterfaces()
            r3 = r3[r1]
            return r3
        L1c:
            boolean r2 = r5.isAssignableFrom(r2)
            if (r2 == 0) goto L2f
            java.lang.reflect.Type[] r4 = r4.getGenericInterfaces()
            r4 = r4[r1]
            r3 = r3[r1]
            java.lang.reflect.Type r3 = c(r4, r3, r5)
            return r3
        L2f:
            int r1 = r1 + 1
            goto Lf
        L32:
            boolean r3 = r4.isInterface()
            if (r3 != 0) goto L58
        L38:
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            if (r4 == r3) goto L58
            java.lang.Class r3 = r4.getSuperclass()
            if (r3 != r5) goto L47
            java.lang.reflect.Type r3 = r4.getGenericSuperclass()
            return r3
        L47:
            boolean r0 = r5.isAssignableFrom(r3)
            if (r0 == 0) goto L56
            java.lang.reflect.Type r4 = r4.getGenericSuperclass()
            java.lang.reflect.Type r3 = c(r4, r3, r5)
            return r3
        L56:
            r4 = r3
            goto L38
        L58:
            return r5
    }

    public static java.lang.reflect.Type d(int r4, java.lang.reflect.ParameterizedType r5) {
            java.lang.reflect.Type[] r0 = r5.getActualTypeArguments()
            if (r4 < 0) goto L19
            int r1 = r0.length
            if (r4 >= r1) goto L19
            r4 = r0[r4]
            boolean r5 = r4 instanceof java.lang.reflect.WildcardType
            if (r5 == 0) goto L18
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            java.lang.reflect.Type[] r4 = r4.getUpperBounds()
            r5 = 0
            r4 = r4[r5]
        L18:
            return r4
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Index "
            java.lang.String r3 = " not in range [0,"
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r2, r3)
            int r0 = r0.length
            r4.append(r0)
            java.lang.String r0 = ") for "
            r4.append(r0)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
    }

    public static java.lang.Class<?> e(java.lang.reflect.Type r3) {
            java.lang.String r0 = "type == null"
            java.util.Objects.requireNonNull(r3, r0)
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto Lc
            java.lang.Class r3 = (java.lang.Class) r3
            return r3
        Lc:
            boolean r0 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L23
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type r3 = r3.getRawType()
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L1d
            java.lang.Class r3 = (java.lang.Class) r3
            return r3
        L1d:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
        L23:
            boolean r0 = r3 instanceof java.lang.reflect.GenericArrayType
            r1 = 0
            if (r0 == 0) goto L3b
            java.lang.reflect.GenericArrayType r3 = (java.lang.reflect.GenericArrayType) r3
            java.lang.reflect.Type r3 = r3.getGenericComponentType()
            java.lang.Class r3 = e(r3)
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r1)
            java.lang.Class r3 = r3.getClass()
            return r3
        L3b:
            boolean r0 = r3 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L42
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            return r3
        L42:
            boolean r0 = r3 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L53
            java.lang.reflect.WildcardType r3 = (java.lang.reflect.WildcardType) r3
            java.lang.reflect.Type[] r3 = r3.getUpperBounds()
            r3 = r3[r1]
            java.lang.Class r3 = e(r3)
            return r3
        L53:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected a Class, ParameterizedType, or GenericArrayType, but <"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = "> is of type "
            r1.append(r2)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static java.lang.reflect.Type f(java.lang.reflect.Type r2, java.lang.Class r3) {
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            boolean r1 = r0.isAssignableFrom(r3)
            if (r1 == 0) goto L11
            java.lang.reflect.Type r0 = c(r2, r3, r0)
            java.lang.reflect.Type r2 = m(r2, r3, r0)
            return r2
        L11:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    public static boolean g(java.lang.reflect.Type r5) {
            boolean r0 = r5 instanceof java.lang.Class
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r5 instanceof java.lang.reflect.ParameterizedType
            r2 = 1
            if (r0 == 0) goto L22
            java.lang.reflect.ParameterizedType r5 = (java.lang.reflect.ParameterizedType) r5
            java.lang.reflect.Type[] r5 = r5.getActualTypeArguments()
            int r0 = r5.length
            r3 = r1
        L13:
            if (r3 >= r0) goto L21
            r4 = r5[r3]
            boolean r4 = g(r4)
            if (r4 == 0) goto L1e
            return r2
        L1e:
            int r3 = r3 + 1
            goto L13
        L21:
            return r1
        L22:
            boolean r0 = r5 instanceof java.lang.reflect.GenericArrayType
            if (r0 == 0) goto L31
            java.lang.reflect.GenericArrayType r5 = (java.lang.reflect.GenericArrayType) r5
            java.lang.reflect.Type r5 = r5.getGenericComponentType()
            boolean r5 = g(r5)
            return r5
        L31:
            boolean r0 = r5 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L36
            return r2
        L36:
            boolean r0 = r5 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L3b
            return r2
        L3b:
            if (r5 != 0) goto L40
            java.lang.String r0 = "null"
            goto L48
        L40:
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
        L48:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected a Class, ParameterizedType, or GenericArrayType, but <"
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = "> is of type "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r5 = r2.toString()
            r1.<init>(r5)
            throw r1
    }

    public static boolean h(java.lang.Class r4, java.lang.annotation.Annotation[] r5) {
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L12
            r3 = r5[r2]
            boolean r3 = r4.isInstance(r3)
            if (r3 == 0) goto Lf
            r4 = 1
            return r4
        Lf:
            int r2 = r2 + 1
            goto L3
        L12:
            return r1
    }

    public static boolean i(java.lang.reflect.Type r2) {
            boolean r0 = Ak.K.f634b
            r1 = 0
            if (r0 == 0) goto Le
            java.lang.Class<kotlin.Unit> r0 = kotlin.Unit.class
            if (r2 != r0) goto Lb
            r2 = 1
            return r2
        Lb:
            return r1
        Lc:
            Ak.K.f634b = r1
        Le:
            return r1
    }

    public static java.lang.IllegalArgumentException j(java.lang.reflect.Method r1, java.lang.Exception r2, java.lang.String r3, java.lang.Object... r4) {
            java.lang.String r3 = java.lang.String.format(r3, r4)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "\n    for method "
            java.lang.StringBuilder r3 = A.e.e(r3, r0)
            java.lang.Class r0 = r1.getDeclaringClass()
            java.lang.String r0 = r0.getSimpleName()
            r3.append(r0)
            java.lang.String r0 = "."
            r3.append(r0)
            java.lang.String r1 = r1.getName()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r4.<init>(r1, r2)
            return r4
    }

    public static java.lang.IllegalArgumentException k(java.lang.reflect.Method r2, int r3, java.lang.String r4, java.lang.Object... r5) {
            Ak.B r0 = Ak.A.f572a
            java.lang.String r3 = r0.a(r2, r3)
            java.lang.String r0 = " ("
            java.lang.String r1 = ")"
            java.lang.String r3 = I3.C1283d.d(r4, r0, r3, r1)
            r4 = 0
            java.lang.IllegalArgumentException r2 = j(r2, r4, r3, r5)
            return r2
    }

    public static java.lang.IllegalArgumentException l(java.lang.reflect.Method r2, java.lang.Exception r3, int r4, java.lang.String r5, java.lang.Object... r6) {
            Ak.B r0 = Ak.A.f572a
            java.lang.String r4 = r0.a(r2, r4)
            java.lang.String r0 = " ("
            java.lang.String r1 = ")"
            java.lang.String r4 = I3.C1283d.d(r5, r0, r4, r1)
            java.lang.IllegalArgumentException r2 = j(r2, r3, r4, r6)
            return r2
    }

    public static java.lang.reflect.Type m(java.lang.reflect.Type r8, java.lang.Class<?> r9, java.lang.reflect.Type r10) {
            r0 = 0
            r1 = 1
        L2:
            boolean r2 = r10 instanceof java.lang.reflect.TypeVariable
            if (r2 == 0) goto L46
            java.lang.reflect.TypeVariable r10 = (java.lang.reflect.TypeVariable) r10
            java.lang.reflect.GenericDeclaration r2 = r10.getGenericDeclaration()
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L13
            java.lang.Class r2 = (java.lang.Class) r2
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 != 0) goto L17
            goto L40
        L17:
            java.lang.reflect.Type r3 = c(r8, r9, r2)
            boolean r4 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L40
            java.lang.reflect.TypeVariable[] r2 = r2.getTypeParameters()
            r4 = r0
        L24:
            int r5 = r2.length
            if (r4 >= r5) goto L3a
            r5 = r2[r4]
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto L38
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type[] r2 = r3.getActualTypeArguments()
            r2 = r2[r4]
            goto L41
        L38:
            int r4 = r4 + r1
            goto L24
        L3a:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>()
            throw r8
        L40:
            r2 = r10
        L41:
            if (r2 != r10) goto L44
            return r2
        L44:
            r10 = r2
            goto L2
        L46:
            boolean r2 = r10 instanceof java.lang.Class
            if (r2 == 0) goto L64
            r2 = r10
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r3 = r2.isArray()
            if (r3 == 0) goto L64
            java.lang.Class r10 = r2.getComponentType()
            java.lang.reflect.Type r8 = m(r8, r9, r10)
            if (r10 != r8) goto L5e
            return r2
        L5e:
            Ak.K$a r9 = new Ak.K$a
            r9.<init>(r8)
            return r9
        L64:
            boolean r2 = r10 instanceof java.lang.reflect.GenericArrayType
            if (r2 == 0) goto L7b
            java.lang.reflect.GenericArrayType r10 = (java.lang.reflect.GenericArrayType) r10
            java.lang.reflect.Type r0 = r10.getGenericComponentType()
            java.lang.reflect.Type r8 = m(r8, r9, r0)
            if (r0 != r8) goto L75
            return r10
        L75:
            Ak.K$a r9 = new Ak.K$a
            r9.<init>(r8)
            return r9
        L7b:
            boolean r2 = r10 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto Lba
            java.lang.reflect.ParameterizedType r10 = (java.lang.reflect.ParameterizedType) r10
            java.lang.reflect.Type r2 = r10.getOwnerType()
            java.lang.reflect.Type r3 = m(r8, r9, r2)
            if (r3 == r2) goto L8d
            r2 = r1
            goto L8e
        L8d:
            r2 = r0
        L8e:
            java.lang.reflect.Type[] r4 = r10.getActualTypeArguments()
            int r5 = r4.length
        L93:
            if (r0 >= r5) goto Lad
            r6 = r4[r0]
            java.lang.reflect.Type r6 = m(r8, r9, r6)
            r7 = r4[r0]
            if (r6 == r7) goto Lab
            if (r2 != 0) goto La9
            java.lang.Object r2 = r4.clone()
            r4 = r2
            java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
            r2 = r1
        La9:
            r4[r0] = r6
        Lab:
            int r0 = r0 + r1
            goto L93
        Lad:
            if (r2 == 0) goto Lb9
            Ak.K$b r8 = new Ak.K$b
            java.lang.reflect.Type r9 = r10.getRawType()
            r8.<init>(r3, r9, r4)
            return r8
        Lb9:
            return r10
        Lba:
            boolean r2 = r10 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto Lfe
            java.lang.reflect.WildcardType r10 = (java.lang.reflect.WildcardType) r10
            java.lang.reflect.Type[] r2 = r10.getLowerBounds()
            java.lang.reflect.Type[] r3 = r10.getUpperBounds()
            int r4 = r2.length
            if (r4 != r1) goto Le5
            r3 = r2[r0]
            java.lang.reflect.Type r8 = m(r8, r9, r3)
            r9 = r2[r0]
            if (r8 == r9) goto Lfe
            Ak.K$c r9 = new Ak.K$c
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            r10[r0] = r2
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            r1[r0] = r8
            r9.<init>(r10, r1)
            return r9
        Le5:
            int r2 = r3.length
            if (r2 != r1) goto Lfe
            r2 = r3[r0]
            java.lang.reflect.Type r8 = m(r8, r9, r2)
            r9 = r3[r0]
            if (r8 == r9) goto Lfe
            Ak.K$c r9 = new Ak.K$c
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            r10[r0] = r8
            java.lang.reflect.Type[] r8 = Ak.K.f633a
            r9.<init>(r10, r8)
            return r9
        Lfe:
            return r10
    }

    public static void n(java.lang.Throwable r1) {
            boolean r0 = r1 instanceof java.lang.VirtualMachineError
            if (r0 != 0) goto L13
            boolean r0 = r1 instanceof java.lang.ThreadDeath
            if (r0 != 0) goto L10
            boolean r0 = r1 instanceof java.lang.LinkageError
            if (r0 != 0) goto Ld
            return
        Ld:
            java.lang.LinkageError r1 = (java.lang.LinkageError) r1
            throw r1
        L10:
            java.lang.ThreadDeath r1 = (java.lang.ThreadDeath) r1
            throw r1
        L13:
            java.lang.VirtualMachineError r1 = (java.lang.VirtualMachineError) r1
            throw r1
    }

    public static java.lang.String o(java.lang.reflect.Type r1) {
            boolean r0 = r1 instanceof java.lang.Class
            if (r0 == 0) goto Lb
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.String r1 = r1.getName()
            return r1
        Lb:
            java.lang.String r1 = r1.toString()
            return r1
    }
}
