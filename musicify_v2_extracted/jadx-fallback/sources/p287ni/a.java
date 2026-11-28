package p287ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Re.Q {
    public static void b(long r3, java.lang.String r5) {
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r5.length()
            int r1 = r1 + 36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r5)
            java.lang.String r5 = " ("
            r2.append(r5)
            r2.append(r3)
            java.lang.String r3 = ") must be >= 0"
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r0.<init>(r3)
            throw r0
    }

    public static void c(boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r0 = "mode was UNNECESSARY, but rounding was necessary"
            r1.<init>(r0)
            throw r1
    }

    public static final int d(int r3, java.lang.CharSequence r4) {
            int r0 = r4.length()
        L4:
            if (r3 >= r0) goto L12
            char r1 = r4.charAt(r3)
            r2 = 10
            if (r1 != r2) goto Lf
            return r3
        Lf:
            int r3 = r3 + 1
            goto L4
        L12:
            int r3 = r4.length()
            return r3
    }

    public static final int e(int r2, java.lang.CharSequence r3) {
        L0:
            if (r2 <= 0) goto L10
            int r0 = r2 + (-1)
            char r0 = r3.charAt(r0)
            r1 = 10
            if (r0 != r1) goto Ld
            return r2
        Ld:
            int r2 = r2 + (-1)
            goto L0
        L10:
            r2 = 0
            return r2
    }

    public static final p445vi.d f(java.lang.annotation.Annotation r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Class r1 = r1.annotationType()
            java.lang.String r0 = "annotationType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            vi.d r1 = k(r1)
            return r1
    }

    public static final java.lang.Object g(android.content.Context r2, X2.r r3, p150gi.c r4) {
            k3.h r0 = p216k3.h.f61863a
            boolean r1 = r3 instanceof Z2.C2758i
            if (r1 == 0) goto L15
            k3.f r1 = p216k3.f.f61860a
            Z2.i r3 = (Z2.C2758i) r3
            int r3 = r3.f27770a
            java.lang.String r3 = Z2.C2781u.a(r3)
            java.lang.Object r2 = r1.a(r2, r0, r3, r4)
            return r2
        L15:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The glance ID is not the one of an App Widget"
            r2.<init>(r3)
            throw r2
    }

    public static final java.lang.Class h(p445vi.d r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.d r1 = (kotlin.jvm.internal.InterfaceC5260d) r1
            java.lang.Class r1 = r1.g()
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>"
            kotlin.jvm.internal.l.e(r1, r0)
            return r1
    }

    public static final java.lang.Class i(p445vi.d r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            kotlin.jvm.internal.d r2 = (kotlin.jvm.internal.InterfaceC5260d) r2
            java.lang.Class r2 = r2.g()
            boolean r0 = r2.isPrimitive()
            if (r0 != 0) goto L12
            return r2
        L12:
            java.lang.String r0 = r2.getName()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1325958191: goto L81;
                case 104431: goto L75;
                case 3039496: goto L69;
                case 3052374: goto L5d;
                case 3327612: goto L51;
                case 3625364: goto L45;
                case 64711720: goto L39;
                case 97526364: goto L2d;
                case 109413500: goto L1f;
                default: goto L1d;
            }
        L1d:
            goto L8c
        L1f:
            java.lang.String r1 = "short"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            goto L8c
        L29:
            java.lang.Class<java.lang.Short> r2 = java.lang.Short.class
            goto L8c
        L2d:
            java.lang.String r1 = "float"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L8c
        L36:
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            goto L8c
        L39:
            java.lang.String r1 = "boolean"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L42
            goto L8c
        L42:
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            goto L8c
        L45:
            java.lang.String r1 = "void"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L8c
        L4e:
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            goto L8c
        L51:
            java.lang.String r1 = "long"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5a
            goto L8c
        L5a:
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            goto L8c
        L5d:
            java.lang.String r1 = "char"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L66
            goto L8c
        L66:
            java.lang.Class<java.lang.Character> r2 = java.lang.Character.class
            goto L8c
        L69:
            java.lang.String r1 = "byte"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            goto L8c
        L72:
            java.lang.Class<java.lang.Byte> r2 = java.lang.Byte.class
            goto L8c
        L75:
            java.lang.String r1 = "int"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7e
            goto L8c
        L7e:
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            goto L8c
        L81:
            java.lang.String r1 = "double"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8a
            goto L8c
        L8a:
            java.lang.Class<java.lang.Double> r2 = java.lang.Double.class
        L8c:
            return r2
    }

    public static final java.lang.Class j(p445vi.d r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.d r1 = (kotlin.jvm.internal.InterfaceC5260d) r1
            java.lang.Class r1 = r1.g()
            boolean r0 = r1.isPrimitive()
            if (r0 == 0) goto L12
            return r1
        L12:
            java.lang.String r1 = r1.getName()
            int r0 = r1.hashCode()
            switch(r0) {
                case -2056817302: goto L7f;
                case -527879800: goto L73;
                case -515992664: goto L67;
                case 155276373: goto L5b;
                case 344809556: goto L4f;
                case 398507100: goto L43;
                case 398795216: goto L37;
                case 399092968: goto L2b;
                case 761287205: goto L1f;
                default: goto L1d;
            }
        L1d:
            goto L87
        L1f:
            java.lang.String r0 = "java.lang.Double"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L28
            goto L87
        L28:
            java.lang.Class r1 = java.lang.Double.TYPE
            return r1
        L2b:
            java.lang.String r0 = "java.lang.Void"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L34
            goto L87
        L34:
            java.lang.Class r1 = java.lang.Void.TYPE
            return r1
        L37:
            java.lang.String r0 = "java.lang.Long"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L40
            goto L87
        L40:
            java.lang.Class r1 = java.lang.Long.TYPE
            return r1
        L43:
            java.lang.String r0 = "java.lang.Byte"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4c
            goto L87
        L4c:
            java.lang.Class r1 = java.lang.Byte.TYPE
            return r1
        L4f:
            java.lang.String r0 = "java.lang.Boolean"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            goto L87
        L58:
            java.lang.Class r1 = java.lang.Boolean.TYPE
            return r1
        L5b:
            java.lang.String r0 = "java.lang.Character"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L87
        L64:
            java.lang.Class r1 = java.lang.Character.TYPE
            return r1
        L67:
            java.lang.String r0 = "java.lang.Short"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L70
            goto L87
        L70:
            java.lang.Class r1 = java.lang.Short.TYPE
            return r1
        L73:
            java.lang.String r0 = "java.lang.Float"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L7c
            goto L87
        L7c:
            java.lang.Class r1 = java.lang.Float.TYPE
            return r1
        L7f:
            java.lang.String r0 = "java.lang.Integer"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L89
        L87:
            r1 = 0
            return r1
        L89:
            java.lang.Class r1 = java.lang.Integer.TYPE
            return r1
    }

    public static final p445vi.d k(java.lang.Class r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r0.b(r1)
            return r1
    }

    public static final java.lang.Object l(android.content.Context r6, X2.r r7, p308oi.p r8, p150gi.c r9) {
            k3.h r2 = p216k3.h.f61863a
            d3.a r4 = new d3.a
            r0 = 0
            r4.<init>(r8, r0)
            boolean r8 = r7 instanceof Z2.C2758i
            if (r8 == 0) goto L24
            k3.f r0 = p216k3.f.f61860a
            Z2.i r7 = (Z2.C2758i) r7
            int r7 = r7.f27770a
            java.lang.String r3 = Z2.C2781u.a(r7)
            r1 = r6
            r5 = r9
            java.lang.Object r6 = r0.d(r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L21
            return r6
        L21:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L24:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "The glance ID is not the one of an App Widget"
            r6.<init>(r7)
            throw r6
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            com.google.android.gms.internal.measurement.t5 r0 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.w5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r0
            boolean r0 = r0.j()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
