package p134g2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.SparseArray<g2.f.a> f58532b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList<g2.f.b> f58534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58535c;

        public a(android.content.Context r6, android.content.res.XmlResourceParser r7) {
                r5 = this;
                r5.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r5.f58534b = r0
                r0 = -1
                r5.f58535c = r0
                android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r7)
                int[] r0 = p134g2.d.f58524t
                android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r0)
                int r0 = r7.getIndexCount()
                r1 = 0
            L1c:
                if (r1 >= r0) goto L4f
                int r2 = r7.getIndex(r1)
                if (r2 != 0) goto L2d
                int r3 = r5.f58533a
                int r2 = r7.getResourceId(r2, r3)
                r5.f58533a = r2
                goto L4c
            L2d:
                r3 = 1
                if (r2 != r3) goto L4c
                int r3 = r5.f58535c
                int r2 = r7.getResourceId(r2, r3)
                r5.f58535c = r2
                android.content.res.Resources r3 = r6.getResources()
                java.lang.String r3 = r3.getResourceTypeName(r2)
                android.content.res.Resources r4 = r6.getResources()
                r4.getResourceName(r2)
                java.lang.String r2 = "layout"
                r2.equals(r3)
            L4c:
                int r1 = r1 + 1
                goto L1c
            L4f:
                r7.recycle()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f58536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f58537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f58538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f58539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58540e;

        public b(android.content.Context r6, android.content.res.XmlResourceParser r7) {
                r5 = this;
                r5.<init>()
                r0 = 2143289344(0x7fc00000, float:NaN)
                r5.f58536a = r0
                r5.f58537b = r0
                r5.f58538c = r0
                r5.f58539d = r0
                r0 = -1
                r5.f58540e = r0
                android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r7)
                int[] r0 = p134g2.d.f58527x
                android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r0)
                int r0 = r7.getIndexCount()
                r1 = 0
            L1f:
                if (r1 >= r0) goto L76
                int r2 = r7.getIndex(r1)
                if (r2 != 0) goto L44
                int r3 = r5.f58540e
                int r2 = r7.getResourceId(r2, r3)
                r5.f58540e = r2
                android.content.res.Resources r3 = r6.getResources()
                java.lang.String r3 = r3.getResourceTypeName(r2)
                android.content.res.Resources r4 = r6.getResources()
                r4.getResourceName(r2)
                java.lang.String r2 = "layout"
                r2.equals(r3)
                goto L73
            L44:
                r3 = 1
                if (r2 != r3) goto L50
                float r3 = r5.f58539d
                float r2 = r7.getDimension(r2, r3)
                r5.f58539d = r2
                goto L73
            L50:
                r3 = 2
                if (r2 != r3) goto L5c
                float r3 = r5.f58537b
                float r2 = r7.getDimension(r2, r3)
                r5.f58537b = r2
                goto L73
            L5c:
                r3 = 3
                if (r2 != r3) goto L68
                float r3 = r5.f58538c
                float r2 = r7.getDimension(r2, r3)
                r5.f58538c = r2
                goto L73
            L68:
                r3 = 4
                if (r2 != r3) goto L73
                float r3 = r5.f58536a
                float r2 = r7.getDimension(r2, r3)
                r5.f58536a = r2
            L73:
                int r1 = r1 + 1
                goto L1f
            L76:
                r7.recycle()
                return
        }

        public final boolean a(float r4, float r5) {
                r3 = this;
                float r0 = r3.f58536a
                boolean r1 = java.lang.Float.isNaN(r0)
                r2 = 0
                if (r1 != 0) goto Le
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 >= 0) goto Le
                return r2
            Le:
                float r0 = r3.f58537b
                boolean r1 = java.lang.Float.isNaN(r0)
                if (r1 != 0) goto L1b
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 >= 0) goto L1b
                return r2
            L1b:
                float r0 = r3.f58538c
                boolean r1 = java.lang.Float.isNaN(r0)
                if (r1 != 0) goto L28
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 <= 0) goto L28
                return r2
            L28:
                float r3 = r3.f58539d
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

    public f(android.content.Context r10, android.content.res.XmlResourceParser r11) {
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f58531a = r0
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r9.f58532b = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r11)
            int[] r2 = p134g2.d.f58525u
            android.content.res.TypedArray r1 = r10.obtainStyledAttributes(r1, r2)
            int r2 = r1.getIndexCount()
            r3 = 0
            r4 = r3
        L22:
            if (r4 >= r2) goto L35
            int r5 = r1.getIndex(r4)
            if (r5 != 0) goto L32
            int r6 = r9.f58531a
            int r5 = r1.getResourceId(r5, r6)
            r9.f58531a = r5
        L32:
            int r4 = r4 + 1
            goto L22
        L35:
            r1.recycle()
            int r1 = r11.getEventType()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r2 = 0
        L3d:
            r4 = 1
            if (r1 == r4) goto Lba
            if (r1 == 0) goto La9
            java.lang.String r5 = "StateSet"
            r6 = 3
            r7 = 2
            if (r1 == r7) goto L58
            if (r1 == r6) goto L4c
            goto Lac
        L4c:
            java.lang.String r1 = r11.getName()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            boolean r1 = r5.equals(r1)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r1 == 0) goto Lac
            goto Lba
        L58:
            java.lang.String r1 = r11.getName()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            int r8 = r1.hashCode()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            switch(r8) {
                case 80204913: goto L7f;
                case 1301459538: goto L75;
                case 1382829617: goto L6e;
                case 1901439077: goto L64;
                default: goto L63;
            }     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
        L63:
            goto L89
        L64:
            java.lang.String r4 = "Variant"
            boolean r1 = r1.equals(r4)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r1 == 0) goto L89
            r4 = r6
            goto L8a
        L6e:
            boolean r1 = r1.equals(r5)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r1 == 0) goto L89
            goto L8a
        L75:
            java.lang.String r4 = "LayoutDescription"
            boolean r1 = r1.equals(r4)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r1 == 0) goto L89
            r4 = r3
            goto L8a
        L7f:
            java.lang.String r4 = "State"
            boolean r1 = r1.equals(r4)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r1 == 0) goto L89
            r4 = r7
            goto L8a
        L89:
            r4 = r0
        L8a:
            if (r4 == r7) goto L9c
            if (r4 == r6) goto L8f
            goto Lac
        L8f:
            g2.f$b r1 = new g2.f$b     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r1.<init>(r10, r11)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            if (r2 == 0) goto Lac
            java.util.ArrayList<g2.f$b> r4 = r2.f58534b     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r4.add(r1)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            goto Lac
        L9c:
            g2.f$a r2 = new g2.f$a     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r2.<init>(r10, r11)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            android.util.SparseArray<g2.f$a> r1 = r9.f58532b     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            int r4 = r2.f58533a     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            r1.put(r4, r2)     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            goto Lac
        La9:
            r11.getName()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
        Lac:
            int r1 = r11.next()     // Catch: java.io.IOException -> Lb1 org.xmlpull.v1.XmlPullParserException -> Lb6
            goto L3d
        Lb1:
            r9 = move-exception
            r9.printStackTrace()
            goto Lba
        Lb6:
            r9 = move-exception
            r9.printStackTrace()
        Lba:
            return
    }

    public final int a(int r5) {
            r4 = this;
            r0 = -1
            float r1 = (float) r0
            android.util.SparseArray<g2.f$a> r4 = r4.f58532b
            r2 = 0
            if (r0 != r5) goto L45
            if (r5 != r0) goto L10
            java.lang.Object r4 = r4.valueAt(r2)
            g2.f$a r4 = (g2.f.a) r4
            goto L16
        L10:
            java.lang.Object r4 = r4.get(r0)
            g2.f$a r4 = (g2.f.a) r4
        L16:
            if (r4 != 0) goto L19
            goto L4d
        L19:
            java.util.ArrayList<g2.f$b> r5 = r4.f58534b
            int r3 = r5.size()
            if (r2 >= r3) goto L31
            java.lang.Object r5 = r5.get(r2)
            g2.f$b r5 = (g2.f.b) r5
            boolean r5 = r5.a(r1, r1)
            if (r5 == 0) goto L2e
            goto L32
        L2e:
            int r2 = r2 + 1
            goto L19
        L31:
            r2 = r0
        L32:
            if (r0 != r2) goto L35
            goto L4d
        L35:
            if (r2 != r0) goto L3a
            int r4 = r4.f58535c
            return r4
        L3a:
            java.util.ArrayList<g2.f$b> r4 = r4.f58534b
            java.lang.Object r4 = r4.get(r2)
            g2.f$b r4 = (g2.f.b) r4
            int r4 = r4.f58540e
            return r4
        L45:
            java.lang.Object r4 = r4.get(r5)
            g2.f$a r4 = (g2.f.a) r4
            if (r4 != 0) goto L4e
        L4d:
            return r0
        L4e:
            java.util.ArrayList<g2.f$b> r5 = r4.f58534b
            int r3 = r5.size()
            if (r2 >= r3) goto L66
            java.lang.Object r5 = r5.get(r2)
            g2.f$b r5 = (g2.f.b) r5
            boolean r5 = r5.a(r1, r1)
            if (r5 == 0) goto L63
            goto L67
        L63:
            int r2 = r2 + 1
            goto L4e
        L66:
            r2 = r0
        L67:
            if (r2 != r0) goto L6c
            int r4 = r4.f58535c
            return r4
        L6c:
            java.util.ArrayList<g2.f$b> r4 = r4.f58534b
            java.lang.Object r4 = r4.get(r2)
            g2.f$b r4 = (g2.f.b) r4
            int r4 = r4.f58540e
            return r4
    }
}
