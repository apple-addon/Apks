package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.datastore.preferences.protobuf.AbstractC2849w<N2.f, N2.f.a> implements androidx.datastore.preferences.protobuf.S {
    private static final N2.f DEFAULT_INSTANCE = null;
    private static volatile androidx.datastore.preferences.protobuf.Z<N2.f> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private androidx.datastore.preferences.protobuf.C2851y.c<java.lang.String> strings_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.datastore.preferences.protobuf.AbstractC2849w.a<N2.f, N2.f.a> implements androidx.datastore.preferences.protobuf.S {
        public a() {
                r1 = this;
                N2.f r0 = N2.f.n()
                r1.<init>(r0)
                return
        }
    }

    static {
            N2.f r0 = new N2.f
            r0.<init>()
            N2.f.DEFAULT_INSTANCE = r0
            java.lang.Class<N2.f> r1 = N2.f.class
            androidx.datastore.preferences.protobuf.AbstractC2849w.m(r1, r0)
            return
    }

    public f() {
            r1 = this;
            r1.<init>()
            androidx.datastore.preferences.protobuf.d0<java.lang.Object> r0 = androidx.datastore.preferences.protobuf.d0.f30652d
            r1.strings_ = r0
            return
    }

    public static /* synthetic */ N2.f n() {
            N2.f r0 = N2.f.DEFAULT_INSTANCE
            return r0
    }

    public static void o(N2.f r6, java.lang.Iterable r7) {
            androidx.datastore.preferences.protobuf.y$c<java.lang.String> r0 = r6.strings_
            boolean r1 = r0.j()
            if (r1 != 0) goto L19
            int r1 = r0.size()
            if (r1 != 0) goto L11
            r1 = 10
            goto L13
        L11:
            int r1 = r1 * 2
        L13:
            androidx.datastore.preferences.protobuf.y$c r0 = r0.k(r1)
            r6.strings_ = r0
        L19:
            androidx.datastore.preferences.protobuf.y$c<java.lang.String> r6 = r6.strings_
            java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            r7.getClass()
            boolean r0 = r7 instanceof androidx.datastore.preferences.protobuf.D
            java.lang.String r1 = " is null."
            java.lang.String r2 = "Element at index "
            if (r0 == 0) goto L8c
            androidx.datastore.preferences.protobuf.D r7 = (androidx.datastore.preferences.protobuf.D) r7
            java.util.List r7 = r7.h()
            r0 = r6
            androidx.datastore.preferences.protobuf.D r0 = (androidx.datastore.preferences.protobuf.D) r0
            int r6 = r6.size()
            java.util.Iterator r7 = r7.iterator()
        L39:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto Lf0
            java.lang.Object r3 = r7.next()
            if (r3 != 0) goto L6d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r2)
            int r2 = r0.size()
            int r2 = r2 - r6
            r7.append(r2)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L5f:
            if (r1 < r6) goto L67
            r0.remove(r1)
            int r1 = r1 + (-1)
            goto L5f
        L67:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            r6.<init>(r7)
            throw r6
        L6d:
            boolean r4 = r3 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r4 == 0) goto L77
            androidx.datastore.preferences.protobuf.h r3 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r3
            r0.z()
            goto L39
        L77:
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L86
            byte[] r3 = (byte[]) r3
            int r4 = r3.length
            r5 = 0
            androidx.datastore.preferences.protobuf.AbstractC2835h.f(r3, r5, r4)
            r0.z()
            goto L39
        L86:
            java.lang.String r3 = (java.lang.String) r3
            r0.add(r3)
            goto L39
        L8c:
            boolean r0 = r7 instanceof androidx.datastore.preferences.protobuf.a0
            if (r0 == 0) goto L96
            java.util.Collection r7 = (java.util.Collection) r7
            r6.addAll(r7)
            return
        L96:
            boolean r0 = r6 instanceof java.util.ArrayList
            if (r0 == 0) goto Lb0
            boolean r0 = r7 instanceof java.util.Collection
            if (r0 == 0) goto Lb0
            r0 = r6
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r6.size()
            r4 = r7
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            int r4 = r4 + r3
            r0.ensureCapacity(r4)
        Lb0:
            int r0 = r6.size()
            java.util.Iterator r7 = r7.iterator()
        Lb8:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto Lf0
            java.lang.Object r3 = r7.next()
            if (r3 != 0) goto Lec
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r2)
            int r2 = r6.size()
            int r2 = r2 - r0
            r7.append(r2)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            int r1 = r6.size()
            int r1 = r1 + (-1)
        Lde:
            if (r1 < r0) goto Le6
            r6.remove(r1)
            int r1 = r1 + (-1)
            goto Lde
        Le6:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            r6.<init>(r7)
            throw r6
        Lec:
            r6.add(r3)
            goto Lb8
        Lf0:
            return
    }

    public static N2.f p() {
            N2.f r0 = N2.f.DEFAULT_INSTANCE
            return r0
    }

    public static N2.f.a r() {
            N2.f r0 = N2.f.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.w$f r1 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER
            java.lang.Object r0 = r0.f(r1)
            androidx.datastore.preferences.protobuf.w$a r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w.a) r0
            N2.f$a r0 = (N2.f.a) r0
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2849w
    public final java.lang.Object f(androidx.datastore.preferences.protobuf.AbstractC2849w.f r3) {
            r2 = this;
            int[] r2 = N2.d.f12671a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L4c;
                case 2: goto L46;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        L11:
            r2 = 0
            return r2
        L13:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
        L19:
            androidx.datastore.preferences.protobuf.Z<N2.f> r2 = N2.f.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<N2.f> r3 = N2.f.class
            monitor-enter(r3)
            androidx.datastore.preferences.protobuf.Z<N2.f> r2 = N2.f.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            androidx.datastore.preferences.protobuf.w$b r2 = new androidx.datastore.preferences.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            N2.f.PARSER = r2     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r2 = move-exception
            goto L30
        L2e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return r2
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r2
        L32:
            return r2
        L33:
            N2.f r2 = N2.f.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "strings_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a"
            N2.f r0 = N2.f.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.e0 r1 = new androidx.datastore.preferences.protobuf.e0
            r1.<init>(r0, r3, r2)
            return r1
        L46:
            N2.f$a r2 = new N2.f$a
            r2.<init>()
            return r2
        L4c:
            N2.f r2 = new N2.f
            r2.<init>()
            return r2
    }

    public final androidx.datastore.preferences.protobuf.C2851y.c q() {
            r0 = this;
            androidx.datastore.preferences.protobuf.y$c<java.lang.String> r0 = r0.strings_
            return r0
    }
}
