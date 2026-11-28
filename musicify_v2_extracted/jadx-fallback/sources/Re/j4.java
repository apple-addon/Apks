package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j4 extends Re.Y3 {
    public static java.lang.String A(boolean r1, boolean r2, boolean r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r1 == 0) goto Lc
            java.lang.String r1 = "Dynamic "
            r0.append(r1)
        Lc:
            if (r2 == 0) goto L13
            java.lang.String r1 = "Sequence "
            r0.append(r1)
        L13:
            if (r3 == 0) goto L1a
            java.lang.String r1 = "Session-Scoped "
            r0.append(r1)
        L1a:
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.util.ArrayList B(java.util.BitSet r10) {
            int r0 = r10.length()
            int r0 = r0 + 63
            r1 = 64
            int r0 = r0 / r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r0)
            r3 = 0
            r4 = r3
        L10:
            if (r4 >= r0) goto L37
            r5 = 0
            r7 = r3
        L15:
            if (r7 >= r1) goto L2d
            int r8 = r4 << 6
            int r8 = r8 + r7
            int r9 = r10.length()
            if (r8 >= r9) goto L2d
            boolean r8 = r10.get(r8)
            if (r8 == 0) goto L2a
            r8 = 1
            long r8 = r8 << r7
            long r5 = r5 | r8
        L2a:
            int r7 = r7 + 1
            goto L15
        L2d:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r2.add(r5)
            int r4 = r4 + 1
            goto L10
        L37:
            return r2
    }

    public static java.util.HashMap C(android.os.Bundle r10, boolean r11) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r10.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.get(r2)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L30
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 != 0) goto L30
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L2a
            goto L30
        L2a:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L30:
            if (r11 == 0) goto Ld
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            if (r4 == 0) goto L52
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r4 = r3.length
            r7 = r6
        L3e:
            if (r7 >= r4) goto L80
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L4f
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = C(r8, r6)
            r5.add(r8)
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L73
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r7 = r6
        L5d:
            if (r7 >= r4) goto L80
            java.lang.Object r8 = r3.get(r7)
            int r7 = r7 + 1
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L5d
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = C(r8, r6)
            r5.add(r8)
            goto L5d
        L73:
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L80
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.HashMap r3 = C(r3, r6)
            r5.add(r3)
        L80:
            r0.put(r2, r5)
            goto Ld
        L84:
            return r0
    }

    public static void E(int r0, java.lang.Object r1, java.lang.String r2, java.lang.StringBuilder r3) {
            if (r1 != 0) goto L3
            return
        L3:
            int r0 = r0 + 1
            F(r0, r3)
            r3.append(r2)
            java.lang.String r0 = ": "
            r3.append(r0)
            r3.append(r1)
            r0 = 10
            r3.append(r0)
            return
    }

    public static void F(int r2, java.lang.StringBuilder r3) {
            r0 = 0
        L1:
            if (r0 >= r2) goto Lb
            java.lang.String r1 = "  "
            r3.append(r1)
            int r0 = r0 + 1
            goto L1
        Lb:
            return
    }

    public static void G(android.net.Uri.Builder r0, java.lang.String r1, java.lang.String r2, java.util.Set<java.lang.String> r3) {
            boolean r3 = r3.contains(r1)
            if (r3 != 0) goto L10
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto Ld
            goto L10
        Ld:
            r0.appendQueryParameter(r1, r2)
        L10:
            return
    }

    public static void H(android.net.Uri.Builder r5, java.lang.String[] r6, android.os.Bundle r7, java.util.Set<java.lang.String> r8) {
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.length
            if (r1 >= r2) goto L20
            r2 = r6[r1]
            java.lang.String r3 = ","
            java.lang.String[] r2 = r2.split(r3)
            r3 = r2[r0]
            int r4 = r2.length
            int r4 = r4 + (-1)
            r2 = r2[r4]
            java.lang.String r3 = r7.getString(r3)
            if (r3 == 0) goto L1d
            G(r5, r2, r3, r8)
        L1d:
            int r1 = r1 + 1
            goto L2
        L20:
            return
    }

    public static void I(com.google.android.gms.internal.measurement.J1.a r3, java.lang.String r4, java.lang.Long r5) {
            java.util.List r0 = r3.s()
            r1 = 0
        L5:
            int r2 = r0.size()
            if (r1 >= r2) goto L1f
            java.lang.Object r2 = r0.get(r1)
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2
            java.lang.String r2 = r2.J()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1c
            goto L20
        L1c:
            int r1 = r1 + 1
            goto L5
        L1f:
            r1 = -1
        L20:
            com.google.android.gms.internal.measurement.L1$a r0 = com.google.android.gms.internal.measurement.L1.H()
            r0.n(r4)
            if (r5 == 0) goto L30
            long r4 = r5.longValue()
            r0.m(r4)
        L30:
            if (r1 < 0) goto L43
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r3 = r3.f53885b
            com.google.android.gms.internal.measurement.J1 r3 = (com.google.android.gms.internal.measurement.J1) r3
            com.google.android.gms.internal.measurement.t3 r4 = r0.i()
            com.google.android.gms.internal.measurement.L1 r4 = (com.google.android.gms.internal.measurement.L1) r4
            com.google.android.gms.internal.measurement.J1.y(r3, r1, r4)
            return
        L43:
            r3.m(r0)
            return
    }

    public static void N(java.lang.StringBuilder r1, int r2, java.lang.String r3, com.google.android.gms.internal.measurement.C4638l1 r4) {
            if (r4 != 0) goto L3
            return
        L3:
            F(r2, r1)
            r1.append(r3)
            java.lang.String r3 = " {\n"
            r1.append(r3)
            boolean r3 = r4.z()
            if (r3 == 0) goto L21
            com.google.android.gms.internal.measurement.l1$b r3 = r4.t()
            java.lang.String r3 = r3.name()
            java.lang.String r0 = "comparison_type"
            E(r2, r3, r0, r1)
        L21:
            boolean r3 = r4.B()
            if (r3 == 0) goto L34
            boolean r3 = r4.y()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r0 = "match_as_float"
            E(r2, r3, r0, r1)
        L34:
            boolean r3 = r4.A()
            if (r3 == 0) goto L43
            java.lang.String r3 = "comparison_value"
            java.lang.String r0 = r4.v()
            E(r2, r0, r3, r1)
        L43:
            boolean r3 = r4.D()
            if (r3 == 0) goto L52
            java.lang.String r3 = "min_comparison_value"
            java.lang.String r0 = r4.x()
            E(r2, r0, r3, r1)
        L52:
            boolean r3 = r4.C()
            if (r3 == 0) goto L61
            java.lang.String r3 = "max_comparison_value"
            java.lang.String r4 = r4.w()
            E(r2, r4, r3, r1)
        L61:
            F(r2, r1)
            java.lang.String r2 = "}\n"
            r1.append(r2)
            return
    }

    public static void O(java.lang.StringBuilder r10, java.lang.String r11, com.google.android.gms.internal.measurement.Q1 r12) {
            if (r12 != 0) goto L3
            return
        L3:
            r0 = 3
            F(r0, r10)
            r10.append(r11)
            java.lang.String r11 = " {\n"
            r10.append(r11)
            int r11 = r12.w()
            r1 = 10
            r2 = 4
            java.lang.String r3 = ", "
            r4 = 0
            if (r11 == 0) goto L47
            F(r2, r10)
            java.lang.String r11 = "results: "
            r10.append(r11)
            java.util.List r11 = r12.J()
            java.util.Iterator r11 = r11.iterator()
            r5 = r4
        L2c:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L44
            java.lang.Object r6 = r11.next()
            java.lang.Long r6 = (java.lang.Long) r6
            int r7 = r5 + 1
            if (r5 == 0) goto L3f
            r10.append(r3)
        L3f:
            r10.append(r6)
            r5 = r7
            goto L2c
        L44:
            r10.append(r1)
        L47:
            int r11 = r12.C()
            if (r11 == 0) goto L79
            F(r2, r10)
            java.lang.String r11 = "status: "
            r10.append(r11)
            java.util.List r11 = r12.L()
            java.util.Iterator r11 = r11.iterator()
            r5 = r4
        L5e:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L76
            java.lang.Object r6 = r11.next()
            java.lang.Long r6 = (java.lang.Long) r6
            int r7 = r5 + 1
            if (r5 == 0) goto L71
            r10.append(r3)
        L71:
            r10.append(r6)
            r5 = r7
            goto L5e
        L76:
            r10.append(r1)
        L79:
            int r11 = r12.t()
            java.lang.String r1 = "}\n"
            r5 = 0
            if (r11 == 0) goto Ld6
            F(r2, r10)
            java.lang.String r11 = "dynamic_filter_timestamps: {"
            r10.append(r11)
            com.google.android.gms.internal.measurement.C3 r11 = r12.I()
            java.util.Iterator r11 = r11.iterator()
            r6 = r4
        L93:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto Ld3
            java.lang.Object r7 = r11.next()
            com.google.android.gms.internal.measurement.I1 r7 = (com.google.android.gms.internal.measurement.I1) r7
            int r8 = r6 + 1
            if (r6 == 0) goto La6
            r10.append(r3)
        La6:
            boolean r6 = r7.A()
            if (r6 == 0) goto Lb5
            int r6 = r7.t()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto Lb6
        Lb5:
            r6 = r5
        Lb6:
            r10.append(r6)
            java.lang.String r6 = ":"
            r10.append(r6)
            boolean r6 = r7.z()
            if (r6 == 0) goto Lcd
            long r6 = r7.w()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            goto Lce
        Lcd:
            r6 = r5
        Lce:
            r10.append(r6)
            r6 = r8
            goto L93
        Ld3:
            r10.append(r1)
        Ld6:
            int r11 = r12.z()
            if (r11 == 0) goto L147
            F(r2, r10)
            java.lang.String r11 = "sequence_filter_timestamps: {"
            r10.append(r11)
            com.google.android.gms.internal.measurement.C3 r11 = r12.K()
            java.util.Iterator r11 = r11.iterator()
            r12 = r4
        Led:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L144
            java.lang.Object r2 = r11.next()
            com.google.android.gms.internal.measurement.R1 r2 = (com.google.android.gms.internal.measurement.R1) r2
            int r6 = r12 + 1
            if (r12 == 0) goto L100
            r10.append(r3)
        L100:
            boolean r12 = r2.B()
            if (r12 == 0) goto L10f
            int r12 = r2.x()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L110
        L10f:
            r12 = r5
        L110:
            r10.append(r12)
            java.lang.String r12 = ": ["
            r10.append(r12)
            java.util.List r12 = r2.A()
            java.util.Iterator r12 = r12.iterator()
            r2 = r4
        L121:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto L13d
            java.lang.Object r7 = r12.next()
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            int r9 = r2 + 1
            if (r2 == 0) goto L138
            r10.append(r3)
        L138:
            r10.append(r7)
            r2 = r9
            goto L121
        L13d:
            java.lang.String r12 = "]"
            r10.append(r12)
            r12 = r6
            goto Led
        L144:
            r10.append(r1)
        L147:
            F(r0, r10)
            r10.append(r1)
            return
    }

    public static boolean Q(com.google.android.gms.internal.measurement.InterfaceC4737z3 r4, int r5) {
            int r0 = r4.size()
            int r0 = r0 << 6
            if (r5 >= r0) goto L23
            int r0 = r5 / 64
            java.lang.Object r4 = r4.get(r0)
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            r2 = 1
            int r5 = r5 % 64
            long r4 = r2 << r5
            long r4 = r4 & r0
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 == 0) goto L23
            r4 = 1
            return r4
        L23:
            r4 = 0
            return r4
    }

    public static java.io.Serializable R(com.google.android.gms.internal.measurement.J1 r0, java.lang.String r1) {
            com.google.android.gms.internal.measurement.L1 r0 = x(r0, r1)
            if (r0 == 0) goto L40
            boolean r1 = r0.Q()
            if (r1 == 0) goto L11
            java.lang.String r0 = r0.K()
            return r0
        L11:
            boolean r1 = r0.O()
            if (r1 == 0) goto L20
            long r0 = r0.F()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L20:
            boolean r1 = r0.M()
            if (r1 == 0) goto L2f
            double r0 = r0.t()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
        L2f:
            int r1 = r0.D()
            if (r1 <= 0) goto L40
            java.util.List r0 = r0.L()
            com.google.android.gms.internal.measurement.C3 r0 = (com.google.android.gms.internal.measurement.C3) r0
            android.os.Bundle[] r0 = U(r0)
            return r0
        L40:
            r0 = 0
            return r0
    }

    public static boolean S(java.lang.String r1) {
            if (r1 == 0) goto L14
            java.lang.String r0 = "([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)"
            boolean r0 = r1.matches(r0)
            if (r0 == 0) goto L14
            int r1 = r1.length()
            r0 = 310(0x136, float:4.34E-43)
            if (r1 > r0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public static android.os.Bundle[] U(com.google.android.gms.internal.measurement.C3 r7) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L9:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L70
            java.lang.Object r1 = r7.next()
            com.google.android.gms.internal.measurement.L1 r1 = (com.google.android.gms.internal.measurement.L1) r1
            if (r1 == 0) goto L9
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.util.List r1 = r1.L()
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r1.next()
            com.google.android.gms.internal.measurement.L1 r3 = (com.google.android.gms.internal.measurement.L1) r3
            boolean r4 = r3.Q()
            if (r4 == 0) goto L42
            java.lang.String r4 = r3.J()
            java.lang.String r3 = r3.K()
            r2.putString(r4, r3)
            goto L24
        L42:
            boolean r4 = r3.O()
            if (r4 == 0) goto L54
            java.lang.String r4 = r3.J()
            long r5 = r3.F()
            r2.putLong(r4, r5)
            goto L24
        L54:
            boolean r4 = r3.M()
            if (r4 == 0) goto L24
            java.lang.String r4 = r3.J()
            double r5 = r3.t()
            r2.putDouble(r4, r5)
            goto L24
        L66:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L9
            r0.add(r2)
            goto L9
        L70:
            int r7 = r0.size()
            android.os.Bundle[] r7 = new android.os.Bundle[r7]
            java.lang.Object[] r7 = r0.toArray(r7)
            android.os.Bundle[] r7 = (android.os.Bundle[]) r7
            return r7
    }

    public static int p(com.google.android.gms.internal.measurement.O1.a r2, java.lang.String r3) {
            r0 = 0
        L1:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1
            int r1 = r1.C1()
            if (r0 >= r1) goto L21
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1
            com.google.android.gms.internal.measurement.T1 r1 = r1.j0(r0)
            java.lang.String r1 = r1.H()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L1e
            return r0
        L1e:
            int r0 = r0 + 1
            goto L1
        L21:
            r2 = -1
            return r2
    }

    public static Re.G r(com.google.android.gms.internal.measurement.C4587e r8) {
            java.util.HashMap r0 = r8.f53719c
            r1 = 1
            android.os.Bundle r0 = u(r0, r1)
            java.lang.String r1 = "_o"
            boolean r2 = r0.containsKey(r1)
            if (r2 == 0) goto L1b
            java.lang.Object r1 = r0.get(r1)
            if (r1 == 0) goto L1b
            java.lang.String r1 = r1.toString()
        L19:
            r5 = r1
            goto L1e
        L1b:
            java.lang.String r1 = "app"
            goto L19
        L1e:
            java.lang.String r1 = r8.f53717a
            java.lang.String[] r2 = Re.D1.f17220b
            java.lang.String[] r3 = Re.D1.f17222d
            java.lang.String r1 = P0.o.q(r1, r2, r3)
            if (r1 != 0) goto L2c
            java.lang.String r1 = r8.f53717a
        L2c:
            r3 = r1
            Re.G r2 = new Re.G
            Re.F r4 = new Re.F
            r4.<init>(r0)
            long r6 = r8.f53718b
            r2.<init>(r3, r4, r5, r6)
            return r2
    }

    public static android.os.Bundle t(java.util.List<com.google.android.gms.internal.measurement.L1> r5) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L9:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L51
            java.lang.Object r1 = r5.next()
            com.google.android.gms.internal.measurement.L1 r1 = (com.google.android.gms.internal.measurement.L1) r1
            java.lang.String r2 = r1.J()
            boolean r3 = r1.M()
            if (r3 == 0) goto L27
            double r3 = r1.t()
            r0.putDouble(r2, r3)
            goto L9
        L27:
            boolean r3 = r1.N()
            if (r3 == 0) goto L35
            float r1 = r1.A()
            r0.putFloat(r2, r1)
            goto L9
        L35:
            boolean r3 = r1.Q()
            if (r3 == 0) goto L43
            java.lang.String r1 = r1.K()
            r0.putString(r2, r1)
            goto L9
        L43:
            boolean r3 = r1.O()
            if (r3 == 0) goto L9
            long r3 = r1.F()
            r0.putLong(r2, r3)
            goto L9
        L51:
            return r0
    }

    public static android.os.Bundle u(java.util.Map r9, boolean r10) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.Set r1 = r9.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r9.get(r2)
            if (r3 != 0) goto L24
            r3 = 0
            r0.putString(r2, r3)
            goto Ld
        L24:
            boolean r4 = r3 instanceof java.lang.Long
            if (r4 == 0) goto L32
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r0.putLong(r2, r3)
            goto Ld
        L32:
            boolean r4 = r3 instanceof java.lang.Double
            if (r4 == 0) goto L40
            java.lang.Double r3 = (java.lang.Double) r3
            double r3 = r3.doubleValue()
            r0.putDouble(r2, r3)
            goto Ld
        L40:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L71
            if (r10 == 0) goto Ld
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r3.size()
            r6 = 0
            r7 = r6
        L53:
            if (r7 >= r5) goto L65
            java.lang.Object r8 = r3.get(r7)
            int r7 = r7 + 1
            java.util.Map r8 = (java.util.Map) r8
            android.os.Bundle r8 = u(r8, r6)
            r4.add(r8)
            goto L53
        L65:
            android.os.Parcelable[] r3 = new android.os.Parcelable[r6]
            java.lang.Object[] r3 = r4.toArray(r3)
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            r0.putParcelableArray(r2, r3)
            goto Ld
        L71:
            java.lang.String r3 = r3.toString()
            r0.putString(r2, r3)
            goto Ld
        L79:
            return r0
    }

    public static com.google.android.gms.internal.measurement.L1 x(com.google.android.gms.internal.measurement.J1 r2, java.lang.String r3) {
            com.google.android.gms.internal.measurement.C3 r2 = r2.J()
            java.util.Iterator r2 = r2.iterator()
        L8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r2.next()
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            java.lang.String r1 = r0.J()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L8
            return r0
        L1f:
            r2 = 0
            return r2
    }

    public static com.google.android.gms.internal.measurement.AbstractC4695t3.b y(com.google.android.gms.internal.measurement.AbstractC4695t3.b r2, byte[] r3) throws com.google.android.gms.internal.measurement.B3 {
            com.google.android.gms.internal.measurement.h3 r0 = com.google.android.gms.internal.measurement.C4612h3.f53772b
            if (r0 == 0) goto L5
            goto L19
        L5:
            java.lang.Class<com.google.android.gms.internal.measurement.h3> r0 = com.google.android.gms.internal.measurement.C4612h3.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.h3 r1 = com.google.android.gms.internal.measurement.C4612h3.f53772b     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
        Ld:
            r0 = r1
            goto L19
        Lf:
            r2 = move-exception
            goto L2d
        L11:
            com.google.android.gms.internal.measurement.h3 r1 = com.google.android.gms.internal.measurement.AbstractC4681r3.a()     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.measurement.C4612h3.f53772b = r1     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            goto Ld
        L19:
            if (r0 == 0) goto L23
            r2.getClass()
            int r1 = r3.length
            r2.l(r3, r1, r0)
            return r2
        L23:
            r2.getClass()
            int r0 = r3.length
            com.google.android.gms.internal.measurement.h3 r1 = com.google.android.gms.internal.measurement.C4612h3.f53773c
            r2.l(r3, r0, r1)
            return r2
        L2d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public final java.util.List D(com.google.android.gms.internal.measurement.InterfaceC4737z3 r8, java.util.List r9) {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r8)
            java.util.Iterator r8 = r9.iterator()
        L9:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L64
            java.lang.Object r9 = r8.next()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r1 = r9.intValue()
            if (r1 >= 0) goto L27
            Re.m0 r1 = r7.j()
            java.lang.String r2 = "Ignoring negative bit index to be cleared"
            Re.o0 r1 = r1.f17994j
            r1.a(r9, r2)
            goto L9
        L27:
            int r1 = r9.intValue()
            int r1 = r1 / 64
            int r2 = r0.size()
            if (r1 < r2) goto L47
            Re.m0 r1 = r7.j()
            int r2 = r0.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Re.o0 r1 = r1.f17994j
            java.lang.String r3 = "Ignoring bit index greater than bitSet size"
            r1.c(r3, r9, r2)
            goto L9
        L47:
            java.lang.Object r2 = r0.get(r1)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            int r9 = r9.intValue()
            int r9 = r9 % 64
            r4 = 1
            long r4 = r4 << r9
            long r4 = ~r4
            long r2 = r2 & r4
            java.lang.Long r9 = java.lang.Long.valueOf(r2)
            r0.set(r1, r9)
            goto L9
        L64:
            int r7 = r0.size()
            int r8 = r0.size()
            int r8 = r8 + (-1)
        L6e:
            r6 = r8
            r8 = r7
            r7 = r6
            if (r7 < 0) goto L86
            java.lang.Object r9 = r0.get(r7)
            java.lang.Long r9 = (java.lang.Long) r9
            long r1 = r9.longValue()
            r3 = 0
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 != 0) goto L86
            int r8 = r7 + (-1)
            goto L6e
        L86:
            r7 = 0
            java.util.List r7 = r0.subList(r7, r8)
            return r7
    }

    public final void J(com.google.android.gms.internal.measurement.L1.a r10, java.lang.Object r11) {
            r9 = this;
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r10.f53885b
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            com.google.android.gms.internal.measurement.L1.G(r0)
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r10.f53885b
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            com.google.android.gms.internal.measurement.L1.B(r0)
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r10.f53885b
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            com.google.android.gms.internal.measurement.L1.z(r0)
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r10.f53885b
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            com.google.android.gms.internal.measurement.L1.E(r0)
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L32
            java.lang.String r11 = (java.lang.String) r11
            r10.o(r11)
            return
        L32:
            boolean r0 = r11 instanceof java.lang.Long
            if (r0 == 0) goto L40
            java.lang.Long r11 = (java.lang.Long) r11
            long r0 = r11.longValue()
            r10.m(r0)
            return
        L40:
            boolean r0 = r11 instanceof java.lang.Double
            if (r0 == 0) goto L55
            java.lang.Double r11 = (java.lang.Double) r11
            double r0 = r11.doubleValue()
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r9 = r10.f53885b
            com.google.android.gms.internal.measurement.L1 r9 = (com.google.android.gms.internal.measurement.L1) r9
            com.google.android.gms.internal.measurement.L1.u(r9, r0)
            return
        L55:
            boolean r0 = r11 instanceof android.os.Bundle[]
            if (r0 == 0) goto Le9
            android.os.Bundle[] r11 = (android.os.Bundle[]) r11
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r0 = r11.length
            r1 = 0
        L62:
            if (r1 >= r0) goto Lde
            r2 = r11[r1]
            if (r2 == 0) goto Ldb
            com.google.android.gms.internal.measurement.L1$a r3 = com.google.android.gms.internal.measurement.L1.H()
            java.util.Set r4 = r2.keySet()
            java.util.Iterator r4 = r4.iterator()
        L74:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lc8
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            com.google.android.gms.internal.measurement.L1$a r6 = com.google.android.gms.internal.measurement.L1.H()
            r6.n(r5)
            java.lang.Object r5 = r2.get(r5)
            boolean r7 = r5 instanceof java.lang.Long
            if (r7 == 0) goto L99
            java.lang.Long r5 = (java.lang.Long) r5
            long r7 = r5.longValue()
            r6.m(r7)
            goto Lb7
        L99:
            boolean r7 = r5 instanceof java.lang.String
            if (r7 == 0) goto La3
            java.lang.String r5 = (java.lang.String) r5
            r6.o(r5)
            goto Lb7
        La3:
            boolean r7 = r5 instanceof java.lang.Double
            if (r7 == 0) goto L74
            java.lang.Double r5 = (java.lang.Double) r5
            double r7 = r5.doubleValue()
            r6.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r6.f53885b
            com.google.android.gms.internal.measurement.L1 r5 = (com.google.android.gms.internal.measurement.L1) r5
            com.google.android.gms.internal.measurement.L1.u(r5, r7)
        Lb7:
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r5 = r3.f53885b
            com.google.android.gms.internal.measurement.L1 r5 = (com.google.android.gms.internal.measurement.L1) r5
            com.google.android.gms.internal.measurement.t3 r6 = r6.i()
            com.google.android.gms.internal.measurement.L1 r6 = (com.google.android.gms.internal.measurement.L1) r6
            com.google.android.gms.internal.measurement.L1.w(r5, r6)
            goto L74
        Lc8:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r3.f53885b
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2
            int r2 = r2.D()
            if (r2 <= 0) goto Ldb
            com.google.android.gms.internal.measurement.t3 r2 = r3.i()
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2
            r9.add(r2)
        Ldb:
            int r1 = r1 + 1
            goto L62
        Lde:
            r10.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r10.f53885b
            com.google.android.gms.internal.measurement.L1 r10 = (com.google.android.gms.internal.measurement.L1) r10
            com.google.android.gms.internal.measurement.L1.y(r10, r9)
            return
        Le9:
            Re.m0 r9 = r9.j()
            java.lang.String r10 = "Ignoring invalid (type) event param value"
            Re.o0 r9 = r9.f17991f
            r9.a(r11, r10)
            return
    }

    public final void K(com.google.android.gms.internal.measurement.T1.a r3, java.lang.Object r4) {
            r2 = this;
            p283ne.C5538m.h(r4)
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r3.f53885b
            com.google.android.gms.internal.measurement.T1 r0 = (com.google.android.gms.internal.measurement.T1) r0
            com.google.android.gms.internal.measurement.T1.D(r0)
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r3.f53885b
            com.google.android.gms.internal.measurement.T1 r0 = (com.google.android.gms.internal.measurement.T1) r0
            com.google.android.gms.internal.measurement.T1.z(r0)
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r3.f53885b
            com.google.android.gms.internal.measurement.T1 r0 = (com.google.android.gms.internal.measurement.T1) r0
            com.google.android.gms.internal.measurement.T1.x(r0)
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L32
            java.lang.String r4 = (java.lang.String) r4
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r3.f53885b
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            com.google.android.gms.internal.measurement.T1.B(r2, r4)
            return
        L32:
            boolean r0 = r4 instanceof java.lang.Long
            if (r0 == 0) goto L47
            java.lang.Long r4 = (java.lang.Long) r4
            long r0 = r4.longValue()
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r3.f53885b
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            com.google.android.gms.internal.measurement.T1.v(r2, r0)
            return
        L47:
            boolean r0 = r4 instanceof java.lang.Double
            if (r0 == 0) goto L5c
            java.lang.Double r4 = (java.lang.Double) r4
            double r0 = r4.doubleValue()
            r3.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r2 = r3.f53885b
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            com.google.android.gms.internal.measurement.T1.u(r2, r0)
            return
        L5c:
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Ignoring invalid (type) user attribute value"
            Re.o0 r2 = r2.f17991f
            r2.a(r4, r3)
            return
    }

    public final void L(java.lang.StringBuilder r5, int r6, com.google.android.gms.internal.measurement.C4631k1 r7) {
            r4 = this;
            if (r7 != 0) goto L3
            return
        L3:
            F(r6, r5)
            java.lang.String r0 = "filter {\n"
            r5.append(r0)
            boolean r0 = r7.A()
            if (r0 == 0) goto L1e
            boolean r0 = r7.z()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "complement"
            E(r6, r0, r1, r5)
        L1e:
            boolean r0 = r7.C()
            if (r0 == 0) goto L35
            Re.R0 r4 = r4.f18141a
            Re.f0 r4 = r4.f17603y
            java.lang.String r0 = r7.y()
            java.lang.String r4 = r4.f(r0)
            java.lang.String r0 = "param_name"
            E(r6, r4, r0, r5)
        L35:
            boolean r4 = r7.D()
            java.lang.String r0 = "}\n"
            if (r4 == 0) goto Lc2
            int r4 = r6 + 1
            com.google.android.gms.internal.measurement.n1 r1 = r7.x()
            if (r1 == 0) goto Lc2
            F(r4, r5)
            java.lang.String r2 = "string_filter"
            r5.append(r2)
            java.lang.String r2 = " {\n"
            r5.append(r2)
            boolean r2 = r1.B()
            if (r2 == 0) goto L65
            com.google.android.gms.internal.measurement.n1$b r2 = r1.u()
            java.lang.String r2 = r2.name()
            java.lang.String r3 = "match_type"
            E(r4, r2, r3, r5)
        L65:
            boolean r2 = r1.A()
            if (r2 == 0) goto L74
            java.lang.String r2 = "expression"
            java.lang.String r3 = r1.w()
            E(r4, r3, r2, r5)
        L74:
            boolean r2 = r1.z()
            if (r2 == 0) goto L87
            boolean r2 = r1.y()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r3 = "case_sensitive"
            E(r4, r2, r3, r5)
        L87:
            int r2 = r1.t()
            if (r2 <= 0) goto Lbc
            int r2 = r6 + 2
            F(r2, r5)
            java.lang.String r2 = "expression_list {\n"
            r5.append(r2)
            java.util.List r1 = r1.x()
            java.util.Iterator r1 = r1.iterator()
        L9f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lb9
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r6 + 3
            F(r3, r5)
            r5.append(r2)
            java.lang.String r2 = "\n"
            r5.append(r2)
            goto L9f
        Lb9:
            r5.append(r0)
        Lbc:
            F(r4, r5)
            r5.append(r0)
        Lc2:
            boolean r4 = r7.B()
            if (r4 == 0) goto Ld3
            int r4 = r6 + 1
            java.lang.String r1 = "number_filter"
            com.google.android.gms.internal.measurement.l1 r7 = r7.w()
            N(r5, r4, r1, r7)
        Ld3:
            F(r6, r5)
            r5.append(r0)
            return
    }

    public final void M(java.lang.StringBuilder r6, int r7, com.google.android.gms.internal.measurement.C3 r8) {
            r5 = this;
            if (r8 != 0) goto L4
            goto L8c
        L4:
            int r7 = r7 + 1
            java.util.Iterator r8 = r8.iterator()
        La:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r8.next()
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            if (r0 == 0) goto La
            F(r7, r6)
            java.lang.String r1 = "param {\n"
            r6.append(r1)
            boolean r1 = r0.P()
            r2 = 0
            if (r1 == 0) goto L34
            Re.R0 r1 = r5.f18141a
            Re.f0 r1 = r1.f17603y
            java.lang.String r3 = r0.J()
            java.lang.String r1 = r1.f(r3)
            goto L35
        L34:
            r1 = r2
        L35:
            java.lang.String r3 = "name"
            E(r7, r1, r3, r6)
            boolean r1 = r0.Q()
            if (r1 == 0) goto L45
            java.lang.String r1 = r0.K()
            goto L46
        L45:
            r1 = r2
        L46:
            java.lang.String r3 = "string_value"
            E(r7, r1, r3, r6)
            boolean r1 = r0.O()
            if (r1 == 0) goto L5a
            long r3 = r0.F()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            goto L5b
        L5a:
            r1 = r2
        L5b:
            java.lang.String r3 = "int_value"
            E(r7, r1, r3, r6)
            boolean r1 = r0.M()
            if (r1 == 0) goto L6e
            double r1 = r0.t()
            java.lang.Double r2 = java.lang.Double.valueOf(r1)
        L6e:
            java.lang.String r1 = "double_value"
            E(r7, r2, r1, r6)
            int r1 = r0.D()
            if (r1 <= 0) goto L82
            java.util.List r0 = r0.L()
            com.google.android.gms.internal.measurement.C3 r0 = (com.google.android.gms.internal.measurement.C3) r0
            r5.M(r6, r7, r0)
        L82:
            F(r7, r6)
            java.lang.String r0 = "}\n"
            r6.append(r0)
            goto La
        L8c:
            return
    }

    public final boolean P(long r4, long r6) {
            r3 = this;
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L21
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L21
            Re.R0 r3 = r3.f18141a
            se.a r3 = r3.f17572H
            r3.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r4
            long r3 = java.lang.Math.abs(r0)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 <= 0) goto L1f
            goto L21
        L1f:
            r3 = 0
            return r3
        L21:
            r3 = 1
            return r3
    }

    public final byte[] T(byte[] r3) throws java.io.IOException {
            r2 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L18
            r0.<init>()     // Catch: java.io.IOException -> L18
            java.util.zip.GZIPOutputStream r1 = new java.util.zip.GZIPOutputStream     // Catch: java.io.IOException -> L18
            r1.<init>(r0)     // Catch: java.io.IOException -> L18
            r1.write(r3)     // Catch: java.io.IOException -> L18
            r1.close()     // Catch: java.io.IOException -> L18
            r0.close()     // Catch: java.io.IOException -> L18
            byte[] r2 = r0.toByteArray()     // Catch: java.io.IOException -> L18
            return r2
        L18:
            r3 = move-exception
            Re.m0 r2 = r2.j()
            java.lang.String r0 = "Failed to gzip content"
            Re.o0 r2 = r2.f17991f
            r2.a(r3, r0)
            throw r3
    }

    public final byte[] V(byte[] r6) throws java.io.IOException {
            r5 = this;
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> L1e
            r0.<init>(r6)     // Catch: java.io.IOException -> L1e
            java.util.zip.GZIPInputStream r6 = new java.util.zip.GZIPInputStream     // Catch: java.io.IOException -> L1e
            r6.<init>(r0)     // Catch: java.io.IOException -> L1e
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L1e
            r1.<init>()     // Catch: java.io.IOException -> L1e
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.io.IOException -> L1e
        L13:
            int r3 = r6.read(r2)     // Catch: java.io.IOException -> L1e
            if (r3 <= 0) goto L20
            r4 = 0
            r1.write(r2, r4, r3)     // Catch: java.io.IOException -> L1e
            goto L13
        L1e:
            r6 = move-exception
            goto L2b
        L20:
            r6.close()     // Catch: java.io.IOException -> L1e
            r0.close()     // Catch: java.io.IOException -> L1e
            byte[] r5 = r1.toByteArray()     // Catch: java.io.IOException -> L1e
            return r5
        L2b:
            Re.m0 r5 = r5.j()
            java.lang.String r0 = "Failed to ungzip content"
            Re.o0 r5 = r5.f17991f
            r5.a(r6, r0)
            throw r6
    }

    public final java.util.ArrayList W() {
            r7 = this;
            Re.c4 r0 = r7.f17645b
            Re.R0 r0 = r0.f17778x
            android.content.Context r0 = r0.f17583a
            java.util.List<Re.S<?>> r1 = Re.I.f17348a
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "com.google.android.gms.measurement"
            android.net.Uri r1 = com.google.android.gms.internal.measurement.D2.a(r1)
            Re.K r2 = new Re.K
            r2.<init>()
            com.google.android.gms.internal.measurement.q2 r0 = com.google.android.gms.internal.measurement.C4674q2.a(r0, r1, r2)
            if (r0 != 0) goto L20
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L24
        L20:
            java.util.Map r0 = r0.b()
        L24:
            r1 = 0
            if (r0 == 0) goto La4
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L2f
            goto La4
        L2f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            Re.S<java.lang.Integer> r3 = Re.I.f17358d0
            java.lang.Object r3 = r3.a(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L48:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L9c
            java.lang.Object r4 = r0.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "measurement.id."
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L48
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.NumberFormatException -> L8f
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L8f
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L8f
            if (r4 == 0) goto L48
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L8f
            r2.add(r4)     // Catch: java.lang.NumberFormatException -> L8f
            int r4 = r2.size()     // Catch: java.lang.NumberFormatException -> L8f
            if (r4 < r3) goto L48
            Re.m0 r4 = r7.j()     // Catch: java.lang.NumberFormatException -> L8f
            Re.o0 r4 = r4.f17994j     // Catch: java.lang.NumberFormatException -> L8f
            java.lang.String r5 = "Too many experiment IDs. Number of IDs"
            int r6 = r2.size()     // Catch: java.lang.NumberFormatException -> L8f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.NumberFormatException -> L8f
            r4.a(r6, r5)     // Catch: java.lang.NumberFormatException -> L8f
            goto L9c
        L8f:
            r4 = move-exception
            Re.m0 r5 = r7.j()
            java.lang.String r6 = "Experiment ID NumberFormatException"
            Re.o0 r5 = r5.f17994j
            r5.a(r4, r6)
            goto L48
        L9c:
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto La3
            goto La4
        La3:
            return r2
        La4:
            return r1
    }

    @Override // Re.Y3
    public final boolean o() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final long q(byte[] r2) {
            r1 = this;
            p283ne.C5538m.h(r2)
            Re.o4 r0 = r1.e()
            r0.g()
            java.security.MessageDigest r0 = Re.o4.u0()
            if (r0 != 0) goto L1e
            Re.m0 r1 = r1.j()
            java.lang.String r2 = "Failed to get MD5"
            Re.o0 r1 = r1.f17991f
            r1.b(r2)
            r1 = 0
            return r1
        L1e:
            byte[] r1 = r0.digest(r2)
            long r1 = Re.o4.q(r1)
            return r1
    }

    @android.annotation.TargetApi(30)
    public final Re.O3 s(java.lang.String r17, com.google.android.gms.internal.measurement.O1.a r18, com.google.android.gms.internal.measurement.J1.a r19, java.lang.String r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.R0 r3 = r0.f18141a
            Re.j r4 = r3.f17595g
            Re.S<java.lang.Boolean> r5 = Re.I.f17337U0
            boolean r4 = r4.r(r1, r5)
            r5 = 0
            if (r4 != 0) goto L17
            return r5
        L17:
            se.a r4 = r3.f17572H
            r4.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            Re.S<java.lang.String> r4 = Re.I.f17399s0
            Re.j r3 = r3.f17595g
            java.lang.String r4 = r3.p(r1, r4)
            java.lang.String r8 = ","
            java.lang.String[] r4 = r4.split(r8)
            java.util.HashSet r8 = new java.util.HashSet
            int r9 = r4.length
            r8.<init>(r9)
            int r9 = r4.length
            r10 = 0
            r11 = r10
        L37:
            if (r11 >= r9) goto L5b
            r12 = r4[r11]
            java.util.Objects.requireNonNull(r12)
            boolean r13 = r8.add(r12)
            if (r13 == 0) goto L47
            int r11 = r11 + 1
            goto L37
        L47:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "duplicate element: "
            r1.<init>(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L5b:
            java.util.Set r4 = java.util.Collections.unmodifiableSet(r8)
            Re.c4 r8 = r0.f17645b
            Re.b4 r8 = r8.f17775k
            Re.G0 r9 = r8.l()
            java.lang.String r9 = r9.D(r1)
            android.net.Uri$Builder r11 = new android.net.Uri$Builder
            r11.<init>()
            Re.R0 r8 = r8.f18141a
            Re.j r12 = r8.f17595g
            Re.S<java.lang.String> r13 = Re.I.f17381l0
            java.lang.String r12 = r12.p(r1, r13)
            r11.scheme(r12)
            boolean r12 = android.text.TextUtils.isEmpty(r9)
            Re.j r8 = r8.f17595g
            java.lang.String r13 = "."
            if (r12 != 0) goto La3
            Re.S<java.lang.String> r12 = Re.I.f17384m0
            java.lang.String r12 = r8.p(r1, r12)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r9)
            r14.append(r13)
            r14.append(r12)
            java.lang.String r9 = r14.toString()
            r11.authority(r9)
            goto Lac
        La3:
            Re.S<java.lang.String> r9 = Re.I.f17384m0
            java.lang.String r9 = r8.p(r1, r9)
            r11.authority(r9)
        Lac:
            Re.S<java.lang.String> r9 = Re.I.f17387n0
            java.lang.String r8 = r8.p(r1, r9)
            r11.path(r8)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r8 = (com.google.android.gms.internal.measurement.O1) r8
            java.lang.String r8 = r8.T()
            java.lang.String r9 = "gmp_app_id"
            G(r11, r9, r8, r4)
            java.lang.String r8 = "gmp_version"
            java.lang.String r9 = "118003"
            G(r11, r8, r9, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r8 = (com.google.android.gms.internal.measurement.O1) r8
            java.lang.String r8 = r8.K()
            Re.S<java.lang.Boolean> r9 = Re.I.f17343X0
            boolean r12 = r3.r(r1, r9)
            if (r12 == 0) goto Le5
            Re.G0 r12 = r0.l()
            boolean r12 = r12.E(r1)
            if (r12 == 0) goto Le5
            java.lang.String r8 = ""
        Le5:
            java.lang.String r12 = "app_instance_id"
            G(r11, r12, r8, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r8 = (com.google.android.gms.internal.measurement.O1) r8
            java.lang.String r8 = r8.X()
            java.lang.String r12 = "rdid"
            G(r11, r12, r8, r4)
            java.lang.String r8 = "bundle_id"
            java.lang.String r12 = r2.f0()
            G(r11, r8, r12, r4)
            java.lang.String r8 = r19.r()
            java.lang.String[] r12 = Re.D1.f17222d
            java.lang.String[] r14 = Re.D1.f17220b
            java.lang.String r12 = P0.o.q(r8, r12, r14)
            boolean r14 = android.text.TextUtils.isEmpty(r12)
            if (r14 != 0) goto L113
            r8 = r12
        L113:
            java.lang.String r12 = "app_event_name"
            G(r11, r12, r8, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r8 = (com.google.android.gms.internal.measurement.O1) r8
            int r8 = r8.i0()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r12 = "app_version"
            G(r11, r12, r8, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r8 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r8 = (com.google.android.gms.internal.measurement.O1) r8
            java.lang.String r8 = r8.V()
            boolean r9 = r3.r(r1, r9)
            if (r9 == 0) goto L152
            Re.G0 r0 = r0.l()
            boolean r0 = r0.F(r1)
            if (r0 == 0) goto L152
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L152
            int r0 = r8.indexOf(r13)
            r9 = -1
            if (r0 == r9) goto L152
            java.lang.String r8 = r8.substring(r10, r0)
        L152:
            java.lang.String r0 = "os_version"
            G(r11, r0, r8, r4)
            long r8 = r19.q()
            java.lang.String r0 = java.lang.String.valueOf(r8)
            java.lang.String r8 = "timestamp"
            G(r11, r8, r0, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            boolean r0 = r0.f0()
            java.lang.String r8 = "1"
            if (r0 == 0) goto L175
            java.lang.String r0 = "lat"
            G(r11, r0, r8, r4)
        L175:
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            int r0 = r0.t()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r9 = "privacy_sandbox_version"
            G(r11, r9, r0, r4)
            java.lang.String r0 = "trigger_uri_source"
            G(r11, r0, r8, r4)
            java.lang.String r0 = "trigger_uri_timestamp"
            java.lang.String r9 = java.lang.String.valueOf(r6)
            G(r11, r0, r9, r4)
            java.lang.String r0 = "request_uuid"
            r9 = r20
            G(r11, r0, r9, r4)
            java.util.List r0 = r19.s()
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.util.Iterator r0 = r0.iterator()
        L1a8:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L1fc
            java.lang.Object r10 = r0.next()
            com.google.android.gms.internal.measurement.L1 r10 = (com.google.android.gms.internal.measurement.L1) r10
            java.lang.String r12 = r10.J()
            boolean r13 = r10.M()
            if (r13 == 0) goto L1ca
            double r13 = r10.t()
            java.lang.String r10 = java.lang.String.valueOf(r13)
            r9.putString(r12, r10)
            goto L1a8
        L1ca:
            boolean r13 = r10.N()
            if (r13 == 0) goto L1dc
            float r10 = r10.A()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r9.putString(r12, r10)
            goto L1a8
        L1dc:
            boolean r13 = r10.Q()
            if (r13 == 0) goto L1ea
            java.lang.String r10 = r10.K()
            r9.putString(r12, r10)
            goto L1a8
        L1ea:
            boolean r13 = r10.O()
            if (r13 == 0) goto L1a8
            long r13 = r10.F()
            java.lang.String r10 = java.lang.String.valueOf(r13)
            r9.putString(r12, r10)
            goto L1a8
        L1fc:
            Re.S<java.lang.String> r0 = Re.I.f17397r0
            java.lang.String r0 = r3.p(r1, r0)
            java.lang.String r10 = "\\|"
            java.lang.String[] r0 = r0.split(r10)
            H(r11, r0, r9, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.C3 r0 = r0.c0()
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.util.Iterator r0 = r0.iterator()
        L220:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L274
            java.lang.Object r12 = r0.next()
            com.google.android.gms.internal.measurement.T1 r12 = (com.google.android.gms.internal.measurement.T1) r12
            java.lang.String r13 = r12.H()
            boolean r14 = r12.J()
            if (r14 == 0) goto L242
            double r14 = r12.t()
            java.lang.String r12 = java.lang.String.valueOf(r14)
            r9.putString(r13, r12)
            goto L220
        L242:
            boolean r14 = r12.K()
            if (r14 == 0) goto L254
            float r12 = r12.y()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r9.putString(r13, r12)
            goto L220
        L254:
            boolean r14 = r12.N()
            if (r14 == 0) goto L262
            java.lang.String r12 = r12.I()
            r9.putString(r13, r12)
            goto L220
        L262:
            boolean r14 = r12.L()
            if (r14 == 0) goto L220
            long r14 = r12.C()
            java.lang.String r12 = java.lang.String.valueOf(r14)
            r9.putString(r13, r12)
            goto L220
        L274:
            Re.S<java.lang.String> r0 = Re.I.f17395q0
            java.lang.String r0 = r3.p(r1, r0)
            java.lang.String[] r0 = r0.split(r10)
            H(r11, r0, r9, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            boolean r0 = r0.e0()
            if (r0 == 0) goto L28c
            goto L28e
        L28c:
            java.lang.String r8 = "0"
        L28e:
            java.lang.String r0 = "dma"
            G(r11, r0, r8, r4)
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.lang.String r0 = r0.P()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2ae
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            java.lang.String r0 = r0.P()
            java.lang.String r1 = "dma_cps"
            G(r11, r1, r0, r4)
        L2ae:
            Re.S<java.lang.Boolean> r0 = Re.I.f17347Z0
            boolean r0 = r3.r(r5, r0)
            if (r0 == 0) goto L366
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            boolean r0 = r0.h0()
            if (r0 == 0) goto L366
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r0 = r2.f53885b
            com.google.android.gms.internal.measurement.O1 r0 = (com.google.android.gms.internal.measurement.O1) r0
            com.google.android.gms.internal.measurement.E1 r0 = r0.n2()
            java.lang.String r1 = r0.O()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2db
            java.lang.String r1 = "dl_gclid"
            java.lang.String r2 = r0.O()
            G(r11, r1, r2, r4)
        L2db:
            java.lang.String r1 = r0.N()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2ee
            java.lang.String r1 = "dl_gbraid"
            java.lang.String r2 = r0.N()
            G(r11, r1, r2, r4)
        L2ee:
            java.lang.String r1 = r0.K()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L301
            java.lang.String r1 = "dl_gs"
            java.lang.String r2 = r0.K()
            G(r11, r1, r2, r4)
        L301:
            long r1 = r0.t()
            r8 = 0
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 <= 0) goto L318
            long r1 = r0.t()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "dl_ss_ts"
            G(r11, r2, r1, r4)
        L318:
            java.lang.String r1 = r0.R()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L32b
            java.lang.String r1 = "mr_gclid"
            java.lang.String r2 = r0.R()
            G(r11, r1, r2, r4)
        L32b:
            java.lang.String r1 = r0.Q()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L33e
            java.lang.String r1 = "mr_gbraid"
            java.lang.String r2 = r0.Q()
            G(r11, r1, r2, r4)
        L33e:
            java.lang.String r1 = r0.P()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L351
            java.lang.String r1 = "mr_gs"
            java.lang.String r2 = r0.P()
            G(r11, r1, r2, r4)
        L351:
            long r1 = r0.x()
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 <= 0) goto L366
            long r0 = r0.x()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "mr_click_ts"
            G(r11, r1, r0, r4)
        L366:
            Re.O3 r0 = new Re.O3
            android.net.Uri r1 = r11.build()
            java.lang.String r1 = r1.toString()
            r2 = 1
            r0.<init>(r2, r6, r1)
            return r0
    }

    public final <T extends android.os.Parcelable> T v(byte[] r5, android.os.Parcelable.Creator<T> r6) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            android.os.Parcel r1 = android.os.Parcel.obtain()
            int r2 = r5.length     // Catch: java.lang.Throwable -> L1a oe.b.a -> L1c
            r3 = 0
            r1.unmarshall(r5, r3, r2)     // Catch: java.lang.Throwable -> L1a oe.b.a -> L1c
            r1.setDataPosition(r3)     // Catch: java.lang.Throwable -> L1a oe.b.a -> L1c
            java.lang.Object r5 = r6.createFromParcel(r1)     // Catch: java.lang.Throwable -> L1a oe.b.a -> L1c
            android.os.Parcelable r5 = (android.os.Parcelable) r5     // Catch: java.lang.Throwable -> L1a oe.b.a -> L1c
            r1.recycle()
            return r5
        L1a:
            r4 = move-exception
            goto L2b
        L1c:
            Re.m0 r4 = r4.j()     // Catch: java.lang.Throwable -> L1a
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = "Failed to load parcelable from buffer"
            r4.b(r5)     // Catch: java.lang.Throwable -> L1a
            r1.recycle()
            return r0
        L2b:
            r1.recycle()
            throw r4
    }

    public final com.google.android.gms.internal.measurement.J1 w(Re.D r6) {
            r5 = this;
            com.google.android.gms.internal.measurement.J1$a r0 = com.google.android.gms.internal.measurement.J1.G()
            r0.k()
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r1 = r0.f53885b
            com.google.android.gms.internal.measurement.J1 r1 = (com.google.android.gms.internal.measurement.J1) r1
            long r2 = r6.f17216e
            com.google.android.gms.internal.measurement.J1.w(r2, r1)
            Re.F r1 = r6.f17217f
            r1.getClass()
            android.os.Bundle r1 = r1.f17241a
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        L1f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            com.google.android.gms.internal.measurement.L1$a r4 = com.google.android.gms.internal.measurement.L1.H()
            r4.n(r3)
            java.lang.Object r3 = r1.get(r3)
            p283ne.C5538m.h(r3)
            r5.J(r4, r3)
            r0.m(r4)
            goto L1f
        L40:
            java.lang.String r5 = r6.f17214c
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L63
            java.lang.String r6 = "_o"
            java.lang.Object r1 = r1.get(r6)
            if (r1 != 0) goto L63
            com.google.android.gms.internal.measurement.L1$a r1 = com.google.android.gms.internal.measurement.L1.H()
            r1.n(r6)
            r1.o(r5)
            com.google.android.gms.internal.measurement.t3 r5 = r1.i()
            com.google.android.gms.internal.measurement.L1 r5 = (com.google.android.gms.internal.measurement.L1) r5
            r0.n(r5)
        L63:
            com.google.android.gms.internal.measurement.t3 r5 = r0.i()
            com.google.android.gms.internal.measurement.J1 r5 = (com.google.android.gms.internal.measurement.J1) r5
            return r5
    }

    public final java.lang.String z(com.google.android.gms.internal.measurement.N1 r14) {
            r13 = this;
            if (r14 != 0) goto L5
            java.lang.String r13 = ""
            return r13
        L5:
            java.lang.String r0 = "\nbatch {\n"
            java.lang.StringBuilder r0 = G3.f.c(r0)
            boolean r1 = r14.I()
            r2 = 0
            if (r1 == 0) goto L1b
            java.lang.String r1 = "upload_subdomain"
            java.lang.String r3 = r14.F()
            E(r2, r3, r1, r0)
        L1b:
            boolean r1 = r14.H()
            if (r1 == 0) goto L2a
            java.lang.String r1 = "sgtm_join_id"
            java.lang.String r3 = r14.E()
            E(r2, r3, r1, r0)
        L2a:
            java.util.List r14 = r14.G()
            java.util.Iterator r14 = r14.iterator()
        L32:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L578
            java.lang.Object r1 = r14.next()
            com.google.android.gms.internal.measurement.O1 r1 = (com.google.android.gms.internal.measurement.O1) r1
            if (r1 == 0) goto L32
            r2 = 1
            F(r2, r0)
            java.lang.String r3 = "bundle {\n"
            r0.append(r3)
            boolean r3 = r1.I0()
            if (r3 == 0) goto L5c
            int r3 = r1.n1()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "protocol_version"
            E(r2, r3, r4, r0)
        L5c:
            com.google.android.gms.internal.measurement.F5 r3 = com.google.android.gms.internal.measurement.F5.f53437b
            r3.get()
            Re.R0 r3 = r13.f18141a
            Re.j r4 = r3.f17595g
            java.lang.String r5 = r1.J()
            Re.S<java.lang.Boolean> r6 = Re.I.f17317K0
            boolean r4 = r4.r(r5, r6)
            if (r4 == 0) goto L80
            boolean r4 = r1.L0()
            if (r4 == 0) goto L80
            java.lang.String r4 = "session_stitching_token"
            java.lang.String r5 = r1.Y()
            E(r2, r5, r4, r0)
        L80:
            java.lang.String r4 = "platform"
            java.lang.String r5 = r1.W()
            E(r2, r5, r4, r0)
            boolean r4 = r1.D0()
            if (r4 == 0) goto L9c
            long r4 = r1.a2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "gmp_version"
            E(r2, r4, r5, r0)
        L9c:
            boolean r4 = r1.Y0()
            if (r4 == 0) goto Laf
            long r4 = r1.m2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "uploading_gmp_version"
            E(r2, r4, r5, r0)
        Laf:
            boolean r4 = r1.B0()
            if (r4 == 0) goto Lc2
            long r4 = r1.T1()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "dynamite_version"
            E(r2, r4, r5, r0)
        Lc2:
            boolean r4 = r1.u0()
            if (r4 == 0) goto Ld5
            long r4 = r1.L1()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "config_version"
            E(r2, r4, r5, r0)
        Ld5:
            java.lang.String r4 = "gmp_app_id"
            java.lang.String r5 = r1.T()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "admob_app_id"
            java.lang.String r5 = r1.I()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "app_id"
            java.lang.String r5 = r1.J()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "app_version"
            java.lang.String r5 = r1.M()
            E(r2, r5, r4, r0)
            boolean r4 = r1.q0()
            if (r4 == 0) goto L10c
            int r4 = r1.i0()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "app_version_major"
            E(r2, r4, r5, r0)
        L10c:
            java.lang.String r4 = "firebase_instance_id"
            java.lang.String r5 = r1.S()
            E(r2, r5, r4, r0)
            boolean r4 = r1.z0()
            if (r4 == 0) goto L128
            long r4 = r1.P1()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "dev_cert_hash"
            E(r2, r4, r5, r0)
        L128:
            java.lang.String r4 = "app_store"
            java.lang.String r5 = r1.L()
            E(r2, r5, r4, r0)
            boolean r4 = r1.X0()
            if (r4 == 0) goto L144
            long r4 = r1.k2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "upload_timestamp_millis"
            E(r2, r4, r5, r0)
        L144:
            boolean r4 = r1.N0()
            if (r4 == 0) goto L157
            long r4 = r1.g2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "start_timestamp_millis"
            E(r2, r4, r5, r0)
        L157:
            boolean r4 = r1.C0()
            if (r4 == 0) goto L16a
            long r4 = r1.X1()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "end_timestamp_millis"
            E(r2, r4, r5, r0)
        L16a:
            boolean r4 = r1.H0()
            if (r4 == 0) goto L17d
            long r4 = r1.e2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "previous_bundle_start_timestamp_millis"
            E(r2, r4, r5, r0)
        L17d:
            boolean r4 = r1.G0()
            if (r4 == 0) goto L190
            long r4 = r1.c2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "previous_bundle_end_timestamp_millis"
            E(r2, r4, r5, r0)
        L190:
            java.lang.String r4 = "app_instance_id"
            java.lang.String r5 = r1.K()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "resettable_device_id"
            java.lang.String r5 = r1.X()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "ds_id"
            java.lang.String r5 = r1.R()
            E(r2, r5, r4, r0)
            boolean r4 = r1.F0()
            if (r4 == 0) goto L1be
            boolean r4 = r1.f0()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r5 = "limited_ad_tracking"
            E(r2, r4, r5, r0)
        L1be:
            java.lang.String r4 = "os_version"
            java.lang.String r5 = r1.V()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "device_model"
            java.lang.String r5 = r1.Q()
            E(r2, r5, r4, r0)
            java.lang.String r4 = "user_default_language"
            java.lang.String r5 = r1.Z()
            E(r2, r5, r4, r0)
            boolean r4 = r1.P0()
            if (r4 == 0) goto L1ec
            int r4 = r1.x1()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "time_zone_offset_minutes"
            E(r2, r4, r5, r0)
        L1ec:
            boolean r4 = r1.t0()
            if (r4 == 0) goto L1ff
            int r4 = r1.Q0()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "bundle_sequential_index"
            E(r2, r4, r5, r0)
        L1ff:
            boolean r4 = r1.y0()
            if (r4 == 0) goto L212
            int r4 = r1.b1()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "delivery_index"
            E(r2, r4, r5, r0)
        L212:
            boolean r4 = r1.K0()
            if (r4 == 0) goto L225
            boolean r4 = r1.g0()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r5 = "service_upload"
            E(r2, r4, r5, r0)
        L225:
            java.lang.String r4 = "health_monitor"
            java.lang.String r5 = r1.U()
            E(r2, r5, r4, r0)
            boolean r4 = r1.J0()
            if (r4 == 0) goto L241
            int r4 = r1.s1()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "retry_counter"
            E(r2, r4, r5, r0)
        L241:
            boolean r4 = r1.w0()
            if (r4 == 0) goto L250
            java.lang.String r4 = "consent_signals"
            java.lang.String r5 = r1.O()
            E(r2, r5, r4, r0)
        L250:
            boolean r4 = r1.E0()
            if (r4 == 0) goto L263
            boolean r4 = r1.e0()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r5 = "is_dma_region"
            E(r2, r4, r5, r0)
        L263:
            boolean r4 = r1.x0()
            if (r4 == 0) goto L272
            java.lang.String r4 = "core_platform_services"
            java.lang.String r5 = r1.P()
            E(r2, r5, r4, r0)
        L272:
            boolean r4 = r1.v0()
            if (r4 == 0) goto L281
            java.lang.String r4 = "consent_diagnostics"
            java.lang.String r5 = r1.N()
            E(r2, r5, r4, r0)
        L281:
            boolean r4 = r1.O0()
            if (r4 == 0) goto L294
            long r4 = r1.i2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "target_os_version"
            E(r2, r4, r5, r0)
        L294:
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.j r4 = r3.f17595g
            java.lang.String r5 = r1.J()
            Re.S<java.lang.Boolean> r6 = Re.I.f17337U0
            boolean r4 = r4.r(r5, r6)
            java.lang.String r5 = "}\n"
            r6 = 2
            if (r4 == 0) goto L32a
            int r4 = r1.t()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r7 = "ad_services_version"
            E(r2, r4, r7, r0)
            boolean r4 = r1.r0()
            if (r4 == 0) goto L32a
            com.google.android.gms.internal.measurement.G1 r4 = r1.o2()
            if (r4 == 0) goto L32a
            F(r6, r0)
            java.lang.String r7 = "attribution_eligibility_status {\n"
            r0.append(r7)
            boolean r7 = r4.E()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "eligible"
            E(r6, r7, r8, r0)
            boolean r7 = r4.H()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "no_access_adservices_attribution_permission"
            E(r6, r7, r8, r0)
            boolean r7 = r4.I()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "pre_r"
            E(r6, r7, r8, r0)
            boolean r7 = r4.J()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "r_extensions_too_old"
            E(r6, r7, r8, r0)
            boolean r7 = r4.C()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "adservices_extension_too_old"
            E(r6, r7, r8, r0)
            boolean r7 = r4.A()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "ad_storage_not_allowed"
            E(r6, r7, r8, r0)
            boolean r4 = r4.G()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r7 = "measurement_manager_disabled"
            E(r6, r4, r7, r0)
            F(r6, r0)
            r0.append(r5)
        L32a:
            boolean r4 = r1.h0()
            if (r4 == 0) goto L3c2
            com.google.android.gms.internal.measurement.E1 r4 = r1.n2()
            F(r6, r0)
            java.lang.String r7 = "ad_campaign_info {\n"
            r0.append(r7)
            boolean r7 = r4.U()
            if (r7 == 0) goto L34b
            java.lang.String r7 = "deep_link_gclid"
            java.lang.String r8 = r4.O()
            E(r6, r8, r7, r0)
        L34b:
            boolean r7 = r4.T()
            if (r7 == 0) goto L35a
            java.lang.String r7 = "deep_link_gbraid"
            java.lang.String r8 = r4.N()
            E(r6, r8, r7, r0)
        L35a:
            boolean r7 = r4.S()
            if (r7 == 0) goto L369
            java.lang.String r7 = "deep_link_gad_source"
            java.lang.String r8 = r4.K()
            E(r6, r8, r7, r0)
        L369:
            boolean r7 = r4.V()
            if (r7 == 0) goto L37c
            long r7 = r4.t()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.String r8 = "deep_link_session_millis"
            E(r6, r7, r8, r0)
        L37c:
            boolean r7 = r4.Z()
            if (r7 == 0) goto L38b
            java.lang.String r7 = "market_referrer_gclid"
            java.lang.String r8 = r4.R()
            E(r6, r8, r7, r0)
        L38b:
            boolean r7 = r4.Y()
            if (r7 == 0) goto L39a
            java.lang.String r7 = "market_referrer_gbraid"
            java.lang.String r8 = r4.Q()
            E(r6, r8, r7, r0)
        L39a:
            boolean r7 = r4.X()
            if (r7 == 0) goto L3a9
            java.lang.String r7 = "market_referrer_gad_source"
            java.lang.String r8 = r4.P()
            E(r6, r8, r7, r0)
        L3a9:
            boolean r7 = r4.W()
            if (r7 == 0) goto L3bc
            long r7 = r4.x()
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "market_referrer_click_millis"
            E(r6, r4, r7, r0)
        L3bc:
            F(r6, r0)
            r0.append(r5)
        L3c2:
            boolean r4 = r1.s0()
            if (r4 == 0) goto L3d5
            long r7 = r1.H1()
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "batching_timestamp_millis"
            E(r2, r4, r7, r0)
        L3d5:
            boolean r4 = r1.M0()
            if (r4 == 0) goto L414
            com.google.android.gms.internal.measurement.S1 r4 = r1.r2()
            F(r6, r0)
            java.lang.String r7 = "sgtm_diagnostics {\n"
            r0.append(r7)
            com.google.android.gms.internal.measurement.S1$d r7 = r4.z()
            java.lang.String r7 = r7.name()
            java.lang.String r8 = "upload_type"
            E(r6, r7, r8, r0)
            com.google.android.gms.internal.measurement.S1$b r7 = r4.x()
            java.lang.String r7 = r7.name()
            java.lang.String r8 = "client_upload_eligibility"
            E(r6, r7, r8, r0)
            com.google.android.gms.internal.measurement.S1$c r4 = r4.y()
            java.lang.String r4 = r4.name()
            java.lang.String r7 = "service_upload_eligibility"
            E(r6, r4, r7, r0)
            F(r6, r0)
            r0.append(r5)
        L414:
            com.google.android.gms.internal.measurement.C3 r4 = r1.c0()
            java.lang.String r7 = "name"
            if (r4 == 0) goto L491
            java.util.Iterator r4 = r4.iterator()
        L420:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L491
            java.lang.Object r8 = r4.next()
            com.google.android.gms.internal.measurement.T1 r8 = (com.google.android.gms.internal.measurement.T1) r8
            if (r8 == 0) goto L420
            F(r6, r0)
            java.lang.String r9 = "user_property {\n"
            r0.append(r9)
            boolean r9 = r8.M()
            r10 = 0
            if (r9 == 0) goto L446
            long r11 = r8.E()
            java.lang.Long r9 = java.lang.Long.valueOf(r11)
            goto L447
        L446:
            r9 = r10
        L447:
            java.lang.String r11 = "set_timestamp_millis"
            E(r6, r9, r11, r0)
            Re.f0 r9 = r3.f17603y
            java.lang.String r11 = r8.H()
            java.lang.String r9 = r9.g(r11)
            E(r6, r9, r7, r0)
            java.lang.String r9 = "string_value"
            java.lang.String r11 = r8.I()
            E(r6, r11, r9, r0)
            boolean r9 = r8.L()
            if (r9 == 0) goto L471
            long r11 = r8.C()
            java.lang.Long r9 = java.lang.Long.valueOf(r11)
            goto L472
        L471:
            r9 = r10
        L472:
            java.lang.String r11 = "int_value"
            E(r6, r9, r11, r0)
            boolean r9 = r8.J()
            if (r9 == 0) goto L485
            double r8 = r8.t()
            java.lang.Double r10 = java.lang.Double.valueOf(r8)
        L485:
            java.lang.String r8 = "double_value"
            E(r6, r10, r8, r0)
            F(r6, r0)
            r0.append(r5)
            goto L420
        L491:
            com.google.android.gms.internal.measurement.C3 r4 = r1.a0()
            if (r4 == 0) goto L4f6
            java.util.Iterator r4 = r4.iterator()
        L49b:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L4f6
            java.lang.Object r8 = r4.next()
            com.google.android.gms.internal.measurement.H1 r8 = (com.google.android.gms.internal.measurement.H1) r8
            if (r8 == 0) goto L49b
            F(r6, r0)
            java.lang.String r9 = "audience_membership {\n"
            r0.append(r9)
            boolean r9 = r8.D()
            if (r9 == 0) goto L4c4
            int r9 = r8.t()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r10 = "audience_id"
            E(r6, r9, r10, r0)
        L4c4:
            boolean r9 = r8.E()
            if (r9 == 0) goto L4d7
            boolean r9 = r8.C()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            java.lang.String r10 = "new_audience"
            E(r6, r9, r10, r0)
        L4d7:
            java.lang.String r9 = "current_data"
            com.google.android.gms.internal.measurement.Q1 r10 = r8.A()
            O(r0, r9, r10)
            boolean r9 = r8.F()
            if (r9 == 0) goto L4ef
            java.lang.String r9 = "previous_data"
            com.google.android.gms.internal.measurement.Q1 r8 = r8.B()
            O(r0, r9, r8)
        L4ef:
            F(r6, r0)
            r0.append(r5)
            goto L49b
        L4f6:
            com.google.android.gms.internal.measurement.C3 r1 = r1.b0()
            if (r1 == 0) goto L570
            java.util.Iterator r1 = r1.iterator()
        L500:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L570
            java.lang.Object r4 = r1.next()
            com.google.android.gms.internal.measurement.J1 r4 = (com.google.android.gms.internal.measurement.J1) r4
            if (r4 == 0) goto L500
            F(r6, r0)
            java.lang.String r8 = "event {\n"
            r0.append(r8)
            Re.f0 r8 = r3.f17603y
            java.lang.String r9 = r4.I()
            java.lang.String r8 = r8.c(r9)
            E(r6, r8, r7, r0)
            boolean r8 = r4.M()
            if (r8 == 0) goto L536
            long r8 = r4.F()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r9 = "timestamp_millis"
            E(r6, r8, r9, r0)
        L536:
            boolean r8 = r4.L()
            if (r8 == 0) goto L549
            long r8 = r4.E()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r9 = "previous_timestamp_millis"
            E(r6, r8, r9, r0)
        L549:
            boolean r8 = r4.K()
            if (r8 == 0) goto L55c
            int r8 = r4.t()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r9 = "count"
            E(r6, r8, r9, r0)
        L55c:
            int r8 = r4.C()
            if (r8 == 0) goto L569
            com.google.android.gms.internal.measurement.C3 r4 = r4.J()
            r13.M(r0, r6, r4)
        L569:
            F(r6, r0)
            r0.append(r5)
            goto L500
        L570:
            F(r2, r0)
            r0.append(r5)
            goto L32
        L578:
            java.lang.String r13 = "} // End-of-batch\n"
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            return r13
    }
}
