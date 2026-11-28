package p507z1;

/* JADX INFO: renamed from: z1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7026n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p507z1.C7026n.a f86382a = null;

    /* JADX INFO: renamed from: z1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.text.Html.TagHandler {
        @Override // android.text.Html.TagHandler
        public final void handleTag(boolean r1, java.lang.String r2, android.text.Editable r3, org.xml.sax.XMLReader r4) {
                r0 = this;
                if (r4 == 0) goto L1b
                if (r3 != 0) goto L5
                goto L1b
            L5:
                if (r1 == 0) goto L1b
                java.lang.String r0 = "ContentHandlerReplacementTag"
                boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
                if (r0 == 0) goto L1b
                org.xml.sax.ContentHandler r0 = r4.getContentHandler()
                z1.f r1 = new z1.f
                r1.<init>(r0, r3)
                r4.setContentHandler(r1)
            L1b:
                return
        }
    }

    /* JADX INFO: renamed from: z1.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86383a = null;

        static {
                android.text.Layout$Alignment[] r0 = android.text.Layout.Alignment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p507z1.C7026n.b.f86383a = r0
                return
        }
    }

    static {
            z1.n$a r0 = new z1.n$a
            r0.<init>()
            p507z1.C7026n.f86382a = r0
            return
    }

    public static p507z1.C7015c a(java.lang.String r36, p507z1.S r37, int r38) {
            r0 = 1
            r1 = 2
            r2 = r38 & 2
            r3 = 0
            if (r2 == 0) goto L9
            r2 = r3
            goto Lb
        L9:
            r2 = r37
        Lb:
            java.lang.String r4 = "<ContentHandlerReplacementTag />"
            r5 = r36
            java.lang.String r4 = A.b.e(r4, r5)
            z1.n$a r5 = p507z1.C7026n.f86382a
            r6 = 63
            android.text.Spanned r4 = android.text.Html.fromHtml(r4, r6, r3, r5)
            z1.c$b r5 = new z1.c$b
            int r6 = r4.length()
            r5.<init>(r6)
            r5.b(r4)
            java.lang.StringBuilder r6 = r5.f86350a
            int r6 = r6.length()
            java.lang.Class<java.lang.Object> r7 = java.lang.Object.class
            r8 = 0
            java.lang.Object[] r6 = r4.getSpans(r8, r6, r7)
            int r7 = r6.length
            r9 = r8
        L36:
            if (r9 >= r7) goto L3ae
            r10 = r6[r9]
            int r11 = r4.getSpanStart(r10)
            int r12 = r4.getSpanEnd(r10)
            long r11 = Nj.C1727u0.d(r11, r12)
            int r13 = p507z1.W.f86328c
            r13 = 32
            long r13 = r11 >> r13
            int r13 = (int) r13
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r14
            int r11 = (int) r11
            boolean r12 = r10 instanceof android.text.style.AbsoluteSizeSpan
            if (r12 != 0) goto L3a3
            boolean r12 = r10 instanceof android.text.style.AlignmentSpan
            java.util.ArrayList r14 = r5.f86352c
            r15 = 8
            r8 = 3
            if (r12 == 0) goto L93
            android.text.style.AlignmentSpan r10 = (android.text.style.AlignmentSpan) r10
            android.text.Layout$Alignment r10 = r10.getAlignment()
            if (r10 != 0) goto L6b
            r10 = -1
            goto L73
        L6b:
            int[] r12 = p507z1.C7026n.b.f86383a
            int r10 = r10.ordinal()
            r10 = r12[r10]
        L73:
            if (r10 == r0) goto L7d
            if (r10 == r1) goto L7e
            if (r10 == r8) goto L7b
            r8 = 0
            goto L7e
        L7b:
            r8 = 6
            goto L7e
        L7d:
            r8 = 5
        L7e:
            z1.y r10 = new z1.y
            r12 = 510(0x1fe, float:7.15E-43)
            r10.<init>(r8, r3, r12)
            z1.c$b$a r8 = new z1.c$b$a
            r8.<init>(r10, r13, r11, r15)
            r14.add(r8)
        L8d:
            r10 = r3
            r37 = r4
            r4 = 0
            goto L3a7
        L93:
            boolean r12 = r10 instanceof p507z1.C7019g
            if (r12 == 0) goto Lab
            z1.g r10 = (p507z1.C7019g) r10
            java.lang.String r8 = r10.f86366a
            z1.c$b$a r12 = new z1.c$b$a
            z1.N r15 = new z1.N
            java.lang.String r10 = r10.f86367b
            r15.<init>(r10)
            r12.<init>(r15, r13, r11, r8)
            r14.add(r12)
            goto L8d
        Lab:
            boolean r12 = r10 instanceof android.text.style.BackgroundColorSpan
            if (r12 == 0) goto Le1
            z1.L r16 = new z1.L
            android.text.style.BackgroundColorSpan r10 = (android.text.style.BackgroundColorSpan) r10
            int r8 = r10.getBackgroundColor()
            long r31 = F3.m.c(r8)
            r34 = 0
            r35 = 63487(0xf7ff, float:8.8964E-41)
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 0
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r8 = r16
            r5.a(r8, r13, r11)
            goto L8d
        Le1:
            boolean r12 = r10 instanceof p507z1.C7022j
            if (r12 == 0) goto L124
            long r16 = p507z1.C7021i.f86368g
            z1.j r10 = (p507z1.C7022j) r10
            int r8 = r10.f86377b
            O1.q.g(r16)
            r18 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            r37 = r4
            long r3 = r16 & r18
            float r12 = O1.p.c(r16)
            float r8 = (float) r8
            float r12 = r12 * r8
            long r3 = O1.q.p(r3, r12)
            z1.y r8 = new z1.y
            K1.m r12 = new K1.m
            r12.<init>(r3, r3)
            r3 = 503(0x1f7, float:7.05E-43)
            r4 = 0
            r8.<init>(r4, r12, r3)
            z1.c$b$a r3 = new z1.c$b$a
            r3.<init>(r8, r13, r11, r15)
            r14.add(r3)
            z1.c$b$a r3 = new z1.c$b$a
            z1.i r4 = r10.f86376a
            r3.<init>(r4, r13, r11, r15)
            r14.add(r3)
        L120:
            r4 = 0
        L121:
            r10 = 0
            goto L3a7
        L124:
            r37 = r4
            boolean r3 = r10 instanceof android.text.style.ForegroundColorSpan
            if (r3 == 0) goto L15c
            z1.L r16 = new z1.L
            android.text.style.ForegroundColorSpan r10 = (android.text.style.ForegroundColorSpan) r10
            int r3 = r10.getForegroundColor()
            long r17 = F3.m.c(r3)
            r34 = 0
            r35 = 65534(0xfffe, float:9.1833E-41)
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r3 = r16
            r5.a(r3, r13, r11)
            goto L120
        L15c:
            boolean r3 = r10 instanceof android.text.style.RelativeSizeSpan
            if (r3 == 0) goto L197
            z1.L r16 = new z1.L
            android.text.style.RelativeSizeSpan r10 = (android.text.style.RelativeSizeSpan) r10
            float r3 = r10.getSizeChange()
            r14 = 8589934592(0x200000000, double:4.243991582E-314)
            long r19 = O1.q.p(r14, r3)
            r34 = 0
            r35 = 65533(0xfffd, float:9.1831E-41)
            r17 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r3 = r16
            r5.a(r3, r13, r11)
            goto L120
        L197:
            boolean r3 = r10 instanceof android.text.style.StrikethroughSpan
            if (r3 == 0) goto L1c6
            z1.L r16 = new z1.L
            K1.i r33 = K1.i.f9877d
            r34 = 0
            r35 = 61439(0xefff, float:8.6094E-41)
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r3 = r16
            r5.a(r3, r13, r11)
            goto L120
        L1c6:
            boolean r3 = r10 instanceof android.text.style.StyleSpan
            if (r3 == 0) goto L25b
            android.text.style.StyleSpan r10 = (android.text.style.StyleSpan) r10
            int r3 = r10.getStyle()
            if (r3 == r0) goto L22e
            if (r3 == r1) goto L203
            if (r3 == r8) goto L1d9
            r14 = 0
            goto L254
        L1d9:
            z1.L r14 = new z1.L
            D1.p r19 = D1.p.f2519f
            D1.n r3 = new D1.n
            r3.<init>(r0)
            r31 = 0
            r32 = 0
            r15 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r33 = 65523(0xfff3, float:9.1817E-41)
            r20 = r3
            r14.<init>(r15, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r31, r32, r33)
            goto L254
        L203:
            z1.L r15 = new z1.L
            D1.n r3 = new D1.n
            r3.<init>(r0)
            r32 = 0
            r33 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r34 = 65527(0xfff7, float:9.1823E-41)
            r21 = r3
            r15.<init>(r16, r18, r20, r21, r22, r23, r24, r25, r27, r28, r29, r30, r32, r33, r34)
            r14 = r15
            goto L254
        L22e:
            z1.L r16 = new z1.L
            D1.p r21 = D1.p.f2519f
            r33 = 0
            r34 = 0
            r17 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r35 = 65531(0xfffb, float:9.1828E-41)
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r14 = r16
        L254:
            if (r14 == 0) goto L120
            r5.a(r14, r13, r11)
            goto L120
        L25b:
            boolean r3 = r10 instanceof android.text.style.SubscriptSpan
            if (r3 == 0) goto L291
            z1.L r16 = new z1.L
            K1.a r3 = new K1.a
            r4 = -1090519040(0xffffffffbf000000, float:-0.5)
            r3.<init>(r4)
            r34 = 0
            r35 = 65279(0xfeff, float:9.1475E-41)
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r28 = r3
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r3 = r16
            r5.a(r3, r13, r11)
            goto L120
        L291:
            boolean r3 = r10 instanceof android.text.style.SuperscriptSpan
            if (r3 == 0) goto L2c7
            z1.L r16 = new z1.L
            K1.a r3 = new K1.a
            r4 = 1056964608(0x3f000000, float:0.5)
            r3.<init>(r4)
            r34 = 0
            r35 = 65279(0xfeff, float:9.1475E-41)
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r28 = r3
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r3 = r16
            r5.a(r3, r13, r11)
            goto L120
        L2c7:
            boolean r3 = r10 instanceof android.text.style.TypefaceSpan
            if (r3 == 0) goto L358
            android.text.style.TypefaceSpan r10 = (android.text.style.TypefaceSpan) r10
            java.lang.String r3 = r10.getFamily()
            D1.r r4 = D1.f.f2500e
            java.lang.String r8 = r4.f2523f
            boolean r8 = kotlin.jvm.internal.l.c(r3, r8)
            if (r8 == 0) goto L2df
        L2db:
            r22 = r4
            r4 = 0
            goto L331
        L2df:
            D1.r r4 = D1.f.f2499d
            java.lang.String r8 = r4.f2523f
            boolean r8 = kotlin.jvm.internal.l.c(r3, r8)
            if (r8 == 0) goto L2ea
            goto L2db
        L2ea:
            D1.r r4 = D1.f.f2497b
            java.lang.String r8 = r4.f2523f
            boolean r8 = kotlin.jvm.internal.l.c(r3, r8)
            if (r8 == 0) goto L2f5
            goto L2db
        L2f5:
            D1.r r4 = D1.f.f2498c
            java.lang.String r8 = r4.f2523f
            boolean r3 = kotlin.jvm.internal.l.c(r3, r8)
            if (r3 == 0) goto L300
            goto L2db
        L300:
            java.lang.String r3 = r10.getFamily()
            if (r3 == 0) goto L30c
            int r4 = r3.length()
            if (r4 != 0) goto L30e
        L30c:
            r4 = 0
            goto L32e
        L30e:
            r4 = 0
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r4)
            android.graphics.Typeface r8 = android.graphics.Typeface.DEFAULT
            boolean r10 = kotlin.jvm.internal.l.c(r3, r8)
            if (r10 != 0) goto L326
            android.graphics.Typeface r8 = android.graphics.Typeface.create(r8, r4)
            boolean r8 = kotlin.jvm.internal.l.c(r3, r8)
            if (r8 != 0) goto L326
            goto L327
        L326:
            r3 = 0
        L327:
            if (r3 == 0) goto L32e
            D1.s r3 = D1.b.b(r3)
            goto L32f
        L32e:
            r3 = 0
        L32f:
            r22 = r3
        L331:
            z1.L r14 = new z1.L
            r31 = 0
            r32 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r33 = 65503(0xffdf, float:9.1789E-41)
            r14.<init>(r15, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r31, r32, r33)
            r5.a(r14, r13, r11)
            goto L121
        L358:
            r4 = 0
            boolean r3 = r10 instanceof android.text.style.UnderlineSpan
            if (r3 == 0) goto L388
            z1.L r16 = new z1.L
            K1.i r33 = K1.i.f9876c
            r34 = 0
            r35 = 61439(0xefff, float:8.6094E-41)
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            r3 = r16
            r5.a(r3, r13, r11)
            goto L121
        L388:
            boolean r3 = r10 instanceof android.text.style.URLSpan
            if (r3 == 0) goto L121
            android.text.style.URLSpan r10 = (android.text.style.URLSpan) r10
            java.lang.String r3 = r10.getURL()
            if (r3 == 0) goto L121
            z1.o$b r8 = new z1.o$b
            r10 = 0
            r8.<init>(r3, r2, r10)
            z1.c$b$a r3 = new z1.c$b$a
            r3.<init>(r8, r13, r11, r15)
            r14.add(r3)
            goto L3a7
        L3a3:
            r10 = r3
            r37 = r4
            r4 = r8
        L3a7:
            int r9 = r9 + r0
            r8 = r4
            r3 = r10
            r4 = r37
            goto L36
        L3ae:
            z1.c r0 = r5.i()
            return r0
    }
}
