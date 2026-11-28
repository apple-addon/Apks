package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Shader f65041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.ColorStateList f65042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65043c;

    public d(android.graphics.Shader r1, android.content.res.ColorStateList r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f65041a = r1
            r0.f65042b = r2
            r0.f65043c = r3
            return
    }

    public static p253m2.d a(int r29, android.content.res.Resources.Theme r30, android.content.res.Resources r31) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
            r0 = r30
            r1 = r31
            java.lang.String r2 = "gradient"
            r3 = r29
            android.content.res.XmlResourceParser r3 = r1.getXml(r3)
            android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r3)
        L10:
            int r5 = r3.next()
            r6 = 2
            r7 = 1
            if (r5 == r6) goto L1b
            if (r5 == r7) goto L1b
            goto L10
        L1b:
            if (r5 != r6) goto L29d
            java.lang.String r5 = r3.getName()
            r5.getClass()
            r8 = 0
            boolean r9 = r5.equals(r2)
            if (r9 != 0) goto L5f
            java.lang.String r2 = "selector"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L41
            android.content.res.ColorStateList r0 = p253m2.c.b(r1, r3, r4, r0)
            m2.d r1 = new m2.d
            int r2 = r0.getDefaultColor()
            r1.<init>(r8, r0, r2)
            return r1
        L41:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": unsupported complex color tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L5f:
            java.lang.String r5 = r3.getName()
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L27d
            int[] r2 = p194j2.a.f59999d
            android.content.res.TypedArray r2 = p253m2.i.e(r1, r0, r4, r2)
            java.lang.String r5 = "http://schemas.android.com/apk/res/android"
            java.lang.String r9 = "startX"
            java.lang.String r9 = r3.getAttributeValue(r5, r9)
            r10 = 0
            if (r9 == 0) goto L7c
            r9 = r7
            goto L7d
        L7c:
            r9 = r10
        L7d:
            r11 = 0
            if (r9 != 0) goto L82
            r13 = r11
            goto L89
        L82:
            r9 = 8
            float r9 = r2.getFloat(r9, r11)
            r13 = r9
        L89:
            java.lang.String r9 = "startY"
            java.lang.String r9 = r3.getAttributeValue(r5, r9)
            if (r9 == 0) goto L99
            r9 = 9
            float r9 = r2.getFloat(r9, r11)
            r14 = r9
            goto L9a
        L99:
            r14 = r11
        L9a:
            java.lang.String r9 = "endX"
            java.lang.String r9 = r3.getAttributeValue(r5, r9)
            if (r9 == 0) goto Laa
            r9 = 10
            float r9 = r2.getFloat(r9, r11)
            r15 = r9
            goto Lab
        Laa:
            r15 = r11
        Lab:
            java.lang.String r9 = "endY"
            java.lang.String r9 = r3.getAttributeValue(r5, r9)
            if (r9 == 0) goto Lbc
            r9 = 11
            float r9 = r2.getFloat(r9, r11)
            r16 = r9
            goto Lbe
        Lbc:
            r16 = r11
        Lbe:
            java.lang.String r9 = "centerX"
            java.lang.String r9 = r3.getAttributeValue(r5, r9)
            if (r9 == 0) goto Lc8
            r9 = r7
            goto Lc9
        Lc8:
            r9 = r10
        Lc9:
            r12 = 3
            if (r9 != 0) goto Lce
            r9 = r11
            goto Ld2
        Lce:
            float r9 = r2.getFloat(r12, r11)
        Ld2:
            java.lang.String r8 = "centerY"
            java.lang.String r8 = r3.getAttributeValue(r5, r8)
            if (r8 == 0) goto Le0
            r8 = 4
            float r8 = r2.getFloat(r8, r11)
            goto Le1
        Le0:
            r8 = r11
        Le1:
            java.lang.String r12 = "type"
            java.lang.String r12 = r3.getAttributeValue(r5, r12)
            if (r12 == 0) goto Leb
            r12 = r7
            goto Lec
        Leb:
            r12 = r10
        Lec:
            if (r12 != 0) goto Lf0
            r12 = r10
            goto Lf4
        Lf0:
            int r12 = r2.getInt(r6, r10)
        Lf4:
            java.lang.String r6 = "startColor"
            java.lang.String r6 = r3.getAttributeValue(r5, r6)
            if (r6 == 0) goto L101
            int r6 = r2.getColor(r10, r10)
            goto L102
        L101:
            r6 = r10
        L102:
            java.lang.String r11 = "centerColor"
            java.lang.String r20 = r3.getAttributeValue(r5, r11)
            if (r20 == 0) goto L10d
            r20 = r7
            goto L10f
        L10d:
            r20 = r10
        L10f:
            java.lang.String r11 = r3.getAttributeValue(r5, r11)
            if (r11 == 0) goto L11b
            r11 = 7
            int r11 = r2.getColor(r11, r10)
            goto L11c
        L11b:
            r11 = r10
        L11c:
            java.lang.String r7 = "endColor"
            java.lang.String r7 = r3.getAttributeValue(r5, r7)
            if (r7 == 0) goto L12c
            r7 = 1
            int r22 = r2.getColor(r7, r10)
            r7 = r22
            goto L12d
        L12c:
            r7 = r10
        L12d:
            java.lang.String r10 = "tileMode"
            java.lang.String r10 = r3.getAttributeValue(r5, r10)
            if (r10 == 0) goto L13f
            r10 = 6
            r22 = r13
            r13 = 0
            int r10 = r2.getInt(r10, r13)
            r13 = r10
            goto L142
        L13f:
            r22 = r13
            r13 = 0
        L142:
            java.lang.String r10 = "gradientRadius"
            java.lang.String r5 = r3.getAttributeValue(r5, r10)
            if (r5 == 0) goto L152
            r5 = 5
            r10 = 0
            float r5 = r2.getFloat(r5, r10)
            r10 = r5
            goto L153
        L152:
            r10 = 0
        L153:
            r2.recycle()
            int r2 = r3.getDepth()
            r5 = 1
            int r2 = r2 + r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r23 = r3
            r3 = 20
            r5.<init>(r3)
            r24 = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r3)
        L16c:
            int r3 = r23.next()
            r25 = r14
            r14 = 1
            if (r3 == r14) goto L1e2
            int r14 = r23.getDepth()
            r26 = r15
            if (r14 >= r2) goto L180
            r15 = 3
            if (r3 == r15) goto L1e4
        L180:
            r15 = 2
            if (r3 == r15) goto L188
        L183:
            r14 = r25
            r15 = r26
            goto L16c
        L188:
            if (r14 > r2) goto L183
            java.lang.String r3 = r23.getName()
            java.lang.String r14 = "item"
            boolean r3 = r3.equals(r14)
            if (r3 != 0) goto L197
            goto L183
        L197:
            int[] r3 = p194j2.a.f60000e
            android.content.res.TypedArray r3 = p253m2.i.e(r1, r0, r4, r3)
            r14 = 0
            boolean r15 = r3.hasValue(r14)
            r14 = 1
            boolean r21 = r3.hasValue(r14)
            if (r15 == 0) goto L1c7
            if (r21 == 0) goto L1c7
            r15 = 0
            int r27 = r3.getColor(r15, r15)
            r15 = 0
            float r28 = r3.getFloat(r14, r15)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r27)
            r10.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r28)
            r5.add(r3)
            goto L183
        L1c7:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r23.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1e2:
            r26 = r15
        L1e4:
            int r0 = r10.size()
            if (r0 <= 0) goto L1f0
            m2.f r0 = new m2.f
            r0.<init>(r10, r5)
            goto L1f1
        L1f0:
            r0 = 0
        L1f1:
            if (r0 == 0) goto L1f5
        L1f3:
            r14 = 1
            goto L203
        L1f5:
            if (r20 == 0) goto L1fd
            m2.f r0 = new m2.f
            r0.<init>(r6, r11, r7)
            goto L1f3
        L1fd:
            m2.f r0 = new m2.f
            r0.<init>(r6, r7)
            goto L1f3
        L203:
            if (r12 == r14) goto L23d
            r15 = 2
            if (r12 == r15) goto L22f
            android.graphics.LinearGradient r12 = new android.graphics.LinearGradient
            if (r13 == r14) goto L216
            if (r13 == r15) goto L213
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L210:
            r19 = r1
            goto L219
        L213:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L210
        L216:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L210
        L219:
            java.lang.Object r1 = r0.f65055a
            r17 = r1
            int[] r17 = (int[]) r17
            java.io.Serializable r0 = r0.f65056b
            r18 = r0
            float[] r18 = (float[]) r18
            r13 = r22
            r14 = r25
            r15 = r26
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            goto L26d
        L22f:
            android.graphics.SweepGradient r12 = new android.graphics.SweepGradient
            java.lang.Object r1 = r0.f65055a
            int[] r1 = (int[]) r1
            java.io.Serializable r0 = r0.f65056b
            float[] r0 = (float[]) r0
            r12.<init>(r9, r8, r1, r0)
            goto L26d
        L23d:
            r19 = 0
            int r1 = (r24 > r19 ? 1 : (r24 == r19 ? 0 : -1))
            if (r1 <= 0) goto L275
            android.graphics.RadialGradient r17 = new android.graphics.RadialGradient
            r14 = 1
            if (r13 == r14) goto L253
            r15 = 2
            if (r13 == r15) goto L250
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L24d:
            r23 = r1
            goto L256
        L250:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L24d
        L253:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L24d
        L256:
            java.lang.Object r1 = r0.f65055a
            r21 = r1
            int[] r21 = (int[]) r21
            java.io.Serializable r0 = r0.f65056b
            r22 = r0
            float[] r22 = (float[]) r22
            r19 = r8
            r18 = r9
            r20 = r24
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r12 = r17
        L26d:
            m2.d r0 = new m2.d
            r1 = 0
            r13 = 0
            r0.<init>(r12, r1, r13)
            return r0
        L275:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "<gradient> tag requires 'gradientRadius' attribute with radial type"
            r0.<init>(r1)
            throw r0
        L27d:
            r23 = r3
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r23.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid gradient color tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L29d:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)
            throw r0
    }

    public final boolean b() {
            r1 = this;
            android.graphics.Shader r0 = r1.f65041a
            if (r0 != 0) goto L10
            android.content.res.ColorStateList r1 = r1.f65042b
            if (r1 == 0) goto L10
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }
}
