package p451w5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p451w5.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final android.graphics.PorterDuff.Mode f80274k = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w5.f.g f80275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.PorterDuffColorFilter f80276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.ColorFilter f80277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f80278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f80279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f80280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.Matrix f80281h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.graphics.Rect f80282j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends w5.f.e {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends w5.f.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p253m2.d f80283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f80284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p253m2.d f80285f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f80286g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f80287h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f80288i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f80289j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f80290k;
        public android.graphics.Paint.Cap l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public android.graphics.Paint.Join f80291m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f80292n;

        public b() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.f80284e = r0
                r1 = 1065353216(0x3f800000, float:1.0)
                r2.f80286g = r1
                r2.f80287h = r1
                r2.f80288i = r0
                r2.f80289j = r1
                r2.f80290k = r0
                android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
                r2.l = r0
                android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
                r2.f80291m = r0
                r0 = 1082130432(0x40800000, float:4.0)
                r2.f80292n = r0
                return
        }

        @Override // w5.f.d
        public final boolean a() {
                r1 = this;
                m2.d r0 = r1.f80285f
                boolean r0 = r0.b()
                if (r0 != 0) goto L13
                m2.d r1 = r1.f80283d
                boolean r1 = r1.b()
                if (r1 == 0) goto L11
                goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }

        @Override // w5.f.d
        public final boolean b(int[] r6) {
                r5 = this;
                m2.d r0 = r5.f80285f
                boolean r1 = r0.b()
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L1c
                android.content.res.ColorStateList r1 = r0.f65042b
                int r4 = r1.getDefaultColor()
                int r1 = r1.getColorForState(r6, r4)
                int r4 = r0.f65043c
                if (r1 == r4) goto L1c
                r0.f65043c = r1
                r0 = r3
                goto L1d
            L1c:
                r0 = r2
            L1d:
                m2.d r5 = r5.f80283d
                boolean r1 = r5.b()
                if (r1 == 0) goto L36
                android.content.res.ColorStateList r1 = r5.f65042b
                int r4 = r1.getDefaultColor()
                int r6 = r1.getColorForState(r6, r4)
                int r1 = r5.f65043c
                if (r6 == r1) goto L36
                r5.f65043c = r6
                r2 = r3
            L36:
                r5 = r0 | r2
                return r5
        }

        public float getFillAlpha() {
                r0 = this;
                float r0 = r0.f80287h
                return r0
        }

        public int getFillColor() {
                r0 = this;
                m2.d r0 = r0.f80285f
                int r0 = r0.f65043c
                return r0
        }

        public float getStrokeAlpha() {
                r0 = this;
                float r0 = r0.f80286g
                return r0
        }

        public int getStrokeColor() {
                r0 = this;
                m2.d r0 = r0.f80283d
                int r0 = r0.f65043c
                return r0
        }

        public float getStrokeWidth() {
                r0 = this;
                float r0 = r0.f80284e
                return r0
        }

        public float getTrimPathEnd() {
                r0 = this;
                float r0 = r0.f80289j
                return r0
        }

        public float getTrimPathOffset() {
                r0 = this;
                float r0 = r0.f80290k
                return r0
        }

        public float getTrimPathStart() {
                r0 = this;
                float r0 = r0.f80288i
                return r0
        }

        public void setFillAlpha(float r1) {
                r0 = this;
                r0.f80287h = r1
                return
        }

        public void setFillColor(int r1) {
                r0 = this;
                m2.d r0 = r0.f80285f
                r0.f65043c = r1
                return
        }

        public void setStrokeAlpha(float r1) {
                r0 = this;
                r0.f80286g = r1
                return
        }

        public void setStrokeColor(int r1) {
                r0 = this;
                m2.d r0 = r0.f80283d
                r0.f65043c = r1
                return
        }

        public void setStrokeWidth(float r1) {
                r0 = this;
                r0.f80284e = r1
                return
        }

        public void setTrimPathEnd(float r1) {
                r0 = this;
                r0.f80289j = r1
                return
        }

        public void setTrimPathOffset(float r1) {
                r0 = this;
                r0.f80290k = r1
                return
        }

        public void setTrimPathStart(float r1) {
                r0 = this;
                r0.f80288i = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends w5.f.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Matrix f80293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList<w5.f.d> f80294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f80295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f80296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f80297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f80298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f80299g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f80300h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f80301i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final android.graphics.Matrix f80302j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.lang.String f80303k;

        public c() {
                r2 = this;
                r2.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r2.f80293a = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f80294b = r0
                r0 = 0
                r2.f80295c = r0
                r2.f80296d = r0
                r2.f80297e = r0
                r1 = 1065353216(0x3f800000, float:1.0)
                r2.f80298f = r1
                r2.f80299g = r1
                r2.f80300h = r0
                r2.f80301i = r0
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r2.f80302j = r0
                r0 = 0
                r2.f80303k = r0
                return
        }

        public c(w5.f.c r7, F.C1093a<java.lang.String, java.lang.Object> r8) {
                r6 = this;
                r6.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r6.f80293a = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6.f80294b = r0
                r0 = 0
                r6.f80295c = r0
                r6.f80296d = r0
                r6.f80297e = r0
                r1 = 1065353216(0x3f800000, float:1.0)
                r6.f80298f = r1
                r6.f80299g = r1
                r6.f80300h = r0
                r6.f80301i = r0
                android.graphics.Matrix r2 = new android.graphics.Matrix
                r2.<init>()
                r6.f80302j = r2
                r3 = 0
                r6.f80303k = r3
                float r3 = r7.f80295c
                r6.f80295c = r3
                float r3 = r7.f80296d
                r6.f80296d = r3
                float r3 = r7.f80297e
                r6.f80297e = r3
                float r3 = r7.f80298f
                r6.f80298f = r3
                float r3 = r7.f80299g
                r6.f80299g = r3
                float r3 = r7.f80300h
                r6.f80300h = r3
                float r3 = r7.f80301i
                r6.f80301i = r3
                java.lang.String r3 = r7.f80303k
                r6.f80303k = r3
                if (r3 == 0) goto L51
                r8.put(r3, r6)
            L51:
                android.graphics.Matrix r3 = r7.f80302j
                r2.set(r3)
                java.util.ArrayList<w5.f$d> r7 = r7.f80294b
                r2 = 0
            L59:
                int r3 = r7.size()
                if (r2 >= r3) goto Leb
                java.lang.Object r3 = r7.get(r2)
                boolean r4 = r3 instanceof w5.f.c
                if (r4 == 0) goto L74
                w5.f$c r3 = (w5.f.c) r3
                java.util.ArrayList<w5.f$d> r4 = r6.f80294b
                w5.f$c r5 = new w5.f$c
                r5.<init>(r3, r8)
                r4.add(r5)
                goto Ldf
            L74:
                boolean r4 = r3 instanceof w5.f.b
                if (r4 == 0) goto Lc8
                w5.f$b r4 = new w5.f$b
                w5.f$b r3 = (w5.f.b) r3
                r4.<init>(r3)
                r4.f80284e = r0
                r4.f80286g = r1
                r4.f80287h = r1
                r4.f80288i = r0
                r4.f80289j = r1
                r4.f80290k = r0
                android.graphics.Paint$Cap r5 = android.graphics.Paint.Cap.BUTT
                r4.l = r5
                android.graphics.Paint$Join r5 = android.graphics.Paint.Join.MITER
                r4.f80291m = r5
                r5 = 1082130432(0x40800000, float:4.0)
                r4.f80292n = r5
                m2.d r5 = r3.f80283d
                r4.f80283d = r5
                float r5 = r3.f80284e
                r4.f80284e = r5
                float r5 = r3.f80286g
                r4.f80286g = r5
                m2.d r5 = r3.f80285f
                r4.f80285f = r5
                int r5 = r3.f80306c
                r4.f80306c = r5
                float r5 = r3.f80287h
                r4.f80287h = r5
                float r5 = r3.f80288i
                r4.f80288i = r5
                float r5 = r3.f80289j
                r4.f80289j = r5
                float r5 = r3.f80290k
                r4.f80290k = r5
                android.graphics.Paint$Cap r5 = r3.l
                r4.l = r5
                android.graphics.Paint$Join r5 = r3.f80291m
                r4.f80291m = r5
                float r3 = r3.f80292n
                r4.f80292n = r3
                goto Ld3
            Lc8:
                boolean r4 = r3 instanceof w5.f.a
                if (r4 == 0) goto Le3
                w5.f$a r4 = new w5.f$a
                w5.f$a r3 = (w5.f.a) r3
                r4.<init>(r3)
            Ld3:
                java.util.ArrayList<w5.f$d> r3 = r6.f80294b
                r3.add(r4)
                java.lang.String r3 = r4.f80305b
                if (r3 == 0) goto Ldf
                r8.put(r3, r4)
            Ldf:
                int r2 = r2 + 1
                goto L59
            Le3:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "Unknown object in the tree!"
                r6.<init>(r7)
                throw r6
            Leb:
                return
        }

        @Override // w5.f.d
        public final boolean a() {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                java.util.ArrayList<w5.f$d> r2 = r4.f80294b
                int r3 = r2.size()
                if (r1 >= r3) goto L1b
                java.lang.Object r2 = r2.get(r1)
                w5.f$d r2 = (w5.f.d) r2
                boolean r2 = r2.a()
                if (r2 == 0) goto L18
                r4 = 1
                return r4
            L18:
                int r1 = r1 + 1
                goto L2
            L1b:
                return r0
        }

        @Override // w5.f.d
        public final boolean b(int[] r5) {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                java.util.ArrayList<w5.f$d> r2 = r4.f80294b
                int r3 = r2.size()
                if (r0 >= r3) goto L18
                java.lang.Object r2 = r2.get(r0)
                w5.f$d r2 = (w5.f.d) r2
                boolean r2 = r2.b(r5)
                r1 = r1 | r2
                int r0 = r0 + 1
                goto L2
            L18:
                return r1
        }

        public final void c() {
                r3 = this;
                android.graphics.Matrix r0 = r3.f80302j
                r0.reset()
                float r1 = r3.f80296d
                float r1 = -r1
                float r2 = r3.f80297e
                float r2 = -r2
                r0.postTranslate(r1, r2)
                float r1 = r3.f80298f
                float r2 = r3.f80299g
                r0.postScale(r1, r2)
                float r1 = r3.f80295c
                r2 = 0
                r0.postRotate(r1, r2, r2)
                float r1 = r3.f80300h
                float r2 = r3.f80296d
                float r1 = r1 + r2
                float r2 = r3.f80301i
                float r3 = r3.f80297e
                float r2 = r2 + r3
                r0.postTranslate(r1, r2)
                return
        }

        public java.lang.String getGroupName() {
                r0 = this;
                java.lang.String r0 = r0.f80303k
                return r0
        }

        public android.graphics.Matrix getLocalMatrix() {
                r0 = this;
                android.graphics.Matrix r0 = r0.f80302j
                return r0
        }

        public float getPivotX() {
                r0 = this;
                float r0 = r0.f80296d
                return r0
        }

        public float getPivotY() {
                r0 = this;
                float r0 = r0.f80297e
                return r0
        }

        public float getRotation() {
                r0 = this;
                float r0 = r0.f80295c
                return r0
        }

        public float getScaleX() {
                r0 = this;
                float r0 = r0.f80298f
                return r0
        }

        public float getScaleY() {
                r0 = this;
                float r0 = r0.f80299g
                return r0
        }

        public float getTranslateX() {
                r0 = this;
                float r0 = r0.f80300h
                return r0
        }

        public float getTranslateY() {
                r0 = this;
                float r0 = r0.f80301i
                return r0
        }

        public void setPivotX(float r2) {
                r1 = this;
                float r0 = r1.f80296d
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80296d = r2
                r1.c()
            Lb:
                return
        }

        public void setPivotY(float r2) {
                r1 = this;
                float r0 = r1.f80297e
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80297e = r2
                r1.c()
            Lb:
                return
        }

        public void setRotation(float r2) {
                r1 = this;
                float r0 = r1.f80295c
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80295c = r2
                r1.c()
            Lb:
                return
        }

        public void setScaleX(float r2) {
                r1 = this;
                float r0 = r1.f80298f
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80298f = r2
                r1.c()
            Lb:
                return
        }

        public void setScaleY(float r2) {
                r1 = this;
                float r0 = r1.f80299g
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80299g = r2
                r1.c()
            Lb:
                return
        }

        public void setTranslateX(float r2) {
                r1 = this;
                float r0 = r1.f80300h
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80300h = r2
                r1.c()
            Lb:
                return
        }

        public void setTranslateY(float r2) {
                r1 = this;
                float r0 = r1.f80301i
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto Lb
                r1.f80301i = r2
                r1.c()
            Lb:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        public d() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean b(int[] r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends w5.f.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n2.d.a[] f80304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f80305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f80306c;

        public e() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f80304a = r0
                r0 = 0
                r1.f80306c = r0
                return
        }

        public e(w5.f.e r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f80304a = r0
                r0 = 0
                r1.f80306c = r0
                java.lang.String r0 = r2.f80305b
                r1.f80305b = r0
                n2.d$a[] r2 = r2.f80304a
                n2.d$a[] r2 = p272n2.d.c(r2)
                r1.f80304a = r2
                return
        }

        public n2.d.a[] getPathData() {
                r0 = this;
                n2.d$a[] r0 = r0.f80304a
                return r0
        }

        public java.lang.String getPathName() {
                r0 = this;
                java.lang.String r0 = r0.f80305b
                return r0
        }

        public void setPathData(n2.d.a[] r8) {
                r7 = this;
                n2.d$a[] r0 = r7.f80304a
                r1 = 0
                if (r0 == 0) goto L28
                if (r8 != 0) goto L8
                goto L28
            L8:
                int r2 = r0.length
                int r3 = r8.length
                if (r2 == r3) goto Ld
                goto L28
            Ld:
                r2 = r1
            Le:
                int r3 = r0.length
                if (r2 >= r3) goto L27
                r3 = r0[r2]
                char r4 = r3.f65675a
                r5 = r8[r2]
                char r6 = r5.f65675a
                if (r4 != r6) goto L28
                float[] r3 = r3.f65676b
                int r3 = r3.length
                float[] r4 = r5.f65676b
                int r4 = r4.length
                if (r3 == r4) goto L24
                goto L28
            L24:
                int r2 = r2 + 1
                goto Le
            L27:
                r1 = 1
            L28:
                if (r1 != 0) goto L31
                n2.d$a[] r8 = p272n2.d.c(r8)
                r7.f80304a = r8
                return
            L31:
                n2.d$a[] r7 = r7.f80304a
                r0 = 0
                r1 = r0
            L35:
                int r2 = r8.length
                if (r1 >= r2) goto L56
                r2 = r7[r1]
                r3 = r8[r1]
                char r3 = r3.f65675a
                r2.f65675a = r3
                r2 = r0
            L41:
                r3 = r8[r1]
                float[] r3 = r3.f65676b
                int r4 = r3.length
                if (r2 >= r4) goto L53
                r4 = r7[r1]
                float[] r4 = r4.f65676b
                r3 = r3[r2]
                r4[r2] = r3
                int r2 = r2 + 1
                goto L41
            L53:
                int r1 = r1 + 1
                goto L35
            L56:
                return
        }
    }

    /* JADX INFO: renamed from: w5.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0863f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final android.graphics.Matrix f80307p = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Path f80308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Path f80309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.graphics.Matrix f80310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.graphics.Paint f80311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.graphics.Paint f80312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.graphics.PathMeasure f80313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final w5.f.c f80314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f80315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f80316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f80317j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f80318k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public java.lang.String f80319m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public java.lang.Boolean f80320n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final F.C1093a<java.lang.String, java.lang.Object> f80321o;

        static {
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                p451w5.f.C0863f.f80307p = r0
                return
        }

        public C0863f() {
                r1 = this;
                r1.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r1.f80310c = r0
                r0 = 0
                r1.f80315h = r0
                r1.f80316i = r0
                r1.f80317j = r0
                r1.f80318k = r0
                r0 = 255(0xff, float:3.57E-43)
                r1.l = r0
                r0 = 0
                r1.f80319m = r0
                r1.f80320n = r0
                F.a r0 = new F.a
                r0.<init>()
                r1.f80321o = r0
                w5.f$c r0 = new w5.f$c
                r0.<init>()
                r1.f80314g = r0
                android.graphics.Path r0 = new android.graphics.Path
                r0.<init>()
                r1.f80308a = r0
                android.graphics.Path r0 = new android.graphics.Path
                r0.<init>()
                r1.f80309b = r0
                return
        }

        public C0863f(p451w5.f.C0863f r4) {
                r3 = this;
                r3.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r3.f80310c = r0
                r0 = 0
                r3.f80315h = r0
                r3.f80316i = r0
                r3.f80317j = r0
                r3.f80318k = r0
                r0 = 255(0xff, float:3.57E-43)
                r3.l = r0
                r0 = 0
                r3.f80319m = r0
                r3.f80320n = r0
                F.a r0 = new F.a
                r0.<init>()
                r3.f80321o = r0
                w5.f$c r1 = new w5.f$c
                w5.f$c r2 = r4.f80314g
                r1.<init>(r2, r0)
                r3.f80314g = r1
                android.graphics.Path r1 = new android.graphics.Path
                android.graphics.Path r2 = r4.f80308a
                r1.<init>(r2)
                r3.f80308a = r1
                android.graphics.Path r1 = new android.graphics.Path
                android.graphics.Path r2 = r4.f80309b
                r1.<init>(r2)
                r3.f80309b = r1
                float r1 = r4.f80315h
                r3.f80315h = r1
                float r1 = r4.f80316i
                r3.f80316i = r1
                float r1 = r4.f80317j
                r3.f80317j = r1
                float r1 = r4.f80318k
                r3.f80318k = r1
                int r1 = r4.l
                r3.l = r1
                java.lang.String r1 = r4.f80319m
                r3.f80319m = r1
                java.lang.String r1 = r4.f80319m
                if (r1 == 0) goto L5d
                r0.put(r1, r3)
            L5d:
                java.lang.Boolean r4 = r4.f80320n
                r3.f80320n = r4
                return
        }

        public final void a(w5.f.c r22, android.graphics.Matrix r23, android.graphics.Canvas r24, int r25, int r26) {
                r21 = this;
                r6 = r22
                r7 = 1
                android.graphics.Matrix r0 = r6.f80293a
                r1 = r23
                r0.set(r1)
                android.graphics.Matrix r0 = r6.f80302j
                android.graphics.Matrix r2 = r6.f80293a
                r2.preConcat(r0)
                r24.save()
                r8 = 0
                r9 = r8
            L16:
                java.util.ArrayList<w5.f$d> r0 = r6.f80294b
                int r1 = r0.size()
                if (r9 >= r1) goto L22b
                java.lang.Object r0 = r0.get(r9)
                w5.f$d r0 = (w5.f.d) r0
                boolean r1 = r0 instanceof w5.f.c
                if (r1 == 0) goto L3d
                r1 = r0
                w5.f$c r1 = (w5.f.c) r1
                r0 = r21
                r3 = r24
                r4 = r25
                r5 = r26
                r0.a(r1, r2, r3, r4, r5)
                r1 = r0
            L37:
                r10 = r26
                r19 = r7
                goto L222
            L3d:
                r1 = r21
                r3 = r24
                boolean r4 = r0 instanceof w5.f.e
                if (r4 == 0) goto L21e
                w5.f$e r0 = (w5.f.e) r0
                r4 = r25
                float r5 = (float) r4
                float r10 = r1.f80317j
                float r5 = r5 / r10
                r10 = r26
                float r11 = (float) r10
                float r12 = r1.f80318k
                float r11 = r11 / r12
                float r12 = java.lang.Math.min(r5, r11)
                android.graphics.Matrix r13 = r1.f80310c
                r13.set(r2)
                r13.postScale(r5, r11)
                r14 = 4
                float[] r14 = new float[r14]
                r14 = {x0232: FILL_ARRAY_DATA , data: [0, 1065353216, 1065353216, 0} // fill-array
                r2.mapVectors(r14)
                r15 = r14[r8]
                r23 = r12
                r16 = 1065353216(0x3f800000, float:1.0)
                double r11 = (double) r15
                r15 = r14[r7]
                r17 = 0
                double r5 = (double) r15
                double r5 = java.lang.Math.hypot(r11, r5)
                float r5 = (float) r5
                r6 = 2
                r11 = r14[r6]
                double r11 = (double) r11
                r15 = 3
                r18 = r6
                r6 = r14[r15]
                r19 = r7
                r20 = r8
                double r7 = (double) r6
                double r6 = java.lang.Math.hypot(r11, r7)
                float r6 = (float) r6
                r7 = r14[r20]
                r8 = r14[r19]
                r11 = r14[r18]
                r12 = r14[r15]
                float r7 = r7 * r12
                float r8 = r8 * r11
                float r7 = r7 - r8
                float r5 = java.lang.Math.max(r5, r6)
                int r6 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
                if (r6 <= 0) goto La5
                float r6 = java.lang.Math.abs(r7)
                float r6 = r6 / r5
                goto La7
            La5:
                r6 = r17
            La7:
                int r5 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
                if (r5 != 0) goto Lad
                goto L21b
            Lad:
                r0.getClass()
                android.graphics.Path r5 = r1.f80308a
                r5.reset()
                n2.d$a[] r7 = r0.f80304a
                if (r7 == 0) goto Lbc
                n2.d.a.b(r7, r5)
            Lbc:
                android.graphics.Path r7 = r1.f80309b
                r7.reset()
                boolean r8 = r0 instanceof w5.f.a
                if (r8 == 0) goto Ld9
                int r0 = r0.f80306c
                if (r0 != 0) goto Lcc
                android.graphics.Path$FillType r0 = android.graphics.Path.FillType.WINDING
                goto Lce
            Lcc:
                android.graphics.Path$FillType r0 = android.graphics.Path.FillType.EVEN_ODD
            Lce:
                r7.setFillType(r0)
                r7.addPath(r5, r13)
                r3.clipPath(r7)
                goto L21b
            Ld9:
                w5.f$b r0 = (w5.f.b) r0
                float r8 = r0.f80288i
                int r11 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
                if (r11 != 0) goto Le7
                float r11 = r0.f80289j
                int r11 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
                if (r11 == 0) goto L12d
            Le7:
                float r11 = r0.f80290k
                float r8 = r8 + r11
                float r8 = r8 % r16
                float r12 = r0.f80289j
                float r12 = r12 + r11
                float r12 = r12 % r16
                android.graphics.PathMeasure r11 = r1.f80313f
                if (r11 != 0) goto Lfc
                android.graphics.PathMeasure r11 = new android.graphics.PathMeasure
                r11.<init>()
                r1.f80313f = r11
            Lfc:
                android.graphics.PathMeasure r11 = r1.f80313f
                r14 = r20
                r11.setPath(r5, r14)
                android.graphics.PathMeasure r11 = r1.f80313f
                float r11 = r11.getLength()
                float r8 = r8 * r11
                float r12 = r12 * r11
                r5.reset()
                int r15 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
                if (r15 <= 0) goto L121
                android.graphics.PathMeasure r15 = r1.f80313f
                r14 = r19
                r15.getSegment(r8, r11, r5, r14)
                android.graphics.PathMeasure r8 = r1.f80313f
                r11 = r17
                r8.getSegment(r11, r12, r5, r14)
                goto L12a
            L121:
                r11 = r17
                r14 = r19
                android.graphics.PathMeasure r15 = r1.f80313f
                r15.getSegment(r8, r12, r5, r14)
            L12a:
                r5.rLineTo(r11, r11)
            L12d:
                r7.addPath(r5, r13)
                m2.d r5 = r0.f80285f
                android.graphics.Shader r8 = r5.f65041a
                if (r8 == 0) goto L137
                goto L13b
            L137:
                int r8 = r5.f65043c
                if (r8 == 0) goto L13d
            L13b:
                r8 = 1
                goto L13e
            L13d:
                r8 = 0
            L13e:
                r12 = 0
                r14 = 255(0xff, float:3.57E-43)
                r15 = 1132396544(0x437f0000, float:255.0)
                if (r8 == 0) goto L1a6
                android.graphics.Paint r8 = r1.f80312e
                if (r8 != 0) goto L15a
                android.graphics.Paint r8 = new android.graphics.Paint
                r11 = 1
                r16 = 16777215(0xffffff, float:2.3509886E-38)
                r8.<init>(r11)
                r1.f80312e = r8
                android.graphics.Paint$Style r11 = android.graphics.Paint.Style.FILL
                r8.setStyle(r11)
                goto L15d
            L15a:
                r16 = 16777215(0xffffff, float:2.3509886E-38)
            L15d:
                android.graphics.Paint r8 = r1.f80312e
                android.graphics.Shader r11 = r5.f65041a
                if (r11 == 0) goto L176
                r11.setLocalMatrix(r13)
                r8.setShader(r11)
                float r5 = r0.f80287h
                float r5 = r5 * r15
                int r5 = java.lang.Math.round(r5)
                r8.setAlpha(r5)
                r17 = r15
                goto L193
            L176:
                r8.setShader(r12)
                r8.setAlpha(r14)
                int r5 = r5.f65043c
                float r11 = r0.f80287h
                android.graphics.PorterDuff$Mode r17 = p451w5.f.f80274k
                r17 = r15
                int r15 = android.graphics.Color.alpha(r5)
                r5 = r5 & r16
                float r15 = (float) r15
                float r15 = r15 * r11
                int r11 = (int) r15
                int r11 = r11 << 24
                r5 = r5 | r11
                r8.setColor(r5)
            L193:
                r8.setColorFilter(r12)
                int r5 = r0.f80306c
                if (r5 != 0) goto L19d
                android.graphics.Path$FillType r5 = android.graphics.Path.FillType.WINDING
                goto L19f
            L19d:
                android.graphics.Path$FillType r5 = android.graphics.Path.FillType.EVEN_ODD
            L19f:
                r7.setFillType(r5)
                r3.drawPath(r7, r8)
                goto L1ab
            L1a6:
                r17 = r15
                r16 = 16777215(0xffffff, float:2.3509886E-38)
            L1ab:
                m2.d r5 = r0.f80283d
                android.graphics.Shader r8 = r5.f65041a
                if (r8 == 0) goto L1b2
                goto L1b6
            L1b2:
                int r8 = r5.f65043c
                if (r8 == 0) goto L21b
            L1b6:
                android.graphics.Paint r8 = r1.f80311d
                if (r8 != 0) goto L1c7
                android.graphics.Paint r8 = new android.graphics.Paint
                r11 = 1
                r8.<init>(r11)
                r1.f80311d = r8
                android.graphics.Paint$Style r11 = android.graphics.Paint.Style.STROKE
                r8.setStyle(r11)
            L1c7:
                android.graphics.Paint r8 = r1.f80311d
                android.graphics.Paint$Join r11 = r0.f80291m
                if (r11 == 0) goto L1d0
                r8.setStrokeJoin(r11)
            L1d0:
                android.graphics.Paint$Cap r11 = r0.l
                if (r11 == 0) goto L1d7
                r8.setStrokeCap(r11)
            L1d7:
                float r11 = r0.f80292n
                r8.setStrokeMiter(r11)
                android.graphics.Shader r11 = r5.f65041a
                if (r11 == 0) goto L1f2
                r11.setLocalMatrix(r13)
                r8.setShader(r11)
                float r5 = r0.f80286g
                float r5 = r5 * r17
                int r5 = java.lang.Math.round(r5)
                r8.setAlpha(r5)
                goto L20d
            L1f2:
                r8.setShader(r12)
                r8.setAlpha(r14)
                int r5 = r5.f65043c
                float r11 = r0.f80286g
                android.graphics.PorterDuff$Mode r13 = p451w5.f.f80274k
                int r13 = android.graphics.Color.alpha(r5)
                r5 = r5 & r16
                float r13 = (float) r13
                float r13 = r13 * r11
                int r11 = (int) r13
                int r11 = r11 << 24
                r5 = r5 | r11
                r8.setColor(r5)
            L20d:
                r8.setColorFilter(r12)
                float r12 = r23 * r6
                float r0 = r0.f80284e
                float r0 = r0 * r12
                r8.setStrokeWidth(r0)
                r3.drawPath(r7, r8)
            L21b:
                r19 = 1
                goto L222
            L21e:
                r4 = r25
                goto L37
            L222:
                int r9 = r9 + 1
                r6 = r22
                r7 = r19
                r8 = 0
                goto L16
            L22b:
                r3 = r24
                r3.restore()
                return
        }

        public float getAlpha() {
                r1 = this;
                int r1 = r1.getRootAlpha()
                float r1 = (float) r1
                r0 = 1132396544(0x437f0000, float:255.0)
                float r1 = r1 / r0
                return r1
        }

        public int getRootAlpha() {
                r0 = this;
                int r0 = r0.l
                return r0
        }

        public void setAlpha(float r2) {
                r1 = this;
                r0 = 1132396544(0x437f0000, float:255.0)
                float r2 = r2 * r0
                int r2 = (int) r2
                r1.setRootAlpha(r2)
                return
        }

        public void setRootAlpha(int r1) {
                r0 = this;
                r0.l = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends android.graphics.drawable.Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f80322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p451w5.f.C0863f f80323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.content.res.ColorStateList f80324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.graphics.PorterDuff.Mode f80325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f80326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.graphics.Bitmap f80327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.content.res.ColorStateList f80328g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.graphics.PorterDuff.Mode f80329h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f80330i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f80331j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f80332k;
        public android.graphics.Paint l;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
                r0 = this;
                int r0 = r0.f80322a
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable() {
                r1 = this;
                w5.f r0 = new w5.f
                r0.<init>(r1)
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r1) {
                r0 = this;
                w5.f r1 = new w5.f
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends android.graphics.drawable.Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.drawable.Drawable.ConstantState f80333a;

        public h(android.graphics.drawable.Drawable.ConstantState r1) {
                r0 = this;
                r0.<init>()
                r0.f80333a = r1
                return
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
                r0 = this;
                android.graphics.drawable.Drawable$ConstantState r0 = r0.f80333a
                boolean r0 = r0.canApplyTheme()
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
                r0 = this;
                android.graphics.drawable.Drawable$ConstantState r0 = r0.f80333a
                int r0 = r0.getChangingConfigurations()
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable() {
                r1 = this;
                w5.f r0 = new w5.f
                r0.<init>()
                android.graphics.drawable.Drawable$ConstantState r1 = r1.f80333a
                android.graphics.drawable.Drawable r1 = r1.newDrawable()
                android.graphics.drawable.VectorDrawable r1 = (android.graphics.drawable.VectorDrawable) r1
                r0.f80273a = r1
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r2) {
                r1 = this;
                w5.f r0 = new w5.f
                r0.<init>()
                android.graphics.drawable.Drawable$ConstantState r1 = r1.f80333a
                android.graphics.drawable.Drawable r1 = r1.newDrawable(r2)
                android.graphics.drawable.VectorDrawable r1 = (android.graphics.drawable.VectorDrawable) r1
                r0.f80273a = r1
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r2, android.content.res.Resources.Theme r3) {
                r1 = this;
                w5.f r0 = new w5.f
                r0.<init>()
                android.graphics.drawable.Drawable$ConstantState r1 = r1.f80333a
                android.graphics.drawable.Drawable r1 = r1.newDrawable(r2, r3)
                android.graphics.drawable.VectorDrawable r1 = (android.graphics.drawable.VectorDrawable) r1
                r0.f80273a = r1
                return r0
        }
    }

    static {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            p451w5.f.f80274k = r0
            return
    }

    public f() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f80279f = r0
            r0 = 9
            float[] r0 = new float[r0]
            r2.f80280g = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.f80281h = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.f80282j = r0
            w5.f$g r0 = new w5.f$g
            r0.<init>()
            r1 = 0
            r0.f80324c = r1
            android.graphics.PorterDuff$Mode r1 = p451w5.f.f80274k
            r0.f80325d = r1
            w5.f$f r1 = new w5.f$f
            r1.<init>()
            r0.f80323b = r1
            r2.f80275b = r0
            return
    }

    public f(w5.f.g r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f80279f = r0
            r0 = 9
            float[] r0 = new float[r0]
            r1.f80280g = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.f80281h = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f80282j = r0
            r1.f80275b = r2
            android.content.res.ColorStateList r0 = r2.f80324c
            android.graphics.PorterDuff$Mode r2 = r2.f80325d
            android.graphics.PorterDuffColorFilter r2 = r1.a(r0, r2)
            r1.f80276c = r2
            return
    }

    public final android.graphics.PorterDuffColorFilter a(android.content.res.ColorStateList r2, android.graphics.PorterDuff.Mode r3) {
            r1 = this;
            if (r2 == 0) goto L14
            if (r3 != 0) goto L5
            goto L14
        L5:
            int[] r1 = r1.getState()
            r0 = 0
            int r1 = r2.getColorForState(r1, r0)
            android.graphics.PorterDuffColorFilter r2 = new android.graphics.PorterDuffColorFilter
            r2.<init>(r1, r3)
            return r2
        L14:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f80273a
            if (r0 == 0) goto L7
            r0.canApplyTheme()
        L7:
            r0 = 0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            android.graphics.drawable.Drawable r2 = r0.f80273a
            if (r2 == 0) goto Lc
            r2.draw(r1)
            return
        Lc:
            android.graphics.Rect r2 = r0.f80282j
            r0.copyBounds(r2)
            int r3 = r2.width()
            if (r3 <= 0) goto L16e
            int r3 = r2.height()
            if (r3 > 0) goto L1f
            goto L16e
        L1f:
            android.graphics.ColorFilter r3 = r0.f80277d
            if (r3 != 0) goto L25
            android.graphics.PorterDuffColorFilter r3 = r0.f80276c
        L25:
            android.graphics.Matrix r4 = r0.f80281h
            r1.getMatrix(r4)
            float[] r5 = r0.f80280g
            r4.getValues(r5)
            r4 = 0
            r6 = r5[r4]
            float r6 = java.lang.Math.abs(r6)
            r7 = 4
            r7 = r5[r7]
            float r7 = java.lang.Math.abs(r7)
            r8 = 1
            r9 = r5[r8]
            float r9 = java.lang.Math.abs(r9)
            r10 = 3
            r5 = r5[r10]
            float r5 = java.lang.Math.abs(r5)
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            r11 = 1065353216(0x3f800000, float:1.0)
            if (r9 != 0) goto L56
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 == 0) goto L58
        L56:
            r6 = r11
            r7 = r6
        L58:
            int r5 = r2.width()
            float r5 = (float) r5
            float r5 = r5 * r6
            int r5 = (int) r5
            int r6 = r2.height()
            float r6 = (float) r6
            float r6 = r6 * r7
            int r6 = (int) r6
            r7 = 2048(0x800, float:2.87E-42)
            int r5 = java.lang.Math.min(r7, r5)
            int r6 = java.lang.Math.min(r7, r6)
            if (r5 <= 0) goto L16e
            if (r6 > 0) goto L76
            goto L16e
        L76:
            int r7 = r1.save()
            int r9 = r2.left
            float r9 = (float) r9
            int r12 = r2.top
            float r12 = (float) r12
            r1.translate(r9, r12)
            boolean r9 = r0.isAutoMirrored()
            if (r9 == 0) goto L9c
            int r9 = r0.getLayoutDirection()
            if (r9 != r8) goto L9c
            int r9 = r2.width()
            float r9 = (float) r9
            r1.translate(r9, r10)
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.scale(r9, r11)
        L9c:
            r2.offsetTo(r4, r4)
            w5.f$g r9 = r0.f80275b
            android.graphics.Bitmap r10 = r9.f80327f
            if (r10 == 0) goto Lb4
            int r10 = r10.getWidth()
            if (r5 != r10) goto Lb4
            android.graphics.Bitmap r10 = r9.f80327f
            int r10 = r10.getHeight()
            if (r6 != r10) goto Lb4
            goto Lbe
        Lb4:
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r5, r6, r10)
            r9.f80327f = r10
            r9.f80332k = r8
        Lbe:
            boolean r9 = r0.f80279f
            if (r9 != 0) goto Lde
            w5.f$g r9 = r0.f80275b
            android.graphics.Bitmap r10 = r9.f80327f
            r10.eraseColor(r4)
            android.graphics.Canvas r15 = new android.graphics.Canvas
            android.graphics.Bitmap r4 = r9.f80327f
            r15.<init>(r4)
            w5.f$f r12 = r9.f80323b
            android.graphics.Matrix r14 = p451w5.f.C0863f.f80307p
            w5.f$c r13 = r12.f80314g
            r16 = r5
            r17 = r6
            r12.a(r13, r14, r15, r16, r17)
            goto L134
        Lde:
            r16 = r5
            r17 = r6
            w5.f$g r5 = r0.f80275b
            boolean r6 = r5.f80332k
            if (r6 != 0) goto L105
            android.content.res.ColorStateList r6 = r5.f80328g
            android.content.res.ColorStateList r9 = r5.f80324c
            if (r6 != r9) goto L105
            android.graphics.PorterDuff$Mode r6 = r5.f80329h
            android.graphics.PorterDuff$Mode r9 = r5.f80325d
            if (r6 != r9) goto L105
            boolean r6 = r5.f80331j
            boolean r9 = r5.f80326e
            if (r6 != r9) goto L105
            int r6 = r5.f80330i
            w5.f$f r5 = r5.f80323b
            int r5 = r5.getRootAlpha()
            if (r6 != r5) goto L105
            goto L134
        L105:
            w5.f$g r5 = r0.f80275b
            android.graphics.Bitmap r6 = r5.f80327f
            r6.eraseColor(r4)
            android.graphics.Canvas r15 = new android.graphics.Canvas
            android.graphics.Bitmap r6 = r5.f80327f
            r15.<init>(r6)
            w5.f$f r12 = r5.f80323b
            android.graphics.Matrix r14 = p451w5.f.C0863f.f80307p
            w5.f$c r13 = r12.f80314g
            r12.a(r13, r14, r15, r16, r17)
            w5.f$g r5 = r0.f80275b
            android.content.res.ColorStateList r6 = r5.f80324c
            r5.f80328g = r6
            android.graphics.PorterDuff$Mode r6 = r5.f80325d
            r5.f80329h = r6
            w5.f$f r6 = r5.f80323b
            int r6 = r6.getRootAlpha()
            r5.f80330i = r6
            boolean r6 = r5.f80326e
            r5.f80331j = r6
            r5.f80332k = r4
        L134:
            w5.f$g r0 = r0.f80275b
            w5.f$f r4 = r0.f80323b
            int r4 = r4.getRootAlpha()
            r5 = 255(0xff, float:3.57E-43)
            r6 = 0
            if (r4 >= r5) goto L142
            goto L146
        L142:
            if (r3 != 0) goto L146
            r3 = r6
            goto L166
        L146:
            android.graphics.Paint r4 = r0.l
            if (r4 != 0) goto L154
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r0.l = r4
            r4.setFilterBitmap(r8)
        L154:
            android.graphics.Paint r4 = r0.l
            w5.f$f r5 = r0.f80323b
            int r5 = r5.getRootAlpha()
            r4.setAlpha(r5)
            android.graphics.Paint r4 = r0.l
            r4.setColorFilter(r3)
            android.graphics.Paint r3 = r0.l
        L166:
            android.graphics.Bitmap r0 = r0.f80327f
            r1.drawBitmap(r0, r6, r2, r3)
            r1.restoreToCount(r7)
        L16e:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getAlpha()
            return r1
        L9:
            w5.f$g r1 = r1.f80275b
            w5.f$f r1 = r1.f80323b
            int r1 = r1.getRootAlpha()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getChangingConfigurations()
            return r1
        L9:
            int r0 = super.getChangingConfigurations()
            w5.f$g r1 = r1.f80275b
            int r1 = r1.getChangingConfigurations()
            r1 = r1 | r0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.ColorFilter getColorFilter() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            android.graphics.ColorFilter r1 = r0.getColorFilter()
            return r1
        L9:
            android.graphics.ColorFilter r1 = r1.f80277d
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable.ConstantState getConstantState() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto L10
            w5.f$h r0 = new w5.f$h
            android.graphics.drawable.Drawable r2 = r2.f80273a
            android.graphics.drawable.Drawable$ConstantState r2 = r2.getConstantState()
            r0.<init>(r2)
            return r0
        L10:
            w5.f$g r0 = r2.f80275b
            int r1 = r2.getChangingConfigurations()
            r0.f80322a = r1
            w5.f$g r2 = r2.f80275b
            return r2
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getIntrinsicHeight()
            return r1
        L9:
            w5.f$g r1 = r1.f80275b
            w5.f$f r1 = r1.f80323b
            float r1 = r1.f80316i
            int r1 = (int) r1
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getIntrinsicWidth()
            return r1
        L9:
            w5.f$g r1 = r1.f80275b
            w5.f$f r1 = r1.f80323b
            float r1 = r1.f80315h
            int r1 = (int) r1
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f80273a
            if (r0 == 0) goto L9
            int r0 = r0.getOpacity()
            return r0
        L9:
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(android.content.res.Resources r2, org.xmlpull.v1.XmlPullParser r3, android.util.AttributeSet r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.inflate(r2, r3, r4)
            return
        L8:
            r0 = 0
            r1.inflate(r2, r3, r4, r0)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(android.content.res.Resources r25, org.xmlpull.v1.XmlPullParser r26, android.util.AttributeSet r27, android.content.res.Resources.Theme r28) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            android.graphics.drawable.Drawable r5 = r0.f80273a
            if (r5 == 0) goto L12
            r5.inflate(r1, r2, r3, r4)
            return
        L12:
            w5.f$g r5 = r0.f80275b
            w5.f$f r6 = new w5.f$f
            r6.<init>()
            r5.f80323b = r6
            int[] r6 = p451w5.a.f80253a
            android.content.res.TypedArray r6 = p253m2.i.e(r1, r4, r3, r6)
            w5.f$g r7 = r0.f80275b
            w5.f$f r8 = r7.f80323b
            java.lang.String r9 = "tintMode"
            boolean r9 = p253m2.i.d(r2, r9)
            r10 = 6
            r11 = -1
            if (r9 != 0) goto L31
            r9 = r11
            goto L35
        L31:
            int r9 = r6.getInt(r10, r11)
        L35:
            android.graphics.PorterDuff$Mode r12 = android.graphics.PorterDuff.Mode.SRC_IN
            r13 = 3
            r14 = 9
            r15 = 5
            if (r9 == r13) goto L51
            if (r9 == r15) goto L53
            if (r9 == r14) goto L4e
            switch(r9) {
                case 14: goto L4b;
                case 15: goto L48;
                case 16: goto L45;
                default: goto L44;
            }
        L44:
            goto L53
        L45:
            android.graphics.PorterDuff$Mode r12 = android.graphics.PorterDuff.Mode.ADD
            goto L53
        L48:
            android.graphics.PorterDuff$Mode r12 = android.graphics.PorterDuff.Mode.SCREEN
            goto L53
        L4b:
            android.graphics.PorterDuff$Mode r12 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L53
        L4e:
            android.graphics.PorterDuff$Mode r12 = android.graphics.PorterDuff.Mode.SRC_ATOP
            goto L53
        L51:
            android.graphics.PorterDuff$Mode r12 = android.graphics.PorterDuff.Mode.SRC_OVER
        L53:
            r7.f80325d = r12
            android.content.res.ColorStateList r9 = p253m2.i.b(r6, r2, r4)
            if (r9 == 0) goto L5d
            r7.f80324c = r9
        L5d:
            boolean r9 = r7.f80326e
            java.lang.String r12 = "http://schemas.android.com/apk/res/android"
            java.lang.String r10 = "autoMirrored"
            java.lang.String r10 = r2.getAttributeValue(r12, r10)
            if (r10 == 0) goto L6d
            boolean r9 = r6.getBoolean(r15, r9)
        L6d:
            r7.f80326e = r9
            float r7 = r8.f80317j
            java.lang.String r9 = "viewportWidth"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            r10 = 0
            r15 = 1
            if (r9 == 0) goto L7d
            r9 = r15
            goto L7e
        L7d:
            r9 = r10
        L7e:
            r14 = 7
            if (r9 != 0) goto L82
            goto L86
        L82:
            float r7 = r6.getFloat(r14, r7)
        L86:
            r8.f80317j = r7
            float r7 = r8.f80318k
            java.lang.String r9 = "viewportHeight"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L94
            r9 = r15
            goto L95
        L94:
            r9 = r10
        L95:
            r14 = 8
            if (r9 != 0) goto L9a
            goto L9e
        L9a:
            float r7 = r6.getFloat(r14, r7)
        L9e:
            r8.f80318k = r7
            float r9 = r8.f80317j
            r17 = 0
            int r9 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r9 <= 0) goto L41f
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r7 <= 0) goto L404
            float r7 = r8.f80315h
            float r7 = r6.getDimension(r13, r7)
            r8.f80315h = r7
            float r7 = r8.f80316i
            r9 = 2
            float r7 = r6.getDimension(r9, r7)
            r8.f80316i = r7
            float r11 = r8.f80315h
            int r11 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r11 <= 0) goto L3e9
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r7 <= 0) goto L3ce
            float r7 = r8.getAlpha()
            java.lang.String r11 = "alpha"
            java.lang.String r11 = r2.getAttributeValue(r12, r11)
            if (r11 == 0) goto Ld5
            r11 = r15
            goto Ld6
        Ld5:
            r11 = r10
        Ld6:
            r14 = 4
            if (r11 != 0) goto Lda
            goto Lde
        Lda:
            float r7 = r6.getFloat(r14, r7)
        Lde:
            r8.setAlpha(r7)
            java.lang.String r7 = r6.getString(r10)
            if (r7 == 0) goto Lee
            r8.f80319m = r7
            F.a<java.lang.String, java.lang.Object> r11 = r8.f80321o
            r11.put(r7, r8)
        Lee:
            r6.recycle()
            int r6 = r0.getChangingConfigurations()
            r5.f80322a = r6
            r5.f80332k = r15
            w5.f$g r6 = r0.f80275b
            w5.f$f r7 = r6.f80323b
            java.util.ArrayDeque r8 = new java.util.ArrayDeque
            r8.<init>()
            w5.f$c r11 = r7.f80314g
            r8.push(r11)
            int r11 = r2.getEventType()
            int r18 = r2.getDepth()
            int r14 = r18 + 1
            r18 = r15
        L113:
            if (r11 == r15) goto L3b9
            int r15 = r2.getDepth()
            if (r15 >= r14) goto L11d
            if (r11 == r13) goto L3b9
        L11d:
            java.lang.String r15 = "group"
            if (r11 != r9) goto L38f
            java.lang.String r11 = r2.getName()
            java.lang.Object r20 = r8.peek()
            r13 = r20
            w5.f$c r13 = (w5.f.c) r13
            java.lang.String r9 = "path"
            boolean r9 = r9.equals(r11)
            F.a<java.lang.String, java.lang.Object> r10 = r7.f80321o
            r22 = r7
            java.lang.String r7 = "fillType"
            r23 = r9
            java.lang.String r9 = "pathData"
            if (r23 == 0) goto L281
            w5.f$b r11 = new w5.f$b
            r11.<init>()
            int[] r15 = p451w5.a.f80255c
            android.content.res.TypedArray r15 = p253m2.i.e(r1, r4, r3, r15)
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L25e
            r23 = r14
            r9 = 0
            java.lang.String r14 = r15.getString(r9)
            if (r14 == 0) goto L15b
            r11.f80305b = r14
        L15b:
            r9 = 2
            java.lang.String r14 = r15.getString(r9)
            if (r14 == 0) goto L168
            n2.d$a[] r9 = p272n2.d.b(r14)
            r11.f80304a = r9
        L168:
            java.lang.String r9 = "fillColor"
            r14 = 1
            m2.d r9 = p253m2.i.c(r15, r2, r4, r9, r14)
            r11.f80285f = r9
            float r9 = r11.f80287h
            java.lang.String r14 = "fillAlpha"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L181
            r14 = 12
            float r9 = r15.getFloat(r14, r9)
        L181:
            r11.f80287h = r9
            java.lang.String r9 = "strokeLineCap"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L195
            r9 = -1
            r14 = 8
            int r17 = r15.getInt(r14, r9)
            r9 = r17
            goto L196
        L195:
            r9 = -1
        L196:
            android.graphics.Paint$Cap r14 = r11.l
            if (r9 == 0) goto L1ab
            r18 = r14
            r14 = 1
            if (r9 == r14) goto L1a8
            r14 = 2
            if (r9 == r14) goto L1a5
            r14 = r18
            goto L1ad
        L1a5:
            android.graphics.Paint$Cap r14 = android.graphics.Paint.Cap.SQUARE
            goto L1ad
        L1a8:
            android.graphics.Paint$Cap r14 = android.graphics.Paint.Cap.ROUND
            goto L1ad
        L1ab:
            android.graphics.Paint$Cap r14 = android.graphics.Paint.Cap.BUTT
        L1ad:
            r11.l = r14
            java.lang.String r9 = "strokeLineJoin"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L1c1
            r9 = 9
            r14 = -1
            int r16 = r15.getInt(r9, r14)
            r9 = r16
            goto L1c3
        L1c1:
            r14 = -1
            r9 = r14
        L1c3:
            android.graphics.Paint$Join r14 = r11.f80291m
            if (r9 == 0) goto L1d8
            r18 = r14
            r14 = 1
            if (r9 == r14) goto L1d5
            r14 = 2
            if (r9 == r14) goto L1d2
            r14 = r18
            goto L1da
        L1d2:
            android.graphics.Paint$Join r14 = android.graphics.Paint.Join.BEVEL
            goto L1da
        L1d5:
            android.graphics.Paint$Join r14 = android.graphics.Paint.Join.ROUND
            goto L1da
        L1d8:
            android.graphics.Paint$Join r14 = android.graphics.Paint.Join.MITER
        L1da:
            r11.f80291m = r14
            float r9 = r11.f80292n
            java.lang.String r14 = "strokeMiterLimit"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L1ec
            r14 = 10
            float r9 = r15.getFloat(r14, r9)
        L1ec:
            r11.f80292n = r9
            java.lang.String r9 = "strokeColor"
            r14 = 3
            m2.d r9 = p253m2.i.c(r15, r2, r4, r9, r14)
            r11.f80283d = r9
            float r9 = r11.f80286g
            java.lang.String r14 = "strokeAlpha"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L207
            r14 = 11
            float r9 = r15.getFloat(r14, r9)
        L207:
            r11.f80286g = r9
            float r9 = r11.f80284e
            java.lang.String r14 = "strokeWidth"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L218
            r14 = 4
            float r9 = r15.getFloat(r14, r9)
        L218:
            r11.f80284e = r9
            float r9 = r11.f80289j
            java.lang.String r14 = "trimPathEnd"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L229
            r14 = 6
            float r9 = r15.getFloat(r14, r9)
        L229:
            r11.f80289j = r9
            float r9 = r11.f80290k
            java.lang.String r14 = "trimPathOffset"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L23a
            r14 = 7
            float r9 = r15.getFloat(r14, r9)
        L23a:
            r11.f80290k = r9
            float r9 = r11.f80288i
            java.lang.String r14 = "trimPathStart"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L24b
            r14 = 5
            float r9 = r15.getFloat(r14, r9)
        L24b:
            r11.f80288i = r9
            int r9 = r11.f80306c
            java.lang.String r7 = r2.getAttributeValue(r12, r7)
            if (r7 == 0) goto L25b
            r7 = 13
            int r9 = r15.getInt(r7, r9)
        L25b:
            r11.f80306c = r9
            goto L260
        L25e:
            r23 = r14
        L260:
            r15.recycle()
            java.util.ArrayList<w5.f$d> r7 = r13.f80294b
            r7.add(r11)
            java.lang.String r7 = r11.getPathName()
            if (r7 == 0) goto L275
            java.lang.String r7 = r11.getPathName()
            r10.put(r7, r11)
        L275:
            int r7 = r6.f80322a
            r6.f80322a = r7
            r11 = 0
            r15 = 1
            r16 = 9
            r18 = 0
            goto L389
        L281:
            r23 = r14
            r16 = 9
            java.lang.String r14 = "clip-path"
            boolean r14 = r14.equals(r11)
            if (r14 == 0) goto L2e1
            w5.f$a r11 = new w5.f$a
            r11.<init>()
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L2c7
            int[] r9 = p451w5.a.f80256d
            android.content.res.TypedArray r9 = p253m2.i.e(r1, r4, r3, r9)
            r14 = 0
            java.lang.String r15 = r9.getString(r14)
            if (r15 == 0) goto L2a7
            r11.f80305b = r15
        L2a7:
            r14 = 1
            java.lang.String r15 = r9.getString(r14)
            if (r15 == 0) goto L2b4
            n2.d$a[] r14 = p272n2.d.b(r15)
            r11.f80304a = r14
        L2b4:
            boolean r7 = p253m2.i.d(r2, r7)
            if (r7 != 0) goto L2bc
            r15 = 0
            goto L2c2
        L2bc:
            r7 = 2
            r14 = 0
            int r15 = r9.getInt(r7, r14)
        L2c2:
            r11.f80306c = r15
            r9.recycle()
        L2c7:
            java.util.ArrayList<w5.f$d> r7 = r13.f80294b
            r7.add(r11)
            java.lang.String r7 = r11.getPathName()
            if (r7 == 0) goto L2d9
            java.lang.String r7 = r11.getPathName()
            r10.put(r7, r11)
        L2d9:
            int r7 = r6.f80322a
            r6.f80322a = r7
        L2dd:
            r11 = 0
            r15 = 1
            goto L389
        L2e1:
            boolean r7 = r15.equals(r11)
            if (r7 == 0) goto L2dd
            w5.f$c r7 = new w5.f$c
            r7.<init>()
            int[] r9 = p451w5.a.f80254b
            android.content.res.TypedArray r9 = p253m2.i.e(r1, r4, r3, r9)
            float r11 = r7.f80295c
            java.lang.String r14 = "rotation"
            boolean r14 = p253m2.i.d(r2, r14)
            if (r14 != 0) goto L2fe
            r14 = 5
            goto L303
        L2fe:
            r14 = 5
            float r11 = r9.getFloat(r14, r11)
        L303:
            r7.f80295c = r11
            float r11 = r7.f80296d
            r15 = 1
            float r11 = r9.getFloat(r15, r11)
            r7.f80296d = r11
            float r11 = r7.f80297e
            r14 = 2
            float r11 = r9.getFloat(r14, r11)
            r7.f80297e = r11
            float r11 = r7.f80298f
            java.lang.String r14 = "scaleX"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L326
            r14 = 3
            float r11 = r9.getFloat(r14, r11)
        L326:
            r7.f80298f = r11
            float r11 = r7.f80299g
            java.lang.String r14 = "scaleY"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L338
            r14 = 4
            float r11 = r9.getFloat(r14, r11)
            goto L339
        L338:
            r14 = 4
        L339:
            r7.f80299g = r11
            float r11 = r7.f80300h
            java.lang.String r14 = "translateX"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L34b
            r14 = 6
            float r11 = r9.getFloat(r14, r11)
            goto L34c
        L34b:
            r14 = 6
        L34c:
            r7.f80300h = r11
            float r11 = r7.f80301i
            java.lang.String r14 = "translateY"
            java.lang.String r14 = r2.getAttributeValue(r12, r14)
            if (r14 == 0) goto L35e
            r14 = 7
            float r11 = r9.getFloat(r14, r11)
            goto L35f
        L35e:
            r14 = 7
        L35f:
            r7.f80301i = r11
            r11 = 0
            java.lang.String r14 = r9.getString(r11)
            if (r14 == 0) goto L36a
            r7.f80303k = r14
        L36a:
            r7.c()
            r9.recycle()
            java.util.ArrayList<w5.f$d> r9 = r13.f80294b
            r9.add(r7)
            r8.push(r7)
            java.lang.String r9 = r7.getGroupName()
            if (r9 == 0) goto L385
            java.lang.String r9 = r7.getGroupName()
            r10.put(r9, r7)
        L385:
            int r7 = r6.f80322a
            r6.f80322a = r7
        L389:
            r21 = r11
            r19 = r15
            r14 = 3
            goto L3a9
        L38f:
            r22 = r7
            r21 = r10
            r23 = r14
            r16 = 9
            r19 = 1
            r14 = r13
            if (r11 != r14) goto L3a9
            java.lang.String r7 = r2.getName()
            boolean r7 = r15.equals(r7)
            if (r7 == 0) goto L3a9
            r8.pop()
        L3a9:
            int r11 = r2.next()
            r13 = r14
            r15 = r19
            r10 = r21
            r7 = r22
            r14 = r23
            r9 = 2
            goto L113
        L3b9:
            if (r18 != 0) goto L3c6
            android.content.res.ColorStateList r1 = r5.f80324c
            android.graphics.PorterDuff$Mode r2 = r5.f80325d
            android.graphics.PorterDuffColorFilter r1 = r0.a(r1, r2)
            r0.f80276c = r1
            return
        L3c6:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "no path defined"
            r0.<init>(r1)
            throw r0
        L3ce:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<vector> tag requires height > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3e9:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<vector> tag requires width > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L404:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<vector> tag requires viewportHeight > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L41f:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = "<vector> tag requires viewportWidth > 0"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.invalidateSelf()
            return
        L8:
            super.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.isAutoMirrored()
            return r1
        L9:
            w5.f$g r1 = r1.f80275b
            boolean r1 = r1.f80326e
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto L9
            boolean r2 = r0.isStateful()
            return r2
        L9:
            boolean r0 = super.isStateful()
            if (r0 != 0) goto L3c
            w5.f$g r0 = r2.f80275b
            if (r0 == 0) goto L3a
            w5.f$f r0 = r0.f80323b
            java.lang.Boolean r1 = r0.f80320n
            if (r1 != 0) goto L25
            w5.f$c r1 = r0.f80314g
            boolean r1 = r1.a()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f80320n = r1
        L25:
            java.lang.Boolean r0 = r0.f80320n
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3c
            w5.f$g r2 = r2.f80275b
            android.content.res.ColorStateList r2 = r2.f80324c
            if (r2 == 0) goto L3a
            boolean r2 = r2.isStateful()
            if (r2 == 0) goto L3a
            goto L3c
        L3a:
            r2 = 0
            return r2
        L3c:
            r2 = 1
            return r2
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable mutate() {
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.f80273a
            if (r0 == 0) goto L8
            r0.mutate()
            return r5
        L8:
            boolean r0 = r5.f80278e
            if (r0 != 0) goto L64
            android.graphics.drawable.Drawable r0 = super.mutate()
            if (r0 != r5) goto L64
            w5.f$g r0 = new w5.f$g
            w5.f$g r1 = r5.f80275b
            r0.<init>()
            r2 = 0
            r0.f80324c = r2
            android.graphics.PorterDuff$Mode r2 = p451w5.f.f80274k
            r0.f80325d = r2
            if (r1 == 0) goto L5f
            int r2 = r1.f80322a
            r0.f80322a = r2
            w5.f$f r2 = new w5.f$f
            w5.f$f r3 = r1.f80323b
            r2.<init>(r3)
            r0.f80323b = r2
            w5.f$f r3 = r1.f80323b
            android.graphics.Paint r3 = r3.f80312e
            if (r3 == 0) goto L40
            android.graphics.Paint r3 = new android.graphics.Paint
            w5.f$f r4 = r1.f80323b
            android.graphics.Paint r4 = r4.f80312e
            r3.<init>(r4)
            r2.f80312e = r3
        L40:
            w5.f$f r2 = r1.f80323b
            android.graphics.Paint r2 = r2.f80311d
            if (r2 == 0) goto L53
            w5.f$f r2 = r0.f80323b
            android.graphics.Paint r3 = new android.graphics.Paint
            w5.f$f r4 = r1.f80323b
            android.graphics.Paint r4 = r4.f80311d
            r3.<init>(r4)
            r2.f80311d = r3
        L53:
            android.content.res.ColorStateList r2 = r1.f80324c
            r0.f80324c = r2
            android.graphics.PorterDuff$Mode r2 = r1.f80325d
            r0.f80325d = r2
            boolean r1 = r1.f80326e
            r0.f80326e = r1
        L5f:
            r5.f80275b = r0
            r0 = 1
            r5.f80278e = r0
        L64:
            return r5
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r1) {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f80273a
            if (r0 == 0) goto L7
            r0.setBounds(r1)
        L7:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r6) {
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.f80273a
            if (r0 == 0) goto L9
            boolean r5 = r0.setState(r6)
            return r5
        L9:
            w5.f$g r0 = r5.f80275b
            android.content.res.ColorStateList r1 = r0.f80324c
            r2 = 1
            if (r1 == 0) goto L1f
            android.graphics.PorterDuff$Mode r3 = r0.f80325d
            if (r3 == 0) goto L1f
            android.graphics.PorterDuffColorFilter r1 = r5.a(r1, r3)
            r5.f80276c = r1
            r5.invalidateSelf()
            r1 = r2
            goto L20
        L1f:
            r1 = 0
        L20:
            w5.f$f r3 = r0.f80323b
            java.lang.Boolean r4 = r3.f80320n
            if (r4 != 0) goto L32
            w5.f$c r4 = r3.f80314g
            boolean r4 = r4.a()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.f80320n = r4
        L32:
            java.lang.Boolean r3 = r3.f80320n
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L4d
            w5.f$f r3 = r0.f80323b
            w5.f$c r3 = r3.f80314g
            boolean r6 = r3.b(r6)
            boolean r3 = r0.f80332k
            r3 = r3 | r6
            r0.f80332k = r3
            if (r6 == 0) goto L4d
            r5.invalidateSelf()
            return r2
        L4d:
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(java.lang.Runnable r2, long r3) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.scheduleSelf(r2, r3)
            return
        L8:
            super.scheduleSelf(r2, r3)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setAlpha(r2)
            return
        L8:
            w5.f$g r0 = r1.f80275b
            w5.f$f r0 = r0.f80323b
            int r0 = r0.getRootAlpha()
            if (r0 == r2) goto L1c
            w5.f$g r0 = r1.f80275b
            w5.f$f r0 = r0.f80323b
            r0.setRootAlpha(r2)
            r1.invalidateSelf()
        L1c:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setAutoMirrored(r2)
            return
        L8:
            w5.f$g r1 = r1.f80275b
            r1.f80326e = r2
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setColorFilter(r2)
            return
        L8:
            r1.f80277d = r2
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            p292o2.a.a(r0, r2)
            return
        L8:
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r1.setTintList(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(android.content.res.ColorStateList r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto L8
            r0.setTintList(r3)
            return
        L8:
            w5.f$g r0 = r2.f80275b
            android.content.res.ColorStateList r1 = r0.f80324c
            if (r1 == r3) goto L1b
            r0.f80324c = r3
            android.graphics.PorterDuff$Mode r0 = r0.f80325d
            android.graphics.PorterDuffColorFilter r3 = r2.a(r3, r0)
            r2.f80276c = r3
            r2.invalidateSelf()
        L1b:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(android.graphics.PorterDuff.Mode r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto L8
            r0.setTintMode(r3)
            return
        L8:
            w5.f$g r0 = r2.f80275b
            android.graphics.PorterDuff$Mode r1 = r0.f80325d
            if (r1 == r3) goto L1b
            r0.f80325d = r3
            android.content.res.ColorStateList r0 = r0.f80324c
            android.graphics.PorterDuffColorFilter r3 = r2.a(r0, r3)
            r2.f80276c = r3
            r2.invalidateSelf()
        L1b:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r2, boolean r3) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.setVisible(r2, r3)
            return r1
        L9:
            boolean r1 = super.setVisible(r2, r3)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(java.lang.Runnable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.unscheduleSelf(r2)
            return
        L8:
            super.unscheduleSelf(r2)
            return
    }
}
