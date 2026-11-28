package p480xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.res.ColorStateList f83828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f83829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f83831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f83832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f83833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f83834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f83835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f83836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.content.res.ColorStateList f83837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f83838k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f83839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.graphics.Typeface f83840n;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends m2.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p426uj.AbstractC6315g f83841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p480xf.d f83842b;

        public a(p480xf.d r1, p426uj.AbstractC6315g r2) {
                r0 = this;
                r0.f83842b = r1
                r0.f83841a = r2
                r0.<init>()
                return
        }

        @Override // m2.g.c
        public final void b(int r3) {
                r2 = this;
                xf.d r0 = r2.f83842b
                r1 = 1
                r0.f83839m = r1
                uj.g r2 = r2.f83841a
                r2.a(r3)
                return
        }

        @Override // m2.g.c
        public final void c(android.graphics.Typeface r3) {
                r2 = this;
                xf.d r0 = r2.f83842b
                int r1 = r0.f83830c
                android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r1)
                r0.f83840n = r3
                r3 = 1
                r0.f83839m = r3
                android.graphics.Typeface r3 = r0.f83840n
                r0 = 0
                uj.g r2 = r2.f83841a
                r2.b(r3, r0)
                return
        }
    }

    public d(android.content.Context r6, int r7) {
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.f83839m = r0
            int[] r1 = We.a.f25028X
            android.content.res.TypedArray r1 = r6.obtainStyledAttributes(r7, r1)
            r2 = 0
            float r3 = r1.getDimension(r0, r2)
            r5.f83838k = r3
            r3 = 3
            android.content.res.ColorStateList r3 = p480xf.c.a(r6, r1, r3)
            r5.f83837j = r3
            r3 = 4
            p480xf.c.a(r6, r1, r3)
            r3 = 5
            p480xf.c.a(r6, r1, r3)
            r3 = 2
            int r3 = r1.getInt(r3, r0)
            r5.f83830c = r3
            r3 = 1
            int r3 = r1.getInt(r3, r3)
            r5.f83831d = r3
            r3 = 12
            boolean r4 = r1.hasValue(r3)
            if (r4 == 0) goto L39
            goto L3b
        L39:
            r3 = 10
        L3b:
            int r4 = r1.getResourceId(r3, r0)
            r5.l = r4
            java.lang.String r3 = r1.getString(r3)
            r5.f83829b = r3
            r3 = 14
            r1.getBoolean(r3, r0)
            r3 = 6
            android.content.res.ColorStateList r3 = p480xf.c.a(r6, r1, r3)
            r5.f83828a = r3
            r3 = 7
            float r3 = r1.getFloat(r3, r2)
            r5.f83832e = r3
            r3 = 8
            float r3 = r1.getFloat(r3, r2)
            r5.f83833f = r3
            r3 = 9
            float r3 = r1.getFloat(r3, r2)
            r5.f83834g = r3
            r1.recycle()
            int[] r1 = We.a.f25011G
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r1)
            boolean r7 = r6.hasValue(r0)
            r5.f83835h = r7
            float r7 = r6.getFloat(r0, r2)
            r5.f83836i = r7
            r6.recycle()
            return
    }

    public final void a() {
            r3 = this;
            android.graphics.Typeface r0 = r3.f83840n
            int r1 = r3.f83830c
            if (r0 != 0) goto L10
            java.lang.String r0 = r3.f83829b
            if (r0 == 0) goto L10
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1)
            r3.f83840n = r0
        L10:
            android.graphics.Typeface r0 = r3.f83840n
            if (r0 != 0) goto L3a
            r0 = 1
            int r2 = r3.f83831d
            if (r2 == r0) goto L2e
            r0 = 2
            if (r2 == r0) goto L29
            r0 = 3
            if (r2 == r0) goto L24
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            r3.f83840n = r0
            goto L32
        L24:
            android.graphics.Typeface r0 = android.graphics.Typeface.MONOSPACE
            r3.f83840n = r0
            goto L32
        L29:
            android.graphics.Typeface r0 = android.graphics.Typeface.SERIF
            r3.f83840n = r0
            goto L32
        L2e:
            android.graphics.Typeface r0 = android.graphics.Typeface.SANS_SERIF
            r3.f83840n = r0
        L32:
            android.graphics.Typeface r0 = r3.f83840n
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1)
            r3.f83840n = r0
        L3a:
            return
    }

    public final android.graphics.Typeface b(android.content.Context r2) {
            r1 = this;
            boolean r0 = r1.f83839m
            if (r0 == 0) goto L7
            android.graphics.Typeface r1 = r1.f83840n
            return r1
        L7:
            boolean r0 = r2.isRestricted()
            if (r0 != 0) goto L1f
            int r0 = r1.l     // Catch: java.lang.Throwable -> L1f
            android.graphics.Typeface r2 = p253m2.g.a(r2, r0)     // Catch: java.lang.Throwable -> L1f
            r1.f83840n = r2     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L1f
            int r0 = r1.f83830c     // Catch: java.lang.Throwable -> L1f
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r0)     // Catch: java.lang.Throwable -> L1f
            r1.f83840n = r2     // Catch: java.lang.Throwable -> L1f
        L1f:
            r1.a()
            r2 = 1
            r1.f83839m = r2
            android.graphics.Typeface r1 = r1.f83840n
            return r1
    }

    public final void c(android.content.Context r9, p426uj.AbstractC6315g r10) {
            r8 = this;
            boolean r0 = r8.d(r9)
            if (r0 == 0) goto La
            r8.b(r9)
            goto Ld
        La:
            r8.a()
        Ld:
            r0 = 1
            int r2 = r8.l
            if (r2 != 0) goto L14
            r8.f83839m = r0
        L14:
            boolean r1 = r8.f83839m
            if (r1 == 0) goto L1e
            android.graphics.Typeface r8 = r8.f83840n
            r10.b(r8, r0)
            return
        L1e:
            xf.d$a r5 = new xf.d$a     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            r5.<init>(r8, r10)     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            java.lang.ThreadLocal<android.util.TypedValue> r1 = p253m2.g.f65057a     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            boolean r1 = r9.isRestricted()     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            if (r1 == 0) goto L30
            r9 = -4
            r5.a(r9)     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            return
        L30:
            android.util.TypedValue r3 = new android.util.TypedValue     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            r3.<init>()     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            r4 = 0
            r6 = 0
            r7 = 0
            r1 = r9
            p253m2.g.b(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L3d android.content.res.Resources.NotFoundException -> L44
            return
        L3d:
            r8.f83839m = r0
            r8 = -3
            r10.a(r8)
            goto L49
        L44:
            r8.f83839m = r0
            r10.a(r0)
        L49:
            return
    }

    public final boolean d(android.content.Context r9) {
            r8 = this;
            r0 = 0
            int r2 = r8.l
            if (r2 == 0) goto L1c
            java.lang.ThreadLocal<android.util.TypedValue> r8 = p253m2.g.f65057a
            boolean r8 = r9.isRestricted()
            if (r8 == 0) goto Le
            goto L1c
        Le:
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r6 = 0
            r7 = 1
            r4 = 0
            r5 = 0
            r1 = r9
            android.graphics.Typeface r0 = p253m2.g.b(r1, r2, r3, r4, r5, r6, r7)
        L1c:
            if (r0 == 0) goto L20
            r8 = 1
            return r8
        L20:
            r8 = 0
            return r8
    }

    public final void e(android.content.Context r2, android.text.TextPaint r3, p426uj.AbstractC6315g r4) {
            r1 = this;
            r1.f(r2, r3, r4)
            android.content.res.ColorStateList r2 = r1.f83837j
            if (r2 == 0) goto L12
            int[] r4 = r3.drawableState
            int r0 = r2.getDefaultColor()
            int r2 = r2.getColorForState(r4, r0)
            goto L14
        L12:
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L14:
            r3.setColor(r2)
            android.content.res.ColorStateList r2 = r1.f83828a
            if (r2 == 0) goto L26
            int[] r4 = r3.drawableState
            int r0 = r2.getDefaultColor()
            int r2 = r2.getColorForState(r4, r0)
            goto L27
        L26:
            r2 = 0
        L27:
            float r4 = r1.f83834g
            float r0 = r1.f83832e
            float r1 = r1.f83833f
            r3.setShadowLayer(r4, r0, r1, r2)
            return
    }

    public final void f(android.content.Context r2, android.text.TextPaint r3, p426uj.AbstractC6315g r4) {
            r1 = this;
            boolean r0 = r1.d(r2)
            if (r0 == 0) goto Le
            android.graphics.Typeface r4 = r1.b(r2)
            r1.g(r2, r3, r4)
            return
        Le:
            r1.a()
            android.graphics.Typeface r0 = r1.f83840n
            r1.g(r2, r3, r0)
            xf.e r0 = new xf.e
            r0.<init>(r1, r2, r3, r4)
            r1.c(r2, r0)
            return
    }

    public final void g(android.content.Context r1, android.text.TextPaint r2, android.graphics.Typeface r3) {
            r0 = this;
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            android.graphics.Typeface r1 = p480xf.f.a(r1, r3)
            if (r1 == 0) goto Lf
            r3 = r1
        Lf:
            r2.setTypeface(r3)
            int r1 = r3.getStyle()
            int r1 = ~r1
            int r3 = r0.f83830c
            r1 = r1 & r3
            r3 = r1 & 1
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            r2.setFakeBoldText(r3)
            r1 = r1 & 2
            if (r1 == 0) goto L2b
            r1 = -1098907648(0xffffffffbe800000, float:-0.25)
            goto L2c
        L2b:
            r1 = 0
        L2c:
            r2.setTextSkewX(r1)
            float r1 = r0.f83838k
            r2.setTextSize(r1)
            boolean r1 = r0.f83835h
            if (r1 == 0) goto L3d
            float r0 = r0.f83836i
            r2.setLetterSpacing(r0)
        L3d:
            return
    }
}
