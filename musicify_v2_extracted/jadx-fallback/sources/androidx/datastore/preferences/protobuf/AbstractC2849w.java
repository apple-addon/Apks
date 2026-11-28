package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC2849w;
import androidx.datastore.preferences.protobuf.AbstractC2849w.a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2849w<MessageType extends androidx.datastore.preferences.protobuf.AbstractC2849w<MessageType, BuilderType>, BuilderType extends androidx.datastore.preferences.protobuf.AbstractC2849w.a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.AbstractC2828a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static java.util.Map<java.lang.Object, androidx.datastore.preferences.protobuf.AbstractC2849w<?, ?>> defaultInstanceMap;
    private int memoizedSerializedSize;
    protected androidx.datastore.preferences.protobuf.m0 unknownFields;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends androidx.datastore.preferences.protobuf.AbstractC2849w<MessageType, BuilderType>, BuilderType extends androidx.datastore.preferences.protobuf.AbstractC2849w.a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.AbstractC2828a.AbstractC0354a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f30764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f30765b;

        public a(MessageType r2) {
                r1 = this;
                r1.<init>()
                r1.f30764a = r2
                boolean r0 = r2.j()
                if (r0 != 0) goto L12
                androidx.datastore.preferences.protobuf.w r2 = r2.l()
                r1.f30765b = r2
                return
            L12:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Default instance must be immutable."
                r1.<init>(r2)
                throw r1
        }

        public final MessageType c() {
                r1 = this;
                androidx.datastore.preferences.protobuf.w r1 = r1.e()
                r1.getClass()
                r0 = 1
                boolean r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.i(r1, r0)
                if (r0 == 0) goto Lf
                return r1
            Lf:
                androidx.datastore.preferences.protobuf.k0 r1 = new androidx.datastore.preferences.protobuf.k0
                r1.<init>()
                throw r1
        }

        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r2 = this;
                androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r1 = r2.f30764a
                java.lang.Object r0 = r1.f(r0)
                androidx.datastore.preferences.protobuf.w$a r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w.a) r0
                androidx.datastore.preferences.protobuf.w r2 = r2.e()
                r0.f30765b = r2
                return r0
        }

        public final MessageType e() {
                r3 = this;
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r3.f30765b
                boolean r0 = r0.j()
                if (r0 != 0) goto Lb
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r3.f30765b
                return r3
            Lb:
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r3.f30765b
                r0.getClass()
                androidx.datastore.preferences.protobuf.c0 r1 = androidx.datastore.preferences.protobuf.c0.f30647c
                r1.getClass()
                java.lang.Class r2 = r0.getClass()
                androidx.datastore.preferences.protobuf.f0 r1 = r1.a(r2)
                r1.b(r0)
                r0.k()
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r3.f30765b
                return r3
        }

        public final void f() {
                r4 = this;
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r4.f30765b
                boolean r0 = r0.j()
                if (r0 != 0) goto L22
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r4.f30764a
                androidx.datastore.preferences.protobuf.w r0 = r0.l()
                MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r1 = r4.f30765b
                androidx.datastore.preferences.protobuf.c0 r2 = androidx.datastore.preferences.protobuf.c0.f30647c
                r2.getClass()
                java.lang.Class r3 = r0.getClass()
                androidx.datastore.preferences.protobuf.f0 r2 = r2.a(r3)
                r2.a(r0, r1)
                r4.f30765b = r0
            L22:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends androidx.datastore.preferences.protobuf.AbstractC2849w<T, ?>> extends androidx.datastore.preferences.protobuf.AbstractC2829b<T> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends androidx.datastore.preferences.protobuf.AbstractC2849w.c<MessageType, BuilderType>, BuilderType> extends androidx.datastore.preferences.protobuf.AbstractC2849w<MessageType, BuilderType> implements androidx.datastore.preferences.protobuf.S {
        protected androidx.datastore.preferences.protobuf.C2845s<androidx.datastore.preferences.protobuf.AbstractC2849w.d> extensions;

        public c() {
                r1 = this;
                r1.<init>()
                androidx.datastore.preferences.protobuf.s<?> r0 = androidx.datastore.preferences.protobuf.C2845s.f30752d
                r1.extensions = r0
                return
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2849w, androidx.datastore.preferences.protobuf.S
        public final androidx.datastore.preferences.protobuf.AbstractC2849w a() {
                r1 = this;
                androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_DEFAULT_INSTANCE
                java.lang.Object r1 = r1.f(r0)
                androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
                return r1
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2849w, androidx.datastore.preferences.protobuf.Q
        public final androidx.datastore.preferences.protobuf.AbstractC2849w.a newBuilderForType() {
                r1 = this;
                androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER
                java.lang.Object r1 = r1.f(r0)
                androidx.datastore.preferences.protobuf.w$a r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w.a) r1
                return r1
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements androidx.datastore.preferences.protobuf.C2845s.b<androidx.datastore.preferences.protobuf.AbstractC2849w.d> {
        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Object r1) {
                r0 = this;
                androidx.datastore.preferences.protobuf.w$d r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w.d) r1
                r1.getClass()
                r0 = 0
                return r0
        }

        @Override // androidx.datastore.preferences.protobuf.C2845s.b
        public final androidx.datastore.preferences.protobuf.r0 h() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends androidx.datastore.preferences.protobuf.Q, Type> extends androidx.datastore.preferences.protobuf.AbstractC2833f {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum f extends java.lang.Enum<androidx.datastore.preferences.protobuf.AbstractC2849w.f> {
        private static final /* synthetic */ androidx.datastore.preferences.protobuf.AbstractC2849w.f[] $VALUES = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f BUILD_MESSAGE_INFO = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f GET_DEFAULT_INSTANCE = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f GET_MEMOIZED_IS_INITIALIZED = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f GET_PARSER = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f NEW_BUILDER = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f NEW_MUTABLE_INSTANCE = null;
        public static final androidx.datastore.preferences.protobuf.AbstractC2849w.f SET_MEMOIZED_IS_INITIALIZED = null;

        static {
                androidx.datastore.preferences.protobuf.w$f r0 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r1 = "GET_MEMOIZED_IS_INITIALIZED"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_MEMOIZED_IS_INITIALIZED = r0
                androidx.datastore.preferences.protobuf.w$f r1 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r2 = "SET_MEMOIZED_IS_INITIALIZED"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.SET_MEMOIZED_IS_INITIALIZED = r1
                androidx.datastore.preferences.protobuf.w$f r2 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r3 = "BUILD_MESSAGE_INFO"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.BUILD_MESSAGE_INFO = r2
                androidx.datastore.preferences.protobuf.w$f r3 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r4 = "NEW_MUTABLE_INSTANCE"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_MUTABLE_INSTANCE = r3
                androidx.datastore.preferences.protobuf.w$f r4 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r5 = "NEW_BUILDER"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER = r4
                androidx.datastore.preferences.protobuf.w$f r5 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r6 = "GET_DEFAULT_INSTANCE"
                r7 = 5
                r5.<init>(r6, r7)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_DEFAULT_INSTANCE = r5
                androidx.datastore.preferences.protobuf.w$f r6 = new androidx.datastore.preferences.protobuf.w$f
                java.lang.String r7 = "GET_PARSER"
                r8 = 6
                r6.<init>(r7, r8)
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_PARSER = r6
                androidx.datastore.preferences.protobuf.w$f[] r0 = new androidx.datastore.preferences.protobuf.AbstractC2849w.f[]{r0, r1, r2, r3, r4, r5, r6}
                androidx.datastore.preferences.protobuf.AbstractC2849w.f.$VALUES = r0
                return
        }

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.datastore.preferences.protobuf.AbstractC2849w.f valueOf(java.lang.String r1) {
                java.lang.Class<androidx.datastore.preferences.protobuf.w$f> r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.datastore.preferences.protobuf.w$f r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w.f) r1
                return r1
        }

        public static androidx.datastore.preferences.protobuf.AbstractC2849w.f[] values() {
                androidx.datastore.preferences.protobuf.w$f[] r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.datastore.preferences.protobuf.w$f[] r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w.f[]) r0
                return r0
        }
    }

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            androidx.datastore.preferences.protobuf.AbstractC2849w.defaultInstanceMap = r0
            return
    }

    public AbstractC2849w() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedSerializedSize = r0
            androidx.datastore.preferences.protobuf.m0 r0 = androidx.datastore.preferences.protobuf.m0.f30728f
            r1.unknownFields = r0
            return
    }

    public static <T extends androidx.datastore.preferences.protobuf.AbstractC2849w<?, ?>> T g(java.lang.Class<T> r3) {
            java.util.Map<java.lang.Object, androidx.datastore.preferences.protobuf.w<?, ?>> r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.defaultInstanceMap
            java.lang.Object r0 = r0.get(r3)
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0
            if (r0 != 0) goto L28
            java.lang.String r0 = r3.getName()     // Catch: java.lang.ClassNotFoundException -> L1f
            java.lang.ClassLoader r1 = r3.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1f
            r2 = 1
            java.lang.Class.forName(r0, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L1f
            java.util.Map<java.lang.Object, androidx.datastore.preferences.protobuf.w<?, ?>> r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.defaultInstanceMap
            java.lang.Object r0 = r0.get(r3)
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0
            goto L28
        L1f:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Class initialization cannot fail."
            r0.<init>(r1, r3)
            throw r0
        L28:
            if (r0 != 0) goto L46
            java.lang.Object r0 = androidx.datastore.preferences.protobuf.o0.d(r3)
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0
            androidx.datastore.preferences.protobuf.w$f r1 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_DEFAULT_INSTANCE
            java.lang.Object r0 = r0.f(r1)
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0
            if (r0 == 0) goto L40
            java.util.Map<java.lang.Object, androidx.datastore.preferences.protobuf.w<?, ?>> r1 = androidx.datastore.preferences.protobuf.AbstractC2849w.defaultInstanceMap
            r1.put(r3, r0)
            return r0
        L40:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L46:
            return r0
    }

    public static java.lang.Object h(java.lang.reflect.Method r0, androidx.datastore.preferences.protobuf.Q r1, java.lang.Object... r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L5 java.lang.IllegalAccessException -> L20
            return r0
        L5:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            boolean r1 = r0 instanceof java.lang.RuntimeException
            if (r1 != 0) goto L1d
            boolean r1 = r0 instanceof java.lang.Error
            if (r1 == 0) goto L15
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        L15:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Unexpected exception thrown by generated accessor method."
            r1.<init>(r2, r0)
            throw r1
        L1d:
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
            throw r0
        L20:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Couldn't use Java reflection to implement protocol message reflection."
            r1.<init>(r2, r0)
            throw r1
    }

    public static final <T extends androidx.datastore.preferences.protobuf.AbstractC2849w<T, ?>> boolean i(T r2, boolean r3) {
            androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_MEMOIZED_IS_INITIALIZED
            java.lang.Object r0 = r2.f(r0)
            java.lang.Byte r0 = (java.lang.Byte) r0
            byte r0 = r0.byteValue()
            r1 = 1
            if (r0 != r1) goto L10
            return r1
        L10:
            if (r0 != 0) goto L14
            r2 = 0
            return r2
        L14:
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r0 = r0.a(r1)
            boolean r0 = r0.c(r2)
            if (r3 == 0) goto L2c
            androidx.datastore.preferences.protobuf.w$f r3 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.SET_MEMOIZED_IS_INITIALIZED
            r2.f(r3)
        L2c:
            return r0
    }

    public static <T extends androidx.datastore.preferences.protobuf.AbstractC2849w<?, ?>> void m(java.lang.Class<T> r1, T r2) {
            r2.k()
            java.util.Map<java.lang.Object, androidx.datastore.preferences.protobuf.w<?, ?>> r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.defaultInstanceMap
            r0.put(r1, r2)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.S
    public androidx.datastore.preferences.protobuf.AbstractC2849w a() {
            r1 = this;
            androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.GET_DEFAULT_INSTANCE
            java.lang.Object r1 = r1.f(r0)
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final void b(androidx.datastore.preferences.protobuf.AbstractC2838k r3) throws java.io.IOException {
            r2 = this;
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r0 = r0.a(r1)
            androidx.datastore.preferences.protobuf.l r1 = r3.f30717a
            if (r1 == 0) goto L12
            goto L17
        L12:
            androidx.datastore.preferences.protobuf.l r1 = new androidx.datastore.preferences.protobuf.l
            r1.<init>(r3)
        L17:
            r0.h(r2, r1)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2828a
    public final int c() {
            r1 = this;
            int r1 = r1.memoizedSerializedSize
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r0
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2828a
    public final int d(androidx.datastore.preferences.protobuf.f0 r3) {
            r2 = this;
            boolean r0 = r2.j()
            if (r0 == 0) goto L2d
            if (r3 != 0) goto L1a
            androidx.datastore.preferences.protobuf.c0 r3 = androidx.datastore.preferences.protobuf.c0.f30647c
            r3.getClass()
            java.lang.Class r0 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r3 = r3.a(r0)
            int r2 = r3.e(r2)
            goto L1e
        L1a:
            int r2 = r3.e(r2)
        L1e:
            if (r2 < 0) goto L21
            return r2
        L21:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "serialized size must be non-negative, was "
            java.lang.String r2 = F9.c.a(r2, r0)
            r3.<init>(r2)
            throw r3
        L2d:
            int r0 = r2.c()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L3b
            int r2 = r2.c()
            return r2
        L3b:
            if (r3 != 0) goto L4f
            androidx.datastore.preferences.protobuf.c0 r3 = androidx.datastore.preferences.protobuf.c0.f30647c
            r3.getClass()
            java.lang.Class r0 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r3 = r3.a(r0)
            int r3 = r3.e(r2)
            goto L53
        L4f:
            int r3 = r3.e(r2)
        L53:
            r2.e(r3)
            return r3
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2828a
    public final void e(int r3) {
            r2 = this;
            if (r3 < 0) goto Lf
            int r0 = r2.memoizedSerializedSize
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r3 = r3 & r1
            r3 = r3 | r0
            r2.memoizedSerializedSize = r3
            return
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "serialized size must be non-negative, was "
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 != 0) goto L7
            goto L11
        L7:
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r1 = r3.getClass()
            if (r0 == r1) goto L13
        L11:
            r2 = 0
            return r2
        L13:
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r0 = r0.a(r1)
            androidx.datastore.preferences.protobuf.w r3 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r3
            boolean r2 = r0.i(r2, r3)
            return r2
    }

    public abstract java.lang.Object f(androidx.datastore.preferences.protobuf.AbstractC2849w.f r1);

    @Override // androidx.datastore.preferences.protobuf.Q
    public final int getSerializedSize() {
            r1 = this;
            r0 = 0
            int r1 = r1.d(r0)
            return r1
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.j()
            if (r0 == 0) goto L18
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r0 = r0.a(r1)
            int r2 = r0.g(r2)
            return r2
        L18:
            int r0 = r2.memoizedHashCode
            if (r0 != 0) goto L2f
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.datastore.preferences.protobuf.f0 r0 = r0.a(r1)
            int r0 = r0.g(r2)
            r2.memoizedHashCode = r0
        L2f:
            int r2 = r2.memoizedHashCode
            return r2
    }

    public final boolean j() {
            r1 = this;
            int r1 = r1.memoizedSerializedSize
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final void k() {
            r2 = this;
            int r0 = r2.memoizedSerializedSize
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            r2.memoizedSerializedSize = r0
            return
    }

    public final MessageType l() {
            r1 = this;
            androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_MUTABLE_INSTANCE
            java.lang.Object r1 = r1.f(r0)
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public androidx.datastore.preferences.protobuf.AbstractC2849w.a newBuilderForType() {
            r1 = this;
            androidx.datastore.preferences.protobuf.w$f r0 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER
            java.lang.Object r1 = r1.f(r0)
            androidx.datastore.preferences.protobuf.w$a r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w.a) r1
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            char[] r1 = androidx.datastore.preferences.protobuf.T.f30623a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "# "
            r1.append(r2)
            r1.append(r0)
            r0 = 0
            androidx.datastore.preferences.protobuf.T.c(r3, r1, r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
