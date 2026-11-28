package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4871w<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractC4850a<MessageType, BuilderType> {
    private static java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.AbstractC4871w<?, ?>> defaultInstanceMap;
    protected int memoizedSerializedSize;
    protected com.google.crypto.tink.shaded.protobuf.m0 unknownFields;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractC4850a.AbstractC0641a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f55533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f55534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55535c;

        public a(MessageType r2) {
                r1 = this;
                r1.<init>()
                r1.f55533a = r2
                com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE
                java.lang.Object r2 = r2.i(r0)
                com.google.crypto.tink.shaded.protobuf.w r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r2
                r1.f55534b = r2
                r2 = 0
                r1.f55535c = r2
                return
        }

        public static void j(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r2, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r3) {
                com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
                r0.getClass()
                java.lang.Class r1 = r2.getClass()
                com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
                r0.j(r2, r3)
                return
        }

        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r2 = this;
                com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r2.f55533a
                java.lang.Object r0 = r1.i(r0)
                com.google.crypto.tink.shaded.protobuf.w$a r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a) r0
                com.google.crypto.tink.shaded.protobuf.w r2 = r2.g()
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b
                j(r1, r2)
                return r0
        }

        public final MessageType f() {
                r1 = this;
                com.google.crypto.tink.shaded.protobuf.w r1 = r1.g()
                boolean r0 = r1.l()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.crypto.tink.shaded.protobuf.k0 r1 = new com.google.crypto.tink.shaded.protobuf.k0
                r1.<init>()
                throw r1
        }

        public final MessageType g() {
                r3 = this;
                boolean r0 = r3.f55535c
                if (r0 == 0) goto L7
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r3.f55534b
                return r3
            L7:
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r3.f55534b
                r0.getClass()
                com.google.crypto.tink.shaded.protobuf.b0 r1 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
                r1.getClass()
                java.lang.Class r2 = r0.getClass()
                com.google.crypto.tink.shaded.protobuf.f0 r1 = r1.a(r2)
                r1.b(r0)
                r0 = 1
                r3.f55535c = r0
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r3.f55534b
                return r3
        }

        public final void h() {
                r2 = this;
                boolean r0 = r2.f55535c
                if (r0 == 0) goto L18
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r2.f55534b
                com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE
                java.lang.Object r0 = r0.i(r1)
                com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r2.f55534b
                j(r0, r1)
                r2.f55534b = r0
                r0 = 0
                r2.f55535c = r0
            L18:
                return
        }

        public final void i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r1) {
                r0 = this;
                r0.h()
                MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r0 = r0.f55534b
                j(r0, r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<T, ?>> extends com.google.crypto.tink.shaded.protobuf.AbstractC4851b<T> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.c<MessageType, BuilderType>, BuilderType> extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<MessageType, BuilderType> implements com.google.crypto.tink.shaded.protobuf.Q {
        protected com.google.crypto.tink.shaded.protobuf.C4867s<com.google.crypto.tink.shaded.protobuf.AbstractC4871w.d> extensions;

        public c() {
                r1 = this;
                r1.<init>()
                com.google.crypto.tink.shaded.protobuf.s r0 = com.google.crypto.tink.shaded.protobuf.C4867s.f55521d
                r1.extensions = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements com.google.crypto.tink.shaded.protobuf.C4867s.b<com.google.crypto.tink.shaded.protobuf.AbstractC4871w.d> {
        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Object r1) {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.w$d r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.d) r1
                r1.getClass()
                r0 = 0
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C4867s.b
        public final com.google.crypto.tink.shaded.protobuf.s0 h() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends com.google.crypto.tink.shaded.protobuf.P, Type> extends p082de.AbstractC4927f {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum f extends java.lang.Enum<com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f> {
        private static final /* synthetic */ com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f[] $VALUES = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f BUILD_MESSAGE_INFO = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f GET_DEFAULT_INSTANCE = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f GET_MEMOIZED_IS_INITIALIZED = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f GET_PARSER = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f NEW_BUILDER = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f NEW_MUTABLE_INSTANCE = null;
        public static final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f SET_MEMOIZED_IS_INITIALIZED = null;

        static {
                com.google.crypto.tink.shaded.protobuf.w$f r0 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r1 = "GET_MEMOIZED_IS_INITIALIZED"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED = r0
                com.google.crypto.tink.shaded.protobuf.w$f r1 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r2 = "SET_MEMOIZED_IS_INITIALIZED"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED = r1
                com.google.crypto.tink.shaded.protobuf.w$f r2 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r3 = "BUILD_MESSAGE_INFO"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.BUILD_MESSAGE_INFO = r2
                com.google.crypto.tink.shaded.protobuf.w$f r3 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r4 = "NEW_MUTABLE_INSTANCE"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE = r3
                com.google.crypto.tink.shaded.protobuf.w$f r4 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r5 = "NEW_BUILDER"
                r6 = 4
                r4.<init>(r5, r6)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER = r4
                com.google.crypto.tink.shaded.protobuf.w$f r5 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r6 = "GET_DEFAULT_INSTANCE"
                r7 = 5
                r5.<init>(r6, r7)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE = r5
                com.google.crypto.tink.shaded.protobuf.w$f r6 = new com.google.crypto.tink.shaded.protobuf.w$f
                java.lang.String r7 = "GET_PARSER"
                r8 = 6
                r6.<init>(r7, r8)
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_PARSER = r6
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = new com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f[]{r0, r1, r2, r3, r4, r5, r6}
                com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.$VALUES = r0
                return
        }

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f valueOf(java.lang.String r1) {
                java.lang.Class<com.google.crypto.tink.shaded.protobuf.w$f> r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.crypto.tink.shaded.protobuf.w$f r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f) r1
                return r1
        }

        public static com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f[] values() {
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.crypto.tink.shaded.protobuf.w$f[] r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f[]) r0
                return r0
        }
    }

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.AbstractC4871w.defaultInstanceMap = r0
            return
    }

    public AbstractC4871w() {
            r1 = this;
            r1.<init>()
            com.google.crypto.tink.shaded.protobuf.m0 r0 = com.google.crypto.tink.shaded.protobuf.m0.f55493f
            r1.unknownFields = r0
            r0 = -1
            r1.memoizedSerializedSize = r0
            return
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<?, ?>> T j(java.lang.Class<T> r3) {
            java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.w<?, ?>> r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.defaultInstanceMap
            java.lang.Object r0 = r0.get(r3)
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0
            if (r0 != 0) goto L28
            java.lang.String r0 = r3.getName()     // Catch: java.lang.ClassNotFoundException -> L1f
            java.lang.ClassLoader r1 = r3.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1f
            r2 = 1
            java.lang.Class.forName(r0, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L1f
            java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.w<?, ?>> r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.defaultInstanceMap
            java.lang.Object r0 = r0.get(r3)
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0
            goto L28
        L1f:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Class initialization cannot fail."
            r0.<init>(r1, r3)
            throw r0
        L28:
            if (r0 != 0) goto L46
            java.lang.Object r0 = com.google.crypto.tink.shaded.protobuf.p0.a(r3)
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0
            com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE
            java.lang.Object r0 = r0.i(r1)
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0
            if (r0 == 0) goto L40
            java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.w<?, ?>> r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.defaultInstanceMap
            r1.put(r3, r0)
            return r0
        L40:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L46:
            return r0
    }

    public static java.lang.Object k(java.lang.reflect.Method r0, com.google.crypto.tink.shaded.protobuf.P r1, java.lang.Object... r2) {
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

    public static <T extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<T, ?>> T m(T r2, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r3, com.google.crypto.tink.shaded.protobuf.C4864o r4) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            com.google.crypto.tink.shaded.protobuf.i$a r3 = r3.r()
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE
            java.lang.Object r2 = r2.i(r0)
            com.google.crypto.tink.shaded.protobuf.w r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r2
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            r0.getClass()     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            com.google.crypto.tink.shaded.protobuf.j r1 = r3.f55450c     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            if (r1 == 0) goto L1e
            goto L23
        L1e:
            com.google.crypto.tink.shaded.protobuf.j r1 = new com.google.crypto.tink.shaded.protobuf.j     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            r1.<init>(r3)     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
        L23:
            r0.e(r2, r1, r4)     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            r0.b(r2)     // Catch: java.lang.RuntimeException -> L43 java.io.IOException -> L45
            r4 = 0
            r3.a(r4)
            boolean r3 = r2.l()
            if (r3 == 0) goto L34
            return r2
        L34:
            com.google.crypto.tink.shaded.protobuf.k0 r2 = new com.google.crypto.tink.shaded.protobuf.k0
            r2.<init>()
            com.google.crypto.tink.shaded.protobuf.z r3 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r2 = r2.getMessage()
            r3.<init>(r2)
            throw r3
        L43:
            r2 = move-exception
            goto L47
        L45:
            r2 = move-exception
            goto L57
        L47:
            java.lang.Throwable r3 = r2.getCause()
            boolean r3 = r3 instanceof com.google.crypto.tink.shaded.protobuf.C4874z
            if (r3 == 0) goto L56
            java.lang.Throwable r2 = r2.getCause()
            com.google.crypto.tink.shaded.protobuf.z r2 = (com.google.crypto.tink.shaded.protobuf.C4874z) r2
            throw r2
        L56:
            throw r2
        L57:
            java.lang.Throwable r3 = r2.getCause()
            boolean r3 = r3 instanceof com.google.crypto.tink.shaded.protobuf.C4874z
            if (r3 == 0) goto L66
            java.lang.Throwable r2 = r2.getCause()
            com.google.crypto.tink.shaded.protobuf.z r2 = (com.google.crypto.tink.shaded.protobuf.C4874z) r2
            throw r2
        L66:
            com.google.crypto.tink.shaded.protobuf.z r3 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r2 = r2.getMessage()
            r3.<init>(r2)
            throw r3
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<T, ?>> T n(T r6, byte[] r7, com.google.crypto.tink.shaded.protobuf.C4864o r8) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            int r4 = r7.length
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_MUTABLE_INSTANCE
            java.lang.Object r6 = r6.i(r0)
            r1 = r6
            com.google.crypto.tink.shaded.protobuf.w r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r1
            com.google.crypto.tink.shaded.protobuf.b0 r6 = com.google.crypto.tink.shaded.protobuf.b0.f55416c     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            r6.getClass()     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            java.lang.Class r0 = r1.getClass()     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r6.a(r0)     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            com.google.crypto.tink.shaded.protobuf.e$a r5 = new com.google.crypto.tink.shaded.protobuf.e$a     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            r5.<init>(r8)     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            r3 = 0
            r2 = r7
            r0.a(r1, r2, r3, r4, r5)     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            r0.b(r1)     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            int r6 = r1.memoizedHashCode     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            if (r6 != 0) goto L3e
            boolean r6 = r1.l()
            if (r6 == 0) goto L2f
            return r1
        L2f:
            com.google.crypto.tink.shaded.protobuf.k0 r6 = new com.google.crypto.tink.shaded.protobuf.k0
            r6.<init>()
            com.google.crypto.tink.shaded.protobuf.z r7 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            throw r7
        L3e:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            r6.<init>()     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
            throw r6     // Catch: java.io.IOException -> L44 java.lang.IndexOutOfBoundsException -> L47
        L44:
            r0 = move-exception
            r6 = r0
            goto L4c
        L47:
            com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r6
        L4c:
            java.lang.Throwable r7 = r6.getCause()
            boolean r7 = r7 instanceof com.google.crypto.tink.shaded.protobuf.C4874z
            if (r7 == 0) goto L5b
            java.lang.Throwable r6 = r6.getCause()
            com.google.crypto.tink.shaded.protobuf.z r6 = (com.google.crypto.tink.shaded.protobuf.C4874z) r6
            throw r6
        L5b:
            com.google.crypto.tink.shaded.protobuf.z r7 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            throw r7
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<?, ?>> void o(java.lang.Class<T> r1, T r2) {
            java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.w<?, ?>> r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.defaultInstanceMap
            r0.put(r1, r2)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4871w a() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE
            java.lang.Object r1 = r1.i(r0)
            com.google.crypto.tink.shaded.protobuf.w r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r1
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final void b(com.google.crypto.tink.shaded.protobuf.AbstractC4860k.a r3) throws java.io.IOException {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
            com.google.crypto.tink.shaded.protobuf.l r1 = r3.f55486b
            if (r1 == 0) goto L12
            goto L17
        L12:
            com.google.crypto.tink.shaded.protobuf.l r1 = new com.google.crypto.tink.shaded.protobuf.l
            r1.<init>(r3)
        L17:
            r0.h(r2, r1)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a c() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER
            java.lang.Object r0 = r1.i(r0)
            com.google.crypto.tink.shaded.protobuf.w$a r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a) r0
            r0.i(r1)
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4850a
    public final int d() {
            r0 = this;
            int r0 = r0.memoizedSerializedSize
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a e() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER
            java.lang.Object r1 = r1.i(r0)
            com.google.crypto.tink.shaded.protobuf.w$a r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a) r1
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_DEFAULT_INSTANCE
            java.lang.Object r0 = r2.i(r0)
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r0
            java.lang.Class r0 = r0.getClass()
            boolean r0 = r0.isInstance(r3)
            if (r0 != 0) goto L18
            r2 = 0
            return r2
        L18:
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
            com.google.crypto.tink.shaded.protobuf.w r3 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r3
            boolean r2 = r0.f(r2, r3)
            return r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4850a
    public final void g(int r1) {
            r0 = this;
            r0.memoizedSerializedSize = r1
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final int getSerializedSize() {
            r2 = this;
            int r0 = r2.memoizedSerializedSize
            r1 = -1
            if (r0 != r1) goto L18
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
            int r0 = r0.i(r2)
            r2.memoizedSerializedSize = r0
        L18:
            int r2 = r2.memoizedSerializedSize
            return r2
    }

    public final <MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a<MessageType, BuilderType>> BuilderType h() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.NEW_BUILDER
            java.lang.Object r1 = r1.i(r0)
            com.google.crypto.tink.shaded.protobuf.w$a r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a) r1
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
            int r0 = r0.g(r2)
            r2.memoizedHashCode = r0
            return r0
    }

    public abstract java.lang.Object i(com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f r1);

    public final boolean l() {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.w$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED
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
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
            boolean r0 = r0.c(r2)
            com.google.crypto.tink.shaded.protobuf.w$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED
            r2.i(r1)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "# "
            r1.append(r2)
            r1.append(r0)
            r0 = 0
            com.google.crypto.tink.shaded.protobuf.S.c(r3, r1, r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
