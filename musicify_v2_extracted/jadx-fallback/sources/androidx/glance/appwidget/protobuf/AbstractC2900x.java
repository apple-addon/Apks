package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.AbstractC2900x;
import androidx.glance.appwidget.protobuf.AbstractC2900x.a;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2900x<MessageType extends androidx.glance.appwidget.protobuf.AbstractC2900x<MessageType, BuilderType>, BuilderType extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<MessageType, BuilderType>> extends androidx.glance.appwidget.protobuf.AbstractC2878a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static java.util.Map<java.lang.Object, androidx.glance.appwidget.protobuf.AbstractC2900x<?, ?>> defaultInstanceMap;
    private int memoizedSerializedSize;
    protected androidx.glance.appwidget.protobuf.n0 unknownFields;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends androidx.glance.appwidget.protobuf.AbstractC2900x<MessageType, BuilderType>, BuilderType extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<MessageType, BuilderType>> extends androidx.glance.appwidget.protobuf.AbstractC2878a.AbstractC0360a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f31384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f31385b;

        public a(MessageType r2) {
                r1 = this;
                r1.<init>()
                r1.f31384a = r2
                boolean r0 = r2.m()
                if (r0 != 0) goto L12
                androidx.glance.appwidget.protobuf.x r2 = r2.o()
                r1.f31385b = r2
                return
            L12:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Default instance must be immutable."
                r1.<init>(r2)
                throw r1
        }

        public static <MessageType> void g(MessageType r2, MessageType r3) {
                androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
                r0.getClass()
                java.lang.Class r1 = r2.getClass()
                androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
                r0.a(r2, r3)
                return
        }

        public final MessageType c() {
                r1 = this;
                androidx.glance.appwidget.protobuf.x r1 = r1.e()
                r1.getClass()
                r0 = 1
                boolean r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.l(r1, r0)
                if (r0 == 0) goto Lf
                return r1
            Lf:
                androidx.glance.appwidget.protobuf.l0 r1 = new androidx.glance.appwidget.protobuf.l0
                r1.<init>()
                throw r1
        }

        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r2 = this;
                androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_BUILDER
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r2.f31384a
                java.lang.Object r0 = r1.i(r0)
                androidx.glance.appwidget.protobuf.x$a r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x.a) r0
                androidx.glance.appwidget.protobuf.x r2 = r2.e()
                r0.f31385b = r2
                return r0
        }

        public final MessageType e() {
                r3 = this;
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r0 = r3.f31385b
                boolean r0 = r0.m()
                if (r0 != 0) goto Lb
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r3 = r3.f31385b
                return r3
            Lb:
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r0 = r3.f31385b
                r0.getClass()
                androidx.glance.appwidget.protobuf.d0 r1 = androidx.glance.appwidget.protobuf.d0.f31265c
                r1.getClass()
                java.lang.Class r2 = r0.getClass()
                androidx.glance.appwidget.protobuf.g0 r1 = r1.a(r2)
                r1.b(r0)
                r0.n()
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r3 = r3.f31385b
                return r3
        }

        public final void f() {
                r2 = this;
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r0 = r2.f31385b
                boolean r0 = r0.m()
                if (r0 != 0) goto L15
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r0 = r2.f31384a
                androidx.glance.appwidget.protobuf.x r0 = r0.o()
                MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r2.f31385b
                g(r0, r1)
                r2.f31385b = r0
            L15:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends androidx.glance.appwidget.protobuf.AbstractC2900x<T, ?>> extends androidx.glance.appwidget.protobuf.AbstractC2879b<T> {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends androidx.glance.appwidget.protobuf.AbstractC2900x.c<MessageType, BuilderType>, BuilderType> extends androidx.glance.appwidget.protobuf.AbstractC2900x<MessageType, BuilderType> implements androidx.glance.appwidget.protobuf.T {
        protected androidx.glance.appwidget.protobuf.C2896t<androidx.glance.appwidget.protobuf.AbstractC2900x.d> extensions;

        public c() {
                r1 = this;
                r1.<init>()
                androidx.glance.appwidget.protobuf.t<?> r0 = androidx.glance.appwidget.protobuf.C2896t.f31372d
                r1.extensions = r0
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x, androidx.glance.appwidget.protobuf.T
        public final androidx.glance.appwidget.protobuf.AbstractC2900x a() {
                r1 = this;
                androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_DEFAULT_INSTANCE
                java.lang.Object r1 = r1.i(r0)
                androidx.glance.appwidget.protobuf.x r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r1
                return r1
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x, androidx.glance.appwidget.protobuf.S
        public final androidx.glance.appwidget.protobuf.AbstractC2900x.a newBuilderForType() {
                r1 = this;
                androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_BUILDER
                java.lang.Object r1 = r1.i(r0)
                androidx.glance.appwidget.protobuf.x$a r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x.a) r1
                return r1
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements androidx.glance.appwidget.protobuf.C2896t.b<androidx.glance.appwidget.protobuf.AbstractC2900x.d> {
        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Object r1) {
                r0 = this;
                androidx.glance.appwidget.protobuf.x$d r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x.d) r1
                r1.getClass()
                r0 = 0
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.C2896t.b
        public final androidx.glance.appwidget.protobuf.s0 h() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends androidx.glance.appwidget.protobuf.S, Type> extends androidx.glance.appwidget.protobuf.AbstractC2884g {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum f extends java.lang.Enum<androidx.glance.appwidget.protobuf.AbstractC2900x.f> {
        private static final /* synthetic */ androidx.glance.appwidget.protobuf.AbstractC2900x.f[] $VALUES = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f BUILD_MESSAGE_INFO = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f GET_DEFAULT_INSTANCE = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f GET_MEMOIZED_IS_INITIALIZED = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f GET_PARSER = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f NEW_BUILDER = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f NEW_MUTABLE_INSTANCE = null;
        public static final androidx.glance.appwidget.protobuf.AbstractC2900x.f SET_MEMOIZED_IS_INITIALIZED = null;

        static {
                androidx.glance.appwidget.protobuf.x$f r0 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r1 = "GET_MEMOIZED_IS_INITIALIZED"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_MEMOIZED_IS_INITIALIZED = r0
                androidx.glance.appwidget.protobuf.x$f r1 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r2 = "SET_MEMOIZED_IS_INITIALIZED"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.SET_MEMOIZED_IS_INITIALIZED = r1
                androidx.glance.appwidget.protobuf.x$f r2 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r3 = "BUILD_MESSAGE_INFO"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.BUILD_MESSAGE_INFO = r2
                androidx.glance.appwidget.protobuf.x$f r3 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r4 = "NEW_MUTABLE_INSTANCE"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_MUTABLE_INSTANCE = r3
                androidx.glance.appwidget.protobuf.x$f r4 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r5 = "NEW_BUILDER"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_BUILDER = r4
                androidx.glance.appwidget.protobuf.x$f r5 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r6 = "GET_DEFAULT_INSTANCE"
                r7 = 5
                r5.<init>(r6, r7)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_DEFAULT_INSTANCE = r5
                androidx.glance.appwidget.protobuf.x$f r6 = new androidx.glance.appwidget.protobuf.x$f
                java.lang.String r7 = "GET_PARSER"
                r8 = 6
                r6.<init>(r7, r8)
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_PARSER = r6
                androidx.glance.appwidget.protobuf.x$f[] r0 = new androidx.glance.appwidget.protobuf.AbstractC2900x.f[]{r0, r1, r2, r3, r4, r5, r6}
                androidx.glance.appwidget.protobuf.AbstractC2900x.f.$VALUES = r0
                return
        }

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.glance.appwidget.protobuf.AbstractC2900x.f valueOf(java.lang.String r1) {
                java.lang.Class<androidx.glance.appwidget.protobuf.x$f> r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.glance.appwidget.protobuf.x$f r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x.f) r1
                return r1
        }

        public static androidx.glance.appwidget.protobuf.AbstractC2900x.f[] values() {
                androidx.glance.appwidget.protobuf.x$f[] r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.glance.appwidget.protobuf.x$f[] r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x.f[]) r0
                return r0
        }
    }

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            androidx.glance.appwidget.protobuf.AbstractC2900x.defaultInstanceMap = r0
            return
    }

    public AbstractC2900x() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedSerializedSize = r0
            androidx.glance.appwidget.protobuf.n0 r0 = androidx.glance.appwidget.protobuf.n0.f31348f
            r1.unknownFields = r0
            return
    }

    public static <T extends androidx.glance.appwidget.protobuf.AbstractC2900x<?, ?>> T j(java.lang.Class<T> r3) {
            java.util.Map<java.lang.Object, androidx.glance.appwidget.protobuf.x<?, ?>> r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.defaultInstanceMap
            java.lang.Object r0 = r0.get(r3)
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0
            if (r0 != 0) goto L28
            java.lang.String r0 = r3.getName()     // Catch: java.lang.ClassNotFoundException -> L1f
            java.lang.ClassLoader r1 = r3.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1f
            r2 = 1
            java.lang.Class.forName(r0, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L1f
            java.util.Map<java.lang.Object, androidx.glance.appwidget.protobuf.x<?, ?>> r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.defaultInstanceMap
            java.lang.Object r0 = r0.get(r3)
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0
            goto L28
        L1f:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Class initialization cannot fail."
            r0.<init>(r1, r3)
            throw r0
        L28:
            if (r0 != 0) goto L46
            java.lang.Object r0 = androidx.glance.appwidget.protobuf.p0.b(r3)
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0
            androidx.glance.appwidget.protobuf.x$f r1 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_DEFAULT_INSTANCE
            java.lang.Object r0 = r0.i(r1)
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0
            if (r0 == 0) goto L40
            java.util.Map<java.lang.Object, androidx.glance.appwidget.protobuf.x<?, ?>> r1 = androidx.glance.appwidget.protobuf.AbstractC2900x.defaultInstanceMap
            r1.put(r3, r0)
            return r0
        L40:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L46:
            return r0
    }

    public static java.lang.Object k(java.lang.reflect.Method r0, androidx.glance.appwidget.protobuf.S r1, java.lang.Object... r2) {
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

    public static final <T extends androidx.glance.appwidget.protobuf.AbstractC2900x<T, ?>> boolean l(T r2, boolean r3) {
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_MEMOIZED_IS_INITIALIZED
            java.lang.Object r0 = r2.i(r0)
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
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
            boolean r0 = r0.c(r2)
            if (r3 == 0) goto L2c
            androidx.glance.appwidget.protobuf.x$f r3 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.SET_MEMOIZED_IS_INITIALIZED
            r2.i(r3)
        L2c:
            return r0
    }

    public static <T extends androidx.glance.appwidget.protobuf.AbstractC2900x<?, ?>> void p(java.lang.Class<T> r1, T r2) {
            r2.n()
            java.util.Map<java.lang.Object, androidx.glance.appwidget.protobuf.x<?, ?>> r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.defaultInstanceMap
            r0.put(r1, r2)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.T
    public androidx.glance.appwidget.protobuf.AbstractC2900x a() {
            r1 = this;
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.GET_DEFAULT_INSTANCE
            java.lang.Object r1 = r1.i(r0)
            androidx.glance.appwidget.protobuf.x r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r1
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.S
    public final void b(androidx.glance.appwidget.protobuf.AbstractC2889l r3) throws java.io.IOException {
            r2 = this;
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
            androidx.glance.appwidget.protobuf.m r1 = r3.f31337a
            if (r1 == 0) goto L12
            goto L17
        L12:
            androidx.glance.appwidget.protobuf.m r1 = new androidx.glance.appwidget.protobuf.m
            r1.<init>(r3)
        L17:
            r0.f(r2, r1)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2878a
    public final int d() {
            r1 = this;
            int r1 = r1.memoizedSerializedSize
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r0
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2878a
    public final int e(androidx.glance.appwidget.protobuf.g0 r3) {
            r2 = this;
            boolean r0 = r2.m()
            if (r0 == 0) goto L2d
            if (r3 != 0) goto L1a
            androidx.glance.appwidget.protobuf.d0 r3 = androidx.glance.appwidget.protobuf.d0.f31265c
            r3.getClass()
            java.lang.Class r0 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r3 = r3.a(r0)
            int r2 = r3.i(r2)
            goto L1e
        L1a:
            int r2 = r3.i(r2)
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
            int r0 = r2.d()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L3b
            int r2 = r2.d()
            return r2
        L3b:
            if (r3 != 0) goto L4f
            androidx.glance.appwidget.protobuf.d0 r3 = androidx.glance.appwidget.protobuf.d0.f31265c
            r3.getClass()
            java.lang.Class r0 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r3 = r3.a(r0)
            int r3 = r3.i(r2)
            goto L53
        L4f:
            int r3 = r3.i(r2)
        L53:
            r2.g(r3)
            return r3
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
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
            androidx.glance.appwidget.protobuf.x r3 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r3
            boolean r2 = r0.j(r2, r3)
            return r2
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2878a
    public final void g(int r3) {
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

    @Override // androidx.glance.appwidget.protobuf.S
    public final int getSerializedSize() {
            r1 = this;
            r0 = 0
            int r1 = r1.e(r0)
            return r1
    }

    public final <MessageType extends androidx.glance.appwidget.protobuf.AbstractC2900x<MessageType, BuilderType>, BuilderType extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<MessageType, BuilderType>> BuilderType h() {
            r1 = this;
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_BUILDER
            java.lang.Object r1 = r1.i(r0)
            androidx.glance.appwidget.protobuf.x$a r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x.a) r1
            return r1
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.m()
            if (r0 == 0) goto L18
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
            int r2 = r0.g(r2)
            return r2
        L18:
            int r0 = r2.memoizedHashCode
            if (r0 != 0) goto L2f
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
            int r0 = r0.g(r2)
            r2.memoizedHashCode = r0
        L2f:
            int r2 = r2.memoizedHashCode
            return r2
    }

    public abstract java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r1);

    public final boolean m() {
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

    public final void n() {
            r2 = this;
            int r0 = r2.memoizedSerializedSize
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            r2.memoizedSerializedSize = r0
            return
    }

    @Override // androidx.glance.appwidget.protobuf.S
    public androidx.glance.appwidget.protobuf.AbstractC2900x.a newBuilderForType() {
            r1 = this;
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_BUILDER
            java.lang.Object r1 = r1.i(r0)
            androidx.glance.appwidget.protobuf.x$a r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x.a) r1
            return r1
    }

    public final MessageType o() {
            r1 = this;
            androidx.glance.appwidget.protobuf.x$f r0 = androidx.glance.appwidget.protobuf.AbstractC2900x.f.NEW_MUTABLE_INSTANCE
            java.lang.Object r1 = r1.i(r0)
            androidx.glance.appwidget.protobuf.x r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r1
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            char[] r1 = androidx.glance.appwidget.protobuf.U.f31239a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "# "
            r1.append(r2)
            r1.append(r0)
            r0 = 0
            androidx.glance.appwidget.protobuf.U.c(r3, r1, r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
