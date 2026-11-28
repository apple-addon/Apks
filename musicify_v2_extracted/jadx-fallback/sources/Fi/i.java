package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4450a;

    public /* synthetic */ i(int r1) {
            r0 = this;
            r0.f4450a = r1
            r0.<init>()
            return
    }

    public static final int b(int r5, B0.c r6) {
            int r0 = r6.f757c
            int r0 = r0 + (-1)
            r1 = 0
        L5:
            if (r1 >= r0) goto L27
            r2 = 2
            int r2 = G3.f.a(r0, r1, r2, r1)
            T[] r3 = r6.f755a
            r4 = r3[r2]
            W.g r4 = (W.C2641g) r4
            int r4 = r4.f24503a
            if (r4 != r5) goto L17
            goto L23
        L17:
            if (r4 >= r5) goto L24
            int r1 = r2 + 1
            r3 = r3[r1]
            W.g r3 = (W.C2641g) r3
            int r3 = r3.f24503a
            if (r5 >= r3) goto L5
        L23:
            return r2
        L24:
            int r0 = r2 + (-1)
            goto L5
        L27:
            return r1
    }

    public static void c(java.lang.Object r2, java.lang.Object r3) {
            if (r2 == 0) goto L2b
            if (r3 == 0) goto L5
            return
        L5:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r0 = r2.length()
            int r0 = r0 + 26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "null value in entry: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = "=null"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            r3.<init>(r2)
            throw r3
        L2b:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r0 = r3.length()
            int r0 = r0 + 24
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "null key in entry: null="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r2.<init>(r3)
            throw r2
    }

    public static void d(int r3, java.lang.String r4) {
            if (r3 < 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r4.length()
            int r1 = r1 + 40
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r4)
            java.lang.String r4 = " cannot be negative but was: "
            r2.append(r4)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final Fi.g e(Fi.g r3, Fi.g r4) {
            java.lang.String r0 = "first"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "second"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L11
            return r4
        L11:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L18
            return r3
        L18:
            Fi.n r0 = new Fi.n
            r1 = 2
            Fi.g[] r1 = new Fi.g[r1]
            r2 = 0
            r1[r2] = r3
            r3 = 1
            r1[r3] = r4
            r0.<init>(r1)
            return r0
    }

    public static boolean f(java.lang.String r6, java.lang.String r7) {
            int r0 = r6.length()
            if (r6 != r7) goto L7
            goto L31
        L7:
            int r1 = r7.length()
            r2 = 0
            if (r0 == r1) goto Lf
            goto L30
        Lf:
            r1 = r2
        L10:
            if (r1 >= r0) goto L31
            char r3 = r6.charAt(r1)
            char r4 = r7.charAt(r1)
            if (r3 != r4) goto L1d
            goto L2d
        L1d:
            r3 = r3 | 32
            int r3 = r3 + (-97)
            char r3 = (char) r3
            r5 = 26
            if (r3 >= r5) goto L30
            r4 = r4 | 32
            int r4 = r4 + (-97)
            char r4 = (char) r4
            if (r3 != r4) goto L30
        L2d:
            int r1 = r1 + 1
            goto L10
        L30:
            return r2
        L31:
            r6 = 1
            return r6
    }

    public static final int g(int r11, java.lang.String r12) {
            androidx.emoji2.text.c r0 = i()
            r1 = 0
            if (r0 == 0) goto L76
            int r2 = r0.c()
            r3 = 0
            r4 = 1
            if (r2 != r4) goto L10
            goto L11
        L10:
            r4 = r3
        L11:
            java.lang.String r2 = "Not initialized yet"
            p133g1.c.g(r2, r4)
            java.lang.String r2 = "charSequence cannot be null"
            p133g1.c.f(r12, r2)
            androidx.emoji2.text.c$a r0 = r0.f30824e
            R2.h r4 = r0.f30829b
            r4.getClass()
            r0 = -1
            if (r11 < 0) goto L2b
            int r2 = r12.length()
            if (r11 < r2) goto L2d
        L2b:
            r5 = r12
            goto L6c
        L2d:
            boolean r2 = r12 instanceof android.text.Spanned
            if (r2 == 0) goto L49
            r2 = r12
            android.text.Spanned r2 = (android.text.Spanned) r2
            int r5 = r11 + 1
            java.lang.Class<R2.i> r6 = R2.i.class
            java.lang.Object[] r5 = r2.getSpans(r11, r5, r6)
            R2.i[] r5 = (R2.i[]) r5
            int r6 = r5.length
            if (r6 <= 0) goto L49
            r3 = r5[r3]
            int r2 = r2.getSpanEnd(r3)
            r5 = r12
            goto L6d
        L49:
            int r2 = r11 + (-16)
            int r6 = java.lang.Math.max(r3, r2)
            int r2 = r12.length()
            int r3 = r11 + 16
            int r7 = java.lang.Math.min(r2, r3)
            R2.h$c r10 = new R2.h$c
            r10.<init>(r11)
            r8 = 2147483647(0x7fffffff, float:NaN)
            r9 = 1
            r5 = r12
            java.lang.Object r12 = r4.c(r5, r6, r7, r8, r9, r10)
            R2.h$c r12 = (R2.h.c) r12
            int r2 = r12.f16449c
            goto L6d
        L6c:
            r2 = r0
        L6d:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            if (r2 != r0) goto L74
            goto L77
        L74:
            r1 = r12
            goto L77
        L76:
            r5 = r12
        L77:
            if (r1 == 0) goto L7e
            int r11 = r1.intValue()
            return r11
        L7e:
            java.text.BreakIterator r12 = java.text.BreakIterator.getCharacterInstance()
            r12.setText(r5)
            int r11 = r12.following(r11)
            return r11
    }

    public static final int h(int r4, java.lang.String r5) {
            androidx.emoji2.text.c r0 = i()
            r1 = 0
            if (r0 == 0) goto L1f
            int r2 = r4 + (-1)
            r3 = 0
            int r2 = java.lang.Math.max(r3, r2)
            int r0 = r0.b(r2, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r2 = r0.intValue()
            r3 = -1
            if (r2 != r3) goto L1e
            goto L1f
        L1e:
            r1 = r0
        L1f:
            if (r1 == 0) goto L26
            int r4 = r1.intValue()
            return r4
        L26:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r5)
            int r4 = r0.preceding(r4)
            return r4
    }

    public static final androidx.emoji2.text.c i() {
            boolean r0 = androidx.emoji2.text.c.d()
            if (r0 == 0) goto L12
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            int r1 = r0.c()
            r2 = 1
            if (r1 != r2) goto L12
            return r0
        L12:
            r0 = 0
            return r0
    }

    public static boolean j(char r1) {
            r0 = 65
            if (r1 < r0) goto La
            r0 = 90
            if (r1 > r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static final void k(android.text.TextPaint r2, float r3) {
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L1e
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lc
            r3 = r0
        Lc:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L13
            r3 = r0
        L13:
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r3 = r3 * r0
            int r3 = java.lang.Math.round(r3)
            r2.setAlpha(r3)
        L1e:
            return
    }

    public static java.lang.String l(java.lang.String r4) {
            int r0 = r4.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L2f
            char r2 = r4.charAt(r1)
            boolean r2 = j(r2)
            if (r2 == 0) goto L2c
            char[] r4 = r4.toCharArray()
        L15:
            if (r1 >= r0) goto L27
            char r2 = r4[r1]
            boolean r3 = j(r2)
            if (r3 == 0) goto L24
            r2 = r2 ^ 32
            char r2 = (char) r2
            r4[r1] = r2
        L24:
            int r1 = r1 + 1
            goto L15
        L27:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            return r4
        L2c:
            int r1 = r1 + 1
            goto L5
        L2f:
            return r4
    }

    public static final p020ai.x m(java.lang.String r8) {
            r0 = 10
            Gj.C1149a.h(r0)
            int r1 = r8.length()
            if (r1 != 0) goto Lc
            goto L50
        Lc:
            r2 = 0
            char r3 = r8.charAt(r2)
            r4 = 48
            int r4 = kotlin.jvm.internal.l.h(r3, r4)
            if (r4 >= 0) goto L21
            r4 = 1
            if (r1 == r4) goto L50
            r5 = 43
            if (r3 == r5) goto L22
            goto L50
        L21:
            r4 = r2
        L22:
            r3 = 119304647(0x71c71c7, float:1.1769572E-34)
            r5 = r3
        L26:
            if (r4 >= r1) goto L56
            char r6 = r8.charAt(r4)
            int r6 = java.lang.Character.digit(r6, r0)
            if (r6 >= 0) goto L33
            goto L50
        L33:
            int r7 = java.lang.Integer.compareUnsigned(r2, r5)
            if (r7 <= 0) goto L47
            if (r5 != r3) goto L50
            r5 = -1
            int r5 = java.lang.Integer.divideUnsigned(r5, r0)
            int r7 = java.lang.Integer.compareUnsigned(r2, r5)
            if (r7 <= 0) goto L47
            goto L50
        L47:
            int r2 = r2 * 10
            int r6 = r6 + r2
            int r2 = java.lang.Integer.compareUnsigned(r6, r2)
            if (r2 >= 0) goto L52
        L50:
            r8 = 0
            return r8
        L52:
            int r4 = r4 + 1
            r2 = r6
            goto L26
        L56:
            ai.x r8 = new ai.x
            r8.<init>(r2)
            return r8
    }

    public static final p020ai.z n(java.lang.String r15) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r15, r0)
            r0 = 10
            Gj.C1149a.h(r0)
            int r1 = r15.length()
            if (r1 != 0) goto L11
            goto L62
        L11:
            r2 = 0
            char r3 = r15.charAt(r2)
            r4 = 48
            int r4 = kotlin.jvm.internal.l.h(r3, r4)
            if (r4 >= 0) goto L26
            r2 = 1
            if (r1 == r2) goto L62
            r4 = 43
            if (r3 == r4) goto L26
            goto L62
        L26:
            long r3 = (long) r0
            r5 = 512409557603043100(0x71c71c71c71c71c, double:2.0539100454284282E-274)
            r7 = 0
            r9 = r5
        L2f:
            if (r2 >= r1) goto L68
            char r11 = r15.charAt(r2)
            int r11 = java.lang.Character.digit(r11, r0)
            if (r11 >= 0) goto L3c
            goto L62
        L3c:
            int r12 = java.lang.Long.compareUnsigned(r7, r9)
            if (r12 <= 0) goto L53
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 != 0) goto L62
            r9 = -1
            long r9 = java.lang.Long.divideUnsigned(r9, r3)
            int r12 = java.lang.Long.compareUnsigned(r7, r9)
            if (r12 <= 0) goto L53
            goto L62
        L53:
            long r7 = r7 * r3
            long r11 = (long) r11
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r13
            long r11 = r11 + r7
            int r7 = java.lang.Long.compareUnsigned(r11, r7)
            if (r7 >= 0) goto L64
        L62:
            r15 = 0
            return r15
        L64:
            int r2 = r2 + 1
            r7 = r11
            goto L2f
        L68:
            ai.z r15 = new ai.z
            r15.<init>(r7)
            return r15
    }

    public static java.lang.String o(java.lang.String r5) {
            int r0 = r5.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L2f
            char r2 = r5.charAt(r1)
            r3 = 97
            if (r2 < r3) goto L2c
            r4 = 122(0x7a, float:1.71E-43)
            if (r2 > r4) goto L2c
            char[] r5 = r5.toCharArray()
        L17:
            if (r1 >= r0) goto L27
            char r2 = r5[r1]
            if (r2 < r3) goto L24
            if (r2 > r4) goto L24
            r2 = r2 ^ 32
            char r2 = (char) r2
            r5[r1] = r2
        L24:
            int r1 = r1 + 1
            goto L17
        L27:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            return r5
        L2c:
            int r1 = r1 + 1
            goto L5
        L2f:
            return r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f4450a
            switch(r2) {
                case 3: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.k()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.H()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
