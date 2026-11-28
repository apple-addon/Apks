package p134g2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f58491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.util.SparseArray<p134g2.a.C0690a> f58494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.util.SparseArray<androidx.constraintlayout.widget.c> f58495e;

    /* JADX INFO: renamed from: g2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0690a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList<g2.a.b> f58497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.constraintlayout.widget.c f58499d;

        public C0690a(android.content.Context r7, android.content.res.XmlResourceParser r8) {
                r6 = this;
                r6.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6.f58497b = r0
                r0 = -1
                r6.f58498c = r0
                android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r8)
                int[] r0 = p134g2.d.f58524t
                android.content.res.TypedArray r8 = r7.obtainStyledAttributes(r8, r0)
                int r0 = r8.getIndexCount()
                r1 = 0
            L1c:
                if (r1 >= r0) goto L67
                int r2 = r8.getIndex(r1)
                if (r2 != 0) goto L2d
                int r3 = r6.f58496a
                int r2 = r8.getResourceId(r2, r3)
                r6.f58496a = r2
                goto L64
            L2d:
                r3 = 1
                if (r2 != r3) goto L64
                int r3 = r6.f58498c
                int r2 = r8.getResourceId(r2, r3)
                r6.f58498c = r2
                android.content.res.Resources r3 = r7.getResources()
                java.lang.String r3 = r3.getResourceTypeName(r2)
                android.content.res.Resources r4 = r7.getResources()
                r4.getResourceName(r2)
                java.lang.String r4 = "layout"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L64
                androidx.constraintlayout.widget.c r3 = new androidx.constraintlayout.widget.c
                r3.<init>()
                r6.f58499d = r3
                android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r7)
                r5 = 0
                android.view.View r2 = r4.inflate(r2, r5)
                androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
                r3.e(r2)
            L64:
                int r1 = r1 + 1
                goto L1c
            L67:
                r8.recycle()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f58500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f58501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f58502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f58503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final androidx.constraintlayout.widget.c f58505f;

        public b(android.content.Context r7, android.content.res.XmlResourceParser r8) {
                r6 = this;
                r6.<init>()
                r0 = 2143289344(0x7fc00000, float:NaN)
                r6.f58500a = r0
                r6.f58501b = r0
                r6.f58502c = r0
                r6.f58503d = r0
                r0 = -1
                r6.f58504e = r0
                android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r8)
                int[] r0 = p134g2.d.f58527x
                android.content.res.TypedArray r8 = r7.obtainStyledAttributes(r8, r0)
                int r0 = r8.getIndexCount()
                r1 = 0
            L1f:
                if (r1 >= r0) goto L8e
                int r2 = r8.getIndex(r1)
                if (r2 != 0) goto L5c
                int r3 = r6.f58504e
                int r2 = r8.getResourceId(r2, r3)
                r6.f58504e = r2
                android.content.res.Resources r3 = r7.getResources()
                java.lang.String r3 = r3.getResourceTypeName(r2)
                android.content.res.Resources r4 = r7.getResources()
                r4.getResourceName(r2)
                java.lang.String r4 = "layout"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L8b
                androidx.constraintlayout.widget.c r3 = new androidx.constraintlayout.widget.c
                r3.<init>()
                r6.f58505f = r3
                android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r7)
                r5 = 0
                android.view.View r2 = r4.inflate(r2, r5)
                androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
                r3.e(r2)
                goto L8b
            L5c:
                r3 = 1
                if (r2 != r3) goto L68
                float r3 = r6.f58503d
                float r2 = r8.getDimension(r2, r3)
                r6.f58503d = r2
                goto L8b
            L68:
                r3 = 2
                if (r2 != r3) goto L74
                float r3 = r6.f58501b
                float r2 = r8.getDimension(r2, r3)
                r6.f58501b = r2
                goto L8b
            L74:
                r3 = 3
                if (r2 != r3) goto L80
                float r3 = r6.f58502c
                float r2 = r8.getDimension(r2, r3)
                r6.f58502c = r2
                goto L8b
            L80:
                r3 = 4
                if (r2 != r3) goto L8b
                float r3 = r6.f58500a
                float r2 = r8.getDimension(r2, r3)
                r6.f58500a = r2
            L8b:
                int r1 = r1 + 1
                goto L1f
            L8e:
                r8.recycle()
                return
        }

        public final boolean a(float r4, float r5) {
                r3 = this;
                float r0 = r3.f58500a
                boolean r1 = java.lang.Float.isNaN(r0)
                r2 = 0
                if (r1 != 0) goto Le
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 >= 0) goto Le
                return r2
            Le:
                float r0 = r3.f58501b
                boolean r1 = java.lang.Float.isNaN(r0)
                if (r1 != 0) goto L1b
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 >= 0) goto L1b
                return r2
            L1b:
                float r0 = r3.f58502c
                boolean r1 = java.lang.Float.isNaN(r0)
                if (r1 != 0) goto L28
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 <= 0) goto L28
                return r2
            L28:
                float r3 = r3.f58503d
                boolean r4 = java.lang.Float.isNaN(r3)
                if (r4 != 0) goto L35
                int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r3 <= 0) goto L35
                return r2
            L35:
                r3 = 1
                return r3
        }
    }

    public a(android.content.Context r8, androidx.constraintlayout.widget.ConstraintLayout r9, int r10) {
            r7 = this;
            r7.<init>()
            r0 = -1
            r7.f58492b = r0
            r7.f58493c = r0
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r7.f58494d = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r7.f58495e = r1
            r7.f58491a = r9
            android.content.res.Resources r9 = r8.getResources()
            android.content.res.XmlResourceParser r9 = r9.getXml(r10)
            int r10 = r9.getEventType()     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            r1 = 0
        L25:
            r2 = 1
            if (r10 == r2) goto La5
            if (r10 == 0) goto L94
            r3 = 2
            if (r10 == r3) goto L2f
            goto L97
        L2f:
            java.lang.String r10 = r9.getName()     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            int r4 = r10.hashCode()     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            r5 = 4
            r6 = 3
            switch(r4) {
                case -1349929691: goto L64;
                case 80204913: goto L5a;
                case 1382829617: goto L51;
                case 1657696882: goto L47;
                case 1901439077: goto L3d;
                default: goto L3c;
            }     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
        L3c:
            goto L6e
        L3d:
            java.lang.String r2 = "Variant"
            boolean r10 = r10.equals(r2)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            if (r10 == 0) goto L6e
            r2 = r6
            goto L6f
        L47:
            java.lang.String r2 = "layoutDescription"
            boolean r10 = r10.equals(r2)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            if (r10 == 0) goto L6e
            r2 = 0
            goto L6f
        L51:
            java.lang.String r4 = "StateSet"
            boolean r10 = r10.equals(r4)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            if (r10 == 0) goto L6e
            goto L6f
        L5a:
            java.lang.String r2 = "State"
            boolean r10 = r10.equals(r2)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            if (r10 == 0) goto L6e
            r2 = r3
            goto L6f
        L64:
            java.lang.String r2 = "ConstraintSet"
            boolean r10 = r10.equals(r2)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            if (r10 == 0) goto L6e
            r2 = r5
            goto L6f
        L6e:
            r2 = r0
        L6f:
            if (r2 == r3) goto L87
            if (r2 == r6) goto L7a
            if (r2 == r5) goto L76
            goto L97
        L76:
            r7.a(r8, r9)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            goto L97
        L7a:
            g2.a$b r10 = new g2.a$b     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            r10.<init>(r8, r9)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            if (r1 == 0) goto L97
            java.util.ArrayList<g2.a$b> r2 = r1.f58497b     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            r2.add(r10)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            goto L97
        L87:
            g2.a$a r1 = new g2.a$a     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            r1.<init>(r8, r9)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            android.util.SparseArray<g2.a$a> r10 = r7.f58494d     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            int r2 = r1.f58496a     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            r10.put(r2, r1)     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            goto L97
        L94:
            r9.getName()     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
        L97:
            int r10 = r9.next()     // Catch: java.io.IOException -> L9c org.xmlpull.v1.XmlPullParserException -> La1
            goto L25
        L9c:
            r7 = move-exception
            r7.printStackTrace()
            goto La5
        La1:
            r7 = move-exception
            r7.printStackTrace()
        La5:
            return
    }

    public final void a(android.content.Context r9, android.content.res.XmlResourceParser r10) {
            r8 = this;
            androidx.constraintlayout.widget.c r0 = new androidx.constraintlayout.widget.c
            r0.<init>()
            int r1 = r10.getAttributeCount()
            r2 = 0
        La:
            if (r2 >= r1) goto L60
            java.lang.String r3 = r10.getAttributeName(r2)
            java.lang.String r4 = r10.getAttributeValue(r2)
            if (r3 == 0) goto L5d
            if (r4 != 0) goto L19
            goto L5d
        L19:
            java.lang.String r5 = "id"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L5d
            java.lang.String r1 = "/"
            boolean r1 = r4.contains(r1)
            r2 = 1
            r3 = -1
            if (r1 == 0) goto L43
            r1 = 47
            int r1 = r4.indexOf(r1)
            int r1 = r1 + r2
            java.lang.String r1 = r4.substring(r1)
            android.content.res.Resources r6 = r9.getResources()
            java.lang.String r7 = r9.getPackageName()
            int r1 = r6.getIdentifier(r1, r5, r7)
            goto L44
        L43:
            r1 = r3
        L44:
            if (r1 != r3) goto L54
            int r3 = r4.length()
            if (r3 <= r2) goto L54
            java.lang.String r1 = r4.substring(r2)
            int r1 = java.lang.Integer.parseInt(r1)
        L54:
            r0.l(r9, r10)
            android.util.SparseArray<androidx.constraintlayout.widget.c> r8 = r8.f58495e
            r8.put(r1, r0)
            return
        L5d:
            int r2 = r2 + 1
            goto La
        L60:
            return
    }
}
