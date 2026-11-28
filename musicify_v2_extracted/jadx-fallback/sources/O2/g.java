package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements K2.d0<O2.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O2.g f14423a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14424a = null;

        static {
                N2.g$b[] r0 = N2.g.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                N2.g$b r1 = N2.g.b.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                N2.g$b r1 = N2.g.b.FLOAT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                N2.g$b r1 = N2.g.b.DOUBLE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                N2.g$b r1 = N2.g.b.INTEGER     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                N2.g$b r1 = N2.g.b.LONG     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                N2.g$b r1 = N2.g.b.STRING     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                N2.g$b r1 = N2.g.b.STRING_SET     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                N2.g$b r1 = N2.g.b.BYTES     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                N2.g$b r1 = N2.g.b.VALUE_NOT_SET     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                O2.g.a.f14424a = r0
                return
        }
    }

    static {
            O2.g r0 = new O2.g
            r0.<init>()
            O2.g.f14423a = r0
            return
    }

    @Override // K2.d0
    public final kotlin.Unit a(java.lang.Object r6, K2.o0 r7) {
            r5 = this;
            O2.e r6 = (O2.e) r6
            java.util.Map r5 = r6.a()
            N2.e$a r6 = N2.e.q()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L12:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L166
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            O2.e$a r1 = (O2.e.a) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = r1.f14422a
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L4a
            N2.g$a r2 = N2.g.G()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r2.f30765b
            N2.g r3 = (N2.g) r3
            N2.g.t(r3, r0)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        L4a:
            boolean r2 = r0 instanceof java.lang.Float
            if (r2 == 0) goto L6a
            N2.g$a r2 = N2.g.G()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r2.f30765b
            N2.g r3 = (N2.g) r3
            N2.g.u(r3, r0)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        L6a:
            boolean r2 = r0 instanceof java.lang.Double
            if (r2 == 0) goto L8a
            N2.g$a r2 = N2.g.G()
            java.lang.Number r0 = (java.lang.Number) r0
            double r3 = r0.doubleValue()
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r2.f30765b
            N2.g r0 = (N2.g) r0
            N2.g.q(r0, r3)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        L8a:
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto Laa
            N2.g$a r2 = N2.g.G()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r2.f30765b
            N2.g r3 = (N2.g) r3
            N2.g.v(r3, r0)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        Laa:
            boolean r2 = r0 instanceof java.lang.Long
            if (r2 == 0) goto Lc9
            N2.g$a r2 = N2.g.G()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r2.f30765b
            N2.g r0 = (N2.g) r0
            N2.g.n(r0, r3)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        Lc9:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto Le4
            N2.g$a r2 = N2.g.G()
            java.lang.String r0 = (java.lang.String) r0
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r2.f30765b
            N2.g r3 = (N2.g) r3
            N2.g.o(r3, r0)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        Le4:
            boolean r2 = r0 instanceof java.util.Set
            if (r2 == 0) goto L11a
            N2.g$a r2 = N2.g.G()
            N2.f$a r3 = N2.f.r()
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>"
            kotlin.jvm.internal.l.e(r0, r4)
            java.util.Set r0 = (java.util.Set) r0
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r4 = r3.f30765b
            N2.f r4 = (N2.f) r4
            N2.f.o(r4, r0)
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r0 = r2.f30765b
            N2.g r0 = (N2.g) r0
            androidx.datastore.preferences.protobuf.w r3 = r3.c()
            N2.f r3 = (N2.f) r3
            N2.g.p(r0, r3)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
            goto L13c
        L11a:
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L152
            N2.g$a r2 = N2.g.G()
            byte[] r0 = (byte[]) r0
            androidx.datastore.preferences.protobuf.h$f r3 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            int r3 = r0.length
            r4 = 0
            androidx.datastore.preferences.protobuf.h$f r0 = androidx.datastore.preferences.protobuf.AbstractC2835h.f(r0, r4, r3)
            r2.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r3 = r2.f30765b
            N2.g r3 = (N2.g) r3
            N2.g.r(r3, r0)
            androidx.datastore.preferences.protobuf.w r0 = r2.c()
            N2.g r0 = (N2.g) r0
        L13c:
            r6.getClass()
            r1.getClass()
            r6.f()
            MessageType extends androidx.datastore.preferences.protobuf.w<MessageType, BuilderType> r2 = r6.f30765b
            N2.e r2 = (N2.e) r2
            androidx.datastore.preferences.protobuf.K r2 = N2.e.o(r2)
            r2.put(r1, r0)
            goto L12
        L152:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.Class r6 = r0.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "PreferencesSerializer does not support type: "
            java.lang.String r6 = r7.concat(r6)
            r5.<init>(r6)
            throw r5
        L166:
            androidx.datastore.preferences.protobuf.w r5 = r6.c()
            N2.e r5 = (N2.e) r5
            r6 = 0
            int r6 = r5.d(r6)
            java.util.logging.Logger r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30715b
            r0 = 4096(0x1000, float:5.74E-42)
            if (r6 <= r0) goto L178
            r6 = r0
        L178:
            androidx.datastore.preferences.protobuf.k$d r0 = new androidx.datastore.preferences.protobuf.k$d
            r0.<init>(r7, r6)
            r5.b(r0)
            int r5 = r0.f30720f
            if (r5 <= 0) goto L187
            r0.M()
        L187:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    @Override // K2.d0
    public final O2.e b() {
            r0 = this;
            O2.a r0 = O2.f.a()
            return r0
    }

    @Override // K2.d0
    public final java.lang.Object c(java.io.FileInputStream r7) throws java.io.IOException, K2.C1574b {
            r6 = this;
            N2.e r6 = N2.e.r(r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z -> L12c
            r7 = 0
            O2.e$b[] r0 = new O2.e.b[r7]
            O2.a r1 = new O2.a
            r2 = 1
            r1.<init>(r7, r2)
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r7)
            O2.e$b[] r0 = (O2.e.b[]) r0
            java.lang.String r2 = "pairs"
            kotlin.jvm.internal.l.g(r0, r2)
            r1.f()
            int r2 = r0.length
            r3 = 0
            if (r2 > 0) goto L123
            java.util.Map r6 = r6.p()
            java.lang.String r7 = "preferencesProto.preferencesMap"
            kotlin.jvm.internal.l.f(r6, r7)
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L30:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L11e
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r0 = r7.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.getValue()
            N2.g r7 = (N2.g) r7
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r2 = "value"
            kotlin.jvm.internal.l.f(r7, r2)
            N2.g$b r2 = r7.F()
            if (r2 != 0) goto L5a
            r2 = -1
            goto L62
        L5a:
            int[] r4 = O2.g.a.f14424a
            int r2 = r2.ordinal()
            r2 = r4[r2]
        L62:
            switch(r2) {
                case -1: goto L116;
                case 0: goto L65;
                case 1: goto L105;
                case 2: goto Lf3;
                case 3: goto Le1;
                case 4: goto Ld0;
                case 5: goto Lbf;
                case 6: goto Lad;
                case 7: goto L94;
                case 8: goto L73;
                case 9: goto L6b;
                default: goto L65;
            }
        L65:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L6b:
            K2.b r6 = new K2.b
            java.lang.String r7 = "Value not set."
            r6.<init>(r7, r3)
            throw r6
        L73:
            O2.e$a r2 = new O2.e$a
            r2.<init>(r0)
            androidx.datastore.preferences.protobuf.h r7 = r7.x()
            int r0 = r7.size()
            if (r0 != 0) goto L85
            byte[] r7 = androidx.datastore.preferences.protobuf.C2851y.f30769b
            goto L8b
        L85:
            byte[] r4 = new byte[r0]
            r7.g(r0, r4)
            r7 = r4
        L8b:
            java.lang.String r0 = "value.bytes.toByteArray()"
            kotlin.jvm.internal.l.f(r7, r0)
            r1.i(r2, r7)
            goto L30
        L94:
            O2.e$a r0 = O2.h.e(r0)
            N2.f r7 = r7.E()
            androidx.datastore.preferences.protobuf.y$c r7 = r7.q()
            java.lang.String r2 = "value.stringSet.stringsList"
            kotlin.jvm.internal.l.f(r7, r2)
            java.util.Set r7 = p042bi.v.R0(r7)
            r1.i(r0, r7)
            goto L30
        Lad:
            O2.e$a r0 = O2.h.d(r0)
            java.lang.String r7 = r7.D()
            java.lang.String r2 = "value.string"
            kotlin.jvm.internal.l.f(r7, r2)
            r1.i(r0, r7)
            goto L30
        Lbf:
            O2.e$a r0 = O2.h.c(r0)
            long r4 = r7.C()
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            r1.i(r0, r7)
            goto L30
        Ld0:
            O2.e$a r0 = O2.h.b(r0)
            int r7 = r7.B()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.i(r0, r7)
            goto L30
        Le1:
            O2.e$a r2 = new O2.e$a
            r2.<init>(r0)
            double r4 = r7.z()
            java.lang.Double r7 = java.lang.Double.valueOf(r4)
            r1.i(r2, r7)
            goto L30
        Lf3:
            O2.e$a r2 = new O2.e$a
            r2.<init>(r0)
            float r7 = r7.A()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r1.i(r2, r7)
            goto L30
        L105:
            O2.e$a r0 = O2.h.a(r0)
            boolean r7 = r7.w()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r1.i(r0, r7)
            goto L30
        L116:
            K2.b r6 = new K2.b
            java.lang.String r7 = "Value case is null."
            r6.<init>(r7, r3)
            throw r6
        L11e:
            O2.a r6 = r1.e()
            return r6
        L123:
            r6 = r0[r7]
            r6.getClass()
            r1.i(r3, r3)
            throw r3
        L12c:
            r6 = move-exception
            K2.b r7 = new K2.b
            java.lang.String r0 = "Unable to parse preferences proto."
            r7.<init>(r0, r6)
            throw r7
    }
}
