package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.ThreadLocal<android.util.TypedValue> f14646c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O4.T f14648b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static O4.N a(android.util.TypedValue r2, O4.N r3, O4.N r4, java.lang.String r5, java.lang.String r6) throws org.xmlpull.v1.XmlPullParserException {
                if (r3 == 0) goto L1e
                if (r3 != r4) goto L5
                goto L1e
            L5:
                org.xmlpull.v1.XmlPullParserException r3 = new org.xmlpull.v1.XmlPullParserException
                java.lang.String r4 = "Type is "
                java.lang.String r0 = " but found "
                java.lang.String r1 = ": "
                java.lang.StringBuilder r4 = A6.m.b(r4, r5, r0, r6, r1)
                int r2 = r2.data
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                r3.<init>(r2)
                throw r3
            L1e:
                if (r3 != 0) goto L21
                return r4
            L21:
                return r3
        }
    }

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            O4.K.f14646c = r0
            return
    }

    public K(android.content.Context r2, O4.T r3) {
            r1 = this;
            java.lang.String r0 = "navigatorProvider"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f14647a = r2
            r1.f14648b = r3
            return
    }

    public static O4.r c(android.content.res.TypedArray r17, android.content.res.Resources r18, int r19) throws org.xmlpull.v1.XmlPullParserException {
            r1 = r17
            r2 = 3
            r3 = 0
            boolean r4 = r1.getBoolean(r2, r3)
            java.lang.ThreadLocal<android.util.TypedValue> r0 = O4.K.f14646c
            java.lang.Object r5 = r0.get()
            android.util.TypedValue r5 = (android.util.TypedValue) r5
            if (r5 != 0) goto L1a
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            r0.set(r5)
        L1a:
            r0 = 2
            java.lang.String r6 = r1.getString(r0)
            r7 = 4
            if (r6 == 0) goto L55
            java.lang.String r9 = r18.getResourcePackageName(r19)
            java.lang.String r0 = "j$"
            java.lang.String r10 = "java"
            boolean r10 = r6.startsWith(r10)
            if (r10 != 0) goto L35
        L30:
            O4.N r0 = O4.N.b.a(r6, r9)
            goto L56
        L35:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L4a
            r10.<init>(r0)     // Catch: java.lang.RuntimeException -> L4a
            java.lang.String r0 = r6.substring(r7)     // Catch: java.lang.RuntimeException -> L4a
            r10.append(r0)     // Catch: java.lang.RuntimeException -> L4a
            java.lang.String r0 = r10.toString()     // Catch: java.lang.RuntimeException -> L4a
            O4.N r0 = O4.N.b.a(r0, r9)     // Catch: java.lang.RuntimeException -> L4a
            goto L56
        L4a:
            r0 = move-exception
            java.lang.Throwable r10 = r0.getCause()
            boolean r10 = r10 instanceof java.lang.ClassNotFoundException
            if (r10 == 0) goto L54
            goto L30
        L54:
            throw r0
        L55:
            r0 = 0
        L56:
            r9 = 1
            boolean r10 = r1.getValue(r9, r5)
            O4.p r11 = O4.N.f14676f
            O4.e r12 = O4.N.l
            O4.Y r13 = O4.N.f14684o
            O4.m r14 = O4.N.f14672b
            O4.i r15 = O4.N.f14679i
            if (r10 == 0) goto L18c
            O4.N$a r10 = O4.N.f14673c
            r16 = r3
            java.lang.String r3 = "' for "
            java.lang.String r8 = "unsupported value '"
            r7 = 16
            if (r0 != r10) goto Lae
            int r1 = r5.resourceId
            if (r1 == 0) goto L7d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L18f
        L7d:
            int r1 = r5.type
            if (r1 != r7) goto L8b
            int r1 = r5.data
            if (r1 != 0) goto L8b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r16)
            goto L18f
        L8b:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            java.lang.CharSequence r4 = r5.string
            r2.append(r4)
            r2.append(r3)
            java.lang.String r0 = r0.b()
            r2.append(r0)
            java.lang.String r0 = ". Must be a reference to a resource."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        Lae:
            int r7 = r5.resourceId
            if (r7 == 0) goto Lde
            if (r0 != 0) goto Lbb
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r0 = r10
            goto L18f
        Lbb:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            java.lang.CharSequence r4 = r5.string
            r2.append(r4)
            r2.append(r3)
            java.lang.String r0 = r0.b()
            r2.append(r0)
            java.lang.String r0 = ". You must use a \"reference\" type to reference other resources."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        Lde:
            if (r0 != r13) goto Le6
            java.lang.String r1 = r1.getString(r9)
            goto L18f
        Le6:
            int r1 = r5.type
            if (r1 == r2) goto L165
            java.lang.String r2 = "float"
            r3 = 4
            if (r1 == r3) goto L158
            r3 = 5
            if (r1 == r3) goto L144
            r3 = 18
            if (r1 == r3) goto L131
            r3 = 16
            if (r1 < r3) goto L11b
            r3 = 31
            if (r1 > r3) goto L11b
            if (r0 != r15) goto L10d
            O4.N r0 = O4.K.a.a(r5, r0, r15, r6, r2)
            int r1 = r5.data
            float r1 = (float) r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L18f
        L10d:
            java.lang.String r1 = "integer"
            O4.N r0 = O4.K.a.a(r5, r0, r14, r6, r1)
            int r1 = r5.data
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L18f
        L11b:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unsupported argument type "
            r1.<init>(r2)
            int r2 = r5.type
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L131:
            java.lang.String r1 = "boolean"
            O4.N r0 = O4.K.a.a(r5, r0, r12, r6, r1)
            int r1 = r5.data
            if (r1 == 0) goto L13d
            r1 = r9
            goto L13f
        L13d:
            r1 = r16
        L13f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L18f
        L144:
            java.lang.String r1 = "dimension"
            O4.N r0 = O4.K.a.a(r5, r0, r14, r6, r1)
            android.util.DisplayMetrics r1 = r18.getDisplayMetrics()
            float r1 = r5.getDimension(r1)
            int r1 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L18f
        L158:
            O4.N r0 = O4.K.a.a(r5, r0, r15, r6, r2)
            float r1 = r5.getFloat()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L18f
        L165:
            java.lang.CharSequence r1 = r5.string
            java.lang.String r1 = r1.toString()
            if (r0 != 0) goto L187
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            r14.d(r1)     // Catch: java.lang.IllegalArgumentException -> L177
            r0 = r14
            goto L187
        L177:
            r11.d(r1)     // Catch: java.lang.IllegalArgumentException -> L17c
            r0 = r11
            goto L187
        L17c:
            r15.d(r1)     // Catch: java.lang.IllegalArgumentException -> L181
            r0 = r15
            goto L187
        L181:
            r12.d(r1)     // Catch: java.lang.IllegalArgumentException -> L186
            r0 = r12
            goto L187
        L186:
            r0 = r13
        L187:
            java.lang.Object r1 = r0.d(r1)
            goto L18f
        L18c:
            r16 = r3
            r1 = 0
        L18f:
            if (r1 == 0) goto L193
            r3 = r9
            goto L196
        L193:
            r3 = r16
            r1 = 0
        L196:
            if (r0 == 0) goto L199
            goto L19a
        L199:
            r0 = 0
        L19a:
            if (r0 != 0) goto L29b
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L1a2
            r8 = r14
            goto L1da
        L1a2:
            boolean r0 = r1 instanceof int[]
            if (r0 == 0) goto L1a9
            O4.k r8 = O4.N.f14674d
            goto L1da
        L1a9:
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto L1af
            r8 = r11
            goto L1da
        L1af:
            boolean r0 = r1 instanceof long[]
            if (r0 == 0) goto L1b6
            O4.n r8 = O4.N.f14677g
            goto L1da
        L1b6:
            boolean r0 = r1 instanceof java.lang.Float
            if (r0 == 0) goto L1bc
            r8 = r15
            goto L1da
        L1bc:
            boolean r0 = r1 instanceof float[]
            if (r0 == 0) goto L1c3
            O4.g r8 = O4.N.f14680j
            goto L1da
        L1c3:
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L1c9
            r8 = r12
            goto L1da
        L1c9:
            boolean r0 = r1 instanceof boolean[]
            if (r0 == 0) goto L1d0
            O4.c r8 = O4.N.f14682m
            goto L1da
        L1d0:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 != 0) goto L1d9
            if (r1 != 0) goto L1d7
            goto L1d9
        L1d7:
            r8 = 0
            goto L1da
        L1d9:
            r8 = r13
        L1da:
            if (r8 != 0) goto L29a
            boolean r0 = r1 instanceof java.lang.Object[]
            if (r0 == 0) goto L1eb
            r0 = r1
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            boolean r0 = r0 instanceof java.lang.String[]
            if (r0 == 0) goto L1eb
            O4.W r0 = O4.N.f14685p
            goto L29b
        L1eb:
            kotlin.jvm.internal.l.d(r1)
            java.lang.Class r0 = r1.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L21f
            java.lang.Class r0 = r1.getClass()
            java.lang.Class r0 = r0.getComponentType()
            kotlin.jvm.internal.l.d(r0)
            java.lang.Class<android.os.Parcelable> r2 = android.os.Parcelable.class
            boolean r0 = r2.isAssignableFrom(r0)
            if (r0 == 0) goto L21f
            O4.N$d r0 = new O4.N$d
            java.lang.Class r2 = r1.getClass()
            java.lang.Class r2 = r2.getComponentType()
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>"
            kotlin.jvm.internal.l.e(r2, r5)
            r0.<init>(r2)
            goto L29b
        L21f:
            java.lang.Class r0 = r1.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L24f
            java.lang.Class r0 = r1.getClass()
            java.lang.Class r0 = r0.getComponentType()
            kotlin.jvm.internal.l.d(r0)
            java.lang.Class<java.io.Serializable> r2 = java.io.Serializable.class
            boolean r0 = r2.isAssignableFrom(r0)
            if (r0 == 0) goto L24f
            O4.N$f r0 = new O4.N$f
            java.lang.Class r2 = r1.getClass()
            java.lang.Class r2 = r2.getComponentType()
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>"
            kotlin.jvm.internal.l.e(r2, r5)
            r0.<init>(r2)
            goto L29b
        L24f:
            boolean r0 = r1 instanceof android.os.Parcelable
            if (r0 == 0) goto L25d
            O4.N$e r0 = new O4.N$e
            java.lang.Class r2 = r1.getClass()
            r0.<init>(r2)
            goto L29b
        L25d:
            boolean r0 = r1 instanceof java.lang.Enum
            if (r0 == 0) goto L26b
            O4.N$c r0 = new O4.N$c
            java.lang.Class r2 = r1.getClass()
            r0.<init>(r2)
            goto L29b
        L26b:
            boolean r0 = r1 instanceof java.io.Serializable
            if (r0 == 0) goto L279
            O4.N$g r0 = new O4.N$g
            java.lang.Class r2 = r1.getClass()
            r0.<init>(r2)
            goto L29b
        L279:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Object of type "
            r2.<init>(r3)
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r2.append(r1)
            java.lang.String r1 = " is not supported for navigation arguments."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L29a:
            r0 = r8
        L29b:
            O4.r r2 = new O4.r
            r2.<init>(r0, r4, r1, r3)
            return r2
    }

    public final O4.G a(android.content.res.Resources r28, android.content.res.XmlResourceParser r29, android.util.AttributeSet r30, int r31) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r30
            r3 = r31
            r4 = 0
            java.lang.String r5 = r29.getName()
            java.lang.String r6 = "getName(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            O4.T r6 = r0.f14648b
            O4.S r5 = r6.b(r5)
            O4.G r5 = r5.a()
            android.content.Context r6 = r0.f14647a
            r5.s(r6, r2)
            int r7 = r29.getDepth()
            r8 = 1
            int r7 = r7 + r8
        L27:
            int r9 = r29.next()
            if (r9 == r8) goto L29a
            int r10 = r29.getDepth()
            r11 = 3
            if (r10 >= r7) goto L36
            if (r9 == r11) goto L29a
        L36:
            r12 = 2
            if (r9 == r12) goto L3a
            goto L27
        L3a:
            if (r10 <= r7) goto L3d
            goto L27
        L3d:
            java.lang.String r9 = r29.getName()
            java.lang.String r10 = "argument"
            boolean r13 = r10.equals(r9)
            int[] r14 = P4.a.f15296b
            java.lang.String r15 = "Arguments must have a name"
            java.lang.String r12 = "obtainAttributes(...)"
            R4.o r8 = r5.f14633b
            if (r13 == 0) goto L77
            android.content.res.TypedArray r9 = r1.obtainAttributes(r2, r14)
            kotlin.jvm.internal.l.f(r9, r12)
            java.lang.String r10 = r9.getString(r4)
            if (r10 == 0) goto L71
            O4.r r11 = c(r9, r1, r3)
            r8.getClass()
            java.util.LinkedHashMap r8 = r8.f16918d
            r8.put(r10, r11)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r9.recycle()
        L6f:
            r8 = 1
            goto L27
        L71:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            r0.<init>(r15)
            throw r0
        L77:
            java.lang.String r13 = "deepLink"
            boolean r13 = r13.equals(r9)
            if (r13 == 0) goto L144
            int[] r9 = P4.a.f15297c
            android.content.res.TypedArray r9 = r1.obtainAttributes(r2, r9)
            kotlin.jvm.internal.l.f(r9, r12)
            java.lang.String r10 = r9.getString(r11)
            r11 = 1
            java.lang.String r12 = r9.getString(r11)
            r11 = 2
            java.lang.String r11 = r9.getString(r11)
            if (r10 == 0) goto L9e
            int r13 = r10.length()
            if (r13 != 0) goto Lae
        L9e:
            if (r12 == 0) goto La6
            int r13 = r12.length()
            if (r13 != 0) goto Lae
        La6:
            if (r11 == 0) goto L13c
            int r13 = r11.length()
            if (r13 == 0) goto L13c
        Lae:
            java.lang.String r13 = "${applicationId}"
            java.lang.String r14 = "getPackageName(...)"
            if (r10 == 0) goto Lc0
            java.lang.String r15 = r6.getPackageName()
            kotlin.jvm.internal.l.f(r15, r14)
            java.lang.String r10 = Gj.w.B(r10, r13, r15)
            goto Lc1
        Lc0:
            r10 = 0
        Lc1:
            if (r12 == 0) goto Le4
            int r15 = r12.length()
            if (r15 != 0) goto Lca
            goto Le4
        Lca:
            java.lang.String r15 = r6.getPackageName()
            kotlin.jvm.internal.l.f(r15, r14)
            java.lang.String r12 = Gj.w.B(r12, r13, r15)
            int r15 = r12.length()
            if (r15 <= 0) goto Ldc
            goto Le5
        Ldc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The NavDeepLink cannot have an empty action."
            r0.<init>(r1)
            throw r0
        Le4:
            r12 = 0
        Le5:
            if (r11 == 0) goto Lf3
            java.lang.String r15 = r6.getPackageName()
            kotlin.jvm.internal.l.f(r15, r14)
            java.lang.String r15 = Gj.w.B(r11, r13, r15)
            goto Lf4
        Lf3:
            r15 = 0
        Lf4:
            O4.E r11 = new O4.E
            r11.<init>(r10, r12, r15)
            r8.getClass()
            java.util.LinkedHashMap r12 = r8.f16918d
            R4.n r13 = new R4.n
            r13.<init>(r11, r4)
            java.util.ArrayList r12 = Bi.e.j(r12, r13)
            boolean r13 = r12.isEmpty()
            if (r13 == 0) goto L119
            java.util.ArrayList r8 = r8.f16917c
            r8.add(r11)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r9.recycle()
            goto L6f
        L119:
            java.lang.String r0 = "Deep link "
            java.lang.String r1 = " can't be used to open destination "
            java.lang.StringBuilder r0 = H.C1151a.h(r0, r10, r1)
            O4.G r1 = r8.f16915a
            r0.append(r1)
            java.lang.String r1 = ".\nFollowing required arguments are missing: "
            r0.append(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L13c:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType"
            r0.<init>(r1)
            throw r0
        L144:
            java.lang.String r8 = "action"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L251
            int[] r8 = P4.a.f15295a
            android.content.res.TypedArray r8 = r6.obtainStyledAttributes(r2, r8, r4, r4)
            int r9 = r8.getResourceId(r4, r4)
            r13 = 1
            int r11 = r8.getResourceId(r13, r4)
            O4.q r13 = new O4.q
            r13.<init>(r11)
            r11 = 4
            boolean r18 = r8.getBoolean(r11, r4)
            r11 = 10
            boolean r19 = r8.getBoolean(r11, r4)
            r11 = 7
            r4 = -1
            int r20 = r8.getResourceId(r11, r4)
            r11 = 8
            r4 = 0
            boolean r21 = r8.getBoolean(r11, r4)
            r11 = 9
            boolean r22 = r8.getBoolean(r11, r4)
            r4 = -1
            r11 = 2
            int r23 = r8.getResourceId(r11, r4)
            r11 = 3
            int r24 = r8.getResourceId(r11, r4)
            r11 = 5
            int r25 = r8.getResourceId(r11, r4)
            r11 = 6
            int r26 = r8.getResourceId(r11, r4)
            O4.L r17 = new O4.L
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r4 = r17
            r13.f14714b = r4
            r4 = 0
            kotlin.Pair[] r11 = new kotlin.Pair[r4]
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r4)
            kotlin.Pair[] r11 = (kotlin.Pair[]) r11
            android.os.Bundle r4 = p352r2.c.a(r11)
            int r11 = r29.getDepth()
            r17 = r6
            r6 = 1
            int r11 = r11 + r6
            r16 = r7
        L1b3:
            int r7 = r29.next()
            if (r7 == r6) goto L207
            int r6 = r29.getDepth()
            r19 = r8
            if (r6 >= r11) goto L1c4
            r8 = 3
            if (r7 == r8) goto L209
        L1c4:
            r8 = 2
            if (r7 == r8) goto L1cb
        L1c7:
            r8 = r19
            r6 = 1
            goto L1b3
        L1cb:
            if (r6 <= r11) goto L1ce
            goto L1c7
        L1ce:
            java.lang.String r6 = r29.getName()
            boolean r6 = r10.equals(r6)
            if (r6 == 0) goto L1fe
            android.content.res.TypedArray r6 = r1.obtainAttributes(r2, r14)
            kotlin.jvm.internal.l.f(r6, r12)
            r7 = 0
            java.lang.String r8 = r6.getString(r7)
            if (r8 == 0) goto L201
            O4.r r7 = c(r6, r1, r3)
            boolean r3 = r7.f14718c
            if (r3 == 0) goto L1f9
            if (r3 == 0) goto L1f9
            java.lang.Object r3 = r7.f14719d
            if (r3 == 0) goto L1f9
            O4.N<java.lang.Object> r7 = r7.f14716a
            r7.e(r4, r8, r3)
        L1f9:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r6.recycle()
        L1fe:
            r3 = r31
            goto L1c7
        L201:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            r0.<init>(r15)
            throw r0
        L207:
            r19 = r8
        L209:
            boolean r3 = r4.isEmpty()
            if (r3 != 0) goto L211
            r13.f14715c = r4
        L211:
            boolean r3 = r5 instanceof O4.C1792b.a
            if (r3 != 0) goto L230
            if (r9 == 0) goto L228
            F.c0<O4.q> r3 = r5.f14636e
            r3.g(r9, r13)
            r19.recycle()
            r3 = r31
            r7 = r16
            r6 = r17
            r4 = 0
            goto L6f
        L228:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot have an action with actionId 0"
            r0.<init>(r1)
            throw r0
        L230:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot add action "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r2 = " to "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L251:
            r17 = r6
            r16 = r7
            java.lang.String r3 = "include"
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto L288
            boolean r3 = r5 instanceof O4.H
            if (r3 == 0) goto L288
            int[] r3 = O4.V.f14706c
            android.content.res.TypedArray r3 = r1.obtainAttributes(r2, r3)
            kotlin.jvm.internal.l.f(r3, r12)
            r4 = 0
            int r6 = r3.getResourceId(r4, r4)
            r7 = r5
            O4.H r7 = (O4.H) r7
            O4.H r6 = r0.b(r6)
            R4.q r7 = r7.f14644g
            r7.a(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r3.recycle()
        L280:
            r3 = r31
            r7 = r16
            r6 = r17
            goto L6f
        L288:
            r4 = 0
            boolean r3 = r5 instanceof O4.H
            if (r3 == 0) goto L280
            r3 = r5
            O4.H r3 = (O4.H) r3
            O4.G r6 = r27.a(r28, r29, r30, r31)
            R4.q r3 = r3.f14644g
            r3.a(r6)
            goto L280
        L29a:
            return r5
    }

    @android.annotation.SuppressLint({"ResourceType"})
    public final O4.H b(int r7) {
            r6 = this;
            android.content.Context r0 = r6.f14647a
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.XmlResourceParser r1 = r0.getXml(r7)
            java.lang.String r2 = "getXml(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r1)
        L13:
            int r3 = r1.next()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            r4 = 2
            if (r3 == r4) goto L1d
            r5 = 1
            if (r3 != r5) goto L13
        L1d:
            if (r3 != r4) goto L58
            java.lang.String r3 = r1.getName()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            O4.G r6 = r6.a(r0, r1, r2, r7)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            boolean r2 = r6 instanceof O4.H     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            if (r2 == 0) goto L38
            O4.H r6 = (O4.H) r6     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            r1.close()
            return r6
        L34:
            r6 = move-exception
            goto L87
        L36:
            r6 = move-exception
            goto L60
        L38:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            r6.<init>()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r2 = "Root element <"
            r6.append(r2)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            r6.append(r3)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r2 = "> did not inflate into a NavGraph"
            r6.append(r2)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            throw r2     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
        L58:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r2 = "No start tag found"
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            throw r6     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
        L60:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L34
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34
            r3.<init>()     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = "Exception inflating "
            r3.append(r4)     // Catch: java.lang.Throwable -> L34
            java.lang.String r7 = r0.getResourceName(r7)     // Catch: java.lang.Throwable -> L34
            r3.append(r7)     // Catch: java.lang.Throwable -> L34
            java.lang.String r7 = " line "
            r3.append(r7)     // Catch: java.lang.Throwable -> L34
            int r7 = r1.getLineNumber()     // Catch: java.lang.Throwable -> L34
            r3.append(r7)     // Catch: java.lang.Throwable -> L34
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Throwable -> L34
            r2.<init>(r7, r6)     // Catch: java.lang.Throwable -> L34
            throw r2     // Catch: java.lang.Throwable -> L34
        L87:
            r1.close()
            throw r6
    }
}
