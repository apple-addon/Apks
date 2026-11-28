package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p507z1.InterfaceC7034w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f5976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<? extends p507z1.C7015c.a>> f5977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.A>> f5978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.f.a f5979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O1.c f5980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H1.g f5981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.CharSequence f5982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A1.q f5983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public H1.o f5984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5985k;
    public final int l;

    public d(java.lang.String r51, p507z1.X r52, java.util.List<? extends p507z1.C7015c.d<? extends p507z1.C7015c.a>> r53, java.util.List<p507z1.C7015c.d<p507z1.A>> r54, D1.f.a r55, O1.c r56) {
            r50 = this;
            r0 = r50
            r1 = r52
            r2 = r53
            r3 = r56
            r4 = 2
            r5 = 1
            r0.<init>()
            r6 = r51
            r0.f5975a = r6
            r0.f5976b = r1
            r0.f5977c = r2
            r6 = r54
            r0.f5978d = r6
            r6 = r55
            r0.f5979e = r6
            r0.f5980f = r3
            H1.g r6 = new H1.g
            float r7 = r3.getDensity()
            r6.<init>(r5)
            r6.density = r7
            K1.i r7 = K1.i.f9875b
            r6.f5989b = r7
            r7 = 3
            r6.f5990c = r7
            V0.e0 r8 = V0.e0.f23245d
            r6.f5991d = r8
            r0.f5981g = r6
            boolean r8 = H1.e.a(r1)
            r9 = 0
            if (r8 != 0) goto L40
            r8 = r9
            goto L62
        L40:
            H1.i r8 = H1.k.f6002a
            H1.i r8 = H1.k.f6002a
            z0.D1<java.lang.Boolean> r10 = r8.f5998a
            if (r10 == 0) goto L49
            goto L58
        L49:
            boolean r10 = androidx.emoji2.text.c.d()
            if (r10 == 0) goto L56
            z0.D1 r10 = r8.a()
            r8.f5998a = r10
            goto L58
        L56:
            H1.m r10 = H1.l.f6003a
        L58:
            java.lang.Object r8 = r10.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
        L62:
            r0.f5985k = r8
            z1.y r8 = r1.f86332b
            int r10 = r8.f86421b
            z1.L r1 = r1.f86331a
            G1.c r11 = r1.f86291k
            r12 = 5
            r13 = 4
            if (r10 != r13) goto L72
        L70:
            r10 = r4
            goto L9e
        L72:
            if (r10 != r12) goto L76
        L74:
            r10 = r7
            goto L9e
        L76:
            if (r10 != r5) goto L7a
            r10 = r9
            goto L9e
        L7a:
            if (r10 != r4) goto L7e
            r10 = r5
            goto L9e
        L7e:
            if (r10 != r7) goto L81
            goto L83
        L81:
            if (r10 != 0) goto L9bd
        L83:
            if (r11 == 0) goto L91
            java.util.List<G1.b> r10 = r11.f4538a
            java.lang.Object r10 = r10.get(r9)
            G1.b r10 = (G1.b) r10
            java.util.Locale r10 = r10.f4536a
            if (r10 != 0) goto L95
        L91:
            java.util.Locale r10 = java.util.Locale.getDefault()
        L95:
            int r10 = android.text.TextUtils.getLayoutDirectionFromLocale(r10)
            if (r10 == 0) goto L70
            if (r10 == r5) goto L74
            goto L70
        L9e:
            r0.l = r10
            H1.c r10 = new H1.c
            r10.<init>(r0)
            K1.n r8 = r8.f86428i
            if (r8 != 0) goto Lab
            K1.n r8 = K1.n.f9887c
        Lab:
            boolean r11 = r8.f9890b
            if (r11 == 0) goto Lb6
            int r11 = r6.getFlags()
            r11 = r11 | 128(0x80, float:1.8E-43)
            goto Lbc
        Lb6:
            int r11 = r6.getFlags()
            r11 = r11 & (-129(0xffffffffffffff7f, float:NaN))
        Lbc:
            r6.setFlags(r11)
            int r8 = r8.f9889a
            if (r8 != r5) goto Ld0
            int r8 = r6.getFlags()
            r8 = r8 | 64
            r6.setFlags(r8)
            r6.setHinting(r9)
            goto Le5
        Ld0:
            if (r8 != r4) goto Ld9
            r6.getFlags()
            r6.setHinting(r5)
            goto Le5
        Ld9:
            if (r8 != r7) goto Le2
            r6.getFlags()
            r6.setHinting(r9)
            goto Le5
        Le2:
            r6.getFlags()
        Le5:
            r8 = r2
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r11 = r9
        Led:
            if (r11 >= r8) goto Lff
            java.lang.Object r15 = r2.get(r11)
            r14 = r15
            z1.c$d r14 = (p507z1.C7015c.d) r14
            T r14 = r14.f86357a
            boolean r14 = r14 instanceof p507z1.L
            if (r14 == 0) goto Lfd
            goto L100
        Lfd:
            int r11 = r11 + r5
            goto Led
        Lff:
            r15 = 0
        L100:
            if (r15 == 0) goto L104
            r2 = r5
            goto L105
        L104:
            r2 = r9
        L105:
            long r14 = r1.f86282b
            long r14 = O1.p.b(r14)
            r12 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r8 = O1.r.a(r14, r12)
            r53 = r8
            r7 = 8589934592(0x200000000, double:4.243991582E-314)
            r16 = r5
            long r4 = r1.f86282b
            if (r53 == 0) goto L129
            float r4 = r3.H0(r4)
            r6.setTextSize(r4)
            goto L13b
        L129:
            boolean r14 = O1.r.a(r14, r7)
            if (r14 == 0) goto L13b
            float r14 = r6.getTextSize()
            float r4 = O1.p.c(r4)
            float r4 = r4 * r14
            r6.setTextSize(r4)
        L13b:
            D1.p r4 = r1.f86283c
            D1.n r5 = r1.f86284d
            D1.f r14 = r1.f86286f
            if (r14 != 0) goto L147
            if (r5 != 0) goto L147
            if (r4 == 0) goto L186
        L147:
            if (r4 != 0) goto L14b
            D1.p r4 = D1.p.f2517d
        L14b:
            if (r5 == 0) goto L150
            int r5 = r5.f2513a
            goto L151
        L150:
            r5 = r9
        L151:
            D1.o r15 = r1.f86285e
            if (r15 == 0) goto L158
            int r15 = r15.f2514a
            goto L15b
        L158:
            r15 = 65535(0xffff, float:9.1834E-41)
        L15b:
            H1.d r11 = r10.f5974a
            D1.f$a r7 = r11.f5979e
            D1.A r4 = r7.a(r14, r4, r5, r15)
            boolean r5 = r4 instanceof D1.A.a
            java.lang.String r7 = "null cannot be cast to non-null type android.graphics.Typeface"
            if (r5 != 0) goto L17a
            H1.o r5 = new H1.o
            H1.o r8 = r11.f5984j
            r5.<init>(r4, r8)
            r11.f5984j = r5
            java.lang.Object r4 = r5.f6009c
            kotlin.jvm.internal.l.e(r4, r7)
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4
            goto L183
        L17a:
            D1.A$a r4 = (D1.A.a) r4
            java.lang.Object r4 = r4.f2492a
            kotlin.jvm.internal.l.e(r4, r7)
            android.graphics.Typeface r4 = (android.graphics.Typeface) r4
        L183:
            r6.setTypeface(r4)
        L186:
            r4 = 10
            G1.c r5 = r1.f86291k
            if (r5 == 0) goto L1d2
            G1.c r7 = G1.c.f4537c
            G1.a r7 = G1.d.f4540a
            G1.c r7 = r7.a()
            boolean r7 = r5.equals(r7)
            if (r7 != 0) goto L1d2
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = p042bi.p.A(r5, r4)
            r7.<init>(r8)
            java.util.List<G1.b> r5 = r5.f4538a
            java.util.Iterator r5 = r5.iterator()
        L1a9:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L1bb
            java.lang.Object r8 = r5.next()
            G1.b r8 = (G1.b) r8
            java.util.Locale r8 = r8.f4536a
            r7.add(r8)
            goto L1a9
        L1bb:
            java.util.Locale[] r5 = new java.util.Locale[r9]
            java.lang.Object[] r5 = r7.toArray(r5)
            java.util.Locale[] r5 = (java.util.Locale[]) r5
            int r7 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r7)
            java.util.Locale[] r5 = (java.util.Locale[]) r5
            android.os.LocaleList r7 = new android.os.LocaleList
            r7.<init>(r5)
            r6.setTextLocales(r7)
        L1d2:
            java.lang.String r5 = r1.f86287g
            if (r5 == 0) goto L1e1
            java.lang.String r7 = ""
            boolean r7 = r5.equals(r7)
            if (r7 != 0) goto L1e1
            r6.setFontFeatureSettings(r5)
        L1e1:
            K1.l r5 = r1.f86290j
            if (r5 == 0) goto L201
            K1.l r7 = K1.l.f9881c
            boolean r7 = r5.equals(r7)
            if (r7 != 0) goto L201
            float r7 = r6.getTextScaleX()
            float r8 = r5.f9882a
            float r7 = r7 * r8
            r6.setTextScaleX(r7)
            float r7 = r6.getTextSkewX()
            float r5 = r5.f9883b
            float r7 = r7 + r5
            r6.setTextSkewX(r7)
        L201:
            K1.k r5 = r1.f86281a
            long r7 = r5.a()
            r6.d(r7)
            V0.v r7 = r5.d()
            float r5 = r5.getAlpha()
            r14 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r6.c(r7, r14, r5)
            V0.e0 r5 = r1.f86293n
            r6.f(r5)
            K1.i r5 = r1.f86292m
            r6.g(r5)
            X0.f r5 = r1.f86295p
            r6.e(r5)
            long r7 = r1.f86288h
            long r14 = O1.p.b(r7)
            boolean r5 = O1.r.a(r14, r12)
            r14 = 0
            if (r5 == 0) goto L258
            float r5 = O1.p.c(r7)
            int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r5 != 0) goto L23f
            goto L258
        L23f:
            float r5 = r6.getTextSize()
            float r11 = r6.getTextScaleX()
            float r11 = r11 * r5
            float r3 = r3.H0(r7)
            int r5 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r5 != 0) goto L253
        L250:
            r17 = r10
            goto L270
        L253:
            float r3 = r3 / r11
            r6.setLetterSpacing(r3)
            goto L250
        L258:
            long r4 = O1.p.b(r7)
            r17 = r10
            r9 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r4 = O1.r.a(r4, r9)
            if (r4 == 0) goto L270
            float r4 = O1.p.c(r7)
            r6.setLetterSpacing(r4)
        L270:
            if (r2 == 0) goto L288
            long r4 = O1.p.b(r7)
            boolean r2 = O1.r.a(r4, r12)
            if (r2 == 0) goto L288
            float r2 = O1.p.c(r7)
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r2 != 0) goto L285
            goto L288
        L285:
            r2 = r16
            goto L289
        L288:
            r2 = 0
        L289:
            long r4 = V0.C2558y.f23311i
            long r9 = r1.l
            boolean r6 = V0.C2558y.c(r9, r4)
            r18 = r4
            if (r6 != 0) goto L2a0
            long r3 = V0.C2558y.f23310h
            boolean r3 = V0.C2558y.c(r9, r3)
            if (r3 != 0) goto L2a0
            r3 = r16
            goto L2a1
        L2a0:
            r3 = 0
        L2a1:
            K1.a r1 = r1.f86289i
            if (r1 == 0) goto L2b1
            float r4 = r1.f9856a
            int r4 = java.lang.Float.compare(r4, r14)
            if (r4 != 0) goto L2ae
            goto L2b1
        L2ae:
            r4 = r16
            goto L2b2
        L2b1:
            r4 = 0
        L2b2:
            if (r2 != 0) goto L2ba
            if (r3 != 0) goto L2ba
            if (r4 != 0) goto L2ba
            r1 = 0
            goto L2f0
        L2ba:
            if (r2 == 0) goto L2bf
        L2bc:
            r30 = r7
            goto L2c2
        L2bf:
            long r7 = O1.p.f14409c
            goto L2bc
        L2c2:
            if (r3 == 0) goto L2c7
            r35 = r9
            goto L2c9
        L2c7:
            r35 = r18
        L2c9:
            if (r4 == 0) goto L2ce
            r32 = r1
            goto L2d0
        L2ce:
            r32 = 0
        L2d0:
            z1.L r20 = new z1.L
            r37 = 0
            r38 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r33 = 0
            r34 = 0
            r39 = 63103(0xf67f, float:8.8426E-41)
            r20.<init>(r21, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37, r38, r39)
            r1 = r20
        L2f0:
            if (r1 == 0) goto L321
            java.util.List<z1.c$d<? extends z1.c$a>> r2 = r0.f5977c
            int r2 = r2.size()
            int r2 = r2 + 1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r4 = 0
        L300:
            if (r4 >= r2) goto L323
            if (r4 != 0) goto L311
            z1.c$d r5 = new z1.c$d
            java.lang.String r6 = r0.f5975a
            int r6 = r6.length()
            r15 = 0
            r5.<init>(r15, r6, r1)
            goto L31b
        L311:
            java.util.List<z1.c$d<? extends z1.c$a>> r5 = r0.f5977c
            int r6 = r4 + (-1)
            java.lang.Object r5 = r5.get(r6)
            z1.c$d r5 = (p507z1.C7015c.d) r5
        L31b:
            r3.add(r5)
            int r4 = r4 + 1
            goto L300
        L321:
            java.util.List<z1.c$d<? extends z1.c$a>> r3 = r0.f5977c
        L323:
            java.lang.String r1 = r0.f5975a
            H1.g r2 = r0.f5981g
            float r2 = r2.getTextSize()
            z1.X r4 = r0.f5976b
            java.util.List<z1.c$d<z1.A>> r5 = r0.f5978d
            O1.c r6 = r0.f5980f
            boolean r7 = r0.f5985k
            H1.b$a r8 = H1.b.f5973a
            if (r7 == 0) goto L36a
            boolean r7 = androidx.emoji2.text.c.d()
            if (r7 == 0) goto L36a
            z1.D r7 = r4.f86333c
            if (r7 == 0) goto L34d
            z1.B r7 = r7.f86240b
            if (r7 == 0) goto L34d
            z1.m r8 = new z1.m
            int r7 = r7.f86237b
            r8.<init>(r7)
            goto L34e
        L34d:
            r8 = 0
        L34e:
            if (r8 != 0) goto L352
        L350:
            r7 = 0
            goto L359
        L352:
            int r7 = r8.f86381a
            r11 = 2
            if (r7 != r11) goto L350
            r7 = r16
        L359:
            androidx.emoji2.text.c r8 = androidx.emoji2.text.c.a()
            int r9 = r1.length()
            r15 = 0
            java.lang.CharSequence r7 = r8.g(r15, r9, r7, r1)
            kotlin.jvm.internal.l.d(r7)
            goto L36b
        L36a:
            r7 = r1
        L36b:
            boolean r8 = r3.isEmpty()
            r18 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            if (r8 == 0) goto L396
            boolean r8 = r5.isEmpty()
            if (r8 == 0) goto L396
            z1.y r8 = r4.f86332b
            K1.m r8 = r8.f86423d
            r20 = 0
            K1.m r9 = K1.m.f9884c
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L398
            z1.y r8 = r4.f86332b
            long r8 = r8.f86422c
            long r8 = r8 & r18
            int r8 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r8 != 0) goto L398
            goto L9a7
        L396:
            r20 = 0
        L398:
            boolean r8 = r7 instanceof android.text.Spannable
            if (r8 == 0) goto L39f
            android.text.Spannable r7 = (android.text.Spannable) r7
            goto L3a5
        L39f:
            android.text.SpannableString r8 = new android.text.SpannableString
            r8.<init>(r7)
            r7 = r8
        L3a5:
            z1.L r8 = r4.f86331a
            K1.i r8 = r8.f86292m
            K1.i r9 = K1.i.f9876c
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L3bb
            H1.b$a r8 = H1.b.f5973a
            int r1 = r1.length()
            r15 = 0
            I1.b.f(r7, r8, r15, r1)
        L3bb:
            z1.D r1 = r4.f86333c
            if (r1 == 0) goto L3c6
            z1.B r1 = r1.f86240b
            if (r1 == 0) goto L3c6
            boolean r1 = r1.f86236a
            goto L3c7
        L3c6:
            r1 = 0
        L3c7:
            r8 = 33
            z1.y r9 = r4.f86332b
            if (r1 == 0) goto L3ee
            K1.f r1 = r9.f86425f
            if (r1 != 0) goto L3ee
            r53 = r14
            long r14 = r9.f86422c
            float r10 = I1.b.b(r14, r2, r6)
            boolean r14 = java.lang.Float.isNaN(r10)
            if (r14 != 0) goto L3ec
            C1.g r14 = new C1.g
            r14.<init>(r10)
            int r10 = r7.length()
            r15 = 0
            r7.setSpan(r14, r15, r10, r8)
        L3ec:
            r15 = 0
            goto L44a
        L3ee:
            r53 = r14
            K1.f r1 = r9.f86425f
            if (r1 != 0) goto L3f6
            K1.f r1 = K1.f.f9864d
        L3f6:
            long r11 = r9.f86422c
            float r30 = I1.b.b(r11, r2, r6)
            boolean r11 = java.lang.Float.isNaN(r30)
            if (r11 != 0) goto L3ec
            int r11 = r7.length()
            if (r11 != 0) goto L409
            goto L411
        L409:
            char r11 = Gj.B.p0(r7)
            r12 = 10
            if (r11 != r12) goto L41a
        L411:
            int r11 = r7.length()
            int r11 = r11 + 1
        L417:
            r31 = r11
            goto L41f
        L41a:
            int r11 = r7.length()
            goto L417
        L41f:
            C1.h r29 = new C1.h
            int r11 = r1.f9866b
            r12 = r11 & 1
            if (r12 <= 0) goto L42a
            r32 = r16
            goto L42c
        L42a:
            r32 = 0
        L42c:
            r11 = r11 & 16
            if (r11 <= 0) goto L433
            r33 = r16
            goto L435
        L433:
            r33 = 0
        L435:
            float r11 = r1.f9865a
            int r1 = r1.f9867c
            r35 = r1
            r34 = r11
            r29.<init>(r30, r31, r32, r33, r34, r35)
            r1 = r29
            int r11 = r7.length()
            r15 = 0
            r7.setSpan(r1, r15, r11, r8)
        L44a:
            K1.m r1 = r9.f86423d
            if (r1 == 0) goto L4f0
            long r11 = O1.q.k(r15)
            long r13 = r1.f9885a
            boolean r11 = O1.p.a(r13, r11)
            r12 = r11
            long r10 = r1.f9886b
            if (r12 == 0) goto L469
            r12 = r9
            long r8 = O1.q.k(r15)
            boolean r8 = O1.p.a(r10, r8)
            if (r8 != 0) goto L470
            goto L46a
        L469:
            r12 = r9
        L46a:
            long r8 = r13 & r18
            int r8 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r8 != 0) goto L474
        L470:
            r29 = r2
            goto L4f3
        L474:
            long r8 = r10 & r18
            int r8 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r8 != 0) goto L47b
            goto L470
        L47b:
            long r8 = O1.p.b(r13)
            r29 = r2
            r1 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r19 = O1.r.a(r8, r1)
            if (r19 == 0) goto L496
            float r8 = r6.H0(r13)
            r1 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L4aa
        L496:
            r1 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r8 = O1.r.a(r8, r1)
            if (r8 == 0) goto L4a8
            float r8 = O1.p.c(r13)
            float r8 = r8 * r29
            goto L4aa
        L4a8:
            r8 = r53
        L4aa:
            long r13 = O1.p.b(r10)
            r1 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r9 = O1.r.a(r13, r1)
            if (r9 == 0) goto L4be
            float r1 = r6.H0(r10)
            goto L4d2
        L4be:
            r1 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r9 = O1.r.a(r13, r1)
            if (r9 == 0) goto L4d0
            float r1 = O1.p.c(r10)
            float r1 = r1 * r29
            goto L4d2
        L4d0:
            r1 = r53
        L4d2:
            android.text.style.LeadingMarginSpan$Standard r2 = new android.text.style.LeadingMarginSpan$Standard
            double r8 = (double) r8
            double r8 = java.lang.Math.ceil(r8)
            float r8 = (float) r8
            int r8 = (int) r8
            double r9 = (double) r1
            double r9 = java.lang.Math.ceil(r9)
            float r1 = (float) r9
            int r1 = (int) r1
            r2.<init>(r8, r1)
            int r1 = r7.length()
            r8 = 33
            r15 = 0
            r7.setSpan(r2, r15, r1, r8)
            goto L4f3
        L4f0:
            r12 = r9
            goto L470
        L4f3:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r8 = r3.size()
            r2.<init>(r8)
            r8 = r3
            java.util.Collection r8 = (java.util.Collection) r8
            int r9 = r8.size()
            r10 = 0
        L504:
            if (r10 >= r9) goto L52e
            java.lang.Object r11 = r3.get(r10)
            z1.c$d r11 = (p507z1.C7015c.d) r11
            T r13 = r11.f86357a
            boolean r14 = r13 instanceof p507z1.L
            if (r14 == 0) goto L52b
            r14 = r13
            z1.L r14 = (p507z1.L) r14
            D1.f r1 = r14.f86286f
            if (r1 != 0) goto L528
            D1.n r1 = r14.f86284d
            if (r1 != 0) goto L528
            D1.p r1 = r14.f86283c
            if (r1 == 0) goto L522
            goto L528
        L522:
            z1.L r13 = (p507z1.L) r13
            D1.o r1 = r13.f86285e
            if (r1 == 0) goto L52b
        L528:
            r2.add(r11)
        L52b:
            int r10 = r10 + 1
            goto L504
        L52e:
            z1.L r1 = r4.f86331a
            D1.f r4 = r1.f86286f
            if (r4 != 0) goto L544
            D1.n r9 = r1.f86284d
            if (r9 != 0) goto L544
            D1.p r9 = r1.f86283c
            if (r9 == 0) goto L53d
            goto L544
        L53d:
            D1.o r9 = r1.f86285e
            if (r9 == 0) goto L542
            goto L544
        L542:
            r1 = 0
            goto L570
        L544:
            z1.L r30 = new z1.L
            r48 = 0
            r49 = 65475(0xffc3, float:9.175E-41)
            r31 = 0
            r33 = 0
            D1.p r9 = r1.f86283c
            D1.n r10 = r1.f86284d
            D1.o r1 = r1.f86285e
            r39 = 0
            r40 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r47 = 0
            r37 = r1
            r38 = r4
            r35 = r9
            r36 = r10
            r30.<init>(r31, r33, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r47, r48, r49)
            r1 = r30
        L570:
            I1.a r4 = new I1.a
            r9 = r17
            r4.<init>(r7, r9)
            int r9 = r2.size()
            r10 = r16
            if (r9 > r10) goto L5b8
            boolean r9 = r2.isEmpty()
            if (r9 != 0) goto L5b2
            r15 = 0
            java.lang.Object r9 = r2.get(r15)
            z1.c$d r9 = (p507z1.C7015c.d) r9
            T r9 = r9.f86357a
            z1.L r9 = (p507z1.L) r9
            if (r1 != 0) goto L593
            goto L597
        L593:
            z1.L r9 = r1.c(r9)
        L597:
            java.lang.Object r1 = r2.get(r15)
            z1.c$d r1 = (p507z1.C7015c.d) r1
            int r1 = r1.f86358b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r2.get(r15)
            z1.c$d r2 = (p507z1.C7015c.d) r2
            int r2 = r2.f86359c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.invoke(r9, r1, r2)
        L5b2:
            r21 = r6
            r24 = r8
            goto L65c
        L5b8:
            int r9 = r2.size()
            r11 = 2
            int r10 = r9 * 2
            int[] r13 = new int[r10]
            int r14 = r2.size()
            r11 = 0
        L5c6:
            if (r11 >= r14) goto L5e1
            java.lang.Object r17 = r2.get(r11)
            r15 = r17
            z1.c$d r15 = (p507z1.C7015c.d) r15
            r17 = r1
            int r1 = r15.f86358b
            r13[r11] = r1
            int r1 = r11 + r9
            int r15 = r15.f86359c
            r13[r1] = r15
            r1 = 1
            int r11 = r11 + r1
            r1 = r17
            goto L5c6
        L5e1:
            r17 = r1
            r1 = 1
            if (r10 <= r1) goto L5e9
            java.util.Arrays.sort(r13)
        L5e9:
            if (r10 == 0) goto L9b5
            r15 = 0
            r1 = r13[r15]
            r9 = r15
        L5ef:
            if (r9 >= r10) goto L5b2
            r11 = r13[r9]
            if (r11 != r1) goto L600
            r20 = r2
            r21 = r6
            r24 = r8
            r19 = r9
            r16 = 1
            goto L652
        L600:
            int r14 = r2.size()
            r21 = r6
            r6 = r17
        L608:
            if (r15 >= r14) goto L63c
            java.lang.Object r19 = r2.get(r15)
            r20 = r2
            r2 = r19
            z1.c$d r2 = (p507z1.C7015c.d) r2
            r24 = r8
            int r8 = r2.f86358b
            r19 = r9
            int r9 = r2.f86359c
            if (r8 == r9) goto L631
            boolean r8 = p507z1.C7017e.b(r1, r11, r8, r9)
            if (r8 == 0) goto L631
            T r2 = r2.f86357a
            z1.L r2 = (p507z1.L) r2
            if (r6 != 0) goto L62c
        L62a:
            r6 = r2
            goto L631
        L62c:
            z1.L r2 = r6.c(r2)
            goto L62a
        L631:
            r16 = 1
            int r15 = r15 + 1
            r9 = r19
            r2 = r20
            r8 = r24
            goto L608
        L63c:
            r20 = r2
            r24 = r8
            r19 = r9
            r16 = 1
            if (r6 == 0) goto L651
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            r4.invoke(r6, r1, r2)
        L651:
            r1 = r11
        L652:
            int r9 = r19 + 1
            r2 = r20
            r6 = r21
            r8 = r24
            r15 = 0
            goto L5ef
        L65c:
            int r2 = r24.size()
            r4 = 0
            r15 = 0
        L662:
            if (r15 >= r2) goto L7c4
            java.lang.Object r1 = r3.get(r15)
            z1.c$d r1 = (p507z1.C7015c.d) r1
            T r6 = r1.f86357a
            boolean r6 = r6 instanceof p507z1.L
            if (r6 == 0) goto L684
            int r6 = r1.f86358b
            if (r6 < 0) goto L684
            int r8 = r7.length()
            if (r6 >= r8) goto L684
            int r8 = r1.f86359c
            if (r8 <= r6) goto L684
            int r9 = r7.length()
            if (r8 <= r9) goto L68d
        L684:
            r17 = r2
            r18 = r12
            r12 = r15
            r6 = r21
            goto L7b8
        L68d:
            T r1 = r1.f86357a
            r9 = r1
            z1.L r9 = (p507z1.L) r9
            K1.a r1 = r9.f86289i
            if (r1 == 0) goto L6a2
            C1.a r10 = new C1.a
            float r1 = r1.f9856a
            r10.<init>(r1)
            r1 = 33
            r7.setSpan(r10, r6, r8, r1)
        L6a2:
            K1.k r10 = r9.f86281a
            long r13 = r10.a()
            I1.b.c(r7, r13, r6, r8)
            V0.v r11 = r10.d()
            float r10 = r10.getAlpha()
            if (r11 == 0) goto L6cd
            boolean r13 = r11 instanceof V0.i0
            if (r13 == 0) goto L6c1
            V0.i0 r11 = (V0.i0) r11
            long r10 = r11.f23277a
            I1.b.c(r7, r10, r6, r8)
            goto L6cd
        L6c1:
            J1.d r13 = new J1.d
            V0.d0 r11 = (V0.d0) r11
            r13.<init>(r11, r10)
            r1 = 33
            r7.setSpan(r13, r6, r8, r1)
        L6cd:
            K1.i r10 = r9.f86292m
            if (r10 == 0) goto L6ef
            C1.l r13 = new C1.l
            int r10 = r10.f9878a
            r16 = 1
            r11 = r10 | 1
            if (r11 != r10) goto L6de
            r14 = 1
        L6dc:
            r11 = 2
            goto L6e0
        L6de:
            r14 = 0
            goto L6dc
        L6e0:
            r1 = r10 | 2
            if (r1 != r10) goto L6e6
            r1 = 1
            goto L6e7
        L6e6:
            r1 = 0
        L6e7:
            r13.<init>(r14, r1)
            r1 = 33
            r7.setSpan(r13, r6, r8, r1)
        L6ef:
            long r13 = r9.f86282b
            r22 = r6
            r18 = r7
            r23 = r8
            r19 = r13
            I1.b.d(r18, r19, r21, r22, r23)
            r6 = r21
            r8 = r22
            r10 = r23
            java.lang.String r13 = r9.f86287g
            if (r13 == 0) goto L711
            C1.b r14 = new C1.b
            r14.<init>(r13)
            r1 = 33
            r7.setSpan(r14, r8, r10, r1)
            goto L713
        L711:
            r1 = 33
        L713:
            K1.l r13 = r9.f86290j
            if (r13 == 0) goto L72b
            android.text.style.ScaleXSpan r14 = new android.text.style.ScaleXSpan
            float r11 = r13.f9882a
            r14.<init>(r11)
            r7.setSpan(r14, r8, r10, r1)
            C1.k r11 = new C1.k
            float r13 = r13.f9883b
            r11.<init>(r13)
            r7.setSpan(r11, r8, r10, r1)
        L72b:
            G1.c r11 = r9.f86291k
            I1.b.e(r7, r11, r8, r10)
            r13 = 16
            r11 = r2
            long r1 = r9.l
            int r13 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r13 == 0) goto L747
            android.text.style.BackgroundColorSpan r13 = new android.text.style.BackgroundColorSpan
            int r1 = F3.m.L(r1)
            r13.<init>(r1)
            r1 = 33
            r7.setSpan(r13, r8, r10, r1)
        L747:
            V0.e0 r2 = r9.f86293n
            if (r2 == 0) goto L784
            C1.j r13 = new C1.j
            r17 = r11
            r14 = r12
            long r11 = r2.f23246a
            int r11 = F3.m.L(r11)
            r18 = r14
            r12 = r15
            long r14 = r2.f23247b
            r19 = 32
            r21 = r2
            long r1 = r14 >> r19
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r22 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r14 & r22
            int r2 = (int) r14
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r14 = r21
            float r14 = r14.f23248c
            int r15 = (r14 > r53 ? 1 : (r14 == r53 ? 0 : -1))
            if (r15 != 0) goto L77b
            r14 = 1
        L77b:
            r13.<init>(r11, r1, r2, r14)
            r1 = 33
            r7.setSpan(r13, r8, r10, r1)
            goto L78b
        L784:
            r17 = r11
            r18 = r12
            r12 = r15
            r1 = 33
        L78b:
            X0.f r2 = r9.f86295p
            if (r2 == 0) goto L797
            J1.c r11 = new J1.c
            r11.<init>(r2)
            r7.setSpan(r11, r8, r10, r1)
        L797:
            long r8 = r9.f86288h
            long r10 = O1.p.b(r8)
            r13 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r10, r13)
            if (r2 != 0) goto L7b7
            long r8 = O1.p.b(r8)
            r10 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r2 = O1.r.a(r8, r10)
            if (r2 == 0) goto L7b8
        L7b7:
            r4 = 1
        L7b8:
            r16 = 1
            int r15 = r12 + 1
            r21 = r6
            r2 = r17
            r12 = r18
            goto L662
        L7c4:
            r18 = r12
            r6 = r21
            if (r4 == 0) goto L837
            int r2 = r24.size()
            r15 = 0
        L7cf:
            if (r15 >= r2) goto L837
            java.lang.Object r4 = r3.get(r15)
            z1.c$d r4 = (p507z1.C7015c.d) r4
            T r8 = r4.f86357a
            z1.c$a r8 = (p507z1.C7015c.a) r8
            boolean r9 = r8 instanceof p507z1.L
            if (r9 == 0) goto L7f3
            int r9 = r4.f86358b
            if (r9 < 0) goto L7f3
            int r10 = r7.length()
            if (r9 >= r10) goto L7f3
            int r4 = r4.f86359c
            if (r4 <= r9) goto L7f3
            int r10 = r7.length()
            if (r4 <= r10) goto L7f7
        L7f3:
            r14 = r2
        L7f4:
            r16 = 1
            goto L833
        L7f7:
            z1.L r8 = (p507z1.L) r8
            long r10 = r8.f86288h
            long r12 = O1.p.b(r10)
            r14 = r2
            r1 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r17 = O1.r.a(r12, r1)
            if (r17 == 0) goto L815
            C1.f r1 = new C1.f
            float r2 = r6.H0(r10)
            r1.<init>(r2)
            goto L82b
        L815:
            r1 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r12 = O1.r.a(r12, r1)
            if (r12 == 0) goto L82a
            C1.e r1 = new C1.e
            float r2 = O1.p.c(r10)
            r1.<init>(r2)
            goto L82b
        L82a:
            r1 = 0
        L82b:
            if (r1 == 0) goto L7f4
            r8 = 33
            r7.setSpan(r1, r9, r4, r8)
            goto L7f4
        L833:
            int r15 = r15 + 1
            r2 = r14
            goto L7cf
        L837:
            r12 = r18
            K1.m r2 = r12.f86423d
            if (r2 == 0) goto L86a
            long r8 = r2.f9885a
            long r10 = O1.p.b(r8)
            r13 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r10, r13)
            if (r2 == 0) goto L853
            float r14 = r6.H0(r8)
            goto L867
        L853:
            r12 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r2 = O1.r.a(r10, r12)
            if (r2 == 0) goto L865
            float r2 = O1.p.c(r8)
            float r14 = r2 * r29
            goto L867
        L865:
            r14 = r53
        L867:
            r26 = r14
            goto L86c
        L86a:
            r26 = r53
        L86c:
            int r2 = r24.size()
            r15 = 0
        L871:
            if (r15 >= r2) goto L8db
            java.lang.Object r4 = r3.get(r15)
            z1.c$d r4 = (p507z1.C7015c.d) r4
            T r8 = r4.f86357a
            boolean r9 = r8 instanceof p507z1.C7021i
            if (r9 == 0) goto L882
            z1.i r8 = (p507z1.C7021i) r8
            goto L883
        L882:
            r8 = 0
        L883:
            if (r8 == 0) goto L8cf
            long r9 = r8.f86371b
            r11 = r29
            float r20 = I1.b.a(r9, r11, r6)
            long r9 = r8.f86372c
            float r21 = I1.b.a(r9, r11, r6)
            long r9 = r8.f86373d
            float r22 = I1.b.a(r9, r11, r6)
            boolean r9 = java.lang.Float.isNaN(r20)
            if (r9 != 0) goto L8ca
            boolean r9 = java.lang.Float.isNaN(r21)
            if (r9 != 0) goto L8ca
            boolean r9 = java.lang.Float.isNaN(r22)
            if (r9 != 0) goto L8ca
            J1.b r18 = new J1.b
            float r9 = r8.f86374e
            X0.f r10 = r8.f86375f
            z1.l r8 = r8.f86370a
            r25 = r6
            r19 = r8
            r23 = r9
            r24 = r10
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
            r6 = r18
            r21 = r25
            int r8 = r4.f86358b
            int r4 = r4.f86359c
            I1.b.f(r7, r6, r8, r4)
            goto L8cc
        L8ca:
            r21 = r6
        L8cc:
            r16 = 1
            goto L8d4
        L8cf:
            r21 = r6
            r11 = r29
            goto L8cc
        L8d4:
            int r15 = r15 + 1
            r29 = r11
            r6 = r21
            goto L871
        L8db:
            r21 = r6
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r15 = 0
        L8e5:
            if (r15 >= r2) goto L9a7
            java.lang.Object r3 = r5.get(r15)
            z1.c$d r3 = (p507z1.C7015c.d) r3
            T r4 = r3.f86357a
            z1.A r4 = (p507z1.A) r4
            int r6 = r3.f86358b
            int r3 = r3.f86359c
            java.lang.Class<R2.i> r8 = R2.i.class
            java.lang.Object[] r8 = r7.getSpans(r6, r3, r8)
            int r9 = r8.length
            r10 = 0
        L8fd:
            if (r10 >= r9) goto L90b
            r11 = r8[r10]
            R2.i r11 = (R2.i) r11
            r7.removeSpan(r11)
            r16 = 1
            int r10 = r10 + 1
            goto L8fd
        L90b:
            C1.i r18 = new C1.i
            long r8 = r4.f86232a
            float r19 = O1.p.c(r8)
            long r8 = r4.f86232a
            long r8 = O1.p.b(r8)
            r13 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r10 = O1.r.a(r8, r13)
            if (r10 == 0) goto L92c
            r10 = 8589934592(0x200000000, double:4.243991582E-314)
            r20 = 0
            goto L93c
        L92c:
            r10 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r8 = O1.r.a(r8, r10)
            if (r8 == 0) goto L93a
            r20 = 1
            goto L93c
        L93a:
            r20 = 2
        L93c:
            long r8 = r4.f86233b
            r23 = r21
            float r21 = O1.p.c(r8)
            long r8 = O1.p.b(r8)
            boolean r12 = O1.r.a(r8, r13)
            if (r12 == 0) goto L951
            r22 = 0
            goto L95c
        L951:
            boolean r8 = O1.r.a(r8, r10)
            if (r8 == 0) goto L95a
            r22 = 1
            goto L95c
        L95a:
            r22 = 2
        L95c:
            int r4 = r4.f86234c
            r8 = 1
            if (r4 != r8) goto L967
            r8 = 2
            r9 = 3
            r12 = 4
            r24 = 0
            goto L98d
        L967:
            r8 = 2
            if (r4 != r8) goto L96f
            r9 = 3
            r12 = 4
            r24 = 1
            goto L98d
        L96f:
            r9 = 3
            if (r4 != r9) goto L976
            r24 = r8
            r12 = 4
            goto L98d
        L976:
            r12 = 4
            if (r4 != r12) goto L97c
            r24 = r9
            goto L98d
        L97c:
            r1 = 5
            if (r4 != r1) goto L982
            r24 = r12
            goto L98d
        L982:
            r1 = 6
            if (r4 != r1) goto L988
            r24 = 5
            goto L98d
        L988:
            r1 = 7
            if (r4 != r1) goto L99f
            r24 = 6
        L98d:
            r18.<init>(r19, r20, r21, r22, r23, r24)
            r1 = r18
            r21 = r23
            r4 = 33
            r7.setSpan(r1, r6, r3, r4)
            r16 = 1
            int r15 = r15 + 1
            goto L8e5
        L99f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid PlaceholderVerticalAlign"
            r0.<init>(r1)
            throw r0
        L9a7:
            r0.f5982h = r7
            A1.q r1 = new A1.q
            H1.g r2 = r0.f5981g
            int r3 = r0.l
            r1.<init>(r7, r2, r3)
            r0.f5983i = r1
            return
        L9b5:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Array is empty."
            r0.<init>(r1)
            throw r0
        L9bd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid TextDirection."
            r0.<init>(r1)
            throw r0
    }

    @Override // p507z1.InterfaceC7034w
    public final boolean a() {
            r2 = this;
            H1.o r0 = r2.f5984j
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.a()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L3f
            boolean r0 = r2.f5985k
            if (r0 != 0) goto L3e
            z1.X r2 = r2.f5976b
            boolean r2 = H1.e.a(r2)
            if (r2 == 0) goto L3e
            H1.i r2 = H1.k.f6002a
            H1.i r2 = H1.k.f6002a
            z0.D1<java.lang.Boolean> r0 = r2.f5998a
            if (r0 == 0) goto L22
            goto L31
        L22:
            boolean r0 = androidx.emoji2.text.c.d()
            if (r0 == 0) goto L2f
            z0.D1 r0 = r2.a()
            r2.f5998a = r0
            goto L31
        L2f:
            H1.m r0 = H1.l.f6003a
        L31:
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L3e
            goto L3f
        L3e:
            return r1
        L3f:
            r2 = 1
            return r2
    }

    @Override // p507z1.InterfaceC7034w
    public final float b() {
            r0 = this;
            A1.q r0 = r0.f5983i
            float r0 = r0.c()
            return r0
    }

    @Override // p507z1.InterfaceC7034w
    public final float c() {
            r9 = this;
            A1.q r9 = r9.f5983i
            float r0 = r9.f157e
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Ld
            float r9 = r9.f157e
            return r9
        Ld:
            android.text.TextPaint r0 = r9.f154b
            java.util.Locale r1 = r0.getTextLocale()
            java.text.BreakIterator r1 = java.text.BreakIterator.getLineInstance(r1)
            A1.l r2 = new A1.l
            java.lang.CharSequence r3 = r9.f153a
            int r4 = r3.length()
            r2.<init>(r4, r3)
            r1.setText(r2)
            java.util.PriorityQueue r2 = new java.util.PriorityQueue
            A1.p r3 = new A1.p
            r3.<init>()
            r4 = 10
            r2.<init>(r4, r3)
            int r3 = r1.next()
            r5 = 0
        L36:
            r6 = -1
            if (r3 == r6) goto L8c
            int r6 = r2.size()
            if (r6 >= r4) goto L50
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6.<init>(r5, r7)
            r2.add(r6)
            goto L84
        L50:
            java.lang.Object r6 = r2.peek()
            kotlin.Pair r6 = (kotlin.Pair) r6
            if (r6 == 0) goto L84
            java.lang.Object r7 = r6.getSecond()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r6 = r6.getFirst()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r7 = r7 - r6
            int r6 = r3 - r5
            if (r7 >= r6) goto L84
            r2.poll()
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6.<init>(r5, r7)
            r2.add(r6)
        L84:
            int r5 = r1.next()
            r8 = r5
            r5 = r3
            r3 = r8
            goto L36
        L8c:
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L94
            r0 = 0
            goto Lee
        L94:
            java.util.Iterator r1 = r2.iterator()
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lf1
            java.lang.Object r2 = r1.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.component1()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.component2()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.CharSequence r4 = r9.b()
            float r2 = android.text.Layout.getDesiredWidth(r4, r3, r2, r0)
        Lc0:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Led
            java.lang.Object r3 = r1.next()
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.component1()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r3 = r3.component2()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.CharSequence r5 = r9.b()
            float r3 = android.text.Layout.getDesiredWidth(r5, r4, r3, r0)
            float r2 = java.lang.Math.max(r2, r3)
            goto Lc0
        Led:
            r0 = r2
        Lee:
            r9.f157e = r0
            return r0
        Lf1:
            java.util.NoSuchElementException r9 = new java.util.NoSuchElementException
            r9.<init>()
            throw r9
    }
}
