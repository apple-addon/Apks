package Eg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b implements Eg.c, Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3390a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f3390a = r1
            r0.<init>()
            return
    }

    public static O.v1 c(X.C2677d r8, X.O r9, p506z0.InterfaceC6988n r10, int r11, int r12) {
            r0 = 0
            r12 = r12 & 2
            r1 = 1
            if (r12 == 0) goto Lb
            X.O r9 = new X.O
            r9.<init>(r1)
        Lb:
            I.y r12 = H.e1.a(r10)
            java.lang.Object r2 = I.x1.f6938a
            float r2 = (float) r1
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r3 = 1137180672(0x43c80000, float:400.0)
            r4 = 0
            I.l0 r2 = I.C1251m.e(r4, r3, r2, r1)
            z0.E1 r3 = p312p1.C5675o0.f67966h
            java.lang.Object r3 = r10.y(r3)
            O1.c r3 = (O1.c) r3
            z0.E1 r4 = p312p1.C5675o0.f67971n
            java.lang.Object r4 = r10.y(r4)
            O1.n r4 = (O1.n) r4
            r5 = r11 & 14
            r5 = r5 ^ 6
            r6 = 4
            if (r5 <= r6) goto L3a
            boolean r5 = r10.O(r8)
            if (r5 != 0) goto L3e
        L3a:
            r5 = r11 & 6
            if (r5 != r6) goto L40
        L3e:
            r5 = r1
            goto L41
        L40:
            r5 = r0
        L41:
            boolean r6 = r10.O(r12)
            r5 = r5 | r6
            boolean r6 = r10.O(r2)
            r5 = r5 | r6
            r6 = r11 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            if (r6 <= r7) goto L59
            boolean r6 = r10.O(r9)
            if (r6 != 0) goto L5f
        L59:
            r11 = r11 & 48
            if (r11 != r7) goto L5e
            goto L5f
        L5e:
            r1 = r0
        L5f:
            r11 = r5 | r1
            boolean r1 = r10.O(r3)
            r11 = r11 | r1
            int r1 = r4.ordinal()
            boolean r1 = r10.e(r1)
            r11 = r11 | r1
            java.lang.Object r1 = r10.A()
            if (r11 != 0) goto L79
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r11) goto L8d
        L79:
            X.r r11 = new X.r
            r11.<init>(r8, r4, r0)
            P.c r0 = new P.c
            r0.<init>(r8, r11, r9)
            float r8 = P.n.f15243a
            P.i r1 = new P.i
            r1.<init>(r0, r12, r2)
            r10.t(r1)
        L8d:
            O.v1 r1 = (O.v1) r1
            return r1
    }

    public static final p044bk.c d(ik.c r1, p445vi.d r2) {
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "kClass"
            kotlin.jvm.internal.l.g(r2, r0)
            bi.x r0 = p042bi.x.f36258a
            bk.c r1 = r1.Q0(r2, r0)
            if (r1 == 0) goto L13
            return r1
        L13:
            fk.C4956a0.c(r2)
            r1 = 0
            throw r1
    }

    public static N2.c e(java.lang.String r1, L2.b r2, p308oi.l r3, int r4) {
            r0 = r4 & 2
            if (r0 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            N2.a r3 = N2.a.f12662a
        Lb:
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            Nj.L0 r0 = Gj.p.c()
            ei.e r4 = r4.plus(r0)
            Uj.d r4 = Nj.H.a(r4)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "produceMigrations"
            kotlin.jvm.internal.l.g(r3, r0)
            N2.c r0 = new N2.c
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final java.lang.Object f(java.lang.Object r1) {
            boolean r0 = r1 instanceof Nj.C1726u
            if (r0 == 0) goto Lc
            Nj.u r1 = (Nj.C1726u) r1
            java.lang.Throwable r1 = r1.f13662a
            ai.q$a r1 = p020ai.r.a(r1)
        Lc:
            return r1
    }

    public static final p044bk.c g(p445vi.d r16) {
            r0 = r16
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 0
            bk.c[] r1 = new p044bk.c[r1]
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "args"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.Class r3 = p287ni.a.h(r0)
            int r4 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            bk.c[] r1 = (p044bk.c[]) r1
            kotlin.jvm.internal.l.g(r1, r2)
            boolean r2 = r3.isEnum()
            java.lang.Class<bk.e> r4 = p044bk.e.class
            java.lang.Class<bk.h> r5 = p044bk.h.class
            if (r2 == 0) goto L53
            java.lang.annotation.Annotation r2 = r3.getAnnotation(r5)
            if (r2 != 0) goto L53
            java.lang.annotation.Annotation r2 = r3.getAnnotation(r4)
            if (r2 != 0) goto L53
            java.lang.Object[] r1 = r3.getEnumConstants()
            fk.y r2 = new fk.y
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.String r4 = "getCanonicalName(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>"
            kotlin.jvm.internal.l.e(r1, r4)
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            r2.<init>(r3, r1)
            goto L1f4
        L53:
            int r2 = r1.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r1, r2)
            bk.c[] r2 = (p044bk.c[]) r2
            java.lang.String r6 = "Companion"
            r7 = 0
            r8 = 1
            java.lang.reflect.Field r6 = r3.getDeclaredField(r6)     // Catch: java.lang.Throwable -> L6a
            r6.setAccessible(r8)     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r6 = r6.get(r7)     // Catch: java.lang.Throwable -> L6a
            goto L6b
        L6a:
            r6 = r7
        L6b:
            if (r6 != 0) goto L6f
            r2 = r7
            goto L7a
        L6f:
            int r9 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r9)
            bk.c[] r2 = (p044bk.c[]) r2
            bk.c r2 = C3.C0984b.h(r6, r2)
        L7a:
            if (r2 == 0) goto L7e
            goto L1f4
        L7e:
            java.lang.String r2 = r3.getCanonicalName()
            r6 = 0
            java.lang.String r9 = "INSTANCE"
            if (r2 == 0) goto L121
            java.lang.String r10 = "java."
            boolean r10 = Gj.w.E(r2, r10, r6)
            if (r10 != 0) goto L121
            java.lang.String r10 = "kotlin."
            boolean r2 = Gj.w.E(r2, r10, r6)
            if (r2 == 0) goto L99
            goto L121
        L99:
            java.lang.reflect.Field[] r2 = r3.getDeclaredFields()
            java.lang.String r10 = "getDeclaredFields(...)"
            kotlin.jvm.internal.l.f(r2, r10)
            int r10 = r2.length
            r11 = r6
            r12 = r11
            r13 = r7
        La6:
            if (r11 >= r10) goto Ld1
            r14 = r2[r11]
            java.lang.String r15 = r14.getName()
            boolean r15 = kotlin.jvm.internal.l.c(r15, r9)
            if (r15 == 0) goto Lce
            java.lang.Class r15 = r14.getType()
            boolean r15 = kotlin.jvm.internal.l.c(r15, r3)
            if (r15 == 0) goto Lce
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 == 0) goto Lce
            if (r12 == 0) goto Lcc
        Lca:
            r13 = r7
            goto Ld4
        Lcc:
            r12 = r8
            r13 = r14
        Lce:
            int r11 = r11 + 1
            goto La6
        Ld1:
            if (r12 != 0) goto Ld4
            goto Lca
        Ld4:
            if (r13 != 0) goto Ld8
            r2 = r7
            goto L12f
        Ld8:
            java.lang.Object r2 = r13.get(r7)
            java.lang.reflect.Method[] r10 = r3.getMethods()
            java.lang.String r11 = "getMethods(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            int r11 = r10.length
            r12 = r6
            r13 = r12
            r14 = r7
        Le9:
            if (r12 >= r11) goto L11c
            r15 = r10[r12]
            java.lang.String r7 = r15.getName()
            java.lang.String r8 = "serializer"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L117
            java.lang.Class[] r7 = r15.getParameterTypes()
            java.lang.String r8 = "getParameterTypes(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            int r7 = r7.length
            if (r7 != 0) goto L117
            java.lang.Class r7 = r15.getReturnType()
            java.lang.Class<bk.c> r8 = p044bk.c.class
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L117
            if (r13 == 0) goto L115
        L113:
            r14 = 0
            goto L11f
        L115:
            r14 = r15
            r13 = 1
        L117:
            int r12 = r12 + 1
            r7 = 0
            r8 = 1
            goto Le9
        L11c:
            if (r13 != 0) goto L11f
            goto L113
        L11f:
            if (r14 != 0) goto L123
        L121:
            r2 = 0
            goto L12f
        L123:
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.Object r2 = r14.invoke(r2, r7)
            boolean r7 = r2 instanceof p044bk.c
            if (r7 == 0) goto L121
            bk.c r2 = (p044bk.c) r2
        L12f:
            if (r2 == 0) goto L133
            goto L1f4
        L133:
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            bk.c[] r1 = (p044bk.c[]) r1
            java.lang.Class[] r2 = r3.getDeclaredClasses()
            java.lang.String r7 = "getDeclaredClasses(...)"
            kotlin.jvm.internal.l.f(r2, r7)
            int r8 = r2.length
            r10 = r6
        L145:
            if (r10 >= r8) goto L155
            r11 = r2[r10]
            java.lang.Class<fk.V> r12 = fk.V.class
            java.lang.annotation.Annotation r12 = r11.getAnnotation(r12)
            if (r12 == 0) goto L152
            goto L156
        L152:
            int r10 = r10 + 1
            goto L145
        L155:
            r11 = 0
        L156:
            if (r11 != 0) goto L15b
        L158:
            r8 = 1
        L159:
            r10 = 0
            goto L16d
        L15b:
            java.lang.String r2 = r11.getSimpleName()
            java.lang.reflect.Field r2 = r3.getDeclaredField(r2)     // Catch: java.lang.Throwable -> L158
            r8 = 1
            r2.setAccessible(r8)     // Catch: java.lang.Throwable -> L159
            r10 = 0
            java.lang.Object r2 = r2.get(r10)     // Catch: java.lang.Throwable -> L159
            r10 = r2
        L16d:
            if (r10 == 0) goto L17f
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            bk.c[] r1 = (p044bk.c[]) r1
            bk.c r10 = C3.C0984b.h(r10, r1)
            if (r10 == 0) goto L17f
            r1 = r10
            r10 = 0
            goto L1bf
        L17f:
            java.lang.Class[] r1 = r3.getDeclaredClasses()     // Catch: java.lang.NoSuchFieldException -> L1a2
            kotlin.jvm.internal.l.f(r1, r7)     // Catch: java.lang.NoSuchFieldException -> L1a2
            int r2 = r1.length     // Catch: java.lang.NoSuchFieldException -> L1a2
            r7 = r6
            r10 = 0
        L189:
            if (r6 >= r2) goto L1a4
            r11 = r1[r6]     // Catch: java.lang.NoSuchFieldException -> L1a2
            java.lang.String r12 = r11.getSimpleName()     // Catch: java.lang.NoSuchFieldException -> L1a2
            java.lang.String r13 = "$serializer"
            boolean r12 = r12.equals(r13)     // Catch: java.lang.NoSuchFieldException -> L1a2
            if (r12 == 0) goto L19f
            if (r7 == 0) goto L19d
        L19b:
            r10 = 0
            goto L1a7
        L19d:
            r7 = r8
            r10 = r11
        L19f:
            int r6 = r6 + 1
            goto L189
        L1a2:
            r10 = 0
            goto L1be
        L1a4:
            if (r7 != 0) goto L1a7
            goto L19b
        L1a7:
            if (r10 == 0) goto L1b5
            java.lang.reflect.Field r1 = r10.getField(r9)     // Catch: java.lang.NoSuchFieldException -> L1a2
            if (r1 == 0) goto L1b5
            r10 = 0
            java.lang.Object r1 = r1.get(r10)     // Catch: java.lang.NoSuchFieldException -> L1be
            goto L1b7
        L1b5:
            r10 = 0
            r1 = r10
        L1b7:
            boolean r2 = r1 instanceof p044bk.c     // Catch: java.lang.NoSuchFieldException -> L1be
            if (r2 == 0) goto L1be
            bk.c r1 = (p044bk.c) r1     // Catch: java.lang.NoSuchFieldException -> L1be
            goto L1bf
        L1be:
            r1 = r10
        L1bf:
            if (r1 == 0) goto L1c3
            r2 = r1
            goto L1f4
        L1c3:
            java.lang.annotation.Annotation r1 = r3.getAnnotation(r4)
            if (r1 == 0) goto L1ca
            goto L1e8
        L1ca:
            java.lang.annotation.Annotation r1 = r3.getAnnotation(r5)
            bk.h r1 = (p044bk.h) r1
            if (r1 == 0) goto L1f2
            java.lang.Class r1 = r1.with()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.Class<bk.f> r4 = p044bk.f.class
            vi.d r2 = r2.b(r4)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1f2
        L1e8:
            bk.f r7 = new bk.f
            vi.d r1 = p287ni.a.k(r3)
            r7.<init>(r1)
            goto L1f3
        L1f2:
            r7 = r10
        L1f3:
            r2 = r7
        L1f4:
            if (r2 != 0) goto L1ff
            ci.c r1 = fk.h0.f58319a
            java.lang.Object r0 = r1.get(r0)
            bk.c r0 = (p044bk.c) r0
            return r0
        L1ff:
            return r2
    }

    public static int h(int r1, int r2) {
            if (r2 < 0) goto L19
            if (r2 > r1) goto L5
            return r1
        L5:
            int r0 = r1 >> 1
            int r1 = r1 + r0
            int r1 = r1 + 1
            if (r1 >= r2) goto L13
            int r2 = r2 + (-1)
            int r1 = java.lang.Integer.highestOneBit(r2)
            int r1 = r1 + r1
        L13:
            if (r1 >= 0) goto L18
            r1 = 2147483647(0x7fffffff, float:NaN)
        L18:
            return r1
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "cannot store more than Integer.MAX_VALUE elements"
            r1.<init>(r2)
            throw r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f3390a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            boolean r2 = r2.V()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.s()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // Eg.c
    public java.lang.StackTraceElement[] b(java.lang.StackTraceElement[] r14) {
            r13 = this;
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            int r0 = r14.length
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1 = 1
            r2 = 0
            r5 = r1
            r3 = r2
            r4 = r3
        Ld:
            int r6 = r14.length
            if (r3 >= r6) goto L61
            r6 = r14[r3]
            java.lang.Object r7 = r13.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L4f
            int r8 = r7.intValue()
            int r9 = r3 - r8
            int r10 = r3 + r9
            int r11 = r14.length
            if (r10 <= r11) goto L26
            goto L4f
        L26:
            r10 = r2
        L27:
            if (r10 >= r9) goto L3b
            int r11 = r8 + r10
            r11 = r14[r11]
            int r12 = r3 + r10
            r12 = r14[r12]
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L38
            goto L4f
        L38:
            int r10 = r10 + 1
            goto L27
        L3b:
            int r7 = r7.intValue()
            int r7 = r3 - r7
            r8 = 10
            if (r5 >= r8) goto L4b
            java.lang.System.arraycopy(r14, r3, r0, r4, r7)
            int r4 = r4 + r7
            int r5 = r5 + 1
        L4b:
            int r7 = r7 + (-1)
            int r7 = r7 + r3
            goto L57
        L4f:
            r5 = r14[r3]
            r0[r4] = r5
            int r4 = r4 + 1
            r5 = r1
            r7 = r3
        L57:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r13.put(r6, r3)
            int r3 = r7 + 1
            goto Ld
        L61:
            java.lang.StackTraceElement[] r13 = new java.lang.StackTraceElement[r4]
            java.lang.System.arraycopy(r0, r2, r13, r2, r4)
            int r0 = r14.length
            if (r4 >= r0) goto L6a
            return r13
        L6a:
            return r14
    }
}
