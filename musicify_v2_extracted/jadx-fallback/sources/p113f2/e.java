package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p113f2.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f57493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57495k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57496m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57497n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f57498o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57500q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f57501r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f57502s;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final android.util.SparseIntArray f57503a = null;

        static {
                android.util.SparseIntArray r0 = new android.util.SparseIntArray
                r0.<init>()
                f2.e.a.f57503a = r0
                r1 = 0
                r2 = 1
                r0.append(r1, r2)
                r1 = 11
                r3 = 2
                r0.append(r1, r3)
                r1 = 7
                r4 = 4
                r0.append(r1, r4)
                r5 = 8
                r6 = 5
                r0.append(r5, r6)
                r7 = 9
                r8 = 6
                r0.append(r7, r8)
                r9 = 19
                r0.append(r2, r9)
                r2 = 20
                r0.append(r3, r2)
                r0.append(r6, r1)
                r1 = 18
                r0.append(r1, r5)
                r2 = 17
                r0.append(r2, r7)
                r3 = 15
                r5 = 10
                r0.append(r3, r5)
                r6 = 13
                r7 = 12
                r0.append(r6, r7)
                r0.append(r7, r6)
                r6 = 14
                r0.append(r8, r6)
                r7 = 3
                r0.append(r7, r3)
                r3 = 16
                r0.append(r4, r3)
                r0.append(r5, r2)
                r0.append(r6, r1)
                return
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f57489e = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            r1.f57490f = r0
            r1.f57491g = r0
            r1.f57492h = r0
            r1.f57493i = r0
            r1.f57494j = r0
            r1.f57495k = r0
            r1.l = r0
            r1.f57496m = r0
            r1.f57497n = r0
            r1.f57498o = r0
            r1.f57499p = r0
            r1.f57500q = r0
            r1.f57501r = r0
            r1.f57502s = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f57488d = r0
            return
    }

    @Override // p113f2.d
    public final void a(java.util.HashMap<java.lang.String, p092e2.d> r7) {
            r6 = this;
            r0 = 7
            java.util.Set r1 = r7.keySet()
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1e6
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r7.get(r2)
            X1.j r3 = (X1.j) r3
            if (r3 != 0) goto L1e
            goto L9
        L1e:
            java.lang.String r4 = "CUSTOM"
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L3e
            java.lang.String r2 = r2.substring(r0)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r4 = r6.f57488d
            java.lang.Object r2 = r4.get(r2)
            androidx.constraintlayout.widget.a r2 = (androidx.constraintlayout.widget.a) r2
            if (r2 == 0) goto L9
            e2.d$b r3 = (e2.d.b) r3
            int r4 = r6.f57485a
            android.util.SparseArray<androidx.constraintlayout.widget.a> r3 = r3.f57087f
            r3.append(r4, r2)
            goto L9
        L3e:
            r4 = -1
            int r5 = r2.hashCode()
            switch(r5) {
                case -1249320806: goto Le9;
                case -1249320805: goto Lde;
                case -1225497657: goto Ld3;
                case -1225497656: goto Lc8;
                case -1225497655: goto Lbd;
                case -1001078227: goto Lb2;
                case -908189618: goto La7;
                case -908189617: goto L9c;
                case -760884510: goto L8e;
                case -760884509: goto L80;
                case -40300674: goto L72;
                case -4379043: goto L64;
                case 37232917: goto L56;
                case 92909918: goto L48;
                default: goto L46;
            }
        L46:
            goto Lf3
        L48:
            java.lang.String r5 = "alpha"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L52
            goto Lf3
        L52:
            r4 = 13
            goto Lf3
        L56:
            java.lang.String r5 = "transitionPathRotate"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L60
            goto Lf3
        L60:
            r4 = 12
            goto Lf3
        L64:
            java.lang.String r5 = "elevation"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L6e
            goto Lf3
        L6e:
            r4 = 11
            goto Lf3
        L72:
            java.lang.String r5 = "rotation"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L7c
            goto Lf3
        L7c:
            r4 = 10
            goto Lf3
        L80:
            java.lang.String r5 = "transformPivotY"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L8a
            goto Lf3
        L8a:
            r4 = 9
            goto Lf3
        L8e:
            java.lang.String r5 = "transformPivotX"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L98
            goto Lf3
        L98:
            r4 = 8
            goto Lf3
        L9c:
            java.lang.String r5 = "scaleY"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto La5
            goto Lf3
        La5:
            r4 = r0
            goto Lf3
        La7:
            java.lang.String r5 = "scaleX"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Lb0
            goto Lf3
        Lb0:
            r4 = 6
            goto Lf3
        Lb2:
            java.lang.String r5 = "progress"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Lbb
            goto Lf3
        Lbb:
            r4 = 5
            goto Lf3
        Lbd:
            java.lang.String r5 = "translationZ"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Lc6
            goto Lf3
        Lc6:
            r4 = 4
            goto Lf3
        Lc8:
            java.lang.String r5 = "translationY"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Ld1
            goto Lf3
        Ld1:
            r4 = 3
            goto Lf3
        Ld3:
            java.lang.String r5 = "translationX"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Ldc
            goto Lf3
        Ldc:
            r4 = 2
            goto Lf3
        Lde:
            java.lang.String r5 = "rotationY"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Le7
            goto Lf3
        Le7:
            r4 = 1
            goto Lf3
        Le9:
            java.lang.String r5 = "rotationX"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto Lf2
            goto Lf3
        Lf2:
            r4 = 0
        Lf3:
            switch(r4) {
                case 0: goto L1d5;
                case 1: goto L1c4;
                case 2: goto L1b3;
                case 3: goto L1a2;
                case 4: goto L191;
                case 5: goto L180;
                case 6: goto L16f;
                case 7: goto L15e;
                case 8: goto L14d;
                case 9: goto L13c;
                case 10: goto L12b;
                case 11: goto L11a;
                case 12: goto L109;
                case 13: goto Lf8;
                default: goto Lf6;
            }
        Lf6:
            goto L9
        Lf8:
            float r2 = r6.f57490f
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57490f
            r3.b(r4, r2)
            goto L9
        L109:
            float r2 = r6.f57496m
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57496m
            r3.b(r4, r2)
            goto L9
        L11a:
            float r2 = r6.f57491g
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57491g
            r3.b(r4, r2)
            goto L9
        L12b:
            float r2 = r6.f57492h
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57492h
            r3.b(r4, r2)
            goto L9
        L13c:
            float r2 = r6.f57494j
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.l
            r3.b(r4, r2)
            goto L9
        L14d:
            float r2 = r6.f57493i
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57495k
            r3.b(r4, r2)
            goto L9
        L15e:
            float r2 = r6.f57498o
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57498o
            r3.b(r4, r2)
            goto L9
        L16f:
            float r2 = r6.f57497n
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57497n
            r3.b(r4, r2)
            goto L9
        L180:
            float r2 = r6.f57502s
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57502s
            r3.b(r4, r2)
            goto L9
        L191:
            float r2 = r6.f57501r
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57501r
            r3.b(r4, r2)
            goto L9
        L1a2:
            float r2 = r6.f57500q
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57500q
            r3.b(r4, r2)
            goto L9
        L1b3:
            float r2 = r6.f57499p
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57499p
            r3.b(r4, r2)
            goto L9
        L1c4:
            float r2 = r6.f57494j
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57494j
            r3.b(r4, r2)
            goto L9
        L1d5:
            float r2 = r6.f57493i
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L9
            int r2 = r6.f57485a
            float r4 = r6.f57493i
            r3.b(r4, r2)
            goto L9
        L1e6:
            return
    }

    @Override // p113f2.d
    public final p113f2.d b() {
            r2 = this;
            f2.e r0 = new f2.e
            r0.<init>()
            super.c(r2)
            int r1 = r2.f57489e
            r0.f57489e = r1
            float r1 = r2.f57490f
            r0.f57490f = r1
            float r1 = r2.f57491g
            r0.f57491g = r1
            float r1 = r2.f57492h
            r0.f57492h = r1
            float r1 = r2.f57493i
            r0.f57493i = r1
            float r1 = r2.f57494j
            r0.f57494j = r1
            float r1 = r2.f57495k
            r0.f57495k = r1
            float r1 = r2.l
            r0.l = r1
            float r1 = r2.f57496m
            r0.f57496m = r1
            float r1 = r2.f57497n
            r0.f57497n = r1
            float r1 = r2.f57498o
            r0.f57498o = r1
            float r1 = r2.f57499p
            r0.f57499p = r1
            float r1 = r2.f57500q
            r0.f57500q = r1
            float r1 = r2.f57501r
            r0.f57501r = r1
            float r2 = r2.f57502s
            r0.f57502s = r2
            return r0
    }

    @Override // p113f2.d
    public final /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            f2.d r0 = r0.b()
            return r0
    }

    @Override // p113f2.d
    public final void d(java.util.HashSet<java.lang.String> r4) {
            r3 = this;
            float r0 = r3.f57490f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Ld
            java.lang.String r0 = "alpha"
            r4.add(r0)
        Ld:
            float r0 = r3.f57491g
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L1a
            java.lang.String r0 = "elevation"
            r4.add(r0)
        L1a:
            float r0 = r3.f57492h
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "rotation"
            r4.add(r0)
        L27:
            float r0 = r3.f57493i
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L34
            java.lang.String r0 = "rotationX"
            r4.add(r0)
        L34:
            float r0 = r3.f57494j
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L41
            java.lang.String r0 = "rotationY"
            r4.add(r0)
        L41:
            float r0 = r3.f57495k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L4e
            java.lang.String r0 = "transformPivotX"
            r4.add(r0)
        L4e:
            float r0 = r3.l
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5b
            java.lang.String r0 = "transformPivotY"
            r4.add(r0)
        L5b:
            float r0 = r3.f57499p
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L68
            java.lang.String r0 = "translationX"
            r4.add(r0)
        L68:
            float r0 = r3.f57500q
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L75
            java.lang.String r0 = "translationY"
            r4.add(r0)
        L75:
            float r0 = r3.f57501r
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L82
            java.lang.String r0 = "translationZ"
            r4.add(r0)
        L82:
            float r0 = r3.f57496m
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L8f
            java.lang.String r0 = "transitionPathRotate"
            r4.add(r0)
        L8f:
            float r0 = r3.f57497n
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L9c
            java.lang.String r0 = "scaleX"
            r4.add(r0)
        L9c:
            float r0 = r3.f57498o
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto La9
            java.lang.String r0 = "scaleY"
            r4.add(r0)
        La9:
            float r0 = r3.f57502s
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb6
            java.lang.String r0 = "progress"
            r4.add(r0)
        Lb6:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r3.f57488d
            int r0 = r0.size()
            if (r0 <= 0) goto Le6
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r3.f57488d
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        Lc8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CUSTOM,"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.add(r0)
            goto Lc8
        Le6:
            return
    }

    @Override // p113f2.d
    public final void e(android.content.Context r5, android.util.AttributeSet r6) {
            r4 = this;
            int[] r0 = p134g2.d.f58512g
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r0)
            android.util.SparseIntArray r6 = f2.e.a.f57503a
            int r6 = r5.getIndexCount()
            r0 = 0
        Ld:
            if (r0 >= r6) goto Lf3
            int r1 = r5.getIndex(r0)
            android.util.SparseIntArray r2 = f2.e.a.f57503a
            int r3 = r2.get(r1)
            switch(r3) {
                case 1: goto Le7;
                case 2: goto Lde;
                case 3: goto L1c;
                case 4: goto Ld5;
                case 5: goto Lcc;
                case 6: goto Lc3;
                case 7: goto Lba;
                case 8: goto Lb1;
                case 9: goto Lad;
                case 10: goto L7e;
                case 11: goto L1c;
                case 12: goto L74;
                case 13: goto L6a;
                case 14: goto L60;
                case 15: goto L56;
                case 16: goto L4c;
                case 17: goto L42;
                case 18: goto L38;
                case 19: goto L2e;
                case 20: goto L24;
                default: goto L1c;
            }
        L1c:
            java.lang.Integer.toHexString(r1)
            r2.get(r1)
            goto Lef
        L24:
            float r2 = r4.l
            float r1 = r5.getDimension(r1, r2)
            r4.l = r1
            goto Lef
        L2e:
            float r2 = r4.f57495k
            float r1 = r5.getDimension(r1, r2)
            r4.f57495k = r1
            goto Lef
        L38:
            float r2 = r4.f57502s
            float r1 = r5.getFloat(r1, r2)
            r4.f57502s = r1
            goto Lef
        L42:
            float r2 = r4.f57501r
            float r1 = r5.getDimension(r1, r2)
            r4.f57501r = r1
            goto Lef
        L4c:
            float r2 = r4.f57500q
            float r1 = r5.getDimension(r1, r2)
            r4.f57500q = r1
            goto Lef
        L56:
            float r2 = r4.f57499p
            float r1 = r5.getDimension(r1, r2)
            r4.f57499p = r1
            goto Lef
        L60:
            float r2 = r4.f57498o
            float r1 = r5.getFloat(r1, r2)
            r4.f57498o = r1
            goto Lef
        L6a:
            int r2 = r4.f57489e
            int r1 = r5.getInteger(r1, r2)
            r4.f57489e = r1
            goto Lef
        L74:
            int r2 = r4.f57485a
            int r1 = r5.getInt(r1, r2)
            r4.f57485a = r1
            goto Lef
        L7e:
            boolean r2 = p113f2.q.f57622i1
            if (r2 == 0) goto L94
            int r2 = r4.f57486b
            int r2 = r5.getResourceId(r1, r2)
            r4.f57486b = r2
            r3 = -1
            if (r2 != r3) goto Lef
            java.lang.String r1 = r5.getString(r1)
            r4.f57487c = r1
            goto Lef
        L94:
            android.util.TypedValue r2 = r5.peekValue(r1)
            int r2 = r2.type
            r3 = 3
            if (r2 != r3) goto La4
            java.lang.String r1 = r5.getString(r1)
            r4.f57487c = r1
            goto Lef
        La4:
            int r2 = r4.f57486b
            int r1 = r5.getResourceId(r1, r2)
            r4.f57486b = r1
            goto Lef
        Lad:
            r5.getString(r1)
            goto Lef
        Lb1:
            float r2 = r4.f57496m
            float r1 = r5.getFloat(r1, r2)
            r4.f57496m = r1
            goto Lef
        Lba:
            float r2 = r4.f57497n
            float r1 = r5.getFloat(r1, r2)
            r4.f57497n = r1
            goto Lef
        Lc3:
            float r2 = r4.f57494j
            float r1 = r5.getFloat(r1, r2)
            r4.f57494j = r1
            goto Lef
        Lcc:
            float r2 = r4.f57493i
            float r1 = r5.getFloat(r1, r2)
            r4.f57493i = r1
            goto Lef
        Ld5:
            float r2 = r4.f57492h
            float r1 = r5.getFloat(r1, r2)
            r4.f57492h = r1
            goto Lef
        Lde:
            float r2 = r4.f57491g
            float r1 = r5.getDimension(r1, r2)
            r4.f57491g = r1
            goto Lef
        Le7:
            float r2 = r4.f57490f
            float r1 = r5.getFloat(r1, r2)
            r4.f57490f = r1
        Lef:
            int r0 = r0 + 1
            goto Ld
        Lf3:
            return
    }

    @Override // p113f2.d
    public final void f(java.util.HashMap<java.lang.String, java.lang.Integer> r4) {
            r3 = this;
            int r0 = r3.f57489e
            r1 = -1
            if (r0 != r1) goto L7
            goto L13f
        L7:
            float r0 = r3.f57490f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L1a
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "alpha"
            r4.put(r1, r0)
        L1a:
            float r0 = r3.f57491g
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L2d
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "elevation"
            r4.put(r1, r0)
        L2d:
            float r0 = r3.f57492h
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L40
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "rotation"
            r4.put(r1, r0)
        L40:
            float r0 = r3.f57493i
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L53
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "rotationX"
            r4.put(r1, r0)
        L53:
            float r0 = r3.f57494j
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L66
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "rotationY"
            r4.put(r1, r0)
        L66:
            float r0 = r3.f57495k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L79
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "transformPivotX"
            r4.put(r1, r0)
        L79:
            float r0 = r3.l
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L8c
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "transformPivotY"
            r4.put(r1, r0)
        L8c:
            float r0 = r3.f57499p
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L9f
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "translationX"
            r4.put(r1, r0)
        L9f:
            float r0 = r3.f57500q
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb2
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "translationY"
            r4.put(r1, r0)
        Lb2:
            float r0 = r3.f57501r
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lc5
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "translationZ"
            r4.put(r1, r0)
        Lc5:
            float r0 = r3.f57496m
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Ld8
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "transitionPathRotate"
            r4.put(r1, r0)
        Ld8:
            float r0 = r3.f57497n
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Leb
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "scaleX"
            r4.put(r1, r0)
        Leb:
            float r0 = r3.f57498o
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lfe
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "scaleY"
            r4.put(r1, r0)
        Lfe:
            float r0 = r3.f57502s
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L111
            int r0 = r3.f57489e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "progress"
            r4.put(r1, r0)
        L111:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r3.f57488d
            int r0 = r0.size()
            if (r0 <= 0) goto L13f
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r3.f57488d
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L123:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L13f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "CUSTOM,"
            java.lang.String r1 = A.b.e(r2, r1)
            int r2 = r3.f57489e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.put(r1, r2)
            goto L123
        L13f:
            return
    }
}
