package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements java.lang.Comparable<p113f2.l> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f57570H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f57571L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f57572M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> f57573Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f57574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f57577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f57578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57581h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57583k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f57584x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f57585y;

    public l() {
            r2 = this;
            r2.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f57574a = r0
            r1 = 0
            r2.f57575b = r1
            r1 = 0
            r2.f57577d = r1
            r2.f57578e = r1
            r2.f57579f = r1
            r2.f57580g = r1
            r2.f57581h = r0
            r2.f57582j = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            r2.f57583k = r0
            r2.l = r0
            r2.f57584x = r1
            r2.f57585y = r1
            r2.f57570H = r1
            r2.f57571L = r0
            r2.f57572M = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f57573Q = r0
            return
    }

    public static boolean g(float r1, float r2) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto L1a
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 == 0) goto Ld
            goto L1a
        Ld:
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            r2 = 897988541(0x358637bd, float:1.0E-6)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L26
            goto L24
        L1a:
            boolean r1 = java.lang.Float.isNaN(r1)
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r1 == r2) goto L26
        L24:
            r1 = 1
            return r1
        L26:
            r1 = 0
            return r1
    }

    public final void a(java.util.HashMap<java.lang.String, p092e2.d> r9, int r10) {
            r8 = this;
            r0 = 1
            java.util.Set r1 = r9.keySet()
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1ec
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r9.get(r2)
            e2.d r3 = (p092e2.d) r3
            r2.getClass()
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r6 = -1
            int r7 = r2.hashCode()
            switch(r7) {
                case -1249320806: goto Lcc;
                case -1249320805: goto Lc1;
                case -1225497657: goto Lb6;
                case -1225497656: goto Lab;
                case -1225497655: goto La0;
                case -1001078227: goto L95;
                case -908189618: goto L8a;
                case -908189617: goto L7f;
                case -760884510: goto L71;
                case -760884509: goto L63;
                case -40300674: goto L55;
                case -4379043: goto L47;
                case 37232917: goto L39;
                case 92909918: goto L2b;
                default: goto L29;
            }
        L29:
            goto Ld6
        L2b:
            java.lang.String r7 = "alpha"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L35
            goto Ld6
        L35:
            r6 = 13
            goto Ld6
        L39:
            java.lang.String r7 = "transitionPathRotate"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L43
            goto Ld6
        L43:
            r6 = 12
            goto Ld6
        L47:
            java.lang.String r7 = "elevation"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L51
            goto Ld6
        L51:
            r6 = 11
            goto Ld6
        L55:
            java.lang.String r7 = "rotation"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L5f
            goto Ld6
        L5f:
            r6 = 10
            goto Ld6
        L63:
            java.lang.String r7 = "transformPivotY"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L6d
            goto Ld6
        L6d:
            r6 = 9
            goto Ld6
        L71:
            java.lang.String r7 = "transformPivotX"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L7b
            goto Ld6
        L7b:
            r6 = 8
            goto Ld6
        L7f:
            java.lang.String r7 = "scaleY"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L88
            goto Ld6
        L88:
            r6 = 7
            goto Ld6
        L8a:
            java.lang.String r7 = "scaleX"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L93
            goto Ld6
        L93:
            r6 = 6
            goto Ld6
        L95:
            java.lang.String r7 = "progress"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L9e
            goto Ld6
        L9e:
            r6 = 5
            goto Ld6
        La0:
            java.lang.String r7 = "translationZ"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto La9
            goto Ld6
        La9:
            r6 = 4
            goto Ld6
        Lab:
            java.lang.String r7 = "translationY"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto Lb4
            goto Ld6
        Lb4:
            r6 = 3
            goto Ld6
        Lb6:
            java.lang.String r7 = "translationX"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto Lbf
            goto Ld6
        Lbf:
            r6 = 2
            goto Ld6
        Lc1:
            java.lang.String r7 = "rotationY"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto Lca
            goto Ld6
        Lca:
            r6 = r0
            goto Ld6
        Lcc:
            java.lang.String r7 = "rotationX"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto Ld5
            goto Ld6
        Ld5:
            r6 = 0
        Ld6:
            switch(r6) {
                case 0: goto L1dc;
                case 1: goto L1cc;
                case 2: goto L1bc;
                case 3: goto L1ac;
                case 4: goto L19c;
                case 5: goto L18c;
                case 6: goto L17c;
                case 7: goto L16c;
                case 8: goto L15c;
                case 9: goto L14c;
                case 10: goto L13c;
                case 11: goto L12c;
                case 12: goto L11c;
                case 13: goto L10c;
                default: goto Ld9;
            }
        Ld9:
            java.lang.String r4 = "CUSTOM"
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L9
            java.lang.String r4 = ","
            java.lang.String[] r2 = r2.split(r4)
            r2 = r2[r0]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r4 = r8.f57573Q
            boolean r5 = r4.containsKey(r2)
            if (r5 == 0) goto L9
            java.lang.Object r2 = r4.get(r2)
            androidx.constraintlayout.widget.a r2 = (androidx.constraintlayout.widget.a) r2
            boolean r4 = r3 instanceof e2.d.b
            if (r4 == 0) goto L104
            e2.d$b r3 = (e2.d.b) r3
            android.util.SparseArray<androidx.constraintlayout.widget.a> r3 = r3.f57087f
            r3.append(r10, r2)
            goto L9
        L104:
            r2.a()
            java.util.Objects.toString(r3)
            goto L9
        L10c:
            float r2 = r8.f57574a
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L115
            goto L117
        L115:
            float r4 = r8.f57574a
        L117:
            r3.b(r4, r10)
            goto L9
        L11c:
            float r2 = r8.f57571L
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L125
            goto L127
        L125:
            float r5 = r8.f57571L
        L127:
            r3.b(r5, r10)
            goto L9
        L12c:
            float r2 = r8.f57577d
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L135
            goto L137
        L135:
            float r5 = r8.f57577d
        L137:
            r3.b(r5, r10)
            goto L9
        L13c:
            float r2 = r8.f57578e
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L145
            goto L147
        L145:
            float r5 = r8.f57578e
        L147:
            r3.b(r5, r10)
            goto L9
        L14c:
            float r2 = r8.l
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L155
            goto L157
        L155:
            float r5 = r8.l
        L157:
            r3.b(r5, r10)
            goto L9
        L15c:
            float r2 = r8.f57583k
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L165
            goto L167
        L165:
            float r5 = r8.f57583k
        L167:
            r3.b(r5, r10)
            goto L9
        L16c:
            float r2 = r8.f57582j
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L175
            goto L177
        L175:
            float r4 = r8.f57582j
        L177:
            r3.b(r4, r10)
            goto L9
        L17c:
            float r2 = r8.f57581h
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L185
            goto L187
        L185:
            float r4 = r8.f57581h
        L187:
            r3.b(r4, r10)
            goto L9
        L18c:
            float r2 = r8.f57572M
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L195
            goto L197
        L195:
            float r5 = r8.f57572M
        L197:
            r3.b(r5, r10)
            goto L9
        L19c:
            float r2 = r8.f57570H
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1a5
            goto L1a7
        L1a5:
            float r5 = r8.f57570H
        L1a7:
            r3.b(r5, r10)
            goto L9
        L1ac:
            float r2 = r8.f57585y
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1b5
            goto L1b7
        L1b5:
            float r5 = r8.f57585y
        L1b7:
            r3.b(r5, r10)
            goto L9
        L1bc:
            float r2 = r8.f57584x
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1c5
            goto L1c7
        L1c5:
            float r5 = r8.f57584x
        L1c7:
            r3.b(r5, r10)
            goto L9
        L1cc:
            float r2 = r8.f57580g
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1d5
            goto L1d7
        L1d5:
            float r5 = r8.f57580g
        L1d7:
            r3.b(r5, r10)
            goto L9
        L1dc:
            float r2 = r8.f57579f
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1e5
            goto L1e7
        L1e5:
            float r5 = r8.f57579f
        L1e7:
            r3.b(r5, r10)
            goto L9
        L1ec:
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p113f2.l r1) {
            r0 = this;
            f2.l r1 = (p113f2.l) r1
            r1.getClass()
            r0 = 0
            int r0 = java.lang.Float.compare(r0, r0)
            return r0
    }

    public final void e(android.view.View r2) {
            r1 = this;
            int r0 = r2.getVisibility()
            r1.f57576c = r0
            int r0 = r2.getVisibility()
            if (r0 == 0) goto Le
            r0 = 0
            goto L12
        Le:
            float r0 = r2.getAlpha()
        L12:
            r1.f57574a = r0
            float r0 = r2.getElevation()
            r1.f57577d = r0
            float r0 = r2.getRotation()
            r1.f57578e = r0
            float r0 = r2.getRotationX()
            r1.f57579f = r0
            float r0 = r2.getRotationY()
            r1.f57580g = r0
            float r0 = r2.getScaleX()
            r1.f57581h = r0
            float r0 = r2.getScaleY()
            r1.f57582j = r0
            float r0 = r2.getPivotX()
            r1.f57583k = r0
            float r0 = r2.getPivotY()
            r1.l = r0
            float r0 = r2.getTranslationX()
            r1.f57584x = r0
            float r0 = r2.getTranslationY()
            r1.f57585y = r0
            float r2 = r2.getTranslationZ()
            r1.f57570H = r2
            return
    }

    public final void n(android.graphics.Rect r7, androidx.constraintlayout.widget.c r8, int r9, int r10) {
            r6 = this;
            r7.width()
            r7.height()
            androidx.constraintlayout.widget.c$a r7 = r8.i(r10)
            androidx.constraintlayout.widget.c$d r8 = r7.f30301c
            int r10 = r8.f30400c
            r6.f57575b = r10
            int r0 = r8.f30399b
            r6.f57576c = r0
            if (r0 == 0) goto L1a
            if (r10 != 0) goto L1a
            r8 = 0
            goto L1c
        L1a:
            float r8 = r8.f30401d
        L1c:
            r6.f57574a = r8
            androidx.constraintlayout.widget.c$e r8 = r7.f30304f
            boolean r10 = r8.f30415m
            float r10 = r8.f30416n
            r6.f57577d = r10
            float r10 = r8.f30405b
            r6.f57578e = r10
            float r10 = r8.f30406c
            r6.f57579f = r10
            float r10 = r8.f30407d
            r6.f57580g = r10
            float r10 = r8.f30408e
            r6.f57581h = r10
            float r10 = r8.f30409f
            r6.f57582j = r10
            float r10 = r8.f30410g
            r6.f57583k = r10
            float r10 = r8.f30411h
            r6.l = r10
            float r10 = r8.f30413j
            r6.f57584x = r10
            float r10 = r8.f30414k
            r6.f57585y = r10
            float r8 = r8.l
            r6.f57570H = r8
            androidx.constraintlayout.widget.c$c r8 = r7.f30302d
            java.lang.String r10 = r8.f30389d
            X1.c.c(r10)
            float r8 = r8.f30393h
            r6.f57571L = r8
            androidx.constraintlayout.widget.c$d r8 = r7.f30301c
            float r8 = r8.f30402e
            r6.f57572M = r8
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r8 = r7.f30305g
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L69:
            boolean r10 = r8.hasNext()
            r0 = 3
            r1 = 2
            r2 = 1
            if (r10 == 0) goto L99
            java.lang.Object r10 = r8.next()
            java.lang.String r10 = (java.lang.String) r10
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r7.f30305g
            java.lang.Object r3 = r3.get(r10)
            androidx.constraintlayout.widget.a r3 = (androidx.constraintlayout.widget.a) r3
            r3.getClass()
            int[] r4 = androidx.constraintlayout.widget.a.C0350a.f30281a
            androidx.constraintlayout.widget.a$b r5 = r3.f30275c
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r2) goto L69
            if (r4 == r1) goto L69
            if (r4 == r0) goto L69
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r6.f57573Q
            r0.put(r10, r3)
            goto L69
        L99:
            r7 = 1119092736(0x42b40000, float:90.0)
            if (r9 == r2) goto Lb6
            if (r9 == r1) goto La5
            if (r9 == r0) goto Lb6
            r8 = 4
            if (r9 == r8) goto La5
            goto Lb5
        La5:
            float r8 = r6.f57578e
            float r8 = r8 + r7
            r6.f57578e = r8
            r7 = 1127481344(0x43340000, float:180.0)
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 <= 0) goto Lb5
            r7 = 1135869952(0x43b40000, float:360.0)
            float r8 = r8 - r7
            r6.f57578e = r8
        Lb5:
            return
        Lb6:
            float r8 = r6.f57578e
            float r8 = r8 - r7
            r6.f57578e = r8
            return
    }
}
