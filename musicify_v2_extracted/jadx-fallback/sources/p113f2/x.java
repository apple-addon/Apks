package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p113f2.g f57812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.constraintlayout.widget.c.a f57813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f57815i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57816j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f57817k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.String f57818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f57819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final android.content.Context f57820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f57821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f57822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f57823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f57824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f57825t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f57826u;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p113f2.n f57829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f57830d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final M0.k f57831e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p113f2.y f57832f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.view.animation.Interpolator f57833g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f57834h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f57835i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f57836j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f57837k;
        public final android.graphics.Rect l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f57838m;

        public a(p113f2.y r3, p113f2.n r4, int r5, int r6, int r7, android.view.animation.Interpolator r8, int r9, int r10) {
                r2 = this;
                r2.<init>()
                M0.k r0 = new M0.k
                r0.<init>()
                r2.f57831e = r0
                r0 = 0
                r2.f57834h = r0
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r2.l = r1
                r2.f57838m = r0
                r2.f57832f = r3
                r2.f57829c = r4
                r2.f57830d = r6
                long r0 = java.lang.System.nanoTime()
                r2.f57837k = r0
                java.util.ArrayList<f2.x$a> r4 = r3.f57842d
                if (r4 != 0) goto L2d
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                r3.f57842d = r4
            L2d:
                java.util.ArrayList<f2.x$a> r3 = r3.f57842d
                r3.add(r2)
                r2.f57833g = r8
                r2.f57827a = r9
                r2.f57828b = r10
                r3 = 3
                if (r7 != r3) goto L3e
                r3 = 1
                r2.f57838m = r3
            L3e:
                if (r5 != 0) goto L44
                r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
                goto L48
            L44:
                r3 = 1065353216(0x3f800000, float:1.0)
                float r4 = (float) r5
                float r3 = r3 / r4
            L48:
                r2.f57836j = r3
                r2.a()
                return
        }

        public final void a() {
                r15 = this;
                boolean r0 = r15.f57834h
                f2.y r1 = r15.f57832f
                android.view.animation.Interpolator r2 = r15.f57833g
                f2.n r3 = r15.f57829c
                r9 = 0
                int r10 = r15.f57828b
                int r11 = r15.f57827a
                r12 = -1
                r4 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
                if (r0 == 0) goto L74
                r7 = r4
                long r5 = java.lang.System.nanoTime()
                long r13 = r15.f57837k
                long r13 = r5 - r13
                r15.f57837k = r5
                float r0 = r15.f57835i
                double r13 = (double) r13
                double r13 = r13 * r7
                float r4 = (float) r13
                float r7 = r15.f57836j
                float r4 = r4 * r7
                float r0 = r0 - r4
                r15.f57835i = r0
                r13 = 0
                int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                if (r0 >= 0) goto L32
                r15.f57835i = r13
            L32:
                float r0 = r15.f57835i
                if (r2 != 0) goto L38
            L36:
                r4 = r0
                goto L3d
            L38:
                float r0 = r2.getInterpolation(r0)
                goto L36
            L3d:
                android.view.View r8 = r3.f57596b
                M0.k r7 = r15.f57831e
                boolean r0 = r3.d(r4, r5, r7, r8)
                float r2 = r15.f57835i
                int r2 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
                if (r2 > 0) goto L66
                if (r11 == r12) goto L5a
                android.view.View r2 = r3.f57596b
                long r4 = java.lang.System.nanoTime()
                java.lang.Long r4 = java.lang.Long.valueOf(r4)
                r2.setTag(r11, r4)
            L5a:
                if (r10 == r12) goto L61
                android.view.View r2 = r3.f57596b
                r2.setTag(r10, r9)
            L61:
                java.util.ArrayList<f2.x$a> r2 = r1.f57843e
                r2.add(r15)
            L66:
                float r15 = r15.f57835i
                int r15 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
                if (r15 > 0) goto L6e
                if (r0 == 0) goto Ld5
            L6e:
                f2.q r15 = r1.f57839a
                r15.invalidate()
                return
            L74:
                r7 = r4
                long r5 = java.lang.System.nanoTime()
                long r13 = r15.f57837k
                long r13 = r5 - r13
                r15.f57837k = r5
                float r0 = r15.f57835i
                double r13 = (double) r13
                double r13 = r13 * r7
                float r4 = (float) r13
                float r7 = r15.f57836j
                float r4 = r4 * r7
                float r4 = r4 + r0
                r15.f57835i = r4
                r0 = 1065353216(0x3f800000, float:1.0)
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto L92
                r15.f57835i = r0
            L92:
                if (r2 != 0) goto L98
                float r2 = r15.f57835i
            L96:
                r4 = r2
                goto L9f
            L98:
                float r4 = r15.f57835i
                float r2 = r2.getInterpolation(r4)
                goto L96
            L9f:
                android.view.View r8 = r3.f57596b
                M0.k r7 = r15.f57831e
                boolean r2 = r3.d(r4, r5, r7, r8)
                float r4 = r15.f57835i
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto Lcc
                if (r11 == r12) goto Lbc
                android.view.View r4 = r3.f57596b
                long r5 = java.lang.System.nanoTime()
                java.lang.Long r5 = java.lang.Long.valueOf(r5)
                r4.setTag(r11, r5)
            Lbc:
                if (r10 == r12) goto Lc3
                android.view.View r3 = r3.f57596b
                r3.setTag(r10, r9)
            Lc3:
                boolean r3 = r15.f57838m
                if (r3 != 0) goto Lcc
                java.util.ArrayList<f2.x$a> r3 = r1.f57843e
                r3.add(r15)
            Lcc:
                float r15 = r15.f57835i
                int r15 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
                if (r15 < 0) goto Ld6
                if (r2 == 0) goto Ld5
                goto Ld6
            Ld5:
                return
            Ld6:
                f2.q r15 = r1.f57839a
                r15.invalidate()
                return
        }

        public final void b() {
                r2 = this;
                r0 = 1
                r2.f57834h = r0
                int r0 = r2.f57830d
                r1 = -1
                if (r0 == r1) goto L15
                if (r0 != 0) goto Le
                r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
                goto L13
            Le:
                r1 = 1065353216(0x3f800000, float:1.0)
                float r0 = (float) r0
                float r0 = r1 / r0
            L13:
                r2.f57836j = r0
            L15:
                f2.y r0 = r2.f57832f
                f2.q r0 = r0.f57839a
                r0.invalidate()
                long r0 = java.lang.System.nanoTime()
                r2.f57837k = r0
                return
        }
    }

    public x(android.content.Context r10, android.content.res.XmlResourceParser r11) {
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f57808b = r0
            r1 = 0
            r9.f57809c = r1
            r9.f57810d = r1
            r9.f57814h = r0
            r9.f57815i = r0
            r9.l = r1
            r2 = 0
            r9.f57818m = r2
            r9.f57819n = r0
            r9.f57821p = r0
            r9.f57822q = r0
            r9.f57823r = r0
            r9.f57824s = r0
            r9.f57825t = r0
            r9.f57826u = r0
            r9.f57820o = r10
            int r2 = r11.getEventType()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
        L28:
            r3 = 1
            if (r2 == r3) goto Lca
            java.lang.String r4 = "ViewTransition"
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L41
            if (r2 == r5) goto L35
            goto Lbb
        L35:
            java.lang.String r2 = r11.getName()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            boolean r2 = r4.equals(r2)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            if (r2 == 0) goto Lbb
            goto Lca
        L41:
            java.lang.String r2 = r11.getName()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            int r7 = r2.hashCode()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r8 = 4
            switch(r7) {
                case -1962203927: goto L74;
                case -1239391468: goto L6a;
                case 61998586: goto L62;
                case 366511058: goto L58;
                case 1791837707: goto L4e;
                default: goto L4d;
            }     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
        L4d:
            goto L7e
        L4e:
            java.lang.String r4 = "CustomAttribute"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            if (r2 == 0) goto L7e
            r2 = r5
            goto L7f
        L58:
            java.lang.String r4 = "CustomMethod"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            if (r2 == 0) goto L7e
            r2 = r8
            goto L7f
        L62:
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            if (r2 == 0) goto L7e
            r2 = r1
            goto L7f
        L6a:
            java.lang.String r4 = "KeyFrameSet"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            if (r2 == 0) goto L7e
            r2 = r3
            goto L7f
        L74:
            java.lang.String r4 = "ConstraintOverride"
            boolean r2 = r2.equals(r4)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            if (r2 == 0) goto L7e
            r2 = r6
            goto L7f
        L7e:
            r2 = r0
        L7f:
            if (r2 == 0) goto Lb8
            if (r2 == r3) goto Lb0
            if (r2 == r6) goto La9
            if (r2 == r5) goto La1
            if (r2 == r8) goto La1
            java.lang.Throwable r2 = new java.lang.Throwable     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r2.<init>()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            java.lang.StackTraceElement[] r2 = r2.getStackTrace()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r2 = r2[r3]     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r2.getFileName()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r2.getLineNumber()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r2.getMethodName()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r11.getLineNumber()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            goto Lbb
        La1:
            androidx.constraintlayout.widget.c$a r2 = r9.f57813g     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r2 = r2.f30305g     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            androidx.constraintlayout.widget.a.d(r10, r11, r2)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            goto Lbb
        La9:
            androidx.constraintlayout.widget.c$a r2 = androidx.constraintlayout.widget.c.d(r10, r11)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r9.f57813g = r2     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            goto Lbb
        Lb0:
            f2.g r2 = new f2.g     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r2.<init>(r10, r11)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            r9.f57812f = r2     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            goto Lbb
        Lb8:
            r9.d(r10, r11)     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
        Lbb:
            int r2 = r11.next()     // Catch: java.io.IOException -> Lc1 org.xmlpull.v1.XmlPullParserException -> Lc6
            goto L28
        Lc1:
            r9 = move-exception
            r9.printStackTrace()
            goto Lca
        Lc6:
            r9 = move-exception
            r9.printStackTrace()
        Lca:
            return
    }

    public final void a(p113f2.y r21, p113f2.q r22, int r23, androidx.constraintlayout.widget.c r24, android.view.View... r25) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            boolean r5 = r0.f57809c
            if (r5 == 0) goto Lf
            return
        Lf:
            int r5 = r0.f57811e
            f2.g r6 = r0.f57812f
            r8 = 1
            r9 = 2
            r10 = -1
            r11 = 0
            if (r5 != r9) goto L10c
            r2 = r4[r11]
            f2.n r13 = new f2.n
            r13.<init>(r2)
            f2.r r3 = r13.f57600f
            r4 = 0
            r3.f57727c = r4
            r3.f57728d = r4
            r13.f57594H = r8
            float r4 = r2.getX()
            float r5 = r2.getY()
            int r11 = r2.getWidth()
            float r11 = (float) r11
            int r12 = r2.getHeight()
            float r12 = (float) r12
            r3.n(r4, r5, r11, r12)
            float r3 = r2.getX()
            float r4 = r2.getY()
            int r5 = r2.getWidth()
            float r5 = (float) r5
            int r11 = r2.getHeight()
            float r11 = (float) r11
            f2.r r12 = r13.f57601g
            r12.n(r3, r4, r5, r11)
            f2.l r3 = r13.f57602h
            r3.getClass()
            r2.getX()
            r2.getY()
            r2.getWidth()
            r2.getHeight()
            r3.e(r2)
            f2.l r3 = r13.f57603i
            r3.getClass()
            r2.getX()
            r2.getY()
            r2.getWidth()
            r2.getHeight()
            r3.e(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<f2.d>> r3 = r6.f57523a
            java.lang.Object r2 = r3.get(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L90
            java.util.ArrayList<f2.d> r3 = r13.w
            r3.addAll(r2)
        L90:
            int r2 = r1.getWidth()
            int r3 = r1.getHeight()
            java.lang.System.nanoTime()
            r13.g(r2, r3)
            f2.x$a r11 = new f2.x$a
            int r14 = r0.f57814h
            int r15 = r0.f57815i
            int r2 = r0.f57808b
            android.content.Context r1 = r1.getContext()
            int r3 = r0.l
            r4 = -2
            if (r3 == r4) goto Lf5
            if (r3 == r10) goto Le9
            if (r3 == 0) goto Le3
            if (r3 == r8) goto Ldd
            if (r3 == r9) goto Ld7
            r1 = 4
            if (r3 == r1) goto Ld1
            r1 = 5
            if (r3 == r1) goto Lcb
            r1 = 6
            if (r3 == r1) goto Lc3
            r17 = 0
            goto Lfc
        Lc3:
            android.view.animation.AnticipateInterpolator r7 = new android.view.animation.AnticipateInterpolator
            r7.<init>()
        Lc8:
            r17 = r7
            goto Lfc
        Lcb:
            android.view.animation.OvershootInterpolator r7 = new android.view.animation.OvershootInterpolator
            r7.<init>()
            goto Lc8
        Ld1:
            android.view.animation.BounceInterpolator r7 = new android.view.animation.BounceInterpolator
            r7.<init>()
            goto Lc8
        Ld7:
            android.view.animation.DecelerateInterpolator r7 = new android.view.animation.DecelerateInterpolator
            r7.<init>()
            goto Lc8
        Ldd:
            android.view.animation.AccelerateInterpolator r7 = new android.view.animation.AccelerateInterpolator
            r7.<init>()
            goto Lc8
        Le3:
            android.view.animation.AccelerateDecelerateInterpolator r7 = new android.view.animation.AccelerateDecelerateInterpolator
            r7.<init>()
            goto Lc8
        Le9:
            java.lang.String r1 = r0.f57818m
            X1.c r1 = X1.c.c(r1)
            f2.w r7 = new f2.w
            r7.<init>(r1)
            goto Lc8
        Lf5:
            int r3 = r0.f57819n
            android.view.animation.Interpolator r7 = android.view.animation.AnimationUtils.loadInterpolator(r1, r3)
            goto Lc8
        Lfc:
            int r1 = r0.f57821p
            int r0 = r0.f57822q
            r12 = r21
            r19 = r0
            r18 = r1
            r16 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            return
        L10c:
            androidx.constraintlayout.widget.c$a r9 = r0.f57813g
            if (r5 != r8) goto L14b
            int[] r5 = r1.getConstraintSetIds()
            r8 = r11
        L115:
            int r12 = r5.length
            if (r8 >= r12) goto L14b
            r12 = r5[r8]
            if (r12 != r2) goto L11d
            goto L148
        L11d:
            f2.s r13 = r1.f57643U
            if (r13 != 0) goto L123
            r12 = 0
            goto L127
        L123:
            androidx.constraintlayout.widget.c r12 = r13.b(r12)
        L127:
            int r13 = r4.length
            r14 = r11
        L129:
            if (r14 >= r13) goto L148
            r15 = r4[r14]
            int r15 = r15.getId()
            androidx.constraintlayout.widget.c$a r15 = r12.j(r15)
            if (r9 == 0) goto L145
            androidx.constraintlayout.widget.c$a$a r7 = r9.f30306h
            if (r7 == 0) goto L13e
            r7.e(r15)
        L13e:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r7 = r15.f30305g
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r15 = r9.f30305g
            r7.putAll(r15)
        L145:
            int r14 = r14 + 1
            goto L129
        L148:
            int r8 = r8 + 1
            goto L115
        L14b:
            androidx.constraintlayout.widget.c r5 = new androidx.constraintlayout.widget.c
            r5.<init>()
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r7 = r5.f30298f
            r7.clear()
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r8 = r3.f30298f
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L15f:
            boolean r12 = r8.hasNext()
            if (r12 == 0) goto L17e
            java.lang.Object r12 = r8.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r13 = r3.f30298f
            java.lang.Object r13 = r13.get(r12)
            androidx.constraintlayout.widget.c$a r13 = (androidx.constraintlayout.widget.c.a) r13
            if (r13 != 0) goto L176
            goto L15f
        L176:
            androidx.constraintlayout.widget.c$a r13 = r13.b()
            r7.put(r12, r13)
            goto L15f
        L17e:
            int r7 = r4.length
            r8 = r11
        L180:
            if (r8 >= r7) goto L19f
            r12 = r4[r8]
            int r12 = r12.getId()
            androidx.constraintlayout.widget.c$a r12 = r5.j(r12)
            if (r9 == 0) goto L19c
            androidx.constraintlayout.widget.c$a$a r13 = r9.f30306h
            if (r13 == 0) goto L195
            r13.e(r12)
        L195:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r12 = r12.f30305g
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r13 = r9.f30305g
            r12.putAll(r13)
        L19c:
            int r8 = r8 + 1
            goto L180
        L19f:
            r1.H(r2, r5)
            r5 = 2131364701(0x7f0a0b5d, float:1.8349246E38)
            r1.H(r5, r3)
            r1.D(r5)
            f2.s$b r3 = new f2.s$b
            f2.s r5 = r1.f57643U
            r3.<init>(r5, r2)
            int r2 = r4.length
        L1b3:
            if (r11 >= r2) goto L20c
            r5 = r4[r11]
            int r7 = r0.f57814h
            if (r7 == r10) goto L1c3
            r8 = 8
            int r7 = java.lang.Math.max(r7, r8)
            r3.f57763h = r7
        L1c3:
            int r7 = r0.f57810d
            r3.f57770p = r7
            int r7 = r0.l
            java.lang.String r8 = r0.f57818m
            int r9 = r0.f57819n
            r3.f57760e = r7
            r3.f57761f = r8
            r3.f57762g = r9
            int r5 = r5.getId()
            if (r6 == 0) goto L209
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<f2.d>> r8 = r6.f57523a
            java.lang.Object r7 = r8.get(r7)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            f2.g r8 = new f2.g
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L1ee:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L204
            java.lang.Object r9 = r7.next()
            f2.d r9 = (p113f2.d) r9
            f2.d r9 = r9.b()
            r9.f57486b = r5
            r8.b(r9)
            goto L1ee
        L204:
            java.util.ArrayList<f2.g> r5 = r3.f57766k
            r5.add(r8)
        L209:
            int r11 = r11 + 1
            goto L1b3
        L20c:
            r1.setTransition(r3)
            A3.i r2 = new A3.i
            r3 = 2
            r2.<init>(r0, r3, r4)
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.r(r0)
            r1.f57650Y0 = r2
            return
    }

    public final boolean b(android.view.View r5) {
            r4 = this;
            int r0 = r4.f57823r
            r1 = 0
            r2 = 1
            r3 = -1
            if (r0 != r3) goto L9
        L7:
            r0 = r2
            goto L11
        L9:
            java.lang.Object r0 = r5.getTag(r0)
            if (r0 == 0) goto L10
            goto L7
        L10:
            r0 = r1
        L11:
            int r4 = r4.f57824s
            if (r4 != r3) goto L17
        L15:
            r4 = r2
            goto L1f
        L17:
            java.lang.Object r4 = r5.getTag(r4)
            if (r4 != 0) goto L1e
            goto L15
        L1e:
            r4 = r1
        L1f:
            if (r0 == 0) goto L24
            if (r4 == 0) goto L24
            return r2
        L24:
            return r1
    }

    public final boolean c(android.view.View r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            int r1 = r4.f57816j
            r2 = -1
            if (r1 != r2) goto Le
            java.lang.String r1 = r4.f57817k
            if (r1 != 0) goto Le
            return r0
        Le:
            boolean r1 = r4.b(r5)
            if (r1 != 0) goto L15
            return r0
        L15:
            int r1 = r5.getId()
            int r2 = r4.f57816j
            r3 = 1
            if (r1 != r2) goto L1f
            return r3
        L1f:
            java.lang.String r1 = r4.f57817k
            if (r1 != 0) goto L24
            return r0
        L24:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L3f
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r5 = (androidx.constraintlayout.widget.ConstraintLayout.b) r5
            java.lang.String r5 = r5.f30220Y
            if (r5 == 0) goto L3f
            java.lang.String r4 = r4.f57817k
            boolean r4 = r5.matches(r4)
            if (r4 == 0) goto L3f
            return r3
        L3f:
            return r0
    }

    public final void d(android.content.Context r8, android.content.res.XmlResourceParser r9) {
            r7 = this;
            android.util.AttributeSet r9 = android.util.Xml.asAttributeSet(r9)
            int[] r0 = p134g2.d.f58528y
            android.content.res.TypedArray r8 = r8.obtainStyledAttributes(r9, r0)
            int r9 = r8.getIndexCount()
            r0 = 0
        Lf:
            if (r0 >= r9) goto L134
            int r1 = r8.getIndex(r0)
            if (r1 != 0) goto L21
            int r2 = r7.f57807a
            int r1 = r8.getResourceId(r1, r2)
            r7.f57807a = r1
            goto L130
        L21:
            r2 = 8
            r3 = 3
            r4 = -1
            if (r1 != r2) goto L57
            boolean r2 = p113f2.q.f57622i1
            if (r2 == 0) goto L3d
            int r2 = r7.f57816j
            int r2 = r8.getResourceId(r1, r2)
            r7.f57816j = r2
            if (r2 != r4) goto L130
            java.lang.String r1 = r8.getString(r1)
            r7.f57817k = r1
            goto L130
        L3d:
            android.util.TypedValue r2 = r8.peekValue(r1)
            int r2 = r2.type
            if (r2 != r3) goto L4d
            java.lang.String r1 = r8.getString(r1)
            r7.f57817k = r1
            goto L130
        L4d:
            int r2 = r7.f57816j
            int r1 = r8.getResourceId(r1, r2)
            r7.f57816j = r1
            goto L130
        L57:
            r2 = 9
            if (r1 != r2) goto L65
            int r2 = r7.f57808b
            int r1 = r8.getInt(r1, r2)
            r7.f57808b = r1
            goto L130
        L65:
            r2 = 12
            if (r1 != r2) goto L73
            boolean r2 = r7.f57809c
            boolean r1 = r8.getBoolean(r1, r2)
            r7.f57809c = r1
            goto L130
        L73:
            r2 = 10
            if (r1 != r2) goto L81
            int r2 = r7.f57810d
            int r1 = r8.getInt(r1, r2)
            r7.f57810d = r1
            goto L130
        L81:
            r2 = 4
            if (r1 != r2) goto L8e
            int r2 = r7.f57814h
            int r1 = r8.getInt(r1, r2)
            r7.f57814h = r1
            goto L130
        L8e:
            r2 = 13
            if (r1 != r2) goto L9c
            int r2 = r7.f57815i
            int r1 = r8.getInt(r1, r2)
            r7.f57815i = r1
            goto L130
        L9c:
            r2 = 14
            if (r1 != r2) goto Laa
            int r2 = r7.f57811e
            int r1 = r8.getInt(r1, r2)
            r7.f57811e = r1
            goto L130
        Laa:
            r2 = 7
            r5 = 1
            if (r1 != r2) goto Lea
            android.util.TypedValue r2 = r8.peekValue(r1)
            int r2 = r2.type
            r6 = -2
            if (r2 != r5) goto Lc3
            int r1 = r8.getResourceId(r1, r4)
            r7.f57819n = r1
            if (r1 == r4) goto L130
            r7.l = r6
            goto L130
        Lc3:
            if (r2 != r3) goto Le1
            java.lang.String r2 = r8.getString(r1)
            r7.f57818m = r2
            if (r2 == 0) goto Lde
            java.lang.String r3 = "/"
            int r2 = r2.indexOf(r3)
            if (r2 <= 0) goto Lde
            int r1 = r8.getResourceId(r1, r4)
            r7.f57819n = r1
            r7.l = r6
            goto L130
        Lde:
            r7.l = r4
            goto L130
        Le1:
            int r2 = r7.l
            int r1 = r8.getInteger(r1, r2)
            r7.l = r1
            goto L130
        Lea:
            r2 = 11
            if (r1 != r2) goto Lf7
            int r2 = r7.f57821p
            int r1 = r8.getResourceId(r1, r2)
            r7.f57821p = r1
            goto L130
        Lf7:
            if (r1 != r3) goto L102
            int r2 = r7.f57822q
            int r1 = r8.getResourceId(r1, r2)
            r7.f57822q = r1
            goto L130
        L102:
            r2 = 6
            if (r1 != r2) goto L10e
            int r2 = r7.f57823r
            int r1 = r8.getResourceId(r1, r2)
            r7.f57823r = r1
            goto L130
        L10e:
            r2 = 5
            if (r1 != r2) goto L11a
            int r2 = r7.f57824s
            int r1 = r8.getResourceId(r1, r2)
            r7.f57824s = r1
            goto L130
        L11a:
            r2 = 2
            if (r1 != r2) goto L126
            int r2 = r7.f57826u
            int r1 = r8.getResourceId(r1, r2)
            r7.f57826u = r1
            goto L130
        L126:
            if (r1 != r5) goto L130
            int r2 = r7.f57825t
            int r1 = r8.getInteger(r1, r2)
            r7.f57825t = r1
        L130:
            int r0 = r0 + 1
            goto Lf
        L134:
            r8.recycle()
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewTransition("
            r0.<init>(r1)
            android.content.Context r1 = r2.f57820o
            int r2 = r2.f57807a
            java.lang.String r2 = p113f2.a.b(r1, r2)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
