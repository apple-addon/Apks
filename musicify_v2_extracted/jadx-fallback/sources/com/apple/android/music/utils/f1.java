package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f51264a = 0;

    static {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            boolean r1 = p202ja.C5143u0.c()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            boolean r1 = p202ja.C5143u0.e()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            return
    }

    public static java.lang.String a(java.lang.String r3, com.apple.android.music.model.CollectionItemView r4) {
            boolean r0 = r4.isImpressionEnabled()
            if (r0 == 0) goto L3a
            java.lang.String r4 = r4.getUrl()
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.net.Uri$Builder r3 = r3.buildUpon()
            java.util.Set r0 = r4.getQueryParameterNames()
            java.util.Iterator r0 = r0.iterator()
        L1e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = r4.getQueryParameter(r1)
            r3.appendQueryParameter(r1, r2)
            goto L1e
        L32:
            android.net.Uri r3 = r3.build()
            java.lang.String r3 = r3.toString()
        L3a:
            return r3
    }

    public static float b(float r0, android.content.Context r1) {
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r0 = r0 * r1
            return r0
    }

    public static float c(float r0, android.content.Context r1) {
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r0 = r0 / r1
            return r0
    }

    public static int d(android.content.Context r4) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r1 = r4.getTheme()
            r2 = 16843499(0x10102eb, float:2.3695652E-38)
            r3 = 1
            boolean r1 = r1.resolveAttribute(r2, r0, r3)
            if (r1 == 0) goto L22
            int r0 = r0.data
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r4 = android.util.TypedValue.complexToDimensionPixelSize(r0, r4)
            return r4
        L22:
            r4 = 0
            return r4
    }

    public static int e(android.content.Context r1) {
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r1 = r1.getInteger(r0)
            return r1
    }

    @java.lang.Deprecated
    public static boolean f() {
            r0 = -1
            ja.c r1 = p202ja.C5107c.f60731a     // Catch: java.lang.Exception -> L1a
            r1.getClass()     // Catch: java.lang.Exception -> L1a
            ja.E0 r1 = p202ja.C5107c.f()     // Catch: java.lang.Exception -> L1a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L1a
            O2.e$a<java.lang.Integer> r3 = p202ja.C5107c.f60759v     // Catch: java.lang.Exception -> L1a
            java.lang.Object r1 = r1.d(r3, r2)     // Catch: java.lang.Exception -> L1a
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Exception -> L1a
            int r0 = r1.intValue()     // Catch: java.lang.Exception -> L1a
        L1a:
            r1 = 2
            if (r1 != r0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            return r0
    }

    public static android.util.DisplayMetrics g() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            return r0
    }

    public static Kh.u h(android.content.Context r9, com.apple.android.music.common.views.p0 r10, com.apple.android.music.model.CollectionItemView r11, com.apple.android.music.model.CollectionItemView r12, java.lang.String r13) {
            r10.getHeight()
            r10.getMeasuredWidth()
            r10.toString()
            Oh.g r0 = Wh.a.f25063d
            Xh.c<java.lang.Boolean> r1 = r10.f42632c
            Kh.p r0 = r1.i(r0)
            D9.l r1 = new D9.l
            r1.<init>(r10, r9)
            Kh.o r2 = new Kh.o
            r2.<init>(r0, r1)
            Oh.f r0 = Wh.a.f25062c
            Kh.u r1 = r2.l(r0)
            com.apple.android.music.common.views.o0 r2 = new com.apple.android.music.common.views.o0
            r2.<init>(r9)
            r2.setItem(r11)
            r2.setSharePlatform(r12)
            r2.getHeight()
            r2.getMeasuredWidth()
            r2.toString()
            Oh.g r3 = Wh.a.f25063d
            Xh.c<java.lang.Boolean> r4 = r2.f42632c
            Kh.p r3 = r4.i(r3)
            com.apple.android.music.common.views.o0$a r4 = new com.apple.android.music.common.views.o0$a
            r4.<init>(r2, r9)
            Kh.o r5 = new Kh.o
            r5.<init>(r3, r4)
            com.apple.android.music.common.views.n0 r3 = new com.apple.android.music.common.views.n0
            r3.<init>(r2)
            Kh.f r2 = new Kh.f
            r2.<init>(r5, r3)
            Kh.u r2 = r2.l(r0)
            com.apple.android.music.utils.e1 r3 = new com.apple.android.music.utils.e1
            r4 = r9
            r5 = r10
            r7 = r11
            r6 = r12
            r8 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            Fh.a$a r9 = new Fh.a$a
            r9.<init>(r3)
            int r10 = p522zh.c.f87519a
            r11 = 2
            zh.j[] r11 = new p522zh.j[r11]
            r12 = 0
            r11[r12] = r1
            r12 = 1
            r11[r12] = r2
            java.lang.String r12 = "bufferSize"
            com.apple.android.music.library3.librarypin.j.i(r10, r12)
            Kh.z r12 = new Kh.z
            r12.<init>(r11, r9, r10)
            Kh.u r9 = r12.l(r0)
            return r9
    }

    public static int i(android.content.Context r4) {
            android.content.res.Resources r0 = r4.getResources()
            java.lang.String r1 = "dimen"
            java.lang.String r2 = "android"
            java.lang.String r3 = "status_bar_height"
            int r0 = r0.getIdentifier(r3, r1, r2)
            if (r0 <= 0) goto L19
            android.content.res.Resources r4 = r4.getResources()
            int r4 = r4.getDimensionPixelSize(r0)
            return r4
        L19:
            r4 = 0
            return r4
    }

    public static boolean j(android.content.Context r1) {
            if (r1 == 0) goto L3
            goto L9
        L3:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        L9:
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r0)
            return r1
    }

    public static void k(android.view.View r2, int r3, int r4, int r5, int r6) {
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            boolean r0 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L1a
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r0.leftMargin
            int r3 = r3 + r1
            int r0 = r0.topMargin
            int r4 = r4 + r0
            int r5 = r5 + r3
            int r6 = r6 + r4
            r2.layout(r3, r4, r5, r6)
            return
        L1a:
            int r5 = r5 + r3
            int r6 = r6 + r4
            r2.layout(r3, r4, r5, r6)
            return
    }

    public static void l(android.content.Context r2, androidx.recyclerview.widget.RecyclerView r3, int r4) {
            androidx.recyclerview.widget.RecyclerView$n r0 = r3.getLayoutManager()
            if (r0 == 0) goto L2d
            boolean r1 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r1 == 0) goto L2d
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            r0.H1(r4)
            r0 = 0
        L10:
            int r1 = r3.getItemDecorationCount()
            if (r0 >= r1) goto L2a
            androidx.recyclerview.widget.RecyclerView$m r1 = r3.Q(r0)
            boolean r1 = r1 instanceof com.apple.android.music.common.F0
            if (r1 == 0) goto L27
            androidx.recyclerview.widget.RecyclerView$m r1 = r3.Q(r0)
            com.apple.android.music.common.F0 r1 = (com.apple.android.music.common.F0) r1
            r1.j(r2, r4)
        L27:
            int r0 = r0 + 1
            goto L10
        L2a:
            r3.S()
        L2d:
            return
    }

    public static void m(android.view.View r2) {
            int r0 = r2.getVisibility()
            r1 = 8
            if (r0 == r1) goto Lb
            r2.setVisibility(r1)
        Lb:
            return
    }

    public static void n(android.view.View r1) {
            int r0 = r1.getVisibility()
            if (r0 == 0) goto La
            r0 = 0
            r1.setVisibility(r0)
        La:
            return
    }

    public static int o(int r3, int r4) {
            if (r3 == 0) goto L3a
            if (r4 > r3) goto L3a
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131166195(0x7f0703f3, float:1.7946628E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r1 = r1.getDimension(r2)
            int r1 = (int) r1
            android.util.DisplayMetrics r2 = g()
            int r2 = r2.widthPixels
            int r1 = r1 * 2
            int r2 = r2 - r1
            int r1 = r3 + (-1)
            int r1 = r1 * r0
            int r2 = r2 - r1
            int r2 = r2 / r3
            int r2 = r2 * r4
            int r4 = r4 + (-1)
            int r4 = r4 * r0
            int r4 = r4 + r2
            return r4
        L3a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Incorrect parameters for column calculations"
            r3.<init>(r4)
            throw r3
    }
}
