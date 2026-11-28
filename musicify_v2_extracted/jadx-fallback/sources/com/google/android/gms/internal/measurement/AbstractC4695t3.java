package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC4695t3;
import com.google.android.gms.internal.measurement.AbstractC4695t3.b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4695t3<MessageType extends com.google.android.gms.internal.measurement.AbstractC4695t3<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<MessageType, BuilderType>> extends com.google.android.gms.internal.measurement.Q2<MessageType, BuilderType> {
    private static java.util.Map<java.lang.Class<?>, com.google.android.gms.internal.measurement.AbstractC4695t3<?, ?>> zzc;
    protected com.google.android.gms.internal.measurement.C4662o4 zzb;
    private int zzd;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T extends com.google.android.gms.internal.measurement.AbstractC4695t3<T, ?>> extends Gj.p {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends com.google.android.gms.internal.measurement.AbstractC4695t3<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<MessageType, BuilderType>> extends com.google.android.gms.internal.measurement.R2<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f53884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f53885b;

        public b(MessageType r2) {
                r1 = this;
                r1.<init>()
                r1.f53884a = r2
                boolean r0 = r2.s()
                if (r0 != 0) goto L15
                r0 = 4
                java.lang.Object r2 = r2.l(r0)
                com.google.android.gms.internal.measurement.t3 r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r2
                r1.f53885b = r2
                return
            L15:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Default instance must be immutable."
                r1.<init>(r2)
                throw r1
        }

        public final /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r2 = this;
                r0 = 5
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r2.f53884a
                java.lang.Object r0 = r1.l(r0)
                com.google.android.gms.internal.measurement.t3$b r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r0
                com.google.android.gms.internal.measurement.t3 r2 = r2.j()
                r0.f53885b = r2
                return r0
        }

        public final BuilderType h(MessageType r5) {
                r4 = this;
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r4.f53884a
                boolean r1 = r0.equals(r5)
                if (r1 == 0) goto L9
                return r4
            L9:
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r4.f53885b
                boolean r1 = r1.s()
                if (r1 != 0) goto L2c
                r1 = 4
                java.lang.Object r0 = r0.l(r1)
                com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r4.f53885b
                com.google.android.gms.internal.measurement.d4 r2 = com.google.android.gms.internal.measurement.C4585d4.f53712c
                r2.getClass()
                java.lang.Class r3 = r0.getClass()
                com.google.android.gms.internal.measurement.f4 r2 = r2.a(r3)
                r2.i(r0, r1)
                r4.f53885b = r0
            L2c:
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r4.f53885b
                com.google.android.gms.internal.measurement.d4 r1 = com.google.android.gms.internal.measurement.C4585d4.f53712c
                r1.getClass()
                java.lang.Class r2 = r0.getClass()
                com.google.android.gms.internal.measurement.f4 r1 = r1.a(r2)
                r1.i(r0, r5)
                return r4
        }

        public final com.google.android.gms.internal.measurement.AbstractC4695t3 i() {
                r2 = this;
                com.google.android.gms.internal.measurement.t3 r2 = r2.j()
                r2.getClass()
                r0 = 1
                java.lang.Object r1 = r2.l(r0)
                java.lang.Byte r1 = (java.lang.Byte) r1
                byte r1 = r1.byteValue()
                if (r1 != r0) goto L15
                goto L2e
            L15:
                if (r1 != 0) goto L19
                r0 = 0
                goto L2e
            L19:
                com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
                r0.getClass()
                java.lang.Class r1 = r2.getClass()
                com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
                boolean r0 = r0.b(r2)
                r1 = 2
                r2.l(r1)
            L2e:
                if (r0 == 0) goto L31
                return r2
            L31:
                com.google.android.gms.internal.measurement.n4 r2 = new com.google.android.gms.internal.measurement.n4
                java.lang.String r0 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."
                r2.<init>(r0)
                throw r2
        }

        public final com.google.android.gms.internal.measurement.AbstractC4695t3 j() {
                r1 = this;
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r1.f53885b
                boolean r0 = r0.s()
                if (r0 != 0) goto Lb
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r1.f53885b
                return r1
            Lb:
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r1.f53885b
                r0.q()
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r1.f53885b
                return r1
        }

        public final void k() {
                r4 = this;
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r4.f53885b
                boolean r0 = r0.s()
                if (r0 != 0) goto L25
                r0 = 4
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r4.f53884a
                java.lang.Object r0 = r1.l(r0)
                com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r4.f53885b
                com.google.android.gms.internal.measurement.d4 r2 = com.google.android.gms.internal.measurement.C4585d4.f53712c
                r2.getClass()
                java.lang.Class r3 = r0.getClass()
                com.google.android.gms.internal.measurement.f4 r2 = r2.a(r3)
                r2.i(r0, r1)
                r4.f53885b = r0
            L25:
                return
        }

        public final void l(byte[] r9, int r10, com.google.android.gms.internal.measurement.C4612h3 r11) throws com.google.android.gms.internal.measurement.B3 {
                r8 = this;
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r8.f53885b
                boolean r0 = r0.s()
                if (r0 != 0) goto L25
                r0 = 4
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r8.f53884a
                java.lang.Object r0 = r1.l(r0)
                com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r8.f53885b
                com.google.android.gms.internal.measurement.d4 r2 = com.google.android.gms.internal.measurement.C4585d4.f53712c
                r2.getClass()
                java.lang.Class r3 = r0.getClass()
                com.google.android.gms.internal.measurement.f4 r2 = r2.a(r3)
                r2.i(r0, r1)
                r8.f53885b = r0
            L25:
                com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r8.f53885b     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                r0.getClass()     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                java.lang.Class r1 = r1.getClass()     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                com.google.android.gms.internal.measurement.f4 r2 = r0.a(r1)     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r8.f53885b     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                com.google.android.gms.internal.measurement.W2 r7 = new com.google.android.gms.internal.measurement.W2     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                r7.<init>(r11)     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                r5 = 0
                r4 = r9
                r6 = r10
                r2.g(r3, r4, r5, r6, r7)     // Catch: java.io.IOException -> L42 com.google.android.gms.internal.measurement.B3 -> L45 java.lang.IndexOutOfBoundsException -> L50
                return
            L42:
                r0 = move-exception
                r8 = r0
                goto L48
            L45:
                r0 = move-exception
                r8 = r0
                goto L55
            L48:
                java.lang.RuntimeException r9 = new java.lang.RuntimeException
                java.lang.String r10 = "Reading from byte array should not throw IOException."
                r9.<init>(r10, r8)
                throw r9
            L50:
                com.google.android.gms.internal.measurement.B3 r8 = com.google.android.gms.internal.measurement.B3.d()
                throw r8
            L55:
                throw r8
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.google.android.gms.internal.measurement.InterfaceC4661o3<com.google.android.gms.internal.measurement.AbstractC4695t3.c> {
        @Override // com.google.android.gms.internal.measurement.InterfaceC4661o3
        public final com.google.android.gms.internal.measurement.EnumC4710v4 b() {
                r0 = this;
                java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
                r0.<init>()
                throw r0
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4661o3
        public final com.google.android.gms.internal.measurement.B4 c() {
                r0 = this;
                java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
                r0.<init>()
                throw r0
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(java.lang.Object r1) {
                r0 = this;
                java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
                r0.<init>()
                throw r0
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4661o3
        public final boolean d() {
                r0 = this;
                java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends com.google.android.gms.internal.measurement.AbstractC4695t3.d<MessageType, BuilderType>, BuilderType> extends com.google.android.gms.internal.measurement.AbstractC4695t3<MessageType, BuilderType> implements com.google.android.gms.internal.measurement.V3 {
        protected com.google.android.gms.internal.measurement.C4647m3<com.google.android.gms.internal.measurement.AbstractC4695t3.c> zzc;

        public d() {
                r1 = this;
                r1.<init>()
                com.google.android.gms.internal.measurement.m3<?> r0 = com.google.android.gms.internal.measurement.C4647m3.f53820d
                r1.zzc = r0
                return
        }

        public final com.google.android.gms.internal.measurement.C4647m3<com.google.android.gms.internal.measurement.AbstractC4695t3.c> t() {
                r2 = this;
                com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r0 = r2.zzc
                boolean r1 = r0.f53822b
                if (r1 == 0) goto Le
                java.lang.Object r0 = r0.clone()
                com.google.android.gms.internal.measurement.m3 r0 = (com.google.android.gms.internal.measurement.C4647m3) r0
                r2.zzc = r0
            Le:
                com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r2 = r2.zzc
                return r2
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53886a = null;

        static {
                r0 = 7
                int[] r0 = new int[r0]
                r0 = {x000a: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6, 7} // fill-array
                com.google.android.gms.internal.measurement.AbstractC4695t3.e.f53886a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f<ContainingType extends com.google.android.gms.internal.measurement.T3, Type> extends P0.o {
    }

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.google.android.gms.internal.measurement.AbstractC4695t3.zzc = r0
            return
    }

    public AbstractC4695t3() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.zzd = r0
            com.google.android.gms.internal.measurement.o4 r0 = com.google.android.gms.internal.measurement.C4662o4.f53832f
            r1.zzb = r0
            return
    }

    public static <T extends com.google.android.gms.internal.measurement.AbstractC4695t3<?, ?>> T k(java.lang.Class<T> r3) {
            java.util.Map<java.lang.Class<?>, com.google.android.gms.internal.measurement.t3<?, ?>> r0 = com.google.android.gms.internal.measurement.AbstractC4695t3.zzc
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            if (r0 != 0) goto L28
            java.lang.String r0 = r3.getName()     // Catch: java.lang.ClassNotFoundException -> L1f
            java.lang.ClassLoader r1 = r3.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L1f
            r2 = 1
            java.lang.Class.forName(r0, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L1f
            java.util.Map<java.lang.Class<?>, com.google.android.gms.internal.measurement.t3<?, ?>> r0 = com.google.android.gms.internal.measurement.AbstractC4695t3.zzc
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            goto L28
        L1f:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Class initialization cannot fail."
            r0.<init>(r1, r3)
            throw r0
        L28:
            if (r0 != 0) goto L45
            java.lang.Object r0 = com.google.android.gms.internal.measurement.C4676q4.a(r3)
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            r1 = 6
            java.lang.Object r0 = r0.l(r1)
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            if (r0 == 0) goto L3f
            java.util.Map<java.lang.Class<?>, com.google.android.gms.internal.measurement.t3<?, ?>> r1 = com.google.android.gms.internal.measurement.AbstractC4695t3.zzc
            r1.put(r3, r0)
            return r0
        L3f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L45:
            return r0
    }

    public static java.lang.Object m(java.lang.reflect.Method r0, com.google.android.gms.internal.measurement.T3 r1, java.lang.Object... r2) {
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

    public static <T extends com.google.android.gms.internal.measurement.AbstractC4695t3<?, ?>> void n(java.lang.Class<T> r1, T r2) {
            r2.r()
            java.util.Map<java.lang.Class<?>, com.google.android.gms.internal.measurement.t3<?, ?>> r0 = com.google.android.gms.internal.measurement.AbstractC4695t3.zzc
            r0.put(r1, r2)
            return
    }

    @Override // com.google.android.gms.internal.measurement.V3
    public final /* synthetic */ com.google.android.gms.internal.measurement.AbstractC4695t3 a() {
            r1 = this;
            r0 = 6
            java.lang.Object r1 = r1.l(r0)
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final /* synthetic */ com.google.android.gms.internal.measurement.AbstractC4695t3.b b() {
            r1 = this;
            r0 = 5
            java.lang.Object r1 = r1.l(r0)
            com.google.android.gms.internal.measurement.t3$b r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r1
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final int c() {
            r1 = this;
            r0 = 0
            int r1 = r1.d(r0)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final int d(com.google.android.gms.internal.measurement.InterfaceC4599f4 r3) {
            r2 = this;
            boolean r0 = r2.s()
            if (r0 == 0) goto L2d
            if (r3 != 0) goto L1a
            com.google.android.gms.internal.measurement.d4 r3 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r3.getClass()
            java.lang.Class r0 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r3 = r3.a(r0)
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
            int r0 = r2.i()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L3b
            int r2 = r2.i()
            return r2
        L3b:
            if (r3 != 0) goto L4f
            com.google.android.gms.internal.measurement.d4 r3 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r3.getClass()
            java.lang.Class r0 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r3 = r3.a(r0)
            int r3 = r3.e(r2)
            goto L53
        L4f:
            int r3 = r3.e(r2)
        L53:
            r2.h(r3)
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
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
            com.google.android.gms.internal.measurement.t3 r3 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r3
            boolean r2 = r0.h(r2, r3)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final void f(com.google.android.gms.internal.measurement.AbstractC4591e3.a r3) throws java.io.IOException {
            r2 = this;
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
            com.google.android.gms.internal.measurement.g3 r1 = r3.f53724b
            if (r1 == 0) goto L12
            goto L17
        L12:
            com.google.android.gms.internal.measurement.g3 r1 = new com.google.android.gms.internal.measurement.g3
            r1.<init>(r3)
        L17:
            r0.f(r2, r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final void h(int r3) {
            r2 = this;
            if (r3 < 0) goto Lf
            int r0 = r2.zzd
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r3 = r3 & r1
            r3 = r3 | r0
            r2.zzd = r3
            return
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "serialized size must be non-negative, was "
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.s()
            if (r0 == 0) goto L18
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
            int r2 = r0.d(r2)
            return r2
        L18:
            int r0 = r2.zza
            if (r0 != 0) goto L2f
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
            int r0 = r0.d(r2)
            r2.zza = r0
        L2f:
            int r2 = r2.zza
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final int i() {
            r1 = this;
            int r1 = r1.zzd
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r0
            return r1
    }

    public abstract java.lang.Object l(int r1);

    public final <MessageType extends com.google.android.gms.internal.measurement.AbstractC4695t3<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.measurement.AbstractC4695t3.b<MessageType, BuilderType>> BuilderType o() {
            r1 = this;
            r0 = 5
            java.lang.Object r1 = r1.l(r0)
            com.google.android.gms.internal.measurement.t3$b r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r1
            return r1
    }

    public final BuilderType p() {
            r1 = this;
            r0 = 5
            java.lang.Object r0 = r1.l(r0)
            com.google.android.gms.internal.measurement.t3$b r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.b) r0
            r0.h(r1)
            return r0
    }

    public final void q() {
            r2 = this;
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
            r0.c(r2)
            r2.r()
            return
    }

    public final void r() {
            r2 = this;
            int r0 = r2.zzd
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            r2.zzd = r0
            return
    }

    public final boolean s() {
            r1 = this;
            int r1 = r1.zzd
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            char[] r1 = com.google.android.gms.internal.measurement.U3.f53615a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "# "
            r1.append(r2)
            r1.append(r0)
            r0 = 0
            com.google.android.gms.internal.measurement.U3.c(r3, r1, r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
