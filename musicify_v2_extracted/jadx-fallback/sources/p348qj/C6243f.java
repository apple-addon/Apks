package p348qj;

/* JADX INFO: renamed from: qj.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6243f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.D f74428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.H f74429b;

    /* JADX INFO: renamed from: qj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74430a = null;

        static {
                Yi.a$b$c$c[] r0 = Yi.a.b.c.EnumC0303c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.BYTE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.CHAR     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.SHORT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.INT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.LONG     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.FLOAT     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.DOUBLE     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.STRING     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.CLASS     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.ENUM     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.ANNOTATION     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                Yi.a$b$c$c r1 = Yi.a.b.c.EnumC0303c.ARRAY     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                p348qj.C6243f.a.f74430a = r0
                return
        }
    }

    public C6243f(Ei.D r2, Ei.H r3) {
            r1 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "notFoundClasses"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f74428a = r2
            r1.f74429b = r3
            return
    }

    public final Fi.c a(Yi.a r11, p021aj.c r12) {
            r10 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r12, r0)
            int r0 = r11.f26991c
            dj.b r0 = p348qj.F.a(r12, r0)
            Ei.D r1 = r10.f74428a
            Ei.H r2 = r10.f74429b
            Ei.e r0 = Ei.C1087u.c(r1, r0, r2)
            bi.y r1 = p042bi.y.f36259a
            java.util.List<Yi.a$b> r2 = r11.f26992d
            int r2 = r2.size()
            if (r2 == 0) goto L103
            boolean r2 = wj.l.f(r0)
            if (r2 != 0) goto L103
            int r2 = p151gj.h.f58874a
            Ei.f r2 = Ei.EnumC1073f.ANNOTATION_CLASS
            boolean r2 = p151gj.h.n(r0, r2)
            if (r2 == 0) goto L103
            java.util.Collection r2 = r0.f()
            java.lang.String r3 = "getConstructors(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r2 = p042bi.v.A0(r2)
            Ei.d r2 = (Ei.InterfaceC1071d) r2
            if (r2 == 0) goto L103
            java.util.List r1 = r2.g()
            java.lang.String r2 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            int r2 = p042bi.G.n(r2)
            r3 = 16
            if (r2 >= r3) goto L5f
            r2 = r3
        L5f:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L68:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r1.next()
            r4 = r2
            Ei.n0 r4 = (Ei.n0) r4
            dj.f r4 = r4.getName()
            r3.put(r4, r2)
            goto L68
        L7d:
            java.util.List<Yi.a$b> r11 = r11.f26992d
            java.lang.String r1 = "getArgumentList(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r11 = r11.iterator()
        L8f:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Lff
            java.lang.Object r2 = r11.next()
            Yi.a$b r2 = (Yi.a.b) r2
            kotlin.jvm.internal.l.d(r2)
            int r4 = r2.f26999c
            dj.f r4 = p348qj.F.b(r12, r4)
            java.lang.Object r4 = r3.get(r4)
            Ei.n0 r4 = (Ei.n0) r4
            r5 = 0
            if (r4 != 0) goto Lae
            goto Lf9
        Lae:
            kotlin.Pair r6 = new kotlin.Pair
            int r7 = r2.f26999c
            dj.f r7 = p348qj.F.b(r12, r7)
            uj.z r4 = r4.getType()
            java.lang.String r8 = "getType(...)"
            kotlin.jvm.internal.l.f(r4, r8)
            Yi.a$b$c r2 = r2.f27000d
            java.lang.String r8 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r8)
            ij.g r8 = r10.c(r4, r2, r12)
            boolean r9 = r10.b(r8, r4, r2)
            if (r9 == 0) goto Ld1
            r5 = r8
        Ld1:
            if (r5 != 0) goto Lf5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "Unexpected argument value: actual type "
            r5.<init>(r8)
            Yi.a$b$c$c r2 = r2.f27012c
            r5.append(r2)
            java.lang.String r2 = " != expected type "
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = r5.toString()
            java.lang.String r4 = "message"
            kotlin.jvm.internal.l.g(r2, r4)
            ij.k$a r5 = new ij.k$a
            r5.<init>(r2)
        Lf5:
            r6.<init>(r7, r5)
            r5 = r6
        Lf9:
            if (r5 == 0) goto L8f
            r1.add(r5)
            goto L8f
        Lff:
            java.util.Map r1 = p042bi.H.y(r1)
        L103:
            Fi.c r10 = new Fi.c
            uj.H r11 = r0.m()
            Ei.b0$a r12 = Ei.b0.f3431a
            r10.<init>(r11, r1, r12)
            return r10
    }

    public final boolean b(p190ij.g<?> r5, p426uj.AbstractC6333z r6, Yi.a.b.c r7) {
            r4 = this;
            Yi.a$b$c$c r0 = r7.f27012c
            if (r0 != 0) goto L6
            r0 = -1
            goto Le
        L6:
            int[] r1 = p348qj.C6243f.a.f74430a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        Le:
            r1 = 10
            if (r0 == r1) goto La2
            r1 = 13
            Ei.D r2 = r4.f74428a
            if (r0 == r1) goto L21
            uj.z r4 = r5.a(r2)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            return r4
        L21:
            boolean r0 = r5 instanceof p190ij.C5079b
            if (r0 == 0) goto L8a
            r0 = r5
            ij.b r0 = (p190ij.C5079b) r0
            T r1 = r0.f59905a
            java.util.List r1 = (java.util.List) r1
            int r1 = r1.size()
            java.util.List<Yi.a$b$c> r3 = r7.l
            int r3 = r3.size()
            if (r1 != r3) goto L8a
            Bi.m r5 = r2.j()
            uj.z r5 = r5.g(r6)
            if (r5 != 0) goto L44
            goto Lbf
        L44:
            T r6 = r0.f59905a
            java.util.Collection r6 = (java.util.Collection) r6
            ui.f r6 = p042bi.o.r(r6)
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto L5a
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5a
            goto Lc1
        L5a:
            java.util.Iterator r6 = r6.iterator()
        L5e:
            r1 = r6
            ui.e r1 = (p425ui.e) r1
            boolean r1 = r1.f76981c
            if (r1 == 0) goto Lc1
            r1 = r6
            bi.D r1 = (p042bi.D) r1
            int r1 = r1.a()
            T r2 = r0.f59905a
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r2 = r2.get(r1)
            ij.g r2 = (p190ij.g) r2
            java.util.List<Yi.a$b$c> r3 = r7.l
            java.lang.Object r1 = r3.get(r1)
            Yi.a$b$c r1 = (Yi.a.b.c) r1
            java.lang.String r3 = "getArrayElement(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            boolean r1 = r4.b(r2, r5, r1)
            if (r1 != 0) goto L5e
            goto Lbf
        L8a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Deserialized ArrayValue should have the same number of elements as the original array value: "
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        La2:
            uj.Y r4 = r6.n0()
            Ei.h r4 = r4.d()
            boolean r5 = r4 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto Lb1
            Ei.e r4 = (Ei.InterfaceC1072e) r4
            goto Lb2
        Lb1:
            r4 = 0
        Lb2:
            if (r4 == 0) goto Lc1
            dj.f r5 = Bi.m.f1460e
            dj.d r5 = Bi.s.a.f1509Q
            boolean r4 = Bi.m.b(r4, r5)
            if (r4 == 0) goto Lbf
            goto Lc1
        Lbf:
            r4 = 0
            return r4
        Lc1:
            r4 = 1
            return r4
    }

    public final p190ij.g<?> c(p426uj.AbstractC6333z r4, Yi.a.b.c r5, p021aj.c r6) {
            r3 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r6, r0)
            aj.b$a r0 = p021aj.b.f29149N
            int r1 = r5.f27021y
            java.lang.Boolean r0 = r0.c(r1)
            boolean r0 = r0.booleanValue()
            Yi.a$b$c$c r1 = r5.f27012c
            if (r1 != 0) goto L1c
            r1 = -1
            goto L24
        L1c:
            int[] r2 = p348qj.C6243f.a.f74430a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L24:
            switch(r1) {
                case 1: goto L130;
                case 2: goto L122;
                case 3: goto L110;
                case 4: goto Lff;
                case 5: goto Lef;
                case 6: goto Le7;
                case 7: goto Ldf;
                case 8: goto Lca;
                case 9: goto Lbe;
                case 10: goto Lb0;
                case 11: goto L9e;
                case 12: goto L8d;
                case 13: goto L4e;
                default: goto L27;
            }
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported annotation argument type: "
            r6.<init>(r0)
            Yi.a$b$c$c r5 = r5.f27012c
            r6.append(r5)
            java.lang.String r5 = " (expected "
            r6.append(r5)
            r6.append(r4)
            r4 = 41
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L4e:
            java.util.List<Yi.a$b$c> r5 = r5.l
            java.lang.String r0 = "getArrayElementList(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r5, r1)
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L66:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L87
            java.lang.Object r1 = r5.next()
            Yi.a$b$c r1 = (Yi.a.b.c) r1
            Ei.D r2 = r3.f74428a
            Bi.m r2 = r2.j()
            uj.H r2 = r2.e()
            kotlin.jvm.internal.l.d(r1)
            ij.g r1 = r3.c(r2, r1, r6)
            r0.add(r1)
            goto L66
        L87:
            ij.y r3 = new ij.y
            r3.<init>(r0, r4)
            return r3
        L8d:
            ij.a r4 = new ij.a
            Yi.a r5 = r5.f27019k
            java.lang.String r0 = "getAnnotation(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            Fi.c r3 = r3.a(r5, r6)
            r4.<init>(r3)
            return r4
        L9e:
            ij.j r3 = new ij.j
            int r4 = r5.f27017h
            dj.b r4 = p348qj.F.a(r6, r4)
            int r5 = r5.f27018j
            dj.f r5 = p348qj.F.b(r6, r5)
            r3.<init>(r4, r5)
            return r3
        Lb0:
            ij.t r3 = new ij.t
            int r4 = r5.f27017h
            dj.b r4 = p348qj.F.a(r6, r4)
            int r5 = r5.f27020x
            r3.<init>(r4, r5)
            return r3
        Lbe:
            ij.x r3 = new ij.x
            int r4 = r5.f27016g
            java.lang.String r4 = r6.c(r4)
            r3.<init>(r4)
            return r3
        Lca:
            ij.c r3 = new ij.c
            long r4 = r5.f27013d
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 == 0) goto Ld6
            r4 = 1
            goto Ld7
        Ld6:
            r4 = 0
        Ld7:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.<init>(r4)
            return r3
        Ldf:
            ij.i r3 = new ij.i
            double r4 = r5.f27015f
            r3.<init>(r4)
            return r3
        Le7:
            ij.l r3 = new ij.l
            float r4 = r5.f27014e
            r3.<init>(r4)
            return r3
        Lef:
            long r3 = r5.f27013d
            if (r0 == 0) goto Lf9
            ij.B r5 = new ij.B
            r5.<init>(r3)
            return r5
        Lf9:
            ij.u r5 = new ij.u
            r5.<init>(r3)
            return r5
        Lff:
            long r3 = r5.f27013d
            int r3 = (int) r3
            if (r0 == 0) goto L10a
            ij.A r4 = new ij.A
            r4.<init>(r3)
            return r4
        L10a:
            ij.m r4 = new ij.m
            r4.<init>(r3)
            return r4
        L110:
            long r3 = r5.f27013d
            int r3 = (int) r3
            short r3 = (short) r3
            if (r0 == 0) goto L11c
            ij.C r4 = new ij.C
            r4.<init>(r3)
            return r4
        L11c:
            ij.w r4 = new ij.w
            r4.<init>(r3)
            return r4
        L122:
            ij.e r3 = new ij.e
            long r4 = r5.f27013d
            int r4 = (int) r4
            char r4 = (char) r4
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            r3.<init>(r4)
            return r3
        L130:
            long r3 = r5.f27013d
            int r3 = (int) r3
            byte r3 = (byte) r3
            if (r0 == 0) goto L13c
            ij.z r4 = new ij.z
            r4.<init>(r3)
            return r4
        L13c:
            ij.d r4 = new ij.d
            r4.<init>(r3)
            return r4
    }
}
