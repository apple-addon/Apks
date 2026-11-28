package androidx.constraintlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.widget.c f30417a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.constraintlayout.widget.ConstraintLayout.b {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public float f30418A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public float f30419B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public float f30420C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public float f30421D0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public float f30422r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public boolean f30423s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public float f30424t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public float f30425u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public float f30426v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public float f30427w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f30428x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public float f30429y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public float f30430z0;

        public a() {
                r2 = this;
                r0 = -2
                r2.<init>(r0)
                r0 = 1065353216(0x3f800000, float:1.0)
                r2.f30422r0 = r0
                r1 = 0
                r2.f30423s0 = r1
                r1 = 0
                r2.f30424t0 = r1
                r2.f30425u0 = r1
                r2.f30426v0 = r1
                r2.f30427w0 = r1
                r2.f30428x0 = r0
                r2.f30429y0 = r0
                r2.f30430z0 = r1
                r2.f30418A0 = r1
                r2.f30419B0 = r1
                r2.f30420C0 = r1
                r2.f30421D0 = r1
                return
        }
    }

    public d(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public d(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public d(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 8
            super.setVisibility(r1)
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r0 = this;
            androidx.constraintlayout.widget.d$a r0 = new androidx.constraintlayout.widget.d$a
            r0.<init>()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r5) {
            r4 = this;
            androidx.constraintlayout.widget.d$a r0 = new androidx.constraintlayout.widget.d$a
            android.content.Context r4 = r4.getContext()
            r0.<init>(r4, r5)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f30422r0 = r1
            r2 = 0
            r0.f30423s0 = r2
            r3 = 0
            r0.f30424t0 = r3
            r0.f30425u0 = r3
            r0.f30426v0 = r3
            r0.f30427w0 = r3
            r0.f30428x0 = r1
            r0.f30429y0 = r1
            r0.f30430z0 = r3
            r0.f30418A0 = r3
            r0.f30419B0 = r3
            r0.f30420C0 = r3
            r0.f30421D0 = r3
            int[] r1 = p134g2.d.f58510e
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            int r5 = r4.getIndexCount()
        L31:
            if (r2 >= r5) goto Ldd
            int r1 = r4.getIndex(r2)
            r3 = 15
            if (r1 != r3) goto L45
            float r3 = r0.f30422r0
            float r1 = r4.getFloat(r1, r3)
            r0.f30422r0 = r1
            goto Ld9
        L45:
            r3 = 28
            if (r1 != r3) goto L56
            float r3 = r0.f30424t0
            float r1 = r4.getFloat(r1, r3)
            r0.f30424t0 = r1
            r1 = 1
            r0.f30423s0 = r1
            goto Ld9
        L56:
            r3 = 23
            if (r1 != r3) goto L64
            float r3 = r0.f30426v0
            float r1 = r4.getFloat(r1, r3)
            r0.f30426v0 = r1
            goto Ld9
        L64:
            r3 = 24
            if (r1 != r3) goto L72
            float r3 = r0.f30427w0
            float r1 = r4.getFloat(r1, r3)
            r0.f30427w0 = r1
            goto Ld9
        L72:
            r3 = 22
            if (r1 != r3) goto L7f
            float r3 = r0.f30425u0
            float r1 = r4.getFloat(r1, r3)
            r0.f30425u0 = r1
            goto Ld9
        L7f:
            r3 = 20
            if (r1 != r3) goto L8c
            float r3 = r0.f30428x0
            float r1 = r4.getFloat(r1, r3)
            r0.f30428x0 = r1
            goto Ld9
        L8c:
            r3 = 21
            if (r1 != r3) goto L99
            float r3 = r0.f30429y0
            float r1 = r4.getFloat(r1, r3)
            r0.f30429y0 = r1
            goto Ld9
        L99:
            r3 = 16
            if (r1 != r3) goto La6
            float r3 = r0.f30430z0
            float r1 = r4.getFloat(r1, r3)
            r0.f30430z0 = r1
            goto Ld9
        La6:
            r3 = 17
            if (r1 != r3) goto Lb3
            float r3 = r0.f30418A0
            float r1 = r4.getFloat(r1, r3)
            r0.f30418A0 = r1
            goto Ld9
        Lb3:
            r3 = 18
            if (r1 != r3) goto Lc0
            float r3 = r0.f30419B0
            float r1 = r4.getFloat(r1, r3)
            r0.f30419B0 = r1
            goto Ld9
        Lc0:
            r3 = 19
            if (r1 != r3) goto Lcd
            float r3 = r0.f30420C0
            float r1 = r4.getFloat(r1, r3)
            r0.f30420C0 = r1
            goto Ld9
        Lcd:
            r3 = 27
            if (r1 != r3) goto Ld9
            float r3 = r0.f30421D0
            float r1 = r4.getFloat(r1, r3)
            r0.f30421D0 = r1
        Ld9:
            int r2 = r2 + 1
            goto L31
        Ldd:
            r4.recycle()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = new androidx.constraintlayout.widget.ConstraintLayout$b
            r0.<init>(r1)
            return r0
    }

    public androidx.constraintlayout.widget.c getConstraintSet() {
            r10 = this;
            androidx.constraintlayout.widget.c r0 = r10.f30417a
            if (r0 != 0) goto Lb
            androidx.constraintlayout.widget.c r0 = new androidx.constraintlayout.widget.c
            r0.<init>()
            r10.f30417a = r0
        Lb:
            androidx.constraintlayout.widget.c r0 = r10.f30417a
            r0.getClass()
            int r1 = r10.getChildCount()
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r2 = r0.f30298f
            r2.clear()
            r3 = 0
        L1a:
            if (r3 >= r1) goto L89
            android.view.View r4 = r10.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            androidx.constraintlayout.widget.d$a r5 = (androidx.constraintlayout.widget.d.a) r5
            int r6 = r4.getId()
            boolean r7 = r0.f30297e
            if (r7 == 0) goto L3a
            r7 = -1
            if (r6 == r7) goto L32
            goto L3a
        L32:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException
            java.lang.String r0 = "All children of ConstraintLayout must have ids to use ConstraintSet"
            r10.<init>(r0)
            throw r10
        L3a:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            boolean r7 = r2.containsKey(r7)
            if (r7 != 0) goto L50
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            androidx.constraintlayout.widget.c$a r8 = new androidx.constraintlayout.widget.c$a
            r8.<init>()
            r2.put(r7, r8)
        L50:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Object r7 = r2.get(r7)
            androidx.constraintlayout.widget.c$a r7 = (androidx.constraintlayout.widget.c.a) r7
            if (r7 != 0) goto L5d
            goto L86
        L5d:
            boolean r8 = r4 instanceof androidx.constraintlayout.widget.b
            if (r8 == 0) goto L83
            androidx.constraintlayout.widget.b r4 = (androidx.constraintlayout.widget.b) r4
            r7.d(r6, r5)
            boolean r8 = r4 instanceof androidx.constraintlayout.widget.Barrier
            if (r8 == 0) goto L83
            androidx.constraintlayout.widget.c$b r8 = r7.f30303e
            r9 = 1
            r8.f30362i0 = r9
            androidx.constraintlayout.widget.Barrier r4 = (androidx.constraintlayout.widget.Barrier) r4
            int r9 = r4.getType()
            r8.f30358g0 = r9
            int[] r9 = r4.getReferencedIds()
            r8.f30364j0 = r9
            int r4 = r4.getMargin()
            r8.f30360h0 = r4
        L83:
            r7.d(r6, r5)
        L86:
            int r3 = r3 + 1
            goto L1a
        L89:
            androidx.constraintlayout.widget.c r10 = r10.f30417a
            return r10
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }
}
