package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.Class<?>[] f24754e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<?>> f24755f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f24756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f24757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W4.f f24758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String[] f24759d;

    static {
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Class<android.util.AttributeSet> r1 = android.util.AttributeSet.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
            W4.e.f24754e = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            W4.e.f24755f = r0
            return
    }

    public e(android.content.Context r3, W4.f r4) {
            r2 = this;
            r2.<init>()
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f24757b = r0
            r2.f24756a = r3
            r2.f24758c = r4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Class<androidx.preference.Preference> r4 = androidx.preference.Preference.class
            java.lang.Package r4 = r4.getPackage()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = "."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<androidx.preference.SwitchPreference> r1 = androidx.preference.SwitchPreference.class
            java.lang.Package r1 = r1.getPackage()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            r2.f24759d = r3
            return
    }

    public final androidx.preference.Preference a(java.lang.String r12, java.lang.String[] r13, android.util.AttributeSet r14) throws java.lang.ClassNotFoundException, android.view.InflateException {
            r11 = this;
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<?>> r0 = W4.e.f24755f
            java.lang.Object r1 = r0.get(r12)
            java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1
            java.lang.String r2 = ": Error inflating class "
            r3 = 1
            if (r1 != 0) goto L6d
            android.content.Context r1 = r11.f24756a     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r4 = 0
            if (r13 == 0) goto L5d
            int r5 = r13.length     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            if (r5 != 0) goto L1a
            goto L5d
        L1a:
            int r5 = r13.length     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r6 = 0
            r7 = r4
            r8 = r6
        L1e:
            if (r7 >= r5) goto L3c
            r9 = r13[r7]     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L38
            r10.<init>()     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L38
            r10.append(r9)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L38
            r10.append(r12)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class r6 = java.lang.Class.forName(r9, r4, r1)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L38
            goto L3c
        L36:
            r11 = move-exception
            goto L78
        L38:
            r8 = move-exception
            int r7 = r7 + 1
            goto L1e
        L3c:
            if (r6 != 0) goto L61
            if (r8 != 0) goto L5c
            android.view.InflateException r11 = new android.view.InflateException     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r13.<init>()     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.String r0 = r14.getPositionDescription()     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r13.append(r0)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r13.append(r2)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r13.append(r12)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r11.<init>(r13)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            throw r11     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
        L5c:
            throw r8     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
        L5d:
            java.lang.Class r6 = java.lang.Class.forName(r12, r4, r1)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
        L61:
            java.lang.Class<?>[] r13 = W4.e.f24754e     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.reflect.Constructor r1 = r6.getConstructor(r13)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r1.setAccessible(r3)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r0.put(r12, r1)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
        L6d:
            java.lang.Object[] r11 = r11.f24757b     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            r11[r3] = r14     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            java.lang.Object r11 = r1.newInstance(r11)     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            androidx.preference.Preference r11 = (androidx.preference.Preference) r11     // Catch: java.lang.Exception -> L36 java.lang.ClassNotFoundException -> L97
            return r11
        L78:
            android.view.InflateException r13 = new android.view.InflateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r14 = r14.getPositionDescription()
            r0.append(r14)
            r0.append(r2)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r13.<init>(r12)
            r13.initCause(r11)
            throw r13
        L97:
            r11 = move-exception
            throw r11
    }

    public final androidx.preference.Preference b(java.lang.String r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 46
            int r0 = r3.indexOf(r0)     // Catch: java.lang.Exception -> L16 java.lang.ClassNotFoundException -> L18 android.view.InflateException -> L5c
            r1 = -1
            if (r1 != r0) goto L10
            java.lang.String[] r0 = r2.f24759d     // Catch: java.lang.Exception -> L16 java.lang.ClassNotFoundException -> L18 android.view.InflateException -> L5c
            androidx.preference.Preference r2 = r2.a(r3, r0, r4)     // Catch: java.lang.Exception -> L16 java.lang.ClassNotFoundException -> L18 android.view.InflateException -> L5c
            return r2
        L10:
            r0 = 0
            androidx.preference.Preference r2 = r2.a(r3, r0, r4)     // Catch: java.lang.Exception -> L16 java.lang.ClassNotFoundException -> L18 android.view.InflateException -> L5c
            return r2
        L16:
            r2 = move-exception
            goto L1a
        L18:
            r2 = move-exception
            goto L3b
        L1a:
            android.view.InflateException r0 = new android.view.InflateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r4.getPositionDescription()
            r1.append(r4)
            java.lang.String r4 = ": Error inflating class "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            r0.initCause(r2)
            throw r0
        L3b:
            android.view.InflateException r0 = new android.view.InflateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r4.getPositionDescription()
            r1.append(r4)
            java.lang.String r4 = ": Error inflating class (not found)"
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            r0.initCause(r2)
            throw r0
        L5c:
            r2 = move-exception
            throw r2
    }

    public final androidx.preference.PreferenceGroup c(android.content.res.XmlResourceParser r6, androidx.preference.PreferenceGroup r7) {
            r5 = this;
            java.lang.Object[] r0 = r5.f24757b
            monitor-enter(r0)
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.Object[] r2 = r5.f24757b     // Catch: java.lang.Throwable -> L31
            android.content.Context r3 = r5.f24756a     // Catch: java.lang.Throwable -> L31
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L31
        Le:
            int r2 = r6.next()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            r3 = 2
            if (r2 == r3) goto L18
            r4 = 1
            if (r2 != r4) goto Le
        L18:
            if (r2 != r3) goto L39
            java.lang.String r2 = r6.getName()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            androidx.preference.Preference r2 = r5.b(r2, r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            androidx.preference.PreferenceGroup r2 = (androidx.preference.PreferenceGroup) r2     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            if (r7 != 0) goto L2c
            W4.f r7 = r5.f24758c     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            r2.u(r7)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            r7 = r2
        L2c:
            r5.d(r6, r7, r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            return r7
        L31:
            r5 = move-exception
            goto L87
        L33:
            r5 = move-exception
            goto L54
        L35:
            r5 = move-exception
            goto L79
        L37:
            r5 = move-exception
            goto L86
        L39:
            android.view.InflateException r5 = new android.view.InflateException     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            r7.<init>()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            java.lang.String r1 = r6.getPositionDescription()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            r7.append(r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            java.lang.String r1 = ": No start tag found!"
            r7.append(r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
            throw r5     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33 org.xmlpull.v1.XmlPullParserException -> L35 android.view.InflateException -> L37
        L54:
            android.view.InflateException r7 = new android.view.InflateException     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r1.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = r6.getPositionDescription()     // Catch: java.lang.Throwable -> L31
            r1.append(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = ": "
            r1.append(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = r5.getMessage()     // Catch: java.lang.Throwable -> L31
            r1.append(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> L31
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L31
            r7.initCause(r5)     // Catch: java.lang.Throwable -> L31
            throw r7     // Catch: java.lang.Throwable -> L31
        L79:
            android.view.InflateException r6 = new android.view.InflateException     // Catch: java.lang.Throwable -> L31
            java.lang.String r7 = r5.getMessage()     // Catch: java.lang.Throwable -> L31
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L31
            r6.initCause(r5)     // Catch: java.lang.Throwable -> L31
            throw r6     // Catch: java.lang.Throwable -> L31
        L86:
            throw r5     // Catch: java.lang.Throwable -> L31
        L87:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r5
    }

    public final void d(android.content.res.XmlResourceParser r11, androidx.preference.Preference r12, android.util.AttributeSet r13) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r10 = this;
            int r0 = r11.getDepth()
        L4:
            int r1 = r11.next()
            r2 = 3
            if (r1 != r2) goto L11
            int r3 = r11.getDepth()
            if (r3 <= r0) goto L158
        L11:
            r3 = 1
            if (r1 == r3) goto L158
            r4 = 2
            if (r1 == r4) goto L18
            goto L4
        L18:
            java.lang.String r1 = r11.getName()
            java.lang.String r4 = "intent"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L3d
            android.content.Context r1 = r10.f24756a     // Catch: java.io.IOException -> L31
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.io.IOException -> L31
            android.content.Intent r1 = android.content.Intent.parseIntent(r1, r11, r13)     // Catch: java.io.IOException -> L31
            r12.f32947y = r1
            goto L4
        L31:
            r10 = move-exception
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r12 = "Error parsing preference"
            r11.<init>(r12)
            r11.initCause(r10)
            throw r11
        L3d:
            java.lang.String r4 = "extra"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L7c
            android.content.Context r1 = r10.f24756a
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r4 = "extra"
            android.os.Bundle r5 = r12.f32911L
            if (r5 != 0) goto L58
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r12.f32911L = r5
        L58:
            android.os.Bundle r5 = r12.f32911L
            r1.parseBundleExtra(r4, r13, r5)
            int r1 = r11.getDepth()     // Catch: java.io.IOException -> L70
        L61:
            int r4 = r11.next()     // Catch: java.io.IOException -> L70
            if (r4 == r3) goto L4
            if (r4 != r2) goto L61
            int r4 = r11.getDepth()     // Catch: java.io.IOException -> L70
            if (r4 > r1) goto L61
            goto L4
        L70:
            r10 = move-exception
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r12 = "Error parsing preference"
            r11.<init>(r12)
            r11.initCause(r10)
            throw r11
        L7c:
            androidx.preference.Preference r1 = r10.b(r1, r13)
            r2 = r12
            androidx.preference.PreferenceGroup r2 = (androidx.preference.PreferenceGroup) r2
            java.util.ArrayList r4 = r2.f32951q0
            boolean r4 = r4.contains(r1)
            if (r4 == 0) goto L8d
            goto L141
        L8d:
            java.lang.String r4 = r1.f32946x
            if (r4 == 0) goto L9d
            r4 = r2
        L92:
            androidx.preference.PreferenceGroup r5 = r4.f32941k0
            if (r5 == 0) goto L98
            r4 = r5
            goto L92
        L98:
            java.lang.String r5 = r1.f32946x
            r4.H(r5)
        L9d:
            int r4 = r1.f32933g
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto Lcb
            boolean r5 = r2.f32952r0
            if (r5 == 0) goto Lc0
            int r5 = r2.f32953s0
            int r6 = r5 + 1
            r2.f32953s0 = r6
            if (r5 == r4) goto Lc0
            r1.f32933g = r5
            androidx.preference.c r4 = r1.f32937i0
            if (r4 == 0) goto Lc0
            android.os.Handler r5 = r4.f33015h
            androidx.preference.c$a r4 = r4.f33016i
            r5.removeCallbacks(r4)
            r5.post(r4)
        Lc0:
            boolean r4 = r1 instanceof androidx.preference.PreferenceGroup
            if (r4 == 0) goto Lcb
            r4 = r1
            androidx.preference.PreferenceGroup r4 = (androidx.preference.PreferenceGroup) r4
            boolean r5 = r2.f32952r0
            r4.f32952r0 = r5
        Lcb:
            java.util.ArrayList r4 = r2.f32951q0
            int r4 = java.util.Collections.binarySearch(r4, r1)
            if (r4 >= 0) goto Ld6
            int r4 = r4 * (-1)
            int r4 = r4 - r3
        Ld6:
            boolean r5 = r2.F()
            boolean r6 = r1.f32918X
            if (r6 != r5) goto Lec
            r5 = r5 ^ 1
            r1.f32918X = r5
            boolean r5 = r1.F()
            r1.s(r5)
            r1.r()
        Lec:
            monitor-enter(r2)
            java.util.ArrayList r5 = r2.f32951q0     // Catch: java.lang.Throwable -> L155
            r5.add(r4, r1)     // Catch: java.lang.Throwable -> L155
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L155
            W4.f r4 = r2.f32923b
            java.lang.String r5 = r1.f32946x
            if (r5 == 0) goto L113
            F.b0<java.lang.String, java.lang.Long> r6 = r2.f32950p0
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L113
            F.b0<java.lang.String, java.lang.Long> r6 = r2.f32950p0
            java.lang.Object r6 = r6.get(r5)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            F.b0<java.lang.String, java.lang.Long> r8 = r2.f32950p0
            r8.remove(r5)
            goto L11c
        L113:
            monitor-enter(r4)
            long r6 = r4.f24761b     // Catch: java.lang.Throwable -> L152
            r8 = 1
            long r8 = r8 + r6
            r4.f24761b = r8     // Catch: java.lang.Throwable -> L152
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L152
        L11c:
            r1.f32925c = r6
            r1.f32927d = r3
            r3 = 0
            r1.u(r4)     // Catch: java.lang.Throwable -> L14e
            r1.f32927d = r3
            androidx.preference.PreferenceGroup r3 = r1.f32941k0
            if (r3 != 0) goto L146
            r1.f32941k0 = r2
            boolean r3 = r2.f32954t0
            if (r3 == 0) goto L133
            r1.t()
        L133:
            androidx.preference.c r2 = r2.f32937i0
            if (r2 == 0) goto L141
            android.os.Handler r3 = r2.f33015h
            androidx.preference.c$a r2 = r2.f33016i
            r3.removeCallbacks(r2)
            r3.post(r2)
        L141:
            r10.d(r11, r1, r13)
            goto L4
        L146:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "This preference already has a parent. You must remove the existing parent before assigning a new one."
            r10.<init>(r11)
            throw r10
        L14e:
            r10 = move-exception
            r1.f32927d = r3
            throw r10
        L152:
            r10 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L152
            throw r10
        L155:
            r10 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L155
            throw r10
        L158:
            return
    }
}
