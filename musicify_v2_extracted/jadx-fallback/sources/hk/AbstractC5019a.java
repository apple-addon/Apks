package hk;

/* JADX INFO: renamed from: hk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5019a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.C f59331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f59332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.StringBuilder f59333d;

    public AbstractC5019a() {
            r5 = this;
            r5.<init>()
            hk.C r0 = new hk.C
            r0.<init>()
            r1 = 8
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.f59265a = r2
            int[] r2 = new int[r1]
            r3 = 0
        L11:
            r4 = -1
            if (r3 >= r1) goto L19
            r2[r3] = r4
            int r3 = r3 + 1
            goto L11
        L19:
            r0.f59266b = r2
            r0.f59267c = r4
            r5.f59331b = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r5.f59333d = r0
            return
    }

    public static /* synthetic */ void r(hk.AbstractC5019a r1, java.lang.String r2, int r3, java.lang.String r4, int r5) {
            r0 = r5 & 2
            if (r0 == 0) goto L6
            int r3 = r1.f59330a
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lc
            java.lang.String r4 = ""
        Lc:
            r1.q(r3, r2, r4)
            r1 = 0
            throw r1
    }

    public static boolean u(char r1) {
            r0 = 44
            if (r1 == r0) goto L12
            r0 = 58
            if (r1 == r0) goto L12
            r0 = 93
            if (r1 == r0) goto L12
            r0 = 125(0x7d, float:1.75E-43)
            if (r1 == r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public java.lang.String A(int r1, int r2) {
            r0 = this;
            java.lang.CharSequence r0 = r0.t()
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final boolean B() {
            r3 = this;
            int r0 = r3.z()
            java.lang.CharSequence r1 = r3.t()
            int r2 = r1.length()
            if (r0 >= r2) goto L21
            r2 = -1
            if (r0 != r2) goto L12
            goto L21
        L12:
            char r0 = r1.charAt(r0)
            r1 = 44
            if (r0 != r1) goto L21
            int r0 = r3.f59330a
            r1 = 1
            int r0 = r0 + r1
            r3.f59330a = r0
            return r1
        L21:
            r3 = 0
            return r3
    }

    public final boolean C(boolean r9) {
            r8 = this;
            int r0 = r8.z()
            int r0 = r8.y(r0)
            java.lang.CharSequence r1 = r8.t()
            int r1 = r1.length()
            int r1 = r1 - r0
            r2 = 0
            r3 = 4
            if (r1 < r3) goto L4c
            r4 = -1
            if (r0 != r4) goto L19
            goto L4c
        L19:
            r4 = r2
        L1a:
            if (r4 >= r3) goto L32
            java.lang.String r5 = "null"
            char r5 = r5.charAt(r4)
            java.lang.CharSequence r6 = r8.t()
            int r7 = r0 + r4
            char r6 = r6.charAt(r7)
            if (r5 == r6) goto L2f
            goto L4c
        L2f:
            int r4 = r4 + 1
            goto L1a
        L32:
            if (r1 <= r3) goto L45
            java.lang.CharSequence r1 = r8.t()
            int r4 = r0 + 4
            char r1 = r1.charAt(r4)
            byte r1 = Re.C1906e.c(r1)
            if (r1 != 0) goto L45
            goto L4c
        L45:
            if (r9 == 0) goto L4a
            int r0 = r0 + r3
            r8.f59330a = r0
        L4a:
            r8 = 1
            return r8
        L4c:
            return r2
    }

    public final void D(char r7) {
            r6 = this;
            int r0 = r6.f59330a
            r1 = 0
            if (r0 <= 0) goto L2c
            r2 = 34
            if (r7 != r2) goto L2c
            int r2 = r0 + (-1)
            r6.f59330a = r2     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = r6.l()     // Catch: java.lang.Throwable -> L28
            r6.f59330a = r0
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 != 0) goto L1c
            goto L2c
        L1c:
            int r7 = r6.f59330a
            int r7 = r7 + (-1)
            java.lang.String r0 = "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value."
            java.lang.String r2 = "Expected string literal but 'null' literal was found"
            r6.q(r7, r2, r0)
            throw r1
        L28:
            r7 = move-exception
            r6.f59330a = r0
            throw r7
        L2c:
            byte r7 = Re.C1906e.c(r7)
            java.lang.String r7 = Re.C1906e.e(r7)
            int r0 = r6.f59330a
            int r2 = r0 + (-1)
            java.lang.CharSequence r3 = r6.t()
            int r3 = r3.length()
            if (r0 == r3) goto L52
            if (r2 >= 0) goto L45
            goto L52
        L45:
            java.lang.CharSequence r0 = r6.t()
            char r0 = r0.charAt(r2)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L54
        L52:
            java.lang.String r0 = "EOF"
        L54:
            java.lang.String r3 = "Expected "
            java.lang.String r4 = ", but had '"
            java.lang.String r5 = "' instead"
            java.lang.String r7 = J3.C1344j.e(r3, r7, r4, r0, r5)
            r0 = 4
            r(r6, r7, r2, r1, r0)
            throw r1
    }

    public final int a(int r4, java.lang.CharSequence r5) {
            r3 = this;
            int r0 = r4 + 4
            int r1 = r5.length()
            if (r0 < r1) goto L27
            r3.f59330a = r4
            r3.o()
            int r4 = r3.f59330a
            int r4 = r4 + 4
            int r0 = r5.length()
            if (r4 >= r0) goto L1e
            int r4 = r3.f59330a
            int r3 = r3.a(r4, r5)
            return r3
        L1e:
            java.lang.String r4 = "Unexpected EOF during unicode escape"
            r5 = 0
            r0 = 0
            r1 = 6
            r(r3, r4, r5, r0, r1)
            throw r0
        L27:
            int r1 = r3.s(r4, r5)
            int r1 = r1 << 12
            int r2 = r4 + 1
            int r2 = r3.s(r2, r5)
            int r2 = r2 << 8
            int r1 = r1 + r2
            int r2 = r4 + 2
            int r2 = r3.s(r2, r5)
            int r2 = r2 << 4
            int r1 = r1 + r2
            int r4 = r4 + 3
            int r4 = r3.s(r4, r5)
            int r4 = r4 + r1
            char r4 = (char) r4
            java.lang.StringBuilder r3 = r3.f59333d
            r3.append(r4)
            return r0
    }

    public void b(int r2, int r3) {
            r1 = this;
            java.lang.StringBuilder r0 = r1.f59333d
            java.lang.CharSequence r1 = r1.t()
            r0.append(r1, r2, r3)
            return
    }

    public abstract boolean c();

    public final void d(int r9, java.lang.String r10) {
            r8 = this;
            java.lang.CharSequence r0 = r8.t()
            int r0 = r0.length()
            int r0 = r0 - r9
            int r1 = r10.length()
            r2 = 6
            r3 = 0
            r4 = 0
            if (r0 < r1) goto L51
            int r0 = r10.length()
            r1 = r3
        L17:
            if (r1 >= r0) goto L49
            char r5 = r10.charAt(r1)
            java.lang.CharSequence r6 = r8.t()
            int r7 = r9 + r1
            char r6 = r6.charAt(r7)
            r6 = r6 | 32
            if (r5 != r6) goto L2e
            int r1 = r1 + 1
            goto L17
        L2e:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Expected valid boolean literal prefix, but had '"
            r9.<init>(r10)
            java.lang.String r10 = r8.l()
            r9.append(r10)
            r10 = 39
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r(r8, r9, r3, r4, r2)
            throw r4
        L49:
            int r10 = r10.length()
            int r10 = r10 + r9
            r8.f59330a = r10
            return
        L51:
            java.lang.String r9 = "Unexpected end of boolean literal"
            r(r8, r9, r3, r4, r2)
            throw r4
    }

    public abstract java.lang.String e();

    public abstract byte f();

    public final byte g(byte r6) {
            r5 = this;
            byte r0 = r5.f()
            if (r0 == r6) goto L3a
            java.lang.String r6 = Re.C1906e.e(r6)
            int r0 = r5.f59330a
            int r1 = r0 + (-1)
            java.lang.CharSequence r2 = r5.t()
            int r2 = r2.length()
            if (r0 == r2) goto L28
            if (r1 >= 0) goto L1b
            goto L28
        L1b:
            java.lang.CharSequence r0 = r5.t()
            char r0 = r0.charAt(r1)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L2a
        L28:
            java.lang.String r0 = "EOF"
        L2a:
            java.lang.String r2 = "Expected "
            java.lang.String r3 = ", but had '"
            java.lang.String r4 = "' instead"
            java.lang.String r6 = J3.C1344j.e(r2, r6, r3, r0, r4)
            r0 = 4
            r2 = 0
            r(r5, r6, r1, r2, r0)
            throw r2
        L3a:
            return r0
    }

    public abstract void h(char r1);

    public final long i() {
            r22 = this;
            r0 = r22
            int r1 = r0.z()
            int r1 = r0.y(r1)
            java.lang.CharSequence r2 = r0.t()
            int r2 = r2.length()
            java.lang.String r3 = "EOF"
            r4 = 6
            r5 = 0
            r6 = 0
            if (r1 >= r2) goto L1d9
            r2 = -1
            if (r1 == r2) goto L1d9
            java.lang.CharSequence r2 = r0.t()
            char r2 = r2.charAt(r1)
            r8 = 34
            if (r2 != r8) goto L3a
            int r1 = r1 + 1
            java.lang.CharSequence r2 = r0.t()
            int r2 = r2.length()
            if (r1 == r2) goto L36
            r2 = 1
            goto L3b
        L36:
            r(r0, r3, r5, r6, r4)
            throw r6
        L3a:
            r2 = r5
        L3b:
            r11 = r1
            r7 = r5
            r12 = r7
            r13 = r12
            r9 = 0
            r14 = 0
            r16 = 0
        L45:
            java.lang.CharSequence r18 = r0.t()
            int r8 = r18.length()
            java.lang.String r4 = "Numeric value overflow"
            if (r11 == r8) goto L12e
            java.lang.CharSequence r8 = r0.t()
            char r8 = r8.charAt(r11)
            r5 = 101(0x65, float:1.42E-43)
            if (r8 == r5) goto L66
            r5 = 69
            if (r8 != r5) goto L62
            goto L66
        L62:
            r19 = r2
            r5 = 0
            goto L8c
        L66:
            if (r12 != 0) goto L62
            if (r11 == r1) goto L73
            int r11 = r11 + 1
            r4 = 6
            r5 = 0
            r7 = 1
            r8 = 34
            r12 = 1
            goto L45
        L73:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected symbol "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r2 = " in numeric literal"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 6
            r5 = 0
            r(r0, r1, r5, r6, r2)
            throw r6
        L8c:
            java.lang.String r2 = "Unexpected symbol '-' in numeric literal"
            r5 = 45
            if (r8 != r5) goto La6
            if (r12 == 0) goto La6
            if (r11 == r1) goto La0
            int r11 = r11 + 1
            r2 = r19
            r4 = 6
            r5 = 0
            r7 = 0
        L9d:
            r8 = 34
            goto L45
        La0:
            r4 = 6
            r5 = 0
            r(r0, r2, r5, r6, r4)
            throw r6
        La6:
            r5 = 43
            if (r8 != r5) goto Lbe
            if (r12 == 0) goto Lbe
            if (r11 == r1) goto Lb6
            int r11 = r11 + 1
            r2 = r19
            r4 = 6
            r5 = 0
            r7 = 1
            goto L9d
        Lb6:
            java.lang.String r1 = "Unexpected symbol '+' in numeric literal"
            r2 = 0
            r5 = 6
            r(r0, r1, r2, r6, r5)
            throw r6
        Lbe:
            r21 = r12
            r12 = 0
            r5 = 45
            if (r8 != r5) goto Ld9
            if (r11 != r1) goto Ld4
            int r11 = r11 + 1
            r5 = r12
            r2 = r19
            r12 = r21
            r4 = 6
            r8 = 34
            r13 = 1
            goto L45
        Ld4:
            r4 = 6
            r(r0, r2, r12, r6, r4)
            throw r6
        Ld9:
            byte r2 = Re.C1906e.c(r8)
            if (r2 != 0) goto L12b
            int r11 = r11 + 1
            int r2 = r8 + (-48)
            if (r2 < 0) goto L111
            r5 = 10
            if (r2 >= r5) goto L111
            if (r21 == 0) goto Lf6
            long r4 = (long) r5
            long r9 = r9 * r4
            long r4 = (long) r2
            long r9 = r9 + r4
            r2 = r19
            r12 = r21
            r4 = 6
            r5 = 0
            goto L9d
        Lf6:
            r20 = r7
            long r6 = (long) r5
            long r14 = r14 * r6
            long r5 = (long) r2
            long r14 = r14 - r5
            int r2 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r2 > 0) goto L10a
            r2 = r19
            r7 = r20
            r12 = r21
            r4 = 6
            r5 = 0
            r6 = 0
            goto L9d
        L10a:
            r2 = 6
            r5 = 0
            r12 = 0
            r(r0, r4, r5, r12, r2)
            throw r12
        L111:
            r12 = r6
            r2 = 6
            r5 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected symbol '"
            r1.<init>(r3)
            r1.append(r8)
            java.lang.String r3 = "' in numeric literal"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r(r0, r1, r5, r12, r2)
            throw r12
        L12b:
            r20 = r7
            goto L133
        L12e:
            r19 = r2
            r21 = r12
            goto L12b
        L133:
            if (r11 == r1) goto L137
            r2 = 1
            goto L138
        L137:
            r2 = 0
        L138:
            if (r1 == r11) goto L141
            if (r13 == 0) goto L146
            int r5 = r11 + (-1)
            if (r1 == r5) goto L141
            goto L146
        L141:
            r2 = 6
            r5 = 0
            r12 = 0
            goto L1d3
        L146:
            if (r19 == 0) goto L169
            if (r2 == 0) goto L162
            java.lang.CharSequence r1 = r0.t()
            char r1 = r1.charAt(r11)
            r2 = 34
            if (r1 != r2) goto L159
            int r11 = r11 + 1
            goto L169
        L159:
            java.lang.String r1 = "Expected closing quotation mark"
            r2 = 6
            r5 = 0
            r12 = 0
            r(r0, r1, r5, r12, r2)
            throw r12
        L162:
            r2 = 6
            r5 = 0
            r12 = 0
            r(r0, r3, r5, r12, r2)
            throw r12
        L169:
            r0.f59330a = r11
            if (r21 == 0) goto L1c1
            double r1 = (double) r14
            r5 = 4621819117588971520(0x4024000000000000, double:10.0)
            if (r20 != 0) goto L179
            double r7 = (double) r9
            double r7 = -r7
            double r5 = java.lang.Math.pow(r5, r7)
            goto L183
        L179:
            r7 = r20
            r3 = 1
            if (r7 != r3) goto L1bb
            double r7 = (double) r9
            double r5 = java.lang.Math.pow(r5, r7)
        L183:
            double r1 = r1 * r5
            r5 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 > 0) goto L1b4
            r5 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 < 0) goto L1b4
            double r5 = java.lang.Math.floor(r1)
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 != 0) goto L19a
            long r14 = (long) r1
            goto L1c1
        L19a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Can't convert "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " to Long"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2 = 6
            r5 = 0
            r12 = 0
            r(r0, r1, r5, r12, r2)
            throw r12
        L1b4:
            r2 = 6
            r5 = 0
            r12 = 0
            r(r0, r4, r5, r12, r2)
            throw r12
        L1bb:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1c1:
            if (r13 == 0) goto L1c4
            return r14
        L1c4:
            r1 = -9223372036854775808
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 == 0) goto L1cc
            long r0 = -r14
            return r0
        L1cc:
            r2 = 6
            r5 = 0
            r12 = 0
            r(r0, r4, r5, r12, r2)
            throw r12
        L1d3:
            java.lang.String r1 = "Expected numeric literal"
            r(r0, r1, r5, r12, r2)
            throw r12
        L1d9:
            r2 = r4
            r12 = r6
            r(r0, r3, r5, r12, r2)
            throw r12
    }

    public final java.lang.String j() {
            r2 = this;
            java.lang.String r0 = r2.f59332c
            if (r0 == 0) goto Lb
            kotlin.jvm.internal.l.d(r0)
            r1 = 0
            r2.f59332c = r1
            return r0
        Lb:
            java.lang.String r2 = r2.e()
            return r2
    }

    public final java.lang.String k(int r10, int r11, java.lang.CharSequence r12) {
            r9 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r12, r0)
            char r0 = r12.charAt(r11)
            r1 = 0
            r2 = r1
        Lb:
            r3 = 34
            r4 = 1
            if (r0 == r3) goto L91
            java.lang.String r3 = "Unexpected EOF"
            r5 = 4
            r6 = 0
            r7 = 92
            r8 = -1
            if (r0 != r7) goto L75
            r9.b(r10, r11)
            int r11 = r11 + 1
            int r10 = r9.y(r11)
            r11 = 6
            if (r10 == r8) goto L6f
            java.lang.CharSequence r0 = r9.t()
            int r2 = r10 + 1
            char r10 = r0.charAt(r10)
            r0 = 117(0x75, float:1.64E-43)
            if (r10 != r0) goto L3c
            java.lang.CharSequence r10 = r9.t()
            int r2 = r9.a(r2, r10)
            goto L4b
        L3c:
            if (r10 >= r0) goto L43
            char[] r0 = hk.C5031m.f59358a
            char r0 = r0[r10]
            goto L44
        L43:
            r0 = r1
        L44:
            if (r0 == 0) goto L58
            java.lang.StringBuilder r10 = r9.f59333d
            r10.append(r0)
        L4b:
            int r10 = r9.y(r2)
            if (r10 == r8) goto L54
        L51:
            r11 = r10
            r2 = r4
            goto L8b
        L54:
            r(r9, r3, r10, r6, r5)
            throw r6
        L58:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid escaped char '"
            r12.<init>(r0)
            r12.append(r10)
            r10 = 39
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r(r9, r10, r1, r6, r11)
            throw r6
        L6f:
            java.lang.String r10 = "Expected escape sequence to continue, got EOF"
            r(r9, r10, r1, r6, r11)
            throw r6
        L75:
            int r11 = r11 + 1
            int r0 = r12.length()
            if (r11 < r0) goto L8b
            r9.b(r10, r11)
            int r10 = r9.y(r11)
            if (r10 == r8) goto L87
            goto L51
        L87:
            r(r9, r3, r10, r6, r5)
            throw r6
        L8b:
            char r0 = r12.charAt(r11)
            goto Lb
        L91:
            if (r2 != 0) goto L98
            java.lang.String r10 = r9.A(r10, r11)
            goto L9c
        L98:
            java.lang.String r10 = r9.n(r10, r11)
        L9c:
            int r11 = r11 + r4
            r9.f59330a = r11
            return r10
    }

    public final java.lang.String l() {
            r6 = this;
            java.lang.String r0 = r6.f59332c
            r1 = 0
            if (r0 == 0) goto Lb
            kotlin.jvm.internal.l.d(r0)
            r6.f59332c = r1
            return r0
        Lb:
            int r0 = r6.z()
            java.lang.CharSequence r2 = r6.t()
            int r2 = r2.length()
            if (r0 >= r2) goto L90
            r2 = -1
            if (r0 == r2) goto L90
            java.lang.CharSequence r3 = r6.t()
            char r3 = r3.charAt(r0)
            byte r3 = Re.C1906e.c(r3)
            r4 = 1
            if (r3 != r4) goto L30
            java.lang.String r6 = r6.j()
            return r6
        L30:
            r5 = 0
            if (r3 != 0) goto L75
            r1 = r5
        L34:
            java.lang.CharSequence r3 = r6.t()
            char r3 = r3.charAt(r0)
            byte r3 = Re.C1906e.c(r3)
            if (r3 != 0) goto L63
            int r0 = r0 + 1
            java.lang.CharSequence r3 = r6.t()
            int r3 = r3.length()
            if (r0 < r3) goto L34
            int r1 = r6.f59330a
            r6.b(r1, r0)
            int r1 = r6.y(r0)
            if (r1 != r2) goto L60
            r6.f59330a = r0
            java.lang.String r6 = r6.n(r5, r5)
            return r6
        L60:
            r0 = r1
            r1 = r4
            goto L34
        L63:
            if (r1 != 0) goto L6c
            int r1 = r6.f59330a
            java.lang.String r1 = r6.A(r1, r0)
            goto L72
        L6c:
            int r1 = r6.f59330a
            java.lang.String r1 = r6.n(r1, r0)
        L72:
            r6.f59330a = r0
            return r1
        L75:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected beginning of the string, but got "
            r2.<init>(r3)
            java.lang.CharSequence r3 = r6.t()
            char r0 = r3.charAt(r0)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            r(r6, r0, r5, r1, r2)
            throw r1
        L90:
            r2 = 4
            java.lang.String r3 = "EOF"
            r(r6, r3, r0, r1, r2)
            throw r1
    }

    public final java.lang.String m() {
            r4 = this;
            java.lang.String r0 = r4.l()
            java.lang.String r1 = "null"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L26
            java.lang.CharSequence r1 = r4.t()
            int r2 = r4.f59330a
            int r2 = r2 + (-1)
            char r1 = r1.charAt(r2)
            r2 = 34
            if (r1 != r2) goto L1d
            goto L26
        L1d:
            java.lang.String r0 = "Unexpected 'null' value instead of string literal"
            r1 = 0
            r2 = 0
            r3 = 6
            r(r4, r0, r1, r2, r3)
            throw r2
        L26:
            return r0
    }

    public final java.lang.String n(int r1, int r2) {
            r0 = this;
            r0.b(r1, r2)
            java.lang.StringBuilder r0 = r0.f59333d
            java.lang.String r1 = r0.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            r0.setLength(r2)
            return r1
    }

    public void o() {
            r0 = this;
            return
    }

    public final void p() {
            r4 = this;
            byte r0 = r4.f()
            r1 = 10
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected EOF after parsing, but had "
            r0.<init>(r1)
            java.lang.CharSequence r1 = r4.t()
            int r2 = r4.f59330a
            int r2 = r2 + (-1)
            char r1 = r1.charAt(r2)
            r0.append(r1)
            java.lang.String r1 = " instead"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 6
            r2 = 0
            r3 = 0
            r(r4, r0, r2, r3, r1)
            throw r3
    }

    public final void q(int r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "hint"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length()
            if (r0 != 0) goto L13
            java.lang.String r4 = ""
            goto L19
        L13:
            java.lang.String r0 = "\n"
            java.lang.String r4 = r0.concat(r4)
        L19:
            java.lang.String r0 = " at path: "
            java.lang.StringBuilder r3 = A.e.e(r3, r0)
            hk.C r0 = r1.f59331b
            java.lang.String r0 = r0.a()
            r3.append(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.CharSequence r1 = r1.t()
            hk.u r1 = O1.q.e(r3, r1, r2)
            throw r1
    }

    public final int s(int r3, java.lang.CharSequence r4) {
            r2 = this;
            char r3 = r4.charAt(r3)
            r4 = 48
            if (r4 > r3) goto Le
            r0 = 58
            if (r3 >= r0) goto Le
            int r3 = r3 - r4
            return r3
        Le:
            r4 = 97
            if (r4 > r3) goto L19
            r4 = 103(0x67, float:1.44E-43)
            if (r3 >= r4) goto L19
            int r3 = r3 + (-87)
            return r3
        L19:
            r4 = 65
            if (r4 > r3) goto L24
            r4 = 71
            if (r3 >= r4) goto L24
            int r3 = r3 + (-55)
            return r3
        L24:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid toHexChar char '"
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = "' in unicode escape"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 6
            r0 = 0
            r1 = 0
            r(r2, r3, r0, r1, r4)
            throw r1
    }

    public abstract java.lang.CharSequence t();

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JsonReader(source='"
            r0.<init>(r1)
            java.lang.CharSequence r1 = r2.t()
            r0.append(r1)
            java.lang.String r1 = "', currentPosition="
            r0.append(r1)
            int r2 = r2.f59330a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }

    public abstract java.lang.String v(java.lang.String r1, boolean r2);

    public byte w() {
            r5 = this;
            java.lang.CharSequence r0 = r5.t()
            int r1 = r5.f59330a
        L6:
            int r1 = r5.y(r1)
            r2 = -1
            r3 = 10
            if (r1 == r2) goto L2b
            char r2 = r0.charAt(r1)
            r4 = 9
            if (r2 == r4) goto L28
            if (r2 == r3) goto L28
            r3 = 13
            if (r2 == r3) goto L28
            r3 = 32
            if (r2 == r3) goto L28
            r5.f59330a = r1
            byte r5 = Re.C1906e.c(r2)
            return r5
        L28:
            int r1 = r1 + 1
            goto L6
        L2b:
            r5.f59330a = r1
            return r3
    }

    public final java.lang.String x(boolean r3) {
            r2 = this;
            byte r0 = r2.w()
            r1 = 1
            if (r3 == 0) goto L11
            if (r0 == r1) goto Lc
            if (r0 == 0) goto Lc
            goto L13
        Lc:
            java.lang.String r3 = r2.l()
            goto L19
        L11:
            if (r0 == r1) goto L15
        L13:
            r2 = 0
            return r2
        L15:
            java.lang.String r3 = r2.j()
        L19:
            r2.f59332c = r3
            return r3
    }

    public abstract int y(int r1);

    public abstract int z();
}
