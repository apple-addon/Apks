package p411u1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final u1.b.a a(android.content.res.Resources.Theme r53, android.content.res.Resources r54, android.content.res.XmlResourceParser r55, int r56) throws org.xmlpull.v1.XmlPullParserException {
            r0 = r53
            r1 = r54
            r2 = r55
            r3 = 1
            android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r2)
            c1.a r5 = new c1.a
            r5.<init>(r2)
            int[] r6 = p047c1.b.f36368a
            android.content.res.TypedArray r6 = p253m2.i.e(r1, r0, r4, r6)
            int r7 = r6.getChangingConfigurations()
            r5.b(r7)
            java.lang.String r7 = "autoMirrored"
            boolean r7 = p253m2.i.d(r2, r7)
            r8 = 5
            r9 = 0
            if (r7 != 0) goto L2a
            r19 = r9
            goto L30
        L2a:
            boolean r7 = r6.getBoolean(r8, r9)
            r19 = r7
        L30:
            int r7 = r6.getChangingConfigurations()
            r5.b(r7)
            java.lang.String r7 = "viewportWidth"
            r10 = 7
            r11 = 0
            float r14 = r5.a(r6, r7, r10, r11)
            java.lang.String r7 = "viewportHeight"
            r12 = 8
            float r15 = r5.a(r6, r7, r12, r11)
            int r7 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r7 <= 0) goto L464
            int r7 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r7 <= 0) goto L449
            r7 = 3
            float r13 = r6.getDimension(r7, r11)
            int r10 = r6.getChangingConfigurations()
            r5.b(r10)
            r10 = 2
            float r17 = r6.getDimension(r10, r11)
            int r11 = r6.getChangingConfigurations()
            r5.b(r11)
            boolean r11 = r6.hasValue(r3)
            if (r11 == 0) goto L97
            android.util.TypedValue r11 = new android.util.TypedValue
            r11.<init>()
            r6.getValue(r3, r11)
            int r11 = r11.type
            if (r11 != r10) goto L7e
            long r20 = V0.C2558y.f23311i
            r10 = r20
            goto L99
        L7e:
            android.content.res.ColorStateList r11 = p253m2.i.b(r6, r2, r0)
            int r10 = r6.getChangingConfigurations()
            r5.b(r10)
            if (r11 == 0) goto L94
            int r10 = r11.getDefaultColor()
            long r10 = F3.m.c(r10)
            goto L99
        L94:
            long r10 = V0.C2558y.f23311i
            goto L99
        L97:
            long r10 = V0.C2558y.f23311i
        L99:
            r9 = 6
            r3 = -1
            int r12 = r6.getInt(r9, r3)
            int r9 = r6.getChangingConfigurations()
            r5.b(r9)
            r9 = 9
            if (r12 == r3) goto Lb3
            if (r12 == r7) goto Lc0
            if (r12 == r8) goto Lb3
            if (r12 == r9) goto Lbe
            switch(r12) {
                case 14: goto Lbb;
                case 15: goto Lb8;
                case 16: goto Lb5;
                default: goto Lb3;
            }
        Lb3:
            r12 = r8
            goto Lc1
        Lb5:
            r12 = 12
            goto Lc1
        Lb8:
            r12 = 14
            goto Lc1
        Lbb:
            r12 = 13
            goto Lc1
        Lbe:
            r12 = r9
            goto Lc1
        Lc0:
            r12 = r7
        Lc1:
            android.util.DisplayMetrics r9 = r1.getDisplayMetrics()
            float r9 = r9.density
            float r13 = r13 / r9
            android.util.DisplayMetrics r9 = r1.getDisplayMetrics()
            float r9 = r9.density
            float r17 = r17 / r9
            r6.recycle()
            r18 = r12
            r12 = r13
            r13 = r17
            r6 = 7
            r9 = 0
            r16 = r10
            b1.d$a r10 = new b1.d$a
            r11 = 0
            r27 = 2
            r20 = 1
            r3 = r9
            r9 = r6
            r6 = r27
            r10.<init>(r11, r12, r13, r14, r15, r16, r18, r19, r20)
            r11 = 0
        Leb:
            int r12 = r2.getEventType()
            r13 = 1
            if (r12 == r13) goto L43b
            int r12 = r2.getDepth()
            if (r12 >= r13) goto L100
            int r12 = r2.getEventType()
            if (r12 != r7) goto L100
            goto L43b
        L100:
            android.content.res.XmlResourceParser r12 = r5.f36365a
            int r13 = r12.getEventType()
            java.lang.String r14 = "ImageVector.Builder is single use, create a new instance to create a new ImageVector"
            java.util.ArrayList<b1.d$a$a> r15 = r10.f34839i
            java.lang.String r9 = "group"
            if (r13 == r6) goto L18a
            if (r13 == r7) goto L112
            goto L228
        L112:
            java.lang.String r12 = r12.getName()
            boolean r9 = r9.equals(r12)
            if (r9 == 0) goto L228
            r13 = 1
            int r11 = r11 + r13
            r9 = 0
        L11f:
            if (r9 >= r11) goto L17b
            boolean r12 = r10.f34841k
            if (r12 == 0) goto L128
            p234l1.a.b(r14)
        L128:
            int r12 = r15.size()
            int r12 = r12 - r13
            java.lang.Object r12 = r15.remove(r12)
            b1.d$a$a r12 = (b1.d.a.C0415a) r12
            java.lang.Object r17 = J3.C1330c.b(r13, r15)
            r13 = r17
            b1.d$a$a r13 = (b1.d.a.C0415a) r13
            java.util.ArrayList r13 = r13.f34851j
            b1.k r28 = new b1.k
            java.lang.String r7 = r12.f34842a
            float r6 = r12.f34843b
            float r3 = r12.f34844c
            float r8 = r12.f34845d
            float r2 = r12.f34846e
            r33 = r2
            float r2 = r12.f34847f
            r34 = r2
            float r2 = r12.f34848g
            r35 = r2
            float r2 = r12.f34849h
            r36 = r2
            java.util.List<? extends b1.g> r2 = r12.f34850i
            java.util.ArrayList r12 = r12.f34851j
            r37 = r2
            r31 = r3
            r30 = r6
            r29 = r7
            r32 = r8
            r38 = r12
            r28.<init>(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r2 = r28
            r13.add(r2)
            r22 = 1
            int r9 = r9 + 1
            r2 = r55
            r3 = 0
            r6 = 2
            r7 = 3
            r8 = 5
            r13 = 1
            goto L11f
        L17b:
            r22 = r13
            r8 = 0
            r11 = 0
            r12 = 13
            r13 = 7
        L182:
            r24 = 6
            r25 = -1
            r26 = 9
            goto L42f
        L18a:
            java.lang.String r2 = r12.getName()
            if (r2 == 0) goto L228
            int r3 = r2.hashCode()
            bi.x r37 = p042bi.x.f36258a
            Ji.d r6 = r5.f36367c
            r7 = -1649314686(0xffffffff9db17482, float:-4.6971976E-21)
            java.lang.String r8 = ""
            if (r3 == r7) goto L3b8
            r7 = 3433509(0x346425, float:4.811371E-39)
            r13 = 1065353216(0x3f800000, float:1.0)
            if (r3 == r7) goto L230
            r6 = 98629247(0x5e0f67f, float:2.1155407E-35)
            if (r3 == r6) goto L1ad
            goto L228
        L1ad:
            boolean r2 = r2.equals(r9)
            if (r2 != 0) goto L1b4
            goto L228
        L1b4:
            int[] r2 = p047c1.b.f36369b
            android.content.res.TypedArray r2 = p253m2.i.e(r1, r0, r4, r2)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            java.lang.String r3 = "rotation"
            r6 = 5
            r9 = 0
            float r30 = r5.a(r2, r3, r6, r9)
            r3 = 1
            float r31 = r2.getFloat(r3, r9)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            r6 = 2
            float r32 = r2.getFloat(r6, r9)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            java.lang.String r3 = "scaleX"
            r6 = 3
            float r33 = r5.a(r2, r3, r6, r13)
            java.lang.String r3 = "scaleY"
            r6 = 4
            float r34 = r5.a(r2, r3, r6, r13)
            java.lang.String r3 = "translateX"
            r6 = 6
            float r35 = r5.a(r2, r3, r6, r9)
            java.lang.String r3 = "translateY"
            r6 = 7
            float r36 = r5.a(r2, r3, r6, r9)
            r3 = 0
            java.lang.String r6 = r2.getString(r3)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            if (r6 != 0) goto L20e
            r29 = r8
            goto L210
        L20e:
            r29 = r6
        L210:
            r2.recycle()
            int r2 = p025b1.l.f34960a
            boolean r2 = r10.f34841k
            if (r2 == 0) goto L21c
            p234l1.a.b(r14)
        L21c:
            b1.d$a$a r28 = new b1.d$a$a
            r38 = 512(0x200, float:7.17E-43)
            r28.<init>(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r2 = r28
            r15.add(r2)
        L228:
            r8 = 0
            r12 = 13
            r13 = 7
        L22c:
            r22 = 1
            goto L182
        L230:
            java.lang.String r3 = "path"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L239
            goto L228
        L239:
            int[] r2 = p047c1.b.f36370c
            android.content.res.TypedArray r2 = p253m2.i.e(r1, r0, r4, r2)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            java.lang.String r3 = "http://schemas.android.com/apk/res/android"
            java.lang.String r7 = "pathData"
            java.lang.String r3 = r12.getAttributeValue(r3, r7)
            if (r3 == 0) goto L3b0
            r3 = 0
            java.lang.String r7 = r2.getString(r3)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            if (r7 != 0) goto L262
            r39 = r8
        L260:
            r3 = 2
            goto L265
        L262:
            r39 = r7
            goto L260
        L265:
            java.lang.String r7 = r2.getString(r3)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            if (r7 != 0) goto L277
            int r3 = p025b1.l.f34960a
        L274:
            r40 = r37
            goto L27c
        L277:
            java.util.ArrayList r37 = Ji.d.d(r6, r7)
            goto L274
        L27c:
            java.lang.String r3 = "fillColor"
            r6 = 1
            m2.d r3 = p253m2.i.c(r2, r12, r0, r3, r6)
            int r6 = r2.getChangingConfigurations()
            r5.b(r6)
            java.lang.String r6 = "fillAlpha"
            r7 = 12
            float r43 = r5.a(r2, r6, r7, r13)
            java.lang.String r6 = "strokeLineCap"
            boolean r6 = p253m2.i.d(r12, r6)
            if (r6 != 0) goto L29e
            r6 = -1
            r9 = 8
            goto L2a6
        L29e:
            r6 = -1
            r9 = 8
            int r8 = r2.getInt(r9, r6)
            r6 = r8
        L2a6:
            int r8 = r2.getChangingConfigurations()
            r5.b(r8)
            if (r6 == 0) goto L2b5
            r8 = 1
            if (r6 == r8) goto L2bb
            r8 = 2
            if (r6 == r8) goto L2b8
        L2b5:
            r47 = 0
            goto L2bd
        L2b8:
            r47 = 2
            goto L2bd
        L2bb:
            r47 = 1
        L2bd:
            java.lang.String r6 = "strokeLineJoin"
            boolean r6 = p253m2.i.d(r12, r6)
            if (r6 != 0) goto L2c9
            r6 = -1
            r8 = 9
            goto L2d2
        L2c9:
            r6 = -1
            r8 = 9
            int r23 = r2.getInt(r8, r6)
            r6 = r23
        L2d2:
            int r7 = r2.getChangingConfigurations()
            r5.b(r7)
            if (r6 == 0) goto L2eb
            r7 = 1
            if (r6 == r7) goto L2e7
            r7 = 2
            if (r6 == r7) goto L2e4
        L2e1:
            r48 = 0
            goto L2ed
        L2e4:
            r48 = r7
            goto L2ed
        L2e7:
            r7 = 2
            r48 = 1
            goto L2ed
        L2eb:
            r7 = 2
            goto L2e1
        L2ed:
            r6 = 10
            r7 = 1082130432(0x40800000, float:4.0)
            java.lang.String r8 = "strokeMiterLimit"
            float r49 = r5.a(r2, r8, r6, r7)
            java.lang.String r6 = "strokeColor"
            r7 = 3
            m2.d r6 = p253m2.i.c(r2, r12, r0, r6, r7)
            int r8 = r2.getChangingConfigurations()
            r5.b(r8)
            java.lang.String r8 = "strokeAlpha"
            r7 = 11
            float r45 = r5.a(r2, r8, r7, r13)
            java.lang.String r7 = "strokeWidth"
            r8 = 4
            float r46 = r5.a(r2, r7, r8, r13)
            java.lang.String r7 = "trimPathEnd"
            r8 = 6
            float r51 = r5.a(r2, r7, r8, r13)
            java.lang.String r7 = "trimPathOffset"
            r8 = 0
            r13 = 7
            float r52 = r5.a(r2, r7, r13, r8)
            java.lang.String r7 = "trimPathStart"
            r9 = 5
            float r50 = r5.a(r2, r7, r9, r8)
            java.lang.String r7 = "fillType"
            boolean r7 = p253m2.i.d(r12, r7)
            if (r7 != 0) goto L337
            r12 = 13
            r16 = 0
            goto L33e
        L337:
            r7 = 0
            r12 = 13
            int r16 = r2.getInt(r12, r7)
        L33e:
            int r7 = r2.getChangingConfigurations()
            r5.b(r7)
            r2.recycle()
            android.graphics.Shader r7 = r3.f65041a
            if (r7 == 0) goto L34d
            goto L351
        L34d:
            int r2 = r3.f65043c
            if (r2 == 0) goto L367
        L351:
            if (r7 == 0) goto L35b
            V0.w r2 = new V0.w
            r2.<init>(r7)
        L358:
            r42 = r2
            goto L369
        L35b:
            V0.i0 r2 = new V0.i0
            int r3 = r3.f65043c
            long r8 = F3.m.c(r3)
            r2.<init>(r8)
            goto L358
        L367:
            r42 = 0
        L369:
            android.graphics.Shader r2 = r6.f65041a
            if (r2 == 0) goto L36e
            goto L372
        L36e:
            int r3 = r6.f65043c
            if (r3 == 0) goto L38a
        L372:
            if (r2 == 0) goto L37c
            V0.w r3 = new V0.w
            r3.<init>(r2)
            r44 = r3
            goto L38c
        L37c:
            V0.i0 r2 = new V0.i0
            int r3 = r6.f65043c
            long r8 = F3.m.c(r3)
            r2.<init>(r8)
            r44 = r2
            goto L38c
        L38a:
            r44 = 0
        L38c:
            if (r16 != 0) goto L391
            r41 = 0
            goto L393
        L391:
            r41 = 1
        L393:
            boolean r2 = r10.f34841k
            if (r2 == 0) goto L39a
            p234l1.a.b(r14)
        L39a:
            r3 = 1
            java.lang.Object r2 = J3.C1330c.b(r3, r15)
            b1.d$a$a r2 = (b1.d.a.C0415a) r2
            java.util.ArrayList r2 = r2.f34851j
            b1.p r38 = new b1.p
            r38.<init>(r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            r3 = r38
            r2.add(r3)
            r8 = 0
            goto L22c
        L3b0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No path data available"
            r0.<init>(r1)
            throw r0
        L3b8:
            r3 = r8
            r12 = 13
            r13 = 7
            r24 = 6
            r25 = -1
            r26 = 9
            java.lang.String r8 = "clip-path"
            boolean r2 = r2.equals(r8)
            if (r2 != 0) goto L3ce
            r8 = 0
            r22 = 1
            goto L42f
        L3ce:
            int[] r2 = p047c1.b.f36371d
            android.content.res.TypedArray r2 = p253m2.i.e(r1, r0, r4, r2)
            int r8 = r2.getChangingConfigurations()
            r5.b(r8)
            r8 = 0
            java.lang.String r9 = r2.getString(r8)
            int r7 = r2.getChangingConfigurations()
            r5.b(r7)
            if (r9 != 0) goto L3ed
            r39 = r3
        L3eb:
            r3 = 1
            goto L3f0
        L3ed:
            r39 = r9
            goto L3eb
        L3f0:
            java.lang.String r7 = r2.getString(r3)
            int r3 = r2.getChangingConfigurations()
            r5.b(r3)
            if (r7 != 0) goto L402
            int r3 = p025b1.l.f34960a
        L3ff:
            r47 = r37
            goto L407
        L402:
            java.util.ArrayList r37 = Ji.d.d(r6, r7)
            goto L3ff
        L407:
            r2.recycle()
            boolean r2 = r10.f34841k
            if (r2 == 0) goto L411
            p234l1.a.b(r14)
        L411:
            b1.d$a$a r38 = new b1.d$a$a
            r48 = 512(0x200, float:7.17E-43)
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 1065353216(0x3f800000, float:1.0)
            r44 = 1065353216(0x3f800000, float:1.0)
            r45 = 0
            r46 = 0
            r38.<init>(r39, r40, r41, r42, r43, r44, r45, r46, r47, r48)
            r2 = r38
            r15.add(r2)
            r22 = 1
            int r11 = r11 + 1
        L42f:
            r55.next()
            r2 = r55
            r9 = r13
            r3 = 0
            r6 = 2
            r7 = 3
            r8 = 5
            goto Leb
        L43b:
            int r0 = r5.f36366b
            r0 = r56 | r0
            u1.b$a r1 = new u1.b$a
            b1.d r2 = r10.b()
            r1.<init>(r2, r0)
            return r1
        L449:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<VectorGraphic> tag requires viewportHeight > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L464:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<VectorGraphic> tag requires viewportWidth > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final p025b1.d b(int r6, p506z0.InterfaceC6988n r7, int r8) {
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r7.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            z0.J r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r1 = r7.y(r1)
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            android.content.res.Resources$Theme r0 = r0.getTheme()
            android.content.res.Configuration r2 = r1.getConfiguration()
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 1
            r5 = 32
            if (r3 <= r5) goto L27
            boolean r3 = r7.e(r6)
            if (r3 != 0) goto L2b
        L27:
            r8 = r8 & 48
            if (r8 != r5) goto L2d
        L2b:
            r8 = r4
            goto L2e
        L2d:
            r8 = 0
        L2e:
            boolean r3 = r7.O(r1)
            r8 = r8 | r3
            boolean r3 = r7.O(r0)
            r8 = r8 | r3
            boolean r2 = r7.O(r2)
            r8 = r8 | r2
            java.lang.Object r2 = r7.A()
            if (r8 != 0) goto L47
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r8) goto L70
        L47:
            android.util.TypedValue r8 = new android.util.TypedValue
            r8.<init>()
            r1.getValue(r6, r8, r4)
            android.content.res.XmlResourceParser r6 = r1.getXml(r6)
            int r2 = r6.next()
        L57:
            r3 = 2
            if (r2 == r3) goto L61
            if (r2 == r4) goto L61
            int r2 = r6.next()
            goto L57
        L61:
            if (r2 != r3) goto L73
            kotlin.Unit r2 = kotlin.Unit.f62964a
            int r8 = r8.changingConfigurations
            u1.b$a r6 = a(r0, r1, r6, r8)
            b1.d r2 = r6.f76392a
            r7.t(r2)
        L70:
            b1.d r2 = (p025b1.d) r2
            return r2
        L73:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)
            throw r6
    }
}
