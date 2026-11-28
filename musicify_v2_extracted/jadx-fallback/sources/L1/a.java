package L1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class a {
    public static java.lang.reflect.Method a(java.lang.reflect.Method[] r16, java.lang.String r17, java.lang.Class... r18) {
            r0 = r16
            r1 = r17
            r2 = r18
            int r3 = r0.length
            r4 = 0
            r5 = r4
        L9:
            if (r5 >= r3) goto L8d
            r6 = r0[r5]
            java.lang.String r7 = r6.getName()
            boolean r7 = r1.equals(r7)
            if (r7 != 0) goto L27
            java.lang.String r7 = r6.getName()
            java.lang.String r8 = "-"
            java.lang.String r8 = r1.concat(r8)
            boolean r7 = Gj.w.E(r7, r8, r4)
            if (r7 == 0) goto L88
        L27:
            java.lang.Class[] r7 = r6.getParameterTypes()
            int r8 = r2.length
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r2, r8)
            java.lang.Class[] r8 = (java.lang.Class[]) r8
            int r9 = r7.length
            int r10 = r8.length
            if (r9 != r10) goto L88
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = r7.length
            r9.<init>(r10)
            int r10 = r7.length
            r11 = r4
            r12 = r11
        L3f:
            if (r11 >= r10) goto L6b
            r13 = r7[r11]
            int r14 = r12 + 1
            r12 = r8[r12]
            vi.d r15 = p287ni.a.k(r13)
            vi.d r4 = p287ni.a.k(r12)
            boolean r4 = r15.equals(r4)
            if (r4 != 0) goto L5e
            boolean r4 = r13.isAssignableFrom(r12)
            if (r4 == 0) goto L5c
            goto L5e
        L5c:
            r4 = 0
            goto L5f
        L5e:
            r4 = 1
        L5f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r9.add(r4)
            int r11 = r11 + 1
            r12 = r14
            r4 = 0
            goto L3f
        L6b:
            boolean r4 = r9.isEmpty()
            if (r4 == 0) goto L72
            goto L8e
        L72:
            java.util.Iterator r4 = r9.iterator()
        L76:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L8e
            java.lang.Object r7 = r4.next()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L76
        L88:
            int r5 = r5 + 1
            r4 = 0
            goto L9
        L8d:
            r6 = 0
        L8e:
            if (r6 == 0) goto L91
            return r6
        L91:
            java.lang.NoSuchMethodException r0 = new java.lang.NoSuchMethodException
            java.lang.String r2 = " not found"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
    }

    public static void b(java.lang.String r11, java.lang.String r12, p506z0.InterfaceC6988n r13, java.lang.Object... r14) {
            java.lang.Class r0 = java.lang.Class.forName(r11)
            int r1 = r14.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r14, r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L11:
            r6 = 0
            if (r5 >= r3) goto L24
            r7 = r1[r5]
            if (r7 == 0) goto L1c
            java.lang.Class r6 = r7.getClass()
        L1c:
            if (r6 == 0) goto L21
            r2.add(r6)
        L21:
            int r5 = r5 + 1
            goto L11
        L24:
            java.lang.Class[] r1 = new java.lang.Class[r4]
            java.lang.Object[] r1 = r2.toArray(r1)
            java.lang.Class[] r1 = (java.lang.Class[]) r1
            r2 = 1
            int r3 = r1.length     // Catch: java.lang.ReflectiveOperationException -> L93
            if (r3 != 0) goto L32
            r3 = r2
            goto L3b
        L32:
            double r7 = (double) r3     // Catch: java.lang.ReflectiveOperationException -> L93
            r9 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r7 = r7 / r9
            double r7 = java.lang.Math.ceil(r7)     // Catch: java.lang.ReflectiveOperationException -> L93
            int r3 = (int) r7     // Catch: java.lang.ReflectiveOperationException -> L93
        L3b:
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.ReflectiveOperationException -> L93
            ui.f r3 = p425ui.j.n(r4, r3)     // Catch: java.lang.ReflectiveOperationException -> L93
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.ReflectiveOperationException -> L93
            r8 = 10
            int r8 = p042bi.p.A(r3, r8)     // Catch: java.lang.ReflectiveOperationException -> L93
            r7.<init>(r8)     // Catch: java.lang.ReflectiveOperationException -> L93
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.ReflectiveOperationException -> L93
        L50:
            r8 = r3
            ui.e r8 = (p425ui.e) r8     // Catch: java.lang.ReflectiveOperationException -> L93
            boolean r8 = r8.f76981c     // Catch: java.lang.ReflectiveOperationException -> L93
            if (r8 == 0) goto L61
            r8 = r3
            bi.D r8 = (p042bi.D) r8     // Catch: java.lang.ReflectiveOperationException -> L93
            r8.a()     // Catch: java.lang.ReflectiveOperationException -> L93
            r7.add(r5)     // Catch: java.lang.ReflectiveOperationException -> L93
            goto L50
        L61:
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Object[] r3 = r7.toArray(r3)     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Class[] r3 = (java.lang.Class[]) r3     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.reflect.Method[] r5 = r0.getDeclaredMethods()     // Catch: java.lang.ReflectiveOperationException -> L93
            i6.q r7 = new i6.q     // Catch: java.lang.ReflectiveOperationException -> L93
            r8 = 3
            r7.<init>(r8)     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Object r8 = r7.f59666a     // Catch: java.lang.ReflectiveOperationException -> L93
            java.util.ArrayList r8 = (java.util.ArrayList) r8     // Catch: java.lang.ReflectiveOperationException -> L93
            r7.b(r1)     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Class<z0.n> r1 = p506z0.InterfaceC6988n.class
            r7.a(r1)     // Catch: java.lang.ReflectiveOperationException -> L93
            r7.b(r3)     // Catch: java.lang.ReflectiveOperationException -> L93
            int r1 = r8.size()     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Object[] r1 = r8.toArray(r1)     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.Class[] r1 = (java.lang.Class[]) r1     // Catch: java.lang.ReflectiveOperationException -> L93
            java.lang.reflect.Method r1 = a(r5, r12, r1)     // Catch: java.lang.ReflectiveOperationException -> L93
            goto Lca
        L93:
            java.lang.reflect.Method[] r1 = r0.getDeclaredMethods()     // Catch: java.lang.ReflectiveOperationException -> Lc9
            int r3 = r1.length     // Catch: java.lang.ReflectiveOperationException -> Lc9
            r5 = r4
        L99:
            if (r5 >= r3) goto Lc6
            r7 = r1[r5]     // Catch: java.lang.ReflectiveOperationException -> Lc9
            java.lang.String r8 = r7.getName()     // Catch: java.lang.ReflectiveOperationException -> Lc9
            boolean r8 = kotlin.jvm.internal.l.c(r8, r12)     // Catch: java.lang.ReflectiveOperationException -> Lc9
            if (r8 != 0) goto Lc7
            java.lang.String r8 = r7.getName()     // Catch: java.lang.ReflectiveOperationException -> Lc9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.ReflectiveOperationException -> Lc9
            r9.<init>()     // Catch: java.lang.ReflectiveOperationException -> Lc9
            r9.append(r12)     // Catch: java.lang.ReflectiveOperationException -> Lc9
            r10 = 45
            r9.append(r10)     // Catch: java.lang.ReflectiveOperationException -> Lc9
            java.lang.String r9 = r9.toString()     // Catch: java.lang.ReflectiveOperationException -> Lc9
            boolean r8 = Gj.w.E(r8, r9, r4)     // Catch: java.lang.ReflectiveOperationException -> Lc9
            if (r8 == 0) goto Lc3
            goto Lc7
        Lc3:
            int r5 = r5 + 1
            goto L99
        Lc6:
            r7 = r6
        Lc7:
            r1 = r7
            goto Lca
        Lc9:
            r1 = r6
        Lca:
            if (r1 == 0) goto Lf7
            r1.setAccessible(r2)
            int r11 = r1.getModifiers()
            boolean r11 = java.lang.reflect.Modifier.isStatic(r11)
            if (r11 == 0) goto Le2
            int r11 = r14.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r14, r11)
            c(r1, r6, r13, r11)
            return
        Le2:
            java.lang.Class[] r11 = new java.lang.Class[r4]
            java.lang.reflect.Constructor r11 = r0.getConstructor(r11)
            java.lang.Object[] r12 = new java.lang.Object[r4]
            java.lang.Object r11 = r11.newInstance(r12)
            int r12 = r14.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r14, r12)
            c(r1, r11, r13, r12)
            return
        Lf7:
            java.lang.NoSuchMethodException r13 = new java.lang.NoSuchMethodException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Composable "
            r14.<init>(r0)
            r14.append(r11)
            r11 = 46
            r14.append(r11)
            r14.append(r12)
            java.lang.String r11 = " not found"
            r14.append(r11)
            java.lang.String r11 = r14.toString()
            r13.<init>(r11)
            throw r13
    }

    public static void c(java.lang.reflect.Method r10, java.lang.Object r11, p506z0.InterfaceC6988n r12, java.lang.Object... r13) {
            r0 = 1
            java.lang.Class[] r1 = r10.getParameterTypes()
            int r2 = r1.length
            r3 = -1
            int r2 = r2 + r3
            if (r2 < 0) goto L1d
        La:
            int r4 = r2 + (-1)
            r5 = r1[r2]
            java.lang.Class<z0.n> r6 = p506z0.InterfaceC6988n.class
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L18
            r3 = r2
            goto L1d
        L18:
            if (r4 >= 0) goto L1b
            goto L1d
        L1b:
            r2 = r4
            goto La
        L1d:
            r1 = 0
            if (r11 == 0) goto L22
            r2 = r0
            goto L23
        L22:
            r2 = r1
        L23:
            if (r3 != 0) goto L27
            r2 = r0
            goto L31
        L27:
            int r2 = r2 + r3
            double r4 = (double) r2
            r6 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r4 = r4 / r6
            double r4 = java.lang.Math.ceil(r4)
            int r2 = (int) r4
        L31:
            int r4 = r3 + 1
            int r2 = r2 + r4
            java.lang.Class[] r5 = r10.getParameterTypes()
            int r5 = r5.length
            if (r5 == r2) goto L45
            double r6 = (double) r3
            r8 = 4629418941960159232(0x403f000000000000, double:31.0)
            double r6 = r6 / r8
            double r6 = java.lang.Math.ceil(r6)
            int r6 = (int) r6
            goto L46
        L45:
            r6 = r1
        L46:
            int r6 = r6 + r2
            if (r6 != r5) goto L113
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r7 = r1
        L4c:
            if (r7 >= r5) goto L10b
            if (r7 < 0) goto Le6
            if (r7 >= r3) goto Le6
            if (r7 < 0) goto L5b
            int r8 = r13.length
            if (r7 >= r8) goto L5b
            r8 = r13[r7]
            goto Lfe
        L5b:
            java.lang.Class[] r8 = r10.getParameterTypes()
            r8 = r8[r7]
            java.lang.String r8 = r8.getName()
            int r9 = r8.hashCode()
            switch(r9) {
                case -1325958191: goto Ld5;
                case 104431: goto Lc7;
                case 3039496: goto Lb9;
                case 3052374: goto Lab;
                case 3327612: goto L9b;
                case 64711720: goto L8e;
                case 97526364: goto L7e;
                case 109413500: goto L6e;
                default: goto L6c;
            }
        L6c:
            goto Ldd
        L6e:
            java.lang.String r9 = "short"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L78
            goto Ldd
        L78:
            java.lang.Short r8 = java.lang.Short.valueOf(r1)
            goto Lfe
        L7e:
            java.lang.String r9 = "float"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L87
            goto Ldd
        L87:
            r8 = 0
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            goto Lfe
        L8e:
            java.lang.String r9 = "boolean"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L97
            goto Ldd
        L97:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            goto Lfe
        L9b:
            java.lang.String r9 = "long"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto La4
            goto Ldd
        La4:
            r8 = 0
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            goto Lfe
        Lab:
            java.lang.String r9 = "char"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto Lb4
            goto Ldd
        Lb4:
            java.lang.Character r8 = java.lang.Character.valueOf(r1)
            goto Lfe
        Lb9:
            java.lang.String r9 = "byte"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto Lc2
            goto Ldd
        Lc2:
            java.lang.Byte r8 = java.lang.Byte.valueOf(r1)
            goto Lfe
        Lc7:
            java.lang.String r9 = "int"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto Ld0
            goto Ldd
        Ld0:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            goto Lfe
        Ld5:
            java.lang.String r9 = "double"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto Ldf
        Ldd:
            r8 = 0
            goto Lfe
        Ldf:
            r8 = 0
            java.lang.Double r8 = java.lang.Double.valueOf(r8)
            goto Lfe
        Le6:
            if (r7 != r3) goto Lea
            r8 = r12
            goto Lfe
        Lea:
            if (r4 > r7) goto Lf3
            if (r7 >= r2) goto Lf3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            goto Lfe
        Lf3:
            if (r2 > r7) goto L103
            if (r7 >= r5) goto L103
            r8 = 2097151(0x1fffff, float:2.938734E-39)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
        Lfe:
            r6[r7] = r8
            int r7 = r7 + r0
            goto L4c
        L103:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Unexpected index"
            r10.<init>(r11)
            throw r10
        L10b:
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r6, r5)
            r10.invoke(r11, r12)
            return
        L113:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "params don't add up to total params"
            r10.<init>(r11)
            throw r10
    }
}
