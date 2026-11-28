package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static int a(android.content.Context r2, int r3, int r4) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r2 = r2.getTheme()
            r1 = 1
            r2.resolveAttribute(r3, r0, r1)
            int r2 = r0.resourceId
            if (r2 == 0) goto L12
            return r3
        L12:
            return r4
    }

    public static android.content.res.ColorStateList b(android.content.res.TypedArray r3, org.xmlpull.v1.XmlPullParser r4, android.content.res.Resources.Theme r5) {
            java.lang.String r0 = "tint"
            boolean r4 = d(r4, r0)
            if (r4 == 0) goto L4d
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            r0 = 1
            r3.getValue(r0, r4)
            int r1 = r4.type
            r2 = 2
            if (r1 == r2) goto L39
            r2 = 28
            if (r1 < r2) goto L25
            r2 = 31
            if (r1 > r2) goto L25
            int r3 = r4.data
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
            return r3
        L25:
            android.content.res.Resources r4 = r3.getResources()
            r1 = 0
            int r3 = r3.getResourceId(r0, r1)
            java.lang.ThreadLocal<android.util.TypedValue> r0 = p253m2.c.f65040a
            android.content.res.XmlResourceParser r3 = r4.getXml(r3)     // Catch: java.lang.Exception -> L4d
            android.content.res.ColorStateList r3 = p253m2.c.a(r4, r3, r5)     // Catch: java.lang.Exception -> L4d
            return r3
        L39:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to resolve attribute at index 1: "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
        L4d:
            r3 = 0
            return r3
    }

    public static p253m2.d c(android.content.res.TypedArray r3, org.xmlpull.v1.XmlPullParser r4, android.content.res.Resources.Theme r5, java.lang.String r6, int r7) {
            boolean r4 = d(r4, r6)
            r6 = 0
            r0 = 0
            if (r4 == 0) goto L33
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            r3.getValue(r7, r4)
            int r1 = r4.type
            r2 = 28
            if (r1 < r2) goto L22
            r2 = 31
            if (r1 > r2) goto L22
            int r3 = r4.data
            m2.d r4 = new m2.d
            r4.<init>(r6, r6, r3)
            return r4
        L22:
            android.content.res.Resources r4 = r3.getResources()
            int r3 = r3.getResourceId(r7, r0)
            m2.d r3 = p253m2.d.a(r3, r5, r4)     // Catch: java.lang.Exception -> L2f
            goto L30
        L2f:
            r3 = r6
        L30:
            if (r3 == 0) goto L33
            return r3
        L33:
            m2.d r3 = new m2.d
            r3.<init>(r6, r6, r0)
            return r3
    }

    public static boolean d(org.xmlpull.v1.XmlPullParser r1, java.lang.String r2) {
            java.lang.String r0 = "http://schemas.android.com/apk/res/android"
            java.lang.String r1 = r1.getAttributeValue(r0, r2)
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static android.content.res.TypedArray e(android.content.res.Resources r0, android.content.res.Resources.Theme r1, android.util.AttributeSet r2, int[] r3) {
            if (r1 != 0) goto L7
            android.content.res.TypedArray r0 = r0.obtainAttributes(r2, r3)
            return r0
        L7:
            r0 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r3, r0, r0)
            return r0
    }
}
