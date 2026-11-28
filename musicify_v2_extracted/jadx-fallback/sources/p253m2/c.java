package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.ThreadLocal<android.util.TypedValue> f65040a = null;

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            p253m2.c.f65040a = r0
            return
    }

    public static android.content.res.ColorStateList a(android.content.res.Resources r4, android.content.res.XmlResourceParser r5, android.content.res.Resources.Theme r6) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r5)
        L4:
            int r1 = r5.next()
            r2 = 2
            if (r1 == r2) goto Lf
            r3 = 1
            if (r1 == r3) goto Lf
            goto L4
        Lf:
            if (r1 != r2) goto L16
            android.content.res.ColorStateList r4 = b(r4, r5, r0, r6)
            return r4
        L16:
            org.xmlpull.v1.XmlPullParserException r4 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r5 = "No start tag found"
            r4.<init>(r5)
            throw r4
    }

    public static android.content.res.ColorStateList b(android.content.res.Resources r19, android.content.res.XmlResourceParser r20, android.util.AttributeSet r21, android.content.res.Resources.Theme r22) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r0 = r19
            r1 = r21
            r2 = r22
            java.lang.String r3 = r20.getName()
            java.lang.String r4 = "selector"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L190
            int r3 = r20.getDepth()
            r4 = 1
            int r3 = r3 + r4
            r5 = 20
            int[][] r6 = new int[r5][]
            int[] r5 = new int[r5]
            r7 = 0
            r8 = r7
        L20:
            int r9 = r20.next()
            if (r9 == r4) goto L17f
            int r10 = r20.getDepth()
            r11 = 3
            if (r10 >= r3) goto L2f
            if (r9 == r11) goto L17f
        L2f:
            r12 = 2
            if (r9 != r12) goto L17c
            if (r10 > r3) goto L17c
            java.lang.String r9 = r20.getName()
            java.lang.String r10 = "item"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L42
            goto L17c
        L42:
            int[] r9 = p194j2.a.f59996a
            if (r2 != 0) goto L4b
            android.content.res.TypedArray r9 = r0.obtainAttributes(r1, r9)
            goto L4f
        L4b:
            android.content.res.TypedArray r9 = r2.obtainStyledAttributes(r1, r9, r7, r7)
        L4f:
            r10 = -1
            int r13 = r9.getResourceId(r7, r10)
            r14 = -65281(0xffffffffffff00ff, float:NaN)
            r15 = 31
            if (r13 == r10) goto L8e
            java.lang.ThreadLocal<android.util.TypedValue> r10 = p253m2.c.f65040a
            java.lang.Object r16 = r10.get()
            android.util.TypedValue r16 = (android.util.TypedValue) r16
            if (r16 != 0) goto L6e
            android.util.TypedValue r12 = new android.util.TypedValue
            r12.<init>()
            r10.set(r12)
            goto L70
        L6e:
            r12 = r16
        L70:
            r0.getValue(r13, r12, r4)
            int r10 = r12.type
            r12 = 28
            if (r10 < r12) goto L7c
            if (r10 > r15) goto L7c
            goto L8e
        L7c:
            android.content.res.XmlResourceParser r10 = r0.getXml(r13)     // Catch: java.lang.Exception -> L89
            android.content.res.ColorStateList r10 = a(r0, r10, r2)     // Catch: java.lang.Exception -> L89
            int r10 = r10.getDefaultColor()     // Catch: java.lang.Exception -> L89
            goto L92
        L89:
            int r10 = r9.getColor(r7, r14)
            goto L92
        L8e:
            int r10 = r9.getColor(r7, r14)
        L92:
            boolean r12 = r9.hasValue(r4)
            r13 = 1065353216(0x3f800000, float:1.0)
            if (r12 == 0) goto L9f
            float r11 = r9.getFloat(r4, r13)
            goto Lab
        L9f:
            boolean r12 = r9.hasValue(r11)
            if (r12 == 0) goto Laa
            float r11 = r9.getFloat(r11, r13)
            goto Lab
        Laa:
            r11 = r13
        Lab:
            int r12 = android.os.Build.VERSION.SDK_INT
            r14 = 4
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r12 < r15) goto Lbe
            r12 = 2
            boolean r15 = r9.hasValue(r12)
            if (r15 == 0) goto Lbe
            float r4 = r9.getFloat(r12, r4)
            goto Lc2
        Lbe:
            float r4 = r9.getFloat(r14, r4)
        Lc2:
            r9.recycle()
            int r9 = r1.getAttributeCount()
            int[] r12 = new int[r9]
            r15 = r7
            r17 = r13
            r13 = r15
        Lcf:
            if (r15 >= r9) goto Lfe
            int r14 = r1.getAttributeNameResource(r15)
            r7 = 16843173(0x10101a5, float:2.3694738E-38)
            if (r14 == r7) goto Lf7
            r7 = 16843551(0x101031f, float:2.3695797E-38)
            if (r14 == r7) goto Lf7
            r7 = 2130968636(0x7f04003c, float:1.7545931E38)
            if (r14 == r7) goto Lf7
            r7 = 2130969363(0x7f040313, float:1.7547406E38)
            if (r14 == r7) goto Lf7
            int r7 = r13 + 1
            r0 = 0
            boolean r18 = r1.getAttributeBooleanValue(r15, r0)
            if (r18 == 0) goto Lf3
            goto Lf4
        Lf3:
            int r14 = -r14
        Lf4:
            r12[r13] = r14
            r13 = r7
        Lf7:
            int r15 = r15 + 1
            r0 = r19
            r7 = 0
            r14 = 4
            goto Lcf
        Lfe:
            int[] r0 = android.util.StateSet.trimStateSet(r12, r13)
            r7 = 0
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 < 0) goto L10f
            r7 = 1120403456(0x42c80000, float:100.0)
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 > 0) goto L10f
            r7 = 1
            goto L110
        L10f:
            r7 = 0
        L110:
            int r9 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r9 != 0) goto L117
            if (r7 != 0) goto L117
            goto L13e
        L117:
            int r9 = android.graphics.Color.alpha(r10)
            float r9 = (float) r9
            float r9 = r9 * r11
            r11 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 + r11
            int r9 = (int) r9
            r11 = 255(0xff, float:3.57E-43)
            r12 = 0
            int r9 = Bd.c.f(r9, r12, r11)
            if (r7 == 0) goto L136
            m2.a r7 = p253m2.a.a(r10)
            float r10 = r7.f65030a
            float r7 = r7.f65031b
            int r10 = p253m2.a.d(r10, r7, r4)
        L136:
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r4 = r4 & r10
            int r7 = r9 << 24
            r10 = r4 | r7
        L13e:
            int r4 = r8 + 1
            int r7 = r5.length
            r9 = 8
            if (r4 <= r7) goto L153
            r7 = 4
            if (r8 > r7) goto L14a
            r7 = r9
            goto L14c
        L14a:
            int r7 = r8 * 2
        L14c:
            int[] r7 = new int[r7]
            r12 = 0
            java.lang.System.arraycopy(r5, r12, r7, r12, r8)
            r5 = r7
        L153:
            r5[r8] = r10
            int r7 = r6.length
            if (r4 <= r7) goto L171
            java.lang.Class r7 = r6.getClass()
            java.lang.Class r7 = r7.getComponentType()
            r10 = 4
            if (r8 > r10) goto L164
            goto L166
        L164:
            int r9 = r8 * 2
        L166:
            java.lang.Object r7 = java.lang.reflect.Array.newInstance(r7, r9)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            r12 = 0
            java.lang.System.arraycopy(r6, r12, r7, r12, r8)
            r6 = r7
        L171:
            r6[r8] = r0
            int[][] r6 = (int[][]) r6
            r0 = r19
            r8 = r4
        L178:
            r4 = 1
            r7 = 0
            goto L20
        L17c:
            r0 = r19
            goto L178
        L17f:
            int[] r0 = new int[r8]
            int[][] r1 = new int[r8][]
            r12 = 0
            java.lang.System.arraycopy(r5, r12, r0, r12, r8)
            java.lang.System.arraycopy(r6, r12, r1, r12, r8)
            android.content.res.ColorStateList r2 = new android.content.res.ColorStateList
            r2.<init>(r1, r0)
            return r2
        L190:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r20.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid color state list tag "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
