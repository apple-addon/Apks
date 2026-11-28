package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p113f2.q f57737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p134g2.f f57738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f2.s.b f57739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<f2.s.b> f57740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f2.s.b f57741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList<f2.s.b> f57742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.util.SparseArray<androidx.constraintlayout.widget.c> f57743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.Integer> f57744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.util.SparseIntArray f57745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57747k;
    public android.view.MotionEvent l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f2.q.g f57750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f57751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p113f2.y f57752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f57753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f57754s;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.animation.Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ X1.c f57755a;

        public a(X1.c r1) {
                r0 = this;
                r0.<init>()
                r0.f57755a = r1
                return
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float r3) {
                r2 = this;
                X1.c r2 = r2.f57755a
                double r0 = (double) r3
                double r2 = r2.a(r0)
                float r2 = (float) r2
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f57757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.String f57761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f57762g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f57763h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f57764i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final p113f2.s f57765j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final java.util.ArrayList<p113f2.g> f57766k;
        public p113f2.v l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final java.util.ArrayList<f2.s.b.a> f57767m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f57768n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f57769o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f57770p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f57771q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f57772r;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements android.view.View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final f2.s.b f57773a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f57774b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f57775c;

            public a(android.content.Context r3, f2.s.b r4, android.content.res.XmlResourceParser r5) {
                    r2 = this;
                    r2.<init>()
                    r0 = -1
                    r2.f57774b = r0
                    r0 = 17
                    r2.f57775c = r0
                    r2.f57773a = r4
                    android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r5)
                    int[] r5 = p134g2.d.f58521q
                    android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r5)
                    int r4 = r3.getIndexCount()
                    r5 = 0
                L1b:
                    if (r5 >= r4) goto L3a
                    int r0 = r3.getIndex(r5)
                    r1 = 1
                    if (r0 != r1) goto L2d
                    int r1 = r2.f57774b
                    int r0 = r3.getResourceId(r0, r1)
                    r2.f57774b = r0
                    goto L37
                L2d:
                    if (r0 != 0) goto L37
                    int r1 = r2.f57775c
                    int r0 = r3.getInt(r0, r1)
                    r2.f57775c = r0
                L37:
                    int r5 = r5 + 1
                    goto L1b
                L3a:
                    r3.recycle()
                    return
            }

            public final void a(p113f2.q r8, int r9, f2.s.b r10) {
                    r7 = this;
                    int r0 = r7.f57774b
                    r1 = -1
                    if (r0 != r1) goto L6
                    goto La
                L6:
                    android.view.View r8 = r8.findViewById(r0)
                La:
                    if (r8 != 0) goto Ld
                    goto L4f
                Ld:
                    int r0 = r10.f57759d
                    int r10 = r10.f57758c
                    if (r0 != r1) goto L17
                    r8.setOnClickListener(r7)
                    return
                L17:
                    int r1 = r7.f57775c
                    r2 = r1 & 1
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L23
                    if (r9 != r0) goto L23
                    r5 = r3
                    goto L24
                L23:
                    r5 = r4
                L24:
                    r6 = r1 & 256(0x100, float:3.59E-43)
                    if (r6 == 0) goto L2c
                    if (r9 != r0) goto L2c
                    r6 = r3
                    goto L2d
                L2c:
                    r6 = r4
                L2d:
                    r5 = r5 | r6
                    if (r2 == 0) goto L34
                    if (r9 != r0) goto L34
                    r0 = r3
                    goto L35
                L34:
                    r0 = r4
                L35:
                    r0 = r0 | r5
                    r2 = r1 & 16
                    if (r2 == 0) goto L3e
                    if (r9 != r10) goto L3e
                    r2 = r3
                    goto L3f
                L3e:
                    r2 = r4
                L3f:
                    r0 = r0 | r2
                    r1 = r1 & 4096(0x1000, float:5.74E-42)
                    if (r1 == 0) goto L47
                    if (r9 != r10) goto L47
                    goto L48
                L47:
                    r3 = r4
                L48:
                    r9 = r0 | r3
                    if (r9 == 0) goto L4f
                    r8.setOnClickListener(r7)
                L4f:
                    return
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View r13) {
                    r12 = this;
                    f2.s$b r13 = r12.f57773a
                    f2.s r0 = r13.f57765j
                    f2.q r1 = r0.f57737a
                    boolean r2 = r1.f57664g0
                    if (r2 != 0) goto Lc
                    goto Lb6
                Lc:
                    int r2 = r13.f57759d
                    r3 = 0
                    r4 = 1065353216(0x3f800000, float:1.0)
                    r5 = -1
                    if (r2 != r5) goto L34
                    int r12 = r1.getCurrentState()
                    if (r12 != r5) goto L20
                    int r12 = r13.f57758c
                    r1.G(r12)
                    return
                L20:
                    f2.s$b r2 = new f2.s$b
                    r2.<init>(r0, r13)
                    r2.f57759d = r12
                    int r12 = r13.f57758c
                    r2.f57758c = r12
                    r1.setTransition(r2)
                    r1.r(r4)
                    r1.f57650Y0 = r3
                    return
                L34:
                    f2.s$b r0 = r0.f57739c
                    int r12 = r12.f57775c
                    r2 = r12 & 1
                    r6 = 1
                    r7 = 0
                    if (r2 != 0) goto L45
                    r8 = r12 & 256(0x100, float:3.59E-43)
                    if (r8 == 0) goto L43
                    goto L45
                L43:
                    r8 = r7
                    goto L46
                L45:
                    r8 = r6
                L46:
                    r9 = r12 & 16
                    if (r9 != 0) goto L50
                    r10 = r12 & 4096(0x1000, float:5.74E-42)
                    if (r10 == 0) goto L4f
                    goto L50
                L4f:
                    r6 = r7
                L50:
                    if (r8 == 0) goto L6f
                    if (r6 == 0) goto L6f
                    if (r0 == r13) goto L59
                    r1.setTransition(r13)
                L59:
                    int r10 = r1.getCurrentState()
                    int r11 = r1.getEndState()
                    if (r10 == r11) goto L70
                    float r10 = r1.getProgress()
                    r11 = 1056964608(0x3f000000, float:0.5)
                    int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
                    if (r10 <= 0) goto L6e
                    goto L70
                L6e:
                    r6 = r7
                L6f:
                    r7 = r8
                L70:
                    if (r13 != r0) goto L73
                    goto L84
                L73:
                    int r0 = r13.f57758c
                    int r8 = r13.f57759d
                    if (r8 != r5) goto L7e
                    int r5 = r1.f57656c0
                    if (r5 == r0) goto Lb6
                    goto L84
                L7e:
                    int r5 = r1.f57656c0
                    if (r5 == r8) goto L84
                    if (r5 != r0) goto Lb6
                L84:
                    if (r7 == 0) goto L91
                    if (r2 == 0) goto L91
                    r1.setTransition(r13)
                    r1.r(r4)
                    r1.f57650Y0 = r3
                    return
                L91:
                    r0 = 0
                    if (r6 == 0) goto L9d
                    if (r9 == 0) goto L9d
                    r1.setTransition(r13)
                    r1.r(r0)
                    return
                L9d:
                    if (r7 == 0) goto Laa
                    r2 = r12 & 256(0x100, float:3.59E-43)
                    if (r2 == 0) goto Laa
                    r1.setTransition(r13)
                    r1.setProgress(r4)
                    return
                Laa:
                    if (r6 == 0) goto Lb6
                    r12 = r12 & 4096(0x1000, float:5.74E-42)
                    if (r12 == 0) goto Lb6
                    r1.setTransition(r13)
                    r1.setProgress(r0)
                Lb6:
                    return
            }
        }

        public b(p113f2.s r5, int r6) {
                r4 = this;
                r4.<init>()
                r0 = -1
                r4.f57756a = r0
                r1 = 0
                r4.f57757b = r1
                r4.f57758c = r0
                r4.f57759d = r0
                r4.f57760e = r1
                r2 = 0
                r4.f57761f = r2
                r4.f57762g = r0
                r3 = 400(0x190, float:5.6E-43)
                r4.f57763h = r3
                r3 = 0
                r4.f57764i = r3
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                r4.f57766k = r3
                r4.l = r2
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r4.f57767m = r2
                r4.f57768n = r1
                r4.f57769o = r1
                r4.f57770p = r0
                r4.f57771q = r1
                r4.f57772r = r1
                r4.f57756a = r0
                r4.f57765j = r5
                r0 = 2131364701(0x7f0a0b5d, float:1.8349246E38)
                r4.f57759d = r0
                r4.f57758c = r6
                int r6 = r5.f57746j
                r4.f57763h = r6
                int r5 = r5.f57747k
                r4.f57771q = r5
                return
        }

        public b(p113f2.s r11, android.content.Context r12, android.content.res.XmlResourceParser r13) {
                r10 = this;
                r10.<init>()
                r0 = -1
                r10.f57756a = r0
                r1 = 0
                r10.f57757b = r1
                r10.f57758c = r0
                r10.f57759d = r0
                r10.f57760e = r1
                r2 = 0
                r10.f57761f = r2
                r10.f57762g = r0
                r3 = 400(0x190, float:5.6E-43)
                r10.f57763h = r3
                r3 = 0
                r10.f57764i = r3
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                r10.f57766k = r3
                r10.l = r2
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r10.f57767m = r2
                r10.f57768n = r1
                r10.f57769o = r1
                r10.f57770p = r0
                r10.f57771q = r1
                r10.f57772r = r1
                int r2 = r11.f57746j
                r10.f57763h = r2
                int r2 = r11.f57747k
                r10.f57771q = r2
                r10.f57765j = r11
                android.util.AttributeSet r13 = android.util.Xml.asAttributeSet(r13)
                int[] r2 = p134g2.d.w
                android.content.res.TypedArray r13 = r12.obtainStyledAttributes(r13, r2)
                int r2 = r13.getIndexCount()
                r3 = r1
            L4e:
                r4 = 1
                if (r3 >= r2) goto L174
                int r5 = r13.getIndex(r3)
                android.util.SparseArray<androidx.constraintlayout.widget.c> r6 = r11.f57743g
                r7 = 2
                java.lang.String r8 = "xml"
                java.lang.String r9 = "layout"
                if (r5 != r7) goto L95
                int r4 = r13.getResourceId(r5, r0)
                r10.f57758c = r4
                android.content.res.Resources r4 = r12.getResources()
                int r5 = r10.f57758c
                java.lang.String r4 = r4.getResourceTypeName(r5)
                boolean r5 = r9.equals(r4)
                if (r5 == 0) goto L85
                androidx.constraintlayout.widget.c r4 = new androidx.constraintlayout.widget.c
                r4.<init>()
                int r5 = r10.f57758c
                r4.k(r12, r5)
                int r5 = r10.f57758c
                r6.append(r5, r4)
                goto L170
            L85:
                boolean r4 = r8.equals(r4)
                if (r4 == 0) goto L170
                int r4 = r10.f57758c
                int r4 = r11.i(r12, r4)
                r10.f57758c = r4
                goto L170
            L95:
                r7 = 3
                if (r5 != r7) goto Ld1
                int r4 = r10.f57759d
                int r4 = r13.getResourceId(r5, r4)
                r10.f57759d = r4
                android.content.res.Resources r4 = r12.getResources()
                int r5 = r10.f57759d
                java.lang.String r4 = r4.getResourceTypeName(r5)
                boolean r5 = r9.equals(r4)
                if (r5 == 0) goto Lc1
                androidx.constraintlayout.widget.c r4 = new androidx.constraintlayout.widget.c
                r4.<init>()
                int r5 = r10.f57759d
                r4.k(r12, r5)
                int r5 = r10.f57759d
                r6.append(r5, r4)
                goto L170
            Lc1:
                boolean r4 = r8.equals(r4)
                if (r4 == 0) goto L170
                int r4 = r10.f57759d
                int r4 = r11.i(r12, r4)
                r10.f57759d = r4
                goto L170
            Ld1:
                r6 = 6
                if (r5 != r6) goto L112
                android.util.TypedValue r6 = r13.peekValue(r5)
                int r6 = r6.type
                r8 = -2
                if (r6 != r4) goto Le9
                int r4 = r13.getResourceId(r5, r0)
                r10.f57762g = r4
                if (r4 == r0) goto L170
                r10.f57760e = r8
                goto L170
            Le9:
                if (r6 != r7) goto L109
                java.lang.String r4 = r13.getString(r5)
                r10.f57761f = r4
                if (r4 == 0) goto L170
                java.lang.String r6 = "/"
                int r4 = r4.indexOf(r6)
                if (r4 <= 0) goto L105
                int r4 = r13.getResourceId(r5, r0)
                r10.f57762g = r4
                r10.f57760e = r8
                goto L170
            L105:
                r10.f57760e = r0
                goto L170
            L109:
                int r4 = r10.f57760e
                int r4 = r13.getInteger(r5, r4)
                r10.f57760e = r4
                goto L170
            L112:
                r6 = 4
                r7 = 8
                if (r5 != r6) goto L124
                int r4 = r10.f57763h
                int r4 = r13.getInt(r5, r4)
                r10.f57763h = r4
                if (r4 >= r7) goto L170
                r10.f57763h = r7
                goto L170
            L124:
                if (r5 != r7) goto L12f
                float r4 = r10.f57764i
                float r4 = r13.getFloat(r5, r4)
                r10.f57764i = r4
                goto L170
            L12f:
                if (r5 != r4) goto L13a
                int r4 = r10.f57768n
                int r4 = r13.getInteger(r5, r4)
                r10.f57768n = r4
                goto L170
            L13a:
                if (r5 != 0) goto L145
                int r4 = r10.f57756a
                int r4 = r13.getResourceId(r5, r4)
                r10.f57756a = r4
                goto L170
            L145:
                r4 = 9
                if (r5 != r4) goto L152
                boolean r4 = r10.f57769o
                boolean r4 = r13.getBoolean(r5, r4)
                r10.f57769o = r4
                goto L170
            L152:
                r4 = 7
                if (r5 != r4) goto L15c
                int r4 = r13.getInteger(r5, r0)
                r10.f57770p = r4
                goto L170
            L15c:
                r4 = 5
                if (r5 != r4) goto L166
                int r4 = r13.getInteger(r5, r1)
                r10.f57771q = r4
                goto L170
            L166:
                r4 = 10
                if (r5 != r4) goto L170
                int r4 = r13.getInteger(r5, r1)
                r10.f57772r = r4
            L170:
                int r3 = r3 + 1
                goto L4e
            L174:
                int r11 = r10.f57759d
                if (r11 != r0) goto L17a
                r10.f57757b = r4
            L17a:
                r13.recycle()
                return
        }

        public b(p113f2.s r5, f2.s.b r6) {
                r4 = this;
                r4.<init>()
                r0 = -1
                r4.f57756a = r0
                r1 = 0
                r4.f57757b = r1
                r4.f57758c = r0
                r4.f57759d = r0
                r4.f57760e = r1
                r2 = 0
                r4.f57761f = r2
                r4.f57762g = r0
                r3 = 400(0x190, float:5.6E-43)
                r4.f57763h = r3
                r3 = 0
                r4.f57764i = r3
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                r4.f57766k = r3
                r4.l = r2
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r4.f57767m = r2
                r4.f57768n = r1
                r4.f57769o = r1
                r4.f57770p = r0
                r4.f57771q = r1
                r4.f57772r = r1
                r4.f57765j = r5
                int r5 = r5.f57746j
                r4.f57763h = r5
                if (r6 == 0) goto L5d
                int r5 = r6.f57770p
                r4.f57770p = r5
                int r5 = r6.f57760e
                r4.f57760e = r5
                java.lang.String r5 = r6.f57761f
                r4.f57761f = r5
                int r5 = r6.f57762g
                r4.f57762g = r5
                int r5 = r6.f57763h
                r4.f57763h = r5
                java.util.ArrayList<f2.g> r5 = r6.f57766k
                r4.f57766k = r5
                float r5 = r6.f57764i
                r4.f57764i = r5
                int r5 = r6.f57771q
                r4.f57771q = r5
            L5d:
                return
        }
    }

    public s(android.content.Context r12, p113f2.q r13, int r14) {
            r11 = this;
            r11.<init>()
            r0 = 0
            r11.f57738b = r0
            r11.f57739c = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r11.f57740d = r1
            r11.f57741e = r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r11.f57742f = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r11.f57743g = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r11.f57744h = r2
            android.util.SparseIntArray r2 = new android.util.SparseIntArray
            r2.<init>()
            r11.f57745i = r2
            r2 = 400(0x190, float:5.6E-43)
            r11.f57746j = r2
            r2 = 0
            r11.f57747k = r2
            r11.f57748m = r2
            r11.f57749n = r2
            r11.f57737a = r13
            f2.y r3 = new f2.y
            r3.<init>(r13)
            r11.f57752q = r3
            android.content.res.Resources r13 = r12.getResources()
            android.content.res.XmlResourceParser r13 = r13.getXml(r14)
            int r3 = r13.getEventType()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r4 = r0
        L4e:
            r5 = 1
            if (r3 == r5) goto L17f
            if (r3 == 0) goto L16f
            r6 = 2
            if (r3 == r6) goto L58
            goto L172
        L58:
            java.lang.String r3 = r13.getName()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            int r7 = r3.hashCode()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r8 = 5
            r9 = 4
            r10 = -1
            switch(r7) {
                case -1349929691: goto Lca;
                case -1239391468: goto Lbf;
                case -687739768: goto Lb5;
                case 61998586: goto Laa;
                case 269306229: goto La1;
                case 312750793: goto L97;
                case 327855227: goto L8d;
                case 793277014: goto L83;
                case 1382829617: goto L79;
                case 1942574248: goto L68;
                default: goto L66;
            }     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
        L66:
            goto Ld4
        L68:
            java.lang.String r5 = "include"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = 6
            goto Ld5
        L73:
            r12 = move-exception
            goto L178
        L76:
            r12 = move-exception
            goto L17c
        L79:
            java.lang.String r5 = "StateSet"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = r9
            goto Ld5
        L83:
            java.lang.String r5 = "MotionScene"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = r2
            goto Ld5
        L8d:
            java.lang.String r5 = "OnSwipe"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = r6
            goto Ld5
        L97:
            java.lang.String r5 = "OnClick"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = 3
            goto Ld5
        La1:
            java.lang.String r6 = "Transition"
            boolean r3 = r3.equals(r6)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            goto Ld5
        Laa:
            java.lang.String r5 = "ViewTransition"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = 9
            goto Ld5
        Lb5:
            java.lang.String r5 = "Include"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = 7
            goto Ld5
        Lbf:
            java.lang.String r5 = "KeyFrameSet"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = 8
            goto Ld5
        Lca:
            java.lang.String r5 = "ConstraintSet"
            boolean r3 = r3.equals(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto Ld4
            r5 = r8
            goto Ld5
        Ld4:
            r5 = r10
        Ld5:
            switch(r5) {
                case 0: goto L16b;
                case 1: goto L13c;
                case 2: goto L124;
                case 3: goto L117;
                case 4: goto L10f;
                case 5: goto L10b;
                case 6: goto L106;
                case 7: goto L106;
                case 8: goto Lf8;
                case 9: goto Lda;
                default: goto Ld8;
            }     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
        Ld8:
            goto L172
        Lda:
            f2.x r3 = new f2.x     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.<init>(r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            f2.y r5 = r11.f57752q     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            java.util.ArrayList<f2.x> r6 = r5.f57840b     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r6.add(r3)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r5.f57841c = r0     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            int r5 = r3.f57808b     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r5 != r9) goto Lf1
            p113f2.y.a(r3)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        Lf1:
            if (r5 != r8) goto L172
            p113f2.y.a(r3)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        Lf8:
            f2.g r3 = new f2.g     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.<init>(r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r4 == 0) goto L172
            java.util.ArrayList<f2.g> r5 = r4.f57766k     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r5.add(r3)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L106:
            r11.j(r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L10b:
            r11.h(r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L10f:
            g2.f r3 = new g2.f     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.<init>(r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r11.f57738b = r3     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L117:
            if (r4 == 0) goto L172
            f2.s$b$a r3 = new f2.s$b$a     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.<init>(r12, r4, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            java.util.ArrayList<f2.s$b$a> r5 = r4.f57767m     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r5.add(r3)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L124:
            if (r4 != 0) goto L130
            android.content.res.Resources r3 = r12.getResources()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.getResourceEntryName(r14)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r13.getLineNumber()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
        L130:
            if (r4 == 0) goto L172
            f2.v r3 = new f2.v     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            f2.q r5 = r11.f57737a     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.<init>(r12, r5, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r4.l = r3     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L13c:
            f2.s$b r4 = new f2.s$b     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r4.<init>(r11, r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r1.add(r4)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            f2.s$b r3 = r11.f57739c     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 != 0) goto L157
            boolean r3 = r4.f57757b     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 != 0) goto L157
            r11.f57739c = r4     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            f2.v r3 = r4.l     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto L157
            boolean r5 = r11.f57751p     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.c(r5)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
        L157:
            boolean r3 = r4.f57757b     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 == 0) goto L172
            int r3 = r4.f57758c     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            if (r3 != r10) goto L162
            r11.f57741e = r4     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L167
        L162:
            java.util.ArrayList<f2.s$b> r3 = r11.f57742f     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            r3.add(r4)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
        L167:
            r1.remove(r4)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L16b:
            r11.k(r12, r13)     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L172
        L16f:
            r13.getName()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
        L172:
            int r3 = r13.next()     // Catch: java.io.IOException -> L73 org.xmlpull.v1.XmlPullParserException -> L76
            goto L4e
        L178:
            r12.printStackTrace()
            goto L17f
        L17c:
            r12.printStackTrace()
        L17f:
            android.util.SparseArray<androidx.constraintlayout.widget.c> r12 = r11.f57743g
            androidx.constraintlayout.widget.c r13 = new androidx.constraintlayout.widget.c
            r13.<init>()
            r14 = 2131363761(0x7f0a07b1, float:1.834734E38)
            r12.put(r14, r13)
            java.util.HashMap<java.lang.String, java.lang.Integer> r11 = r11.f57744h
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            java.lang.String r13 = "motion_base"
            r11.put(r13, r12)
            return
    }

    public final boolean a(int r7, p113f2.q r8) {
            r6 = this;
            f2.q$g r0 = r6.f57750o
            if (r0 == 0) goto L6
            goto La3
        L6:
            java.util.ArrayList<f2.s$b> r0 = r6.f57740d
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La3
            java.lang.Object r1 = r0.next()
            f2.s$b r1 = (f2.s.b) r1
            int r2 = r1.f57768n
            if (r2 != 0) goto L1d
            goto Lc
        L1d:
            f2.s$b r3 = r6.f57739c
            r4 = 2
            if (r3 != r1) goto L28
            int r3 = r3.f57772r
            r3 = r3 & r4
            if (r3 == 0) goto L28
            goto Lc
        L28:
            int r3 = r1.f57759d
            r5 = 1
            if (r7 != r3) goto L68
            r3 = 4
            if (r2 == r3) goto L32
            if (r2 != r4) goto L68
        L32:
            f2.q$j r6 = f2.q.j.FINISHED
            r8.setState(r6)
            r8.setTransition(r1)
            int r7 = r1.f57768n
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r7 != r3) goto L51
            r8.r(r0)
            r6 = 0
            r8.f57650Y0 = r6
            f2.q$j r6 = f2.q.j.SETUP
            r8.setState(r6)
            f2.q$j r6 = f2.q.j.MOVING
            r8.setState(r6)
            return r5
        L51:
            r8.setProgress(r0)
            r8.t(r5)
            f2.q$j r7 = f2.q.j.SETUP
            r8.setState(r7)
            f2.q$j r7 = f2.q.j.MOVING
            r8.setState(r7)
            r8.setState(r6)
            r8.z()
            return r5
        L68:
            int r3 = r1.f57758c
            if (r7 != r3) goto Lc
            r3 = 3
            if (r2 == r3) goto L71
            if (r2 != r5) goto Lc
        L71:
            f2.q$j r6 = f2.q.j.FINISHED
            r8.setState(r6)
            r8.setTransition(r1)
            int r7 = r1.f57768n
            r0 = 0
            if (r7 != r3) goto L8c
            r8.r(r0)
            f2.q$j r6 = f2.q.j.SETUP
            r8.setState(r6)
            f2.q$j r6 = f2.q.j.MOVING
            r8.setState(r6)
            return r5
        L8c:
            r8.setProgress(r0)
            r8.t(r5)
            f2.q$j r7 = f2.q.j.SETUP
            r8.setState(r7)
            f2.q$j r7 = f2.q.j.MOVING
            r8.setState(r7)
            r8.setState(r6)
            r8.z()
            return r5
        La3:
            r6 = 0
            return r6
    }

    public final androidx.constraintlayout.widget.c b(int r4) {
            r3 = this;
            android.util.SparseArray<androidx.constraintlayout.widget.c> r0 = r3.f57743g
            g2.f r1 = r3.f57738b
            if (r1 == 0) goto Le
            int r1 = r1.a(r4)
            r2 = -1
            if (r1 == r2) goto Le
            r4 = r1
        Le:
            java.lang.Object r1 = r0.get(r4)
            if (r1 != 0) goto L29
            f2.q r3 = r3.f57737a
            android.content.Context r3 = r3.getContext()
            p113f2.a.b(r3, r4)
            r3 = 0
            int r3 = r0.keyAt(r3)
            java.lang.Object r3 = r0.get(r3)
            androidx.constraintlayout.widget.c r3 = (androidx.constraintlayout.widget.c) r3
            return r3
        L29:
            java.lang.Object r3 = r0.get(r4)
            androidx.constraintlayout.widget.c r3 = (androidx.constraintlayout.widget.c) r3
            return r3
    }

    public final int c(android.content.Context r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r4 = "/"
            boolean r4 = r6.contains(r4)
            r0 = 1
            r1 = -1
            if (r4 == 0) goto L24
            r4 = 47
            int r4 = r6.indexOf(r4)
            int r4 = r4 + r0
            java.lang.String r4 = r6.substring(r4)
            android.content.res.Resources r2 = r5.getResources()
            java.lang.String r3 = "id"
            java.lang.String r5 = r5.getPackageName()
            int r4 = r2.getIdentifier(r4, r3, r5)
            goto L25
        L24:
            r4 = r1
        L25:
            if (r4 != r1) goto L35
            int r5 = r6.length()
            if (r5 <= r0) goto L35
            java.lang.String r4 = r6.substring(r0)
            int r4 = java.lang.Integer.parseInt(r4)
        L35:
            return r4
    }

    public final android.view.animation.Interpolator d() {
            r3 = this;
            f2.s$b r0 = r3.f57739c
            int r1 = r0.f57760e
            r2 = -2
            if (r1 == r2) goto L4d
            r3 = -1
            if (r1 == r3) goto L41
            if (r1 == 0) goto L3b
            r3 = 1
            if (r1 == r3) goto L35
            r3 = 2
            if (r1 == r3) goto L2f
            r3 = 4
            if (r1 == r3) goto L29
            r3 = 5
            if (r1 == r3) goto L23
            r3 = 6
            if (r1 == r3) goto L1d
            r3 = 0
            return r3
        L1d:
            android.view.animation.AnticipateInterpolator r3 = new android.view.animation.AnticipateInterpolator
            r3.<init>()
            return r3
        L23:
            android.view.animation.OvershootInterpolator r3 = new android.view.animation.OvershootInterpolator
            r3.<init>()
            return r3
        L29:
            android.view.animation.BounceInterpolator r3 = new android.view.animation.BounceInterpolator
            r3.<init>()
            return r3
        L2f:
            android.view.animation.DecelerateInterpolator r3 = new android.view.animation.DecelerateInterpolator
            r3.<init>()
            return r3
        L35:
            android.view.animation.AccelerateInterpolator r3 = new android.view.animation.AccelerateInterpolator
            r3.<init>()
            return r3
        L3b:
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            return r3
        L41:
            java.lang.String r3 = r0.f57761f
            X1.c r3 = X1.c.c(r3)
            f2.s$a r0 = new f2.s$a
            r0.<init>(r3)
            return r0
        L4d:
            f2.q r0 = r3.f57737a
            android.content.Context r0 = r0.getContext()
            f2.s$b r3 = r3.f57739c
            int r3 = r3.f57762g
            android.view.animation.Interpolator r3 = android.view.animation.AnimationUtils.loadInterpolator(r0, r3)
            return r3
    }

    public final void e(p113f2.n r2) {
            r1 = this;
            f2.s$b r0 = r1.f57739c
            if (r0 != 0) goto L1e
            f2.s$b r1 = r1.f57741e
            if (r1 == 0) goto L34
            java.util.ArrayList<f2.g> r1 = r1.f57766k
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r1.next()
            f2.g r0 = (p113f2.g) r0
            r0.a(r2)
            goto Le
        L1e:
            java.util.ArrayList<f2.g> r1 = r0.f57766k
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r1.next()
            f2.g r0 = (p113f2.g) r0
            r0.a(r2)
            goto L24
        L34:
            return
    }

    public final float f() {
            r0 = this;
            f2.s$b r0 = r0.f57739c
            if (r0 == 0) goto Lb
            f2.v r0 = r0.l
            if (r0 == 0) goto Lb
            float r0 = r0.f57800t
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final int g() {
            r0 = this;
            f2.s$b r0 = r0.f57739c
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            int r0 = r0.f57759d
            return r0
    }

    public final int h(android.content.Context r18, android.content.res.XmlResourceParser r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 4
            r4 = 3
            r5 = 2
            r7 = 0
            r8 = 1
            androidx.constraintlayout.widget.c r9 = new androidx.constraintlayout.widget.c
            r9.<init>()
            r9.f30297e = r7
            int r10 = r2.getAttributeCount()
            r11 = r7
            r12 = -1
            r13 = -1
        L19:
            if (r11 >= r10) goto Ldb
            java.lang.String r14 = r2.getAttributeName(r11)
            java.lang.String r15 = r2.getAttributeValue(r11)
            r14.getClass()
            int r16 = r14.hashCode()
            switch(r16) {
                case -1496482599: goto L45;
                case -1153153640: goto L3a;
                case 3355: goto L2f;
                default: goto L2d;
            }
        L2d:
            r6 = -1
            goto L4f
        L2f:
            java.lang.String r6 = "id"
            boolean r6 = r14.equals(r6)
            if (r6 != 0) goto L38
            goto L2d
        L38:
            r6 = r5
            goto L4f
        L3a:
            java.lang.String r6 = "constraintRotate"
            boolean r6 = r14.equals(r6)
            if (r6 != 0) goto L43
            goto L2d
        L43:
            r6 = r8
            goto L4f
        L45:
            java.lang.String r6 = "deriveConstraintsFrom"
            boolean r6 = r14.equals(r6)
            if (r6 != 0) goto L4e
            goto L2d
        L4e:
            r6 = r7
        L4f:
            switch(r6) {
                case 0: goto Ld4;
                case 1: goto L77;
                case 2: goto L54;
                default: goto L52;
            }
        L52:
            goto Ld8
        L54:
            int r12 = r0.c(r1, r15)
            r6 = 47
            int r6 = r15.indexOf(r6)
            if (r6 >= 0) goto L61
            goto L66
        L61:
            int r6 = r6 + r8
            java.lang.String r15 = r15.substring(r6)
        L66:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r12)
            java.util.HashMap<java.lang.String, java.lang.Integer> r14 = r0.f57744h
            r14.put(r15, r6)
            java.lang.String r6 = p113f2.a.b(r1, r12)
            r9.f30293a = r6
            goto Ld8
        L77:
            int r6 = java.lang.Integer.parseInt(r15)     // Catch: java.lang.NumberFormatException -> L7f
            r9.f30295c = r6     // Catch: java.lang.NumberFormatException -> L7f
            goto Ld8
        L7f:
            r15.getClass()
            int r6 = r15.hashCode()
            switch(r6) {
                case -768416914: goto Lb7;
                case 3317767: goto Lac;
                case 3387192: goto La1;
                case 108511772: goto L96;
                case 1954540437: goto L8b;
                default: goto L89;
            }
        L89:
            r6 = -1
            goto Lc1
        L8b:
            java.lang.String r6 = "x_right"
            boolean r6 = r15.equals(r6)
            if (r6 != 0) goto L94
            goto L89
        L94:
            r6 = r3
            goto Lc1
        L96:
            java.lang.String r6 = "right"
            boolean r6 = r15.equals(r6)
            if (r6 != 0) goto L9f
            goto L89
        L9f:
            r6 = r4
            goto Lc1
        La1:
            java.lang.String r6 = "none"
            boolean r6 = r15.equals(r6)
            if (r6 != 0) goto Laa
            goto L89
        Laa:
            r6 = r5
            goto Lc1
        Lac:
            java.lang.String r6 = "left"
            boolean r6 = r15.equals(r6)
            if (r6 != 0) goto Lb5
            goto L89
        Lb5:
            r6 = r8
            goto Lc1
        Lb7:
            java.lang.String r6 = "x_left"
            boolean r6 = r15.equals(r6)
            if (r6 != 0) goto Lc0
            goto L89
        Lc0:
            r6 = r7
        Lc1:
            switch(r6) {
                case 0: goto Ld1;
                case 1: goto Lce;
                case 2: goto Lcb;
                case 3: goto Lc8;
                case 4: goto Lc5;
                default: goto Lc4;
            }
        Lc4:
            goto Ld8
        Lc5:
            r9.f30295c = r4
            goto Ld8
        Lc8:
            r9.f30295c = r8
            goto Ld8
        Lcb:
            r9.f30295c = r7
            goto Ld8
        Lce:
            r9.f30295c = r5
            goto Ld8
        Ld1:
            r9.f30295c = r3
            goto Ld8
        Ld4:
            int r13 = r0.c(r1, r15)
        Ld8:
            int r11 = r11 + r8
            goto L19
        Ldb:
            r6 = -1
            if (r12 == r6) goto Lf1
            f2.q r3 = r0.f57737a
            int r3 = r3.f57677r0
            r9.l(r1, r2)
            if (r13 == r6) goto Lec
            android.util.SparseIntArray r1 = r0.f57745i
            r1.put(r12, r13)
        Lec:
            android.util.SparseArray<androidx.constraintlayout.widget.c> r0 = r0.f57743g
            r0.put(r12, r9)
        Lf1:
            return r12
    }

    public final int i(android.content.Context r4, int r5) {
            r3 = this;
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.XmlResourceParser r5 = r0.getXml(r5)
            int r0 = r5.getEventType()     // Catch: java.io.IOException -> L28 org.xmlpull.v1.XmlPullParserException -> L2d
        Lc:
            r1 = 1
            if (r0 == r1) goto L31
            java.lang.String r1 = r5.getName()     // Catch: java.io.IOException -> L28 org.xmlpull.v1.XmlPullParserException -> L2d
            r2 = 2
            if (r2 != r0) goto L23
            java.lang.String r0 = "ConstraintSet"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L28 org.xmlpull.v1.XmlPullParserException -> L2d
            if (r0 == 0) goto L23
            int r3 = r3.h(r4, r5)     // Catch: java.io.IOException -> L28 org.xmlpull.v1.XmlPullParserException -> L2d
            return r3
        L23:
            int r0 = r5.next()     // Catch: java.io.IOException -> L28 org.xmlpull.v1.XmlPullParserException -> L2d
            goto Lc
        L28:
            r3 = move-exception
            r3.printStackTrace()
            goto L31
        L2d:
            r3 = move-exception
            r3.printStackTrace()
        L31:
            r3 = -1
            return r3
    }

    public final void j(android.content.Context r5, android.content.res.XmlResourceParser r6) {
            r4 = this;
            android.util.AttributeSet r6 = android.util.Xml.asAttributeSet(r6)
            int[] r0 = p134g2.d.f58529z
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r6, r0)
            int r0 = r6.getIndexCount()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L22
            int r2 = r6.getIndex(r1)
            if (r2 != 0) goto L1f
            r3 = -1
            int r2 = r6.getResourceId(r2, r3)
            r4.i(r5, r2)
        L1f:
            int r1 = r1 + 1
            goto Lf
        L22:
            r6.recycle()
            return
    }

    public final void k(android.content.Context r5, android.content.res.XmlResourceParser r6) {
            r4 = this;
            android.util.AttributeSet r6 = android.util.Xml.asAttributeSet(r6)
            int[] r0 = p134g2.d.f58520p
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r0)
            int r6 = r5.getIndexCount()
            r0 = 0
            r1 = r0
        L10:
            if (r1 >= r6) goto L33
            int r2 = r5.getIndex(r1)
            if (r2 != 0) goto L27
            int r3 = r4.f57746j
            int r2 = r5.getInt(r2, r3)
            r4.f57746j = r2
            r3 = 8
            if (r2 >= r3) goto L30
            r4.f57746j = r3
            goto L30
        L27:
            r3 = 1
            if (r2 != r3) goto L30
            int r2 = r5.getInteger(r2, r0)
            r4.f57747k = r2
        L30:
            int r1 = r1 + 1
            goto L10
        L33:
            r5.recycle()
            return
    }

    public final void l(int r11, p113f2.q r12) {
            r10 = this;
            android.util.SparseArray<androidx.constraintlayout.widget.c> r0 = r10.f57743g
            java.lang.Object r1 = r0.get(r11)
            androidx.constraintlayout.widget.c r1 = (androidx.constraintlayout.widget.c) r1
            java.lang.String r2 = r1.f30293a
            r1.f30294b = r2
            android.util.SparseIntArray r2 = r10.f57745i
            int r11 = r2.get(r11)
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r2 = r1.f30298f
            if (r11 <= 0) goto Le4
            r10.l(r11, r12)
            java.lang.Object r12 = r0.get(r11)
            androidx.constraintlayout.widget.c r12 = (androidx.constraintlayout.widget.c) r12
            if (r12 != 0) goto L2b
            f2.q r10 = r10.f57737a
            android.content.Context r10 = r10.getContext()
            p113f2.a.b(r10, r11)
            return
        L2b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r1.f30294b
            r10.append(r11)
            java.lang.String r11 = "/"
            r10.append(r11)
            java.lang.String r11 = r12.f30294b
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r1.f30294b = r10
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r10 = r12.f30298f
            java.util.Set r11 = r10.keySet()
            java.util.Iterator r11 = r11.iterator()
        L4f:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L1e0
            java.lang.Object r12 = r11.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            java.lang.Object r0 = r10.get(r12)
            androidx.constraintlayout.widget.c$a r0 = (androidx.constraintlayout.widget.c.a) r0
            boolean r3 = r2.containsKey(r12)
            if (r3 != 0) goto L72
            androidx.constraintlayout.widget.c$a r3 = new androidx.constraintlayout.widget.c$a
            r3.<init>()
            r2.put(r12, r3)
        L72:
            java.lang.Object r12 = r2.get(r12)
            androidx.constraintlayout.widget.c$a r12 = (androidx.constraintlayout.widget.c.a) r12
            if (r12 != 0) goto L7b
            goto L4f
        L7b:
            androidx.constraintlayout.widget.c$b r3 = r12.f30303e
            boolean r4 = r3.f30347b
            if (r4 != 0) goto L86
            androidx.constraintlayout.widget.c$b r4 = r0.f30303e
            r3.a(r4)
        L86:
            androidx.constraintlayout.widget.c$d r3 = r12.f30301c
            boolean r4 = r3.f30398a
            if (r4 != 0) goto La2
            androidx.constraintlayout.widget.c$d r4 = r0.f30301c
            boolean r5 = r4.f30398a
            r3.f30398a = r5
            int r5 = r4.f30399b
            r3.f30399b = r5
            float r5 = r4.f30401d
            r3.f30401d = r5
            float r5 = r4.f30402e
            r3.f30402e = r5
            int r4 = r4.f30400c
            r3.f30400c = r4
        La2:
            androidx.constraintlayout.widget.c$e r3 = r12.f30304f
            boolean r4 = r3.f30404a
            if (r4 != 0) goto Lad
            androidx.constraintlayout.widget.c$e r4 = r0.f30304f
            r3.a(r4)
        Lad:
            androidx.constraintlayout.widget.c$c r3 = r12.f30302d
            boolean r4 = r3.f30386a
            if (r4 != 0) goto Lb8
            androidx.constraintlayout.widget.c$c r4 = r0.f30302d
            r3.a(r4)
        Lb8:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r0.f30305g
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        Lc2:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r5 = r12.f30305g
            boolean r5 = r5.containsKey(r4)
            if (r5 != 0) goto Lc2
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r5 = r12.f30305g
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r6 = r0.f30305g
            java.lang.Object r6 = r6.get(r4)
            androidx.constraintlayout.widget.a r6 = (androidx.constraintlayout.widget.a) r6
            r5.put(r4, r6)
            goto Lc2
        Le4:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = r1.f30294b
            java.lang.String r0 = "  layout"
            java.lang.String r10 = J3.B.a(r10, r11, r0)
            r1.f30294b = r10
            int r10 = r12.getChildCount()
            r11 = 0
        Lf8:
            if (r11 >= r10) goto L1e0
            android.view.View r0 = r12.getChildAt(r11)
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r3 = (androidx.constraintlayout.widget.ConstraintLayout.b) r3
            int r4 = r0.getId()
            boolean r5 = r1.f30297e
            if (r5 == 0) goto L118
            r5 = -1
            if (r4 == r5) goto L110
            goto L118
        L110:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException
            java.lang.String r11 = "All children of ConstraintLayout must have ids to use ConstraintSet"
            r10.<init>(r11)
            throw r10
        L118:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            boolean r5 = r2.containsKey(r5)
            if (r5 != 0) goto L12e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            androidx.constraintlayout.widget.c$a r6 = new androidx.constraintlayout.widget.c$a
            r6.<init>()
            r2.put(r5, r6)
        L12e:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Object r5 = r2.get(r5)
            androidx.constraintlayout.widget.c$a r5 = (androidx.constraintlayout.widget.c.a) r5
            if (r5 != 0) goto L13c
            goto L1dc
        L13c:
            androidx.constraintlayout.widget.c$b r6 = r5.f30303e
            boolean r7 = r6.f30347b
            r8 = 1
            if (r7 != 0) goto L16e
            r5.c(r4, r3)
            boolean r3 = r0 instanceof androidx.constraintlayout.widget.b
            if (r3 == 0) goto L16c
            r3 = r0
            androidx.constraintlayout.widget.b r3 = (androidx.constraintlayout.widget.b) r3
            int[] r3 = r3.getReferencedIds()
            r6.f30364j0 = r3
            boolean r3 = r0 instanceof androidx.constraintlayout.widget.Barrier
            if (r3 == 0) goto L16c
            r3 = r0
            androidx.constraintlayout.widget.Barrier r3 = (androidx.constraintlayout.widget.Barrier) r3
            boolean r4 = r3.getAllowsGoneWidget()
            r6.f30373o0 = r4
            int r4 = r3.getType()
            r6.f30358g0 = r4
            int r3 = r3.getMargin()
            r6.f30360h0 = r3
        L16c:
            r6.f30347b = r8
        L16e:
            androidx.constraintlayout.widget.c$d r3 = r5.f30301c
            boolean r4 = r3.f30398a
            if (r4 != 0) goto L182
            int r4 = r0.getVisibility()
            r3.f30399b = r4
            float r4 = r0.getAlpha()
            r3.f30401d = r4
            r3.f30398a = r8
        L182:
            androidx.constraintlayout.widget.c$e r3 = r5.f30304f
            boolean r4 = r3.f30404a
            if (r4 != 0) goto L1dc
            r3.f30404a = r8
            float r4 = r0.getRotation()
            r3.f30405b = r4
            float r4 = r0.getRotationX()
            r3.f30406c = r4
            float r4 = r0.getRotationY()
            r3.f30407d = r4
            float r4 = r0.getScaleX()
            r3.f30408e = r4
            float r4 = r0.getScaleY()
            r3.f30409f = r4
            float r4 = r0.getPivotX()
            float r5 = r0.getPivotY()
            double r6 = (double) r4
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L1bc
            double r6 = (double) r5
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L1c0
        L1bc:
            r3.f30410g = r4
            r3.f30411h = r5
        L1c0:
            float r4 = r0.getTranslationX()
            r3.f30413j = r4
            float r4 = r0.getTranslationY()
            r3.f30414k = r4
            float r4 = r0.getTranslationZ()
            r3.l = r4
            boolean r4 = r3.f30415m
            if (r4 == 0) goto L1dc
            float r0 = r0.getElevation()
            r3.f30416n = r0
        L1dc:
            int r11 = r11 + 1
            goto Lf8
        L1e0:
            java.util.Collection r10 = r2.values()
            java.util.Iterator r10 = r10.iterator()
        L1e8:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L245
            java.lang.Object r11 = r10.next()
            androidx.constraintlayout.widget.c$a r11 = (androidx.constraintlayout.widget.c.a) r11
            androidx.constraintlayout.widget.c$a$a r12 = r11.f30306h
            if (r12 == 0) goto L1e8
            java.lang.String r12 = r11.f30300b
            if (r12 == 0) goto L239
            java.util.Set r12 = r2.keySet()
            java.util.Iterator r12 = r12.iterator()
        L204:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L1e8
            java.lang.Object r0 = r12.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            androidx.constraintlayout.widget.c$a r0 = r1.j(r0)
            androidx.constraintlayout.widget.c$b r3 = r0.f30303e
            java.lang.String r3 = r3.f30367l0
            if (r3 == 0) goto L204
            java.lang.String r4 = r11.f30300b
            boolean r3 = r4.matches(r3)
            if (r3 == 0) goto L204
            androidx.constraintlayout.widget.c$a$a r3 = r11.f30306h
            r3.e(r0)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r0.f30305g
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r11.f30305g
            java.lang.Object r3 = r3.clone()
            java.util.HashMap r3 = (java.util.HashMap) r3
            r0.putAll(r3)
            goto L204
        L239:
            int r12 = r11.f30299a
            androidx.constraintlayout.widget.c$a r12 = r1.j(r12)
            androidx.constraintlayout.widget.c$a$a r11 = r11.f30306h
            r11.e(r12)
            goto L1e8
        L245:
            return
    }

    public final void m(int r9, int r10) {
            r8 = this;
            g2.f r0 = r8.f57738b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.a(r9)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r9
        Ld:
            g2.f r2 = r8.f57738b
            int r2 = r2.a(r10)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r10
            goto L1a
        L18:
            r0 = r9
            goto L16
        L1a:
            f2.s$b r3 = r8.f57739c
            if (r3 == 0) goto L27
            int r4 = r3.f57758c
            if (r4 != r10) goto L27
            int r3 = r3.f57759d
            if (r3 != r9) goto L27
            goto L52
        L27:
            java.util.ArrayList<f2.s$b> r3 = r8.f57740d
            java.util.Iterator r4 = r3.iterator()
        L2d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r4.next()
            f2.s$b r5 = (f2.s.b) r5
            int r6 = r5.f57758c
            if (r6 != r2) goto L41
            int r7 = r5.f57759d
            if (r7 == r0) goto L47
        L41:
            if (r6 != r10) goto L2d
            int r6 = r5.f57759d
            if (r6 != r9) goto L2d
        L47:
            r8.f57739c = r5
            f2.v r9 = r5.l
            if (r9 == 0) goto L52
            boolean r8 = r8.f57751p
            r9.c(r8)
        L52:
            return
        L53:
            f2.s$b r9 = r8.f57741e
            java.util.ArrayList<f2.s$b> r4 = r8.f57742f
            java.util.Iterator r4 = r4.iterator()
        L5b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r4.next()
            f2.s$b r5 = (f2.s.b) r5
            int r6 = r5.f57758c
            if (r6 != r10) goto L5b
            r9 = r5
            goto L5b
        L6d:
            f2.s$b r10 = new f2.s$b
            r10.<init>(r8, r9)
            r10.f57759d = r0
            r10.f57758c = r2
            if (r0 == r1) goto L7b
            r3.add(r10)
        L7b:
            r8.f57739c = r10
            return
    }

    public final boolean n() {
            r3 = this;
            java.util.ArrayList<f2.s$b> r0 = r3.f57740d
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            f2.s$b r1 = (f2.s.b) r1
            f2.v r1 = r1.l
            if (r1 == 0) goto L6
            return r2
        L18:
            f2.s$b r3 = r3.f57739c
            if (r3 == 0) goto L21
            f2.v r3 = r3.l
            if (r3 == 0) goto L21
            return r2
        L21:
            r3 = 0
            return r3
    }
}
