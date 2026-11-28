package p507z1;

/* JADX INFO: renamed from: z1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7014b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H1.d f86337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A1.D f86340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.CharSequence f86341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f86342f;

    /* JADX INFO: renamed from: z1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86343a = null;

        static {
                K1.g[] r0 = K1.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                K1.g r1 = K1.g.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                K1.g r1 = K1.g.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                p507z1.C7014b.a.f86343a = r0
                return
        }
    }

    public C7014b(H1.d r22, int r23, int r24, long r25) {
            r21 = this;
            r0 = r21
            r10 = r22
            r4 = r23
            r11 = r24
            r13 = 2
            r15 = 1
            r0.<init>()
            r0.f86337a = r10
            r0.f86338b = r4
            r1 = r25
            r0.f86339c = r1
            int r3 = O1.a.i(r1)
            if (r3 != 0) goto L22
            int r3 = O1.a.j(r1)
            if (r3 != 0) goto L22
            goto L27
        L22:
            java.lang.String r3 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            F1.a.a(r3)
        L27:
            if (r4 < r15) goto L2a
            goto L2f
        L2a:
            java.lang.String r3 = "maxLines should be greater than 0"
            F1.a.a(r3)
        L2f:
            if (r11 != r13) goto L33
            r3 = r15
            goto L34
        L33:
            r3 = 0
        L34:
            z1.X r5 = r10.f5976b
            java.lang.CharSequence r6 = r10.f5982h
            r16 = 0
            r7 = 5
            r8 = 4
            if (r3 == 0) goto La2
            z1.L r3 = r5.f86331a
            long r12 = r3.f86288h
            r19 = r15
            r18 = 0
            long r14 = O1.q.k(r18)
            boolean r3 = O1.p.a(r12, r14)
            if (r3 != 0) goto La0
            z1.L r3 = r5.f86331a
            long r12 = r3.f86288h
            long r14 = O1.p.f14409c
            boolean r3 = O1.p.a(r12, r14)
            if (r3 != 0) goto La0
            z1.y r3 = r5.f86332b
            int r3 = r3.f86420a
            if (r3 != 0) goto L63
            goto La0
        L63:
            if (r3 != r7) goto L66
            goto La0
        L66:
            if (r3 != r8) goto L69
            goto La0
        L69:
            int r3 = r6.length()
            if (r3 != 0) goto L70
            goto La0
        L70:
            boolean r3 = r6 instanceof android.text.Spannable
            if (r3 == 0) goto L78
            r3 = r6
            android.text.Spannable r3 = (android.text.Spannable) r3
            goto L7a
        L78:
            r3 = r16
        L7a:
            if (r3 != 0) goto L81
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r6)
        L81:
            r6 = r3
            java.lang.Class<C1.c> r3 = C1.c.class
            boolean r3 = com.apple.android.music.library3.librarypin.p.j(r6, r3)
            if (r3 != 0) goto La0
            C1.c r3 = new C1.c
            r3.<init>()
            int r9 = r6.length()
            int r9 = r9 + (-1)
            int r12 = r6.length()
            int r12 = r12 + (-1)
            r13 = 33
            r6.setSpan(r3, r9, r12, r13)
        La0:
            r9 = r6
            goto La7
        La2:
            r19 = r15
            r18 = 0
            goto La0
        La7:
            r0.f86341e = r9
            z1.y r3 = r5.f86332b
            int r6 = r3.f86420a
            r12 = r19
            if (r6 != r12) goto Lb3
            r1 = 3
            goto Lc7
        Lb3:
            r12 = 2
            if (r6 != r12) goto Lb8
            r1 = r8
            goto Lc7
        Lb8:
            r12 = 3
            if (r6 != r12) goto Lbd
            r1 = 2
            goto Lc7
        Lbd:
            if (r6 != r7) goto Lc0
            goto Lc5
        Lc0:
            r12 = 6
            if (r6 != r12) goto Lc5
            r1 = 1
            goto Lc7
        Lc5:
            r1 = r18
        Lc7:
            if (r6 != r8) goto Lcb
            r2 = 1
            goto Lcd
        Lcb:
            r2 = r18
        Lcd:
            int r6 = r3.f86427h
            r12 = 32
            r13 = 2
            if (r6 != r13) goto Lde
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 > r12) goto Ldb
            r6 = r5
            r5 = r13
            goto Le1
        Ldb:
            r6 = r5
            r5 = r8
            goto Le1
        Lde:
            r6 = r5
            r5 = r18
        Le1:
            int r3 = r3.f86426g
            r14 = r3 & 255(0xff, float:3.57E-43)
            r15 = 1
            if (r14 != r15) goto Le9
            goto Lf4
        Le9:
            if (r14 != r13) goto Lee
            r13 = r6
            r6 = 1
            goto Lf7
        Lee:
            r13 = 3
            if (r14 != r13) goto Lf4
            r13 = r6
            r6 = 2
            goto Lf7
        Lf4:
            r13 = r6
            r6 = r18
        Lf7:
            int r14 = r3 >> 8
            r14 = r14 & 255(0xff, float:3.57E-43)
            r15 = 1
            if (r14 != r15) goto Lff
            goto L10d
        Lff:
            r15 = 2
            if (r14 != r15) goto L104
            r14 = 1
            goto L10f
        L104:
            r15 = 3
            if (r14 != r15) goto L109
            r14 = 2
            goto L10f
        L109:
            if (r14 != r8) goto L10d
            r14 = 3
            goto L10f
        L10d:
            r14 = r18
        L10f:
            int r3 = r3 >> 16
            r3 = r3 & 255(0xff, float:3.57E-43)
            r15 = 1
            if (r3 != r15) goto L118
            r15 = 2
            goto L11d
        L118:
            r15 = 2
            if (r3 != r15) goto L11d
            r3 = 1
            goto L11f
        L11d:
            r3 = r18
        L11f:
            if (r11 != r15) goto L131
            android.text.TextUtils$TruncateAt r15 = android.text.TextUtils.TruncateAt.END
        L123:
            r20 = r8
            r8 = r3
            r3 = r15
            r15 = r20
            r20 = r14
            r14 = r7
            r7 = r20
            r20 = r12
            goto L144
        L131:
            if (r11 != r7) goto L136
            android.text.TextUtils$TruncateAt r15 = android.text.TextUtils.TruncateAt.MIDDLE
            goto L123
        L136:
            if (r11 != r8) goto L13b
            android.text.TextUtils$TruncateAt r15 = android.text.TextUtils.TruncateAt.START
            goto L123
        L13b:
            r15 = r14
            r14 = r7
            r7 = r15
            r15 = r8
            r20 = r12
            r8 = r3
            r3 = r16
        L144:
            A1.D r12 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 35
            if (r0 >= r4) goto L159
            H1.g r0 = r10.f5981g
            float r0 = r0.getLetterSpacing()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L15f
        L159:
            r15 = 2
            r0 = r21
            r4 = r23
            goto L19d
        L15f:
            if (r11 != r15) goto L162
            goto L164
        L162:
            if (r11 != r14) goto L159
        L164:
            android.text.Layout r0 = r12.f124f
            r4 = r18
            int r10 = r0.getEllipsisCount(r4)
            if (r10 <= 0) goto L159
            int r10 = r0.getEllipsisStart(r4)
            int r0 = r0.getEllipsisCount(r4)
            int r0 = r0 + r10
            java.lang.CharSequence r10 = r9.subSequence(r4, r10)
            int r12 = r9.length()
            java.lang.CharSequence r0 = r9.subSequence(r0, r12)
            r12 = 3
            java.lang.CharSequence[] r9 = new java.lang.CharSequence[r12]
            r9[r4] = r10
            java.lang.String r4 = "…"
            r19 = 1
            r9[r19] = r4
            r15 = 2
            r9[r15] = r0
            java.lang.CharSequence r9 = android.text.TextUtils.concat(r9)
            r0 = r21
            r4 = r23
            A1.D r12 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L19d:
            if (r11 != r15) goto L1d6
            int r9 = r12.a()
            int r10 = O1.a.g(r25)
            if (r9 <= r10) goto L1d6
            r15 = 1
            if (r4 <= r15) goto L1d6
            int r4 = O1.a.g(r25)
            r9 = 0
        L1b1:
            int r10 = r12.f125g
            if (r9 >= r10) goto L1c2
            float r10 = r12.e(r9)
            float r11 = (float) r4
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L1c0
            r10 = r9
            goto L1c2
        L1c0:
            int r9 = r9 + r15
            goto L1b1
        L1c2:
            if (r10 < 0) goto L1d3
            int r4 = r0.f86338b
            if (r10 == r4) goto L1d3
            if (r10 >= r15) goto L1cc
            r4 = 1
            goto L1cd
        L1cc:
            r4 = r10
        L1cd:
            java.lang.CharSequence r9 = r0.f86341e
            A1.D r12 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L1d3:
            r0.f86340d = r12
            goto L1d8
        L1d6:
            r0.f86340d = r12
        L1d8:
            H1.d r1 = r0.f86337a
            z1.L r2 = r13.f86331a
            K1.k r3 = r2.f86281a
            V0.v r3 = r3.d()
            float r4 = r0.i()
            float r5 = r0.d()
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r6 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            long r6 = r6 << r20
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r8
            long r4 = r4 | r6
            K1.k r2 = r2.f86281a
            float r2 = r2.getAlpha()
            H1.g r1 = r1.f5981g
            r1.c(r3, r4, r2)
            A1.D r1 = r0.f86340d
            android.text.Layout r2 = r1.f124f
            java.lang.CharSequence r2 = r2.getText()
            boolean r2 = r2 instanceof android.text.Spanned
            if (r2 != 0) goto L217
        L214:
            r1 = r16
            goto L24d
        L217:
            android.text.Layout r1 = r1.f124f
            java.lang.CharSequence r2 = r1.getText()
            java.lang.String r3 = "null cannot be cast to non-null type android.text.Spanned"
            kotlin.jvm.internal.l.e(r2, r3)
            android.text.Spanned r2 = (android.text.Spanned) r2
            int r4 = r2.length()
            r5 = -1
            java.lang.Class<J1.d> r6 = J1.d.class
            int r4 = r2.nextSpanTransition(r5, r4, r6)
            int r2 = r2.length()
            if (r4 == r2) goto L214
            java.lang.CharSequence r2 = r1.getText()
            kotlin.jvm.internal.l.e(r2, r3)
            android.text.Spanned r2 = (android.text.Spanned) r2
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            r4 = 0
            java.lang.Object[] r1 = r2.getSpans(r4, r1, r6)
            J1.d[] r1 = (J1.d[]) r1
        L24d:
            if (r1 == 0) goto L27a
            int r2 = r1.length
            r4 = 0
        L251:
            if (r4 >= r2) goto L27a
            r3 = r1[r4]
            float r5 = r0.i()
            float r6 = r0.d()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r10 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r10 = r10 << r20
            long r5 = r5 & r8
            long r5 = r5 | r10
            z0.C0 r3 = r3.f7860c
            U0.f r7 = new U0.f
            r7.<init>(r5)
            r3.setValue(r7)
            r19 = 1
            int r4 = r4 + 1
            goto L251
        L27a:
            java.lang.CharSequence r1 = r0.f86341e
            boolean r2 = r1 instanceof android.text.Spanned
            if (r2 != 0) goto L284
            bi.x r1 = p042bi.x.f36258a
            goto L3b3
        L284:
            r2 = r1
            android.text.Spanned r2 = (android.text.Spanned) r2
            int r1 = r1.length()
            java.lang.Class<C1.i> r3 = C1.i.class
            r4 = 0
            java.lang.Object[] r1 = r2.getSpans(r4, r1, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = r1.length
            r3.<init>(r5)
            int r5 = r1.length
            r6 = r4
        L29a:
            if (r6 >= r5) goto L3b2
            r7 = r1[r6]
            C1.i r7 = (C1.i) r7
            int r8 = r2.getSpanStart(r7)
            int r9 = r2.getSpanEnd(r7)
            A1.D r10 = r0.f86340d
            android.text.Layout r10 = r10.f124f
            int r10 = r10.getLineForOffset(r8)
            int r11 = r0.f86338b
            if (r10 < r11) goto L2b6
            r11 = 1
            goto L2b7
        L2b6:
            r11 = r4
        L2b7:
            A1.D r12 = r0.f86340d
            android.text.Layout r12 = r12.f124f
            int r12 = r12.getEllipsisCount(r10)
            if (r12 <= 0) goto L2d6
            A1.D r12 = r0.f86340d
            android.text.Layout r12 = r12.f124f
            int r12 = r12.getLineStart(r10)
            A1.D r13 = r0.f86340d
            android.text.Layout r13 = r13.f124f
            int r13 = r13.getEllipsisStart(r10)
            int r13 = r13 + r12
            if (r9 <= r13) goto L2d6
            r12 = 1
            goto L2d7
        L2d6:
            r12 = r4
        L2d7:
            A1.D r13 = r0.f86340d
            int r13 = r13.f(r10)
            if (r9 <= r13) goto L2e1
            r9 = 1
            goto L2e2
        L2e1:
            r9 = r4
        L2e2:
            if (r12 != 0) goto L2e8
            if (r9 != 0) goto L2e8
            if (r11 == 0) goto L2eb
        L2e8:
            r15 = 2
            goto L3a7
        L2eb:
            K1.g r9 = r0.b(r8)
            int[] r11 = p507z1.C7014b.a.f86343a
            int r9 = r9.ordinal()
            r9 = r11[r9]
            java.lang.String r11 = "PlaceholderSpan is not laid out yet."
            r15 = 1
            if (r9 == r15) goto L315
            r12 = 2
            if (r9 != r12) goto L30f
            float r8 = r0.e(r8, r15)
            boolean r9 = r7.l
            if (r9 != 0) goto L30a
            F1.a.c(r11)
        L30a:
            int r9 = r7.f1582j
            float r9 = (float) r9
            float r8 = r8 - r9
            goto L319
        L30f:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L315:
            float r8 = r0.e(r8, r15)
        L319:
            boolean r9 = r7.l
            if (r9 != 0) goto L320
            F1.a.c(r11)
        L320:
            int r9 = r7.f1582j
            float r9 = (float) r9
            float r9 = r9 + r8
            A1.D r11 = r0.f86340d
            int r12 = r7.f1580g
            switch(r12) {
                case 0: goto L391;
                case 1: goto L38b;
                case 2: goto L37f;
                case 3: goto L36c;
                case 4: goto L360;
                case 5: goto L34d;
                case 6: goto L333;
                default: goto L32b;
            }
        L32b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected verticalAlignment"
            r0.<init>(r1)
            throw r0
        L333:
            android.graphics.Paint$FontMetricsInt r12 = r7.a()
            int r13 = r12.ascent
            int r12 = r12.descent
            int r13 = r13 + r12
            int r12 = r7.b()
            int r13 = r13 - r12
            r17 = 2
            int r13 = r13 / 2
            float r12 = (float) r13
            float r10 = r11.d(r10)
        L34a:
            float r10 = r10 + r12
        L34b:
            r15 = 2
            goto L39b
        L34d:
            android.graphics.Paint$FontMetricsInt r12 = r7.a()
            int r12 = r12.descent
            float r12 = (float) r12
            float r10 = r11.d(r10)
            float r10 = r10 + r12
            int r11 = r7.b()
            float r11 = (float) r11
            float r10 = r10 - r11
            goto L34b
        L360:
            android.graphics.Paint$FontMetricsInt r12 = r7.a()
            int r12 = r12.ascent
            float r12 = (float) r12
            float r10 = r11.d(r10)
            goto L34a
        L36c:
            float r12 = r11.g(r10)
            float r10 = r11.e(r10)
            float r10 = r10 + r12
            int r11 = r7.b()
            float r11 = (float) r11
            float r10 = r10 - r11
            r15 = 2
            float r11 = (float) r15
            float r10 = r10 / r11
            goto L39b
        L37f:
            r15 = 2
            float r10 = r11.e(r10)
            int r11 = r7.b()
        L388:
            float r11 = (float) r11
            float r10 = r10 - r11
            goto L39b
        L38b:
            r15 = 2
            float r10 = r11.g(r10)
            goto L39b
        L391:
            r15 = 2
            float r10 = r11.d(r10)
            int r11 = r7.b()
            goto L388
        L39b:
            int r7 = r7.b()
            float r7 = (float) r7
            float r7 = r7 + r10
            U0.d r11 = new U0.d
            r11.<init>(r8, r10, r9, r7)
            goto L3a9
        L3a7:
            r11 = r16
        L3a9:
            r3.add(r11)
            r19 = 1
            int r6 = r6 + 1
            goto L29a
        L3b2:
            r1 = r3
        L3b3:
            r0.f86342f = r1
            return
    }

    public final A1.D a(int r16, int r17, android.text.TextUtils.TruncateAt r18, int r19, int r20, int r21, int r22, int r23, java.lang.CharSequence r24) {
            r15 = this;
            float r2 = r15.i()
            H1.d r15 = r15.f86337a
            H1.b$a r0 = H1.b.f5973a
            z1.X r0 = r15.f5976b
            z1.D r0 = r0.f86333c
            if (r0 == 0) goto L16
            z1.B r0 = r0.f86240b
            if (r0 == 0) goto L16
            boolean r0 = r0.f86236a
        L14:
            r7 = r0
            goto L18
        L16:
            r0 = 0
            goto L14
        L18:
            A1.D r0 = new A1.D
            H1.g r3 = r15.f5981g
            int r6 = r15.l
            A1.q r14 = r15.f5983i
            r4 = r16
            r13 = r17
            r5 = r18
            r8 = r19
            r12 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r1 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
    }

    public final K1.g b(int r1) {
            r0 = this;
            A1.D r0 = r0.f86340d
            android.text.Layout r0 = r0.f124f
            boolean r0 = r0.isRtlCharAt(r1)
            if (r0 == 0) goto Ld
            K1.g r0 = K1.g.Rtl
            return r0
        Ld:
            K1.g r0 = K1.g.Ltr
            return r0
    }

    public final float c() {
            r1 = this;
            A1.D r1 = r1.f86340d
            r0 = 0
            float r1 = r1.d(r0)
            return r1
    }

    public final float d() {
            r0 = this;
            A1.D r0 = r0.f86340d
            int r0 = r0.a()
            float r0 = (float) r0
            return r0
    }

    public final float e(int r2, boolean r3) {
            r1 = this;
            r0 = 0
            A1.D r1 = r1.f86340d
            if (r3 == 0) goto La
            float r1 = r1.h(r2, r0)
            return r1
        La:
            float r1 = r1.i(r2, r0)
            return r1
    }

    public final float f() {
            r1 = this;
            A1.D r1 = r1.f86340d
            int r0 = r1.f125g
            int r0 = r0 + (-1)
            float r1 = r1.d(r0)
            return r1
    }

    public final java.util.List<U0.d> g() {
            r0 = this;
            java.lang.Object r0 = r0.f86342f
            return r0
    }

    public final long h(U0.d r11, int r12, p507z1.O r13) {
            r10 = this;
            android.graphics.RectF r4 = com.apple.android.music.library3.librarypin.q.q(r11)
            r11 = 1
            r8 = 0
            if (r12 != 0) goto L9
            goto Ld
        L9:
            if (r12 != r11) goto Ld
            r12 = r11
            goto Le
        Ld:
            r12 = r8
        Le:
            z1.a r6 = new z1.a
            r6.<init>(r13)
            int r13 = android.os.Build.VERSION.SDK_INT
            A1.D r0 = r10.f86340d
            android.text.TextPaint r10 = r0.f119a
            r1 = 34
            r2 = r1
            android.text.Layout r1 = r0.f124f
            if (r13 < r2) goto L4f
            if (r12 != r11) goto L35
            B1.e r10 = new B1.e
            java.lang.CharSequence r12 = r1.getText()
            B1.d r13 = r0.j()
            r10.<init>(r12, r13)
            B1.a r12 = new B1.a
            r12.<init>(r10)
            goto L44
        L35:
            A1.C0940d.c()
            java.lang.CharSequence r12 = r1.getText()
            android.text.GraphemeClusterSegmentFinder r10 = A1.C0939c.d(r12, r10)
            android.text.SegmentFinder r12 = A1.C0937a.a(r10)
        L44:
            A1.e r10 = new A1.e
            r10.<init>(r6)
            int[] r10 = A1.C0938b.c(r1, r4, r12, r10)
            goto Ld5
        L4f:
            A1.o r2 = r0.c()
            if (r12 != r11) goto L64
            B1.e r10 = new B1.e
            java.lang.CharSequence r12 = r1.getText()
            B1.d r13 = r0.j()
            r10.<init>(r12, r13)
            r5 = r10
            goto L6e
        L64:
            java.lang.CharSequence r12 = r1.getText()
            B1.b r13 = new B1.b
            r13.<init>(r12, r10)
            r5 = r13
        L6e:
            float r10 = r4.top
            int r10 = (int) r10
            int r10 = r1.getLineForVertical(r10)
            float r12 = r4.top
            float r13 = r0.e(r10)
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 <= 0) goto L86
            int r10 = r10 + 1
            int r12 = r0.f125g
            if (r10 < r12) goto L86
            goto Lc5
        L86:
            r3 = r10
            float r10 = r4.bottom
            int r10 = (int) r10
            int r10 = r1.getLineForVertical(r10)
            if (r10 != 0) goto L9b
            float r12 = r4.bottom
            float r13 = r0.g(r8)
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 >= 0) goto L9b
            goto Lc5
        L9b:
            r7 = 1
            int r12 = A1.E.b(r0, r1, r2, r3, r4, r5, r6, r7)
        La0:
            r13 = r3
            r9 = -1
            if (r12 != r9) goto Lae
            if (r13 >= r10) goto Lae
            int r3 = r13 + 1
            r7 = 1
            int r12 = A1.E.b(r0, r1, r2, r3, r4, r5, r6, r7)
            goto La0
        Lae:
            if (r12 != r9) goto Lb1
            goto Lc5
        Lb1:
            r7 = 0
            r3 = r10
            int r10 = A1.E.b(r0, r1, r2, r3, r4, r5, r6, r7)
        Lb7:
            if (r10 != r9) goto Lc3
            if (r13 >= r3) goto Lc3
            int r3 = r3 + (-1)
            r7 = 0
            int r10 = A1.E.b(r0, r1, r2, r3, r4, r5, r6, r7)
            goto Lb7
        Lc3:
            if (r10 != r9) goto Lc7
        Lc5:
            r10 = 0
            goto Ld5
        Lc7:
            int r12 = r12 + r11
            int r12 = r5.b(r12)
            int r10 = r10 - r11
            int r10 = r5.c(r10)
            int[] r10 = new int[]{r12, r10}
        Ld5:
            if (r10 != 0) goto Lda
            long r10 = p507z1.W.f86327b
            return r10
        Lda:
            r12 = r10[r8]
            r10 = r10[r11]
            long r10 = Nj.C1727u0.d(r12, r10)
            return r10
    }

    public final float i() {
            r2 = this;
            long r0 = r2.f86339c
            int r2 = O1.a.h(r0)
            float r2 = (float) r2
            return r2
    }

    public final void j(V0.InterfaceC2557x r6) {
            r5 = this;
            android.graphics.Canvas r6 = V0.C2537c.b(r6)
            A1.D r0 = r5.f86340d
            boolean r1 = r0.f122d
            r2 = 0
            if (r1 == 0) goto L19
            r6.save()
            float r1 = r5.i()
            float r5 = r5.d()
            r6.clipRect(r2, r2, r1, r5)
        L19:
            android.graphics.Rect r5 = r0.f133p
            boolean r5 = r6.getClipBounds(r5)
            if (r5 != 0) goto L22
            goto L4f
        L22:
            int r5 = r0.f126h
            if (r5 == 0) goto L2a
            float r1 = (float) r5
            r6.translate(r2, r1)
        L2a:
            java.lang.ThreadLocal<A1.C> r1 = A1.F.f135a
            java.lang.Object r3 = r1.get()
            if (r3 != 0) goto L3a
            A1.C r3 = new A1.C
            r3.<init>()
            r1.set(r3)
        L3a:
            A1.C r3 = (A1.C) r3
            r3.f118a = r6
            r1 = 0
            android.text.Layout r4 = r0.f124f     // Catch: java.lang.Throwable -> L57
            r4.draw(r3)     // Catch: java.lang.Throwable -> L57
            r3.f118a = r1
            if (r5 == 0) goto L4f
            r1 = -1
            float r1 = (float) r1
            float r5 = (float) r5
            float r1 = r1 * r5
            r6.translate(r2, r1)
        L4f:
            boolean r5 = r0.f122d
            if (r5 == 0) goto L56
            r6.restore()
        L56:
            return
        L57:
            r5 = move-exception
            r3.f118a = r1
            throw r5
    }

    public final void k(V0.InterfaceC2557x r3, long r4, V0.e0 r6, K1.i r7, X0.f r8) {
            r2 = this;
            H1.d r0 = r2.f86337a
            H1.g r0 = r0.f5981g
            int r1 = r0.f5990c
            r0.d(r4)
            r0.f(r6)
            r0.g(r7)
            r0.e(r8)
            r4 = 3
            r0.b(r4)
            r2.j(r3)
            r0.b(r1)
            return
    }

    public final void l(V0.InterfaceC2557x r9, V0.AbstractC2555v r10, float r11, V0.e0 r12, K1.i r13, X0.f r14) {
            r8 = this;
            H1.d r0 = r8.f86337a
            H1.g r0 = r0.f5981g
            int r1 = r0.f5990c
            float r2 = r8.i()
            float r3 = r8.d()
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r4 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            r6 = 32
            long r4 = r4 << r6
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            long r2 = r2 | r4
            r0.c(r10, r2, r11)
            r0.f(r12)
            r0.g(r13)
            r0.e(r14)
            r10 = 3
            r0.b(r10)
            r8.j(r9)
            r0.b(r1)
            return
    }
}
