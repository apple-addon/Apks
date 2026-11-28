package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class t extends androidx.recyclerview.widget.RecyclerView.y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.view.animation.LinearInterpolator f33591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.view.animation.DecelerateInterpolator f33592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @android.annotation.SuppressLint({"UnknownNullness"})
    public android.graphics.PointF f33593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.util.DisplayMetrics f33594k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33596n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33597o;

    @android.annotation.SuppressLint({"UnknownNullness"})
    public t(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            r1.f33591h = r0
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            r1.f33592i = r0
            r0 = 0
            r1.l = r0
            r1.f33596n = r0
            r1.f33597o = r0
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            r1.f33594k = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void c(int r3, int r4, androidx.recyclerview.widget.RecyclerView.y.a r5) {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r2.f33291b
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33139H
            int r0 = r0.J()
            if (r0 != 0) goto Le
            r2.f()
            return
        Le:
            int r0 = r2.f33596n
            int r3 = r0 - r3
            int r0 = r0 * r3
            r1 = 0
            if (r0 > 0) goto L17
            r3 = r1
        L17:
            r2.f33596n = r3
            int r0 = r2.f33597o
            int r4 = r0 - r4
            int r0 = r0 * r4
            if (r0 > 0) goto L21
            goto L22
        L21:
            r1 = r4
        L22:
            r2.f33597o = r1
            if (r3 != 0) goto L83
            if (r1 != 0) goto L83
            int r3 = r2.f33290a
            android.graphics.PointF r3 = r2.a(r3)
            if (r3 == 0) goto L7c
            float r4 = r3.x
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 != 0) goto L3e
            float r1 = r3.y
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L3e
            goto L7c
        L3e:
            float r4 = r4 * r4
            float r0 = r3.y
            float r0 = r0 * r0
            float r0 = r0 + r4
            double r0 = (double) r0
            double r0 = java.lang.Math.sqrt(r0)
            float r4 = (float) r0
            float r0 = r3.x
            float r0 = r0 / r4
            r3.x = r0
            float r1 = r3.y
            float r1 = r1 / r4
            r3.y = r1
            r2.f33593j = r3
            r3 = 1176256512(0x461c4000, float:10000.0)
            float r0 = r0 * r3
            int r4 = (int) r0
            r2.f33596n = r4
            float r1 = r1 * r3
            int r3 = (int) r1
            r2.f33597o = r3
            r3 = 10000(0x2710, float:1.4013E-41)
            int r3 = r2.l(r3)
            int r4 = r2.f33596n
            float r4 = (float) r4
            r0 = 1067030938(0x3f99999a, float:1.2)
            float r4 = r4 * r0
            int r4 = (int) r4
            int r1 = r2.f33597o
            float r1 = (float) r1
            float r1 = r1 * r0
            int r1 = (int) r1
            float r3 = (float) r3
            float r3 = r3 * r0
            int r3 = (int) r3
            android.view.animation.LinearInterpolator r2 = r2.f33591h
            r5.b(r4, r1, r3, r2)
            return
        L7c:
            int r3 = r2.f33290a
            r5.f33300d = r3
            r2.f()
        L83:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    public final void d() {
            r1 = this;
            r0 = 0
            r1.f33597o = r0
            r1.f33596n = r0
            r0 = 0
            r1.f33593j = r0
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    @android.annotation.SuppressLint({"UnknownNullness"})
    public void e(android.view.View r6, androidx.recyclerview.widget.RecyclerView.z r7, androidx.recyclerview.widget.RecyclerView.y.a r8) {
            r5 = this;
            android.graphics.PointF r7 = r5.f33593j
            r0 = 0
            r1 = -1
            r2 = 1
            r3 = 0
            if (r7 == 0) goto L15
            float r7 = r7.x
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 != 0) goto Lf
            goto L15
        Lf:
            if (r7 <= 0) goto L13
            r7 = r2
            goto L16
        L13:
            r7 = r1
            goto L16
        L15:
            r7 = r0
        L16:
            int r7 = r5.h(r6, r7)
            android.graphics.PointF r4 = r5.f33593j
            if (r4 == 0) goto L2a
            float r4 = r4.y
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 != 0) goto L25
            goto L2a
        L25:
            if (r3 <= 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            int r6 = r5.i(r6, r0)
            int r0 = r7 * r7
            int r1 = r6 * r6
            int r1 = r1 + r0
            double r0 = (double) r1
            double r0 = java.lang.Math.sqrt(r0)
            int r0 = (int) r0
            int r0 = r5.k(r0)
            if (r0 <= 0) goto L46
            int r7 = -r7
            int r6 = -r6
            android.view.animation.DecelerateInterpolator r5 = r5.f33592i
            r8.b(r7, r6, r0, r5)
        L46:
            return
    }

    public int g(int r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0 = -1
            if (r5 == r0) goto L1c
            if (r5 == 0) goto L12
            r0 = 1
            if (r5 != r0) goto La
            int r4 = r4 - r2
            return r4
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_"
            r0.<init>(r1)
            throw r0
        L12:
            int r3 = r3 - r1
            if (r3 <= 0) goto L16
            return r3
        L16:
            int r4 = r4 - r2
            if (r4 >= 0) goto L1a
            return r4
        L1a:
            r0 = 0
            return r0
        L1c:
            int r3 = r3 - r1
            return r3
    }

    @android.annotation.SuppressLint({"UnknownNullness"})
    public int h(android.view.View r11, int r12) {
            r10 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r10.f33292c
            if (r0 == 0) goto L34
            boolean r1 = r0.r()
            if (r1 != 0) goto Lb
            goto L34
        Lb:
            android.view.ViewGroup$LayoutParams r1 = r11.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            int r2 = androidx.recyclerview.widget.RecyclerView.n.O(r11)
            int r3 = r1.leftMargin
            int r5 = r2 - r3
            int r11 = androidx.recyclerview.widget.RecyclerView.n.R(r11)
            int r1 = r1.rightMargin
            int r6 = r11 + r1
            int r7 = r0.getPaddingLeft()
            int r11 = r0.f33249H
            int r0 = r0.getPaddingRight()
            int r8 = r11 - r0
            r4 = r10
            r9 = r12
            int r10 = r4.g(r5, r6, r7, r8, r9)
            return r10
        L34:
            r10 = 0
            return r10
    }

    @android.annotation.SuppressLint({"UnknownNullness"})
    public int i(android.view.View r11, int r12) {
            r10 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r10.f33292c
            if (r0 == 0) goto L34
            boolean r1 = r0.s()
            if (r1 != 0) goto Lb
            goto L34
        Lb:
            android.view.ViewGroup$LayoutParams r1 = r11.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            int r2 = androidx.recyclerview.widget.RecyclerView.n.S(r11)
            int r3 = r1.topMargin
            int r5 = r2 - r3
            int r11 = androidx.recyclerview.widget.RecyclerView.n.M(r11)
            int r1 = r1.bottomMargin
            int r6 = r11 + r1
            int r7 = r0.getPaddingTop()
            int r11 = r0.f33250L
            int r0 = r0.getPaddingBottom()
            int r8 = r11 - r0
            r4 = r10
            r9 = r12
            int r10 = r4.g(r5, r6, r7, r8, r9)
            return r10
        L34:
            r10 = 0
            return r10
    }

    @android.annotation.SuppressLint({"UnknownNullness"})
    public float j(android.util.DisplayMetrics r1) {
            r0 = this;
            int r0 = r1.densityDpi
            float r0 = (float) r0
            r1 = 1103626240(0x41c80000, float:25.0)
            float r1 = r1 / r0
            return r1
    }

    public final int k(int r3) {
            r2 = this;
            int r2 = r2.l(r3)
            double r2 = (double) r2
            r0 = 4599717252057688074(0x3fd57a786c22680a, double:0.3356)
            double r2 = r2 / r0
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            return r2
    }

    public int l(int r2) {
            r1 = this;
            int r2 = java.lang.Math.abs(r2)
            float r2 = (float) r2
            boolean r0 = r1.l
            if (r0 != 0) goto L14
            android.util.DisplayMetrics r0 = r1.f33594k
            float r0 = r1.j(r0)
            r1.f33595m = r0
            r0 = 1
            r1.l = r0
        L14:
            float r1 = r1.f33595m
            float r2 = r2 * r1
            double r1 = (double) r2
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            return r1
    }
}
