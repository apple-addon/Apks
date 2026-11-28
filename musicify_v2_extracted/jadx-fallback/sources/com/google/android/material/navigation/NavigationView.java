package com.google.android.material.navigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends p365rf.r implements p404tf.b {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int[] f54908c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f54909d0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p424uf.k f54910H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f54911L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f54912M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54913Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f54914T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f54915U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Bf.o f54916V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p404tf.j f54917W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p404tf.d f54918a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.google.android.material.navigation.NavigationView.a f54919b0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p365rf.k f54920h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p365rf.l f54921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.material.navigation.NavigationView.c f54922k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f54923x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p289o.g f54924y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.drawerlayout.widget.DrawerLayout.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.navigation.NavigationView f54925a;

        public a(com.google.android.material.navigation.NavigationView r1) {
                r0 = this;
                r0.<init>()
                r0.f54925a = r1
                return
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
        public final void a(android.view.View r3) {
                r2 = this;
                com.google.android.material.navigation.NavigationView r2 = r2.f54925a
                if (r3 != r2) goto L12
                tf.d r2 = r2.f54918a0
                java.util.Objects.requireNonNull(r2)
                M5.I r0 = new M5.I
                r1 = 3
                r0.<init>(r2, r1)
                r3.post(r0)
            L12:
                return
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
        public final void b(android.view.View r2) {
                r1 = this;
                com.google.android.material.navigation.NavigationView r1 = r1.f54925a
                if (r2 != r1) goto L25
                tf.d r2 = r1.f54918a0
                tf.d$a r0 = r2.f76257a
                if (r0 == 0) goto Lf
                android.view.View r2 = r2.f76259c
                r0.c(r2)
            Lf:
                boolean r2 = r1.f54914T
                if (r2 == 0) goto L25
                int r2 = r1.f54913Q
                if (r2 == 0) goto L25
                r2 = 0
                r1.f54913Q = r2
                int r2 = r1.getWidth()
                int r0 = r1.getHeight()
                r1.h(r2, r0)
            L25:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.appcompat.view.menu.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.navigation.NavigationView f54926a;

        public b(com.google.android.material.navigation.NavigationView r1) {
                r0 = this;
                r0.<init>()
                r0.f54926a = r1
                return
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f r1, android.view.MenuItem r2) {
                r0 = this;
                com.google.android.material.navigation.NavigationView r0 = r0.f54926a
                com.google.android.material.navigation.NavigationView$c r0 = r0.f54922k
                if (r0 == 0) goto Ld
                com.apple.android.music.common.fragment.k r0 = (com.apple.android.music.common.fragment.k) r0
                r0.a(r2)
                r0 = 1
                return r0
            Ld:
                r0 = 0
                return r0
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.navigation.NavigationView.d> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.os.Bundle f54927c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.navigation.NavigationView.d> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.navigation.NavigationView$d r1 = new com.google.android.material.navigation.NavigationView$d
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.navigation.NavigationView.d createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.navigation.NavigationView$d r0 = new com.google.android.material.navigation.NavigationView$d
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.navigation.NavigationView$d[] r0 = new com.google.android.material.navigation.NavigationView.d[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.navigation.NavigationView$d$a r0 = new com.google.android.material.navigation.NavigationView$d$a
                r0.<init>()
                com.google.android.material.navigation.NavigationView.d.CREATOR = r0
                return
        }

        public d(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                android.os.Bundle r1 = r1.readBundle(r2)
                r0.f54927c = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                android.os.Bundle r0 = r0.f54927c
                r1.writeBundle(r0)
                return
        }
    }

    static {
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.navigation.NavigationView.f54908c0 = r0
            r0 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r0 = new int[]{r0}
            com.google.android.material.navigation.NavigationView.f54909d0 = r0
            return
    }

    public NavigationView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public NavigationView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969651(0x7f040433, float:1.754799E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public NavigationView(android.content.Context r19, android.util.AttributeSet r20, int r21) {
            r18 = this;
            r0 = r18
            r2 = r20
            r4 = r21
            r7 = 2132083922(0x7f1504d2, float:1.9808E38)
            r1 = r19
            android.content.Context r1 = If.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            rf.l r8 = new rf.l
            r8.<init>()
            r0.f54921j = r8
            r9 = 2
            int[] r1 = new int[r9]
            r0.f54923x = r1
            r10 = 1
            r0.f54911L = r10
            r0.f54912M = r10
            r11 = 0
            r0.f54913Q = r11
            int r1 = android.os.Build.VERSION.SDK_INT
            r12 = 33
            if (r1 < r12) goto L32
            Bf.q r1 = new Bf.q
            r1.<init>(r0)
            goto L37
        L32:
            Bf.p r1 = new Bf.p
            r1.<init>(r0)
        L37:
            r0.f54916V = r1
            tf.j r1 = new tf.j
            r1.<init>(r0)
            r0.f54917W = r1
            tf.d r1 = new tf.d
            r1.<init>(r0, r0)
            r0.f54918a0 = r1
            com.google.android.material.navigation.NavigationView$a r1 = new com.google.android.material.navigation.NavigationView$a
            r1.<init>(r0)
            r0.f54919b0 = r1
            android.content.Context r1 = r0.getContext()
            rf.k r13 = new rf.k
            r13.<init>(r1)
            r0.f54920h = r13
            int[] r3 = We.a.f25016L
            r5 = 2132083922(0x7f1504d2, float:1.9808E38)
            int[] r6 = new int[r11]
            q.X r3 = p365rf.x.e(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r5 = r3.f68786b
            boolean r6 = r5.hasValue(r10)
            if (r6 == 0) goto L75
            android.graphics.drawable.Drawable r6 = r3.b(r10)
            java.util.WeakHashMap<android.view.View, x2.Q> r14 = p468x2.E.f82782a
            r0.setBackground(r6)
        L75:
            r6 = 7
            int r6 = r5.getDimensionPixelSize(r6, r11)
            r0.f54913Q = r6
            if (r6 != 0) goto L80
            r6 = r10
            goto L81
        L80:
            r6 = r11
        L81:
            r0.f54914T = r6
            android.content.res.Resources r6 = r0.getResources()
            r14 = 2131166045(0x7f07035d, float:1.7946324E38)
            int r6 = r6.getDimensionPixelSize(r14)
            r0.f54915U = r6
            android.graphics.drawable.Drawable r6 = r0.getBackground()
            android.content.res.ColorStateList r14 = p284nf.a.a(r6)
            if (r6 == 0) goto L9c
            if (r14 == 0) goto Lb6
        L9c:
            Bf.j$a r2 = Bf.j.c(r1, r2, r4, r7)
            Bf.j r2 = r2.a()
            Bf.g r4 = new Bf.g
            r4.<init>(r2)
            if (r14 == 0) goto Lae
            r4.m(r14)
        Lae:
            r4.k(r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r0.setBackground(r4)
        Lb6:
            r2 = 8
            boolean r4 = r5.hasValue(r2)
            if (r4 == 0) goto Lc6
            int r2 = r5.getDimensionPixelSize(r2, r11)
            float r2 = (float) r2
            r0.setElevation(r2)
        Lc6:
            boolean r2 = r5.getBoolean(r9, r11)
            r0.setFitsSystemWindows(r2)
            r2 = 3
            int r2 = r5.getDimensionPixelSize(r2, r11)
            r0.l = r2
            r2 = 31
            boolean r4 = r5.hasValue(r2)
            r6 = 0
            if (r4 == 0) goto Le2
            android.content.res.ColorStateList r2 = r3.a(r2)
            goto Le3
        Le2:
            r2 = r6
        Le3:
            r4 = 34
            boolean r7 = r5.hasValue(r4)
            if (r7 == 0) goto Lf0
            int r4 = r5.getResourceId(r4, r11)
            goto Lf1
        Lf0:
            r4 = r11
        Lf1:
            r7 = 16842808(0x1010038, float:2.3693715E-38)
            if (r4 != 0) goto Lfc
            if (r2 != 0) goto Lfc
            android.content.res.ColorStateList r2 = r0.f(r7)
        Lfc:
            r14 = 14
            boolean r15 = r5.hasValue(r14)
            if (r15 == 0) goto L109
            android.content.res.ColorStateList r7 = r3.a(r14)
            goto L10d
        L109:
            android.content.res.ColorStateList r7 = r0.f(r7)
        L10d:
            r14 = 24
            boolean r15 = r5.hasValue(r14)
            if (r15 == 0) goto L11a
            int r14 = r5.getResourceId(r14, r11)
            goto L11b
        L11a:
            r14 = r11
        L11b:
            r15 = 25
            boolean r15 = r5.getBoolean(r15, r10)
            r9 = 13
            boolean r16 = r5.hasValue(r9)
            if (r16 == 0) goto L130
            int r9 = r5.getDimensionPixelSize(r9, r11)
            r0.setItemIconSize(r9)
        L130:
            r9 = 26
            boolean r16 = r5.hasValue(r9)
            if (r16 == 0) goto L13d
            android.content.res.ColorStateList r9 = r3.a(r9)
            goto L13e
        L13d:
            r9 = r6
        L13e:
            if (r14 != 0) goto L149
            if (r9 != 0) goto L149
            r9 = 16842806(0x1010036, float:2.369371E-38)
            android.content.res.ColorStateList r9 = r0.f(r9)
        L149:
            r10 = 10
            android.graphics.drawable.Drawable r10 = r3.b(r10)
            if (r10 != 0) goto L189
            r12 = 17
            boolean r12 = r5.hasValue(r12)
            if (r12 != 0) goto L161
            r12 = 18
            boolean r12 = r5.hasValue(r12)
            if (r12 == 0) goto L189
        L161:
            android.content.Context r10 = r0.getContext()
            r12 = 19
            android.content.res.ColorStateList r10 = p480xf.c.b(r10, r3, r12)
            android.graphics.drawable.InsetDrawable r10 = r0.g(r3, r10)
            r12 = 16
            android.content.res.ColorStateList r12 = p480xf.c.b(r1, r3, r12)
            if (r12 == 0) goto L189
            android.graphics.drawable.InsetDrawable r11 = r0.g(r3, r6)
            r17 = r3
            android.graphics.drawable.RippleDrawable r3 = new android.graphics.drawable.RippleDrawable
            r3.<init>(r12, r6, r11)
            r8.f75053H = r3
            r3 = 0
            r8.j(r3)
            goto L18c
        L189:
            r17 = r3
            r3 = r11
        L18c:
            r6 = 11
            boolean r11 = r5.hasValue(r6)
            if (r11 == 0) goto L19b
            int r6 = r5.getDimensionPixelSize(r6, r3)
            r0.setItemHorizontalPadding(r6)
        L19b:
            r6 = 27
            boolean r11 = r5.hasValue(r6)
            if (r11 == 0) goto L1aa
            int r6 = r5.getDimensionPixelSize(r6, r3)
            r0.setItemVerticalPadding(r6)
        L1aa:
            r6 = 6
            int r6 = r5.getDimensionPixelSize(r6, r3)
            r0.setDividerInsetStart(r6)
            r6 = 5
            int r6 = r5.getDimensionPixelSize(r6, r3)
            r0.setDividerInsetEnd(r6)
            r6 = 33
            int r6 = r5.getDimensionPixelSize(r6, r3)
            r0.setSubheaderInsetStart(r6)
            r6 = 32
            int r6 = r5.getDimensionPixelSize(r6, r3)
            r0.setSubheaderInsetEnd(r6)
            boolean r3 = r0.f54911L
            r6 = 35
            boolean r3 = r5.getBoolean(r6, r3)
            r0.setTopInsetScrimEnabled(r3)
            boolean r3 = r0.f54912M
            r6 = 4
            boolean r3 = r5.getBoolean(r6, r3)
            r0.setBottomInsetScrimEnabled(r3)
            r3 = 12
            r6 = 0
            int r3 = r5.getDimensionPixelSize(r3, r6)
            r6 = 15
            r11 = 1
            int r6 = r5.getInt(r6, r11)
            r0.setItemMaxLines(r6)
            com.google.android.material.navigation.NavigationView$b r6 = new com.google.android.material.navigation.NavigationView$b
            r6.<init>(r0)
            r13.f29433e = r6
            r8.f75070d = r11
            r8.l(r1, r13)
            if (r4 == 0) goto L207
            r8.f75075g = r4
            r6 = 0
            r8.j(r6)
            goto L208
        L207:
            r6 = 0
        L208:
            r8.f75076h = r2
            r8.j(r6)
            r8.f75079x = r7
            r8.j(r6)
            int r1 = r0.getOverScrollMode()
            r8.f75071d0 = r1
            com.google.android.material.internal.NavigationMenuView r2 = r8.f75064a
            if (r2 == 0) goto L21f
            r2.setOverScrollMode(r1)
        L21f:
            if (r14 == 0) goto L228
            r8.f75077j = r14
            r6 = 0
            r8.j(r6)
            goto L229
        L228:
            r6 = 0
        L229:
            r8.f75078k = r15
            r8.j(r6)
            r8.l = r9
            r8.j(r6)
            r8.f75080y = r10
            r8.j(r6)
            r8.f75056Q = r3
            r8.j(r6)
            android.content.Context r1 = r13.f29429a
            r13.b(r8, r1)
            com.google.android.material.internal.NavigationMenuView r1 = r8.f75064a
            if (r1 != 0) goto L293
            android.view.LayoutInflater r1 = r8.f75074f
            r2 = 2131558907(0x7f0d01fb, float:1.8743143E38)
            android.view.View r1 = r1.inflate(r2, r0, r6)
            com.google.android.material.internal.NavigationMenuView r1 = (com.google.android.material.internal.NavigationMenuView) r1
            r8.f75064a = r1
            rf.l$h r2 = new rf.l$h
            com.google.android.material.internal.NavigationMenuView r3 = r8.f75064a
            r2.<init>(r8, r3)
            r1.setAccessibilityDelegateCompat(r2)
            rf.l$c r1 = r8.f75072e
            if (r1 != 0) goto L26c
            rf.l$c r1 = new rf.l$c
            r1.<init>(r8)
            r8.f75072e = r1
            r11 = 1
            r1.u(r11)
        L26c:
            int r1 = r8.f75071d0
            r2 = -1
            if (r1 == r2) goto L276
            com.google.android.material.internal.NavigationMenuView r2 = r8.f75064a
            r2.setOverScrollMode(r1)
        L276:
            android.view.LayoutInflater r1 = r8.f75074f
            r2 = 2131558904(0x7f0d01f8, float:1.8743137E38)
            com.google.android.material.internal.NavigationMenuView r3 = r8.f75064a
            r6 = 0
            android.view.View r1 = r1.inflate(r2, r3, r6)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r8.f75066b = r1
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r2 = 2
            r1.setImportantForAccessibility(r2)
            com.google.android.material.internal.NavigationMenuView r1 = r8.f75064a
            rf.l$c r2 = r8.f75072e
            r1.setAdapter(r2)
        L293:
            com.google.android.material.internal.NavigationMenuView r1 = r8.f75064a
            r0.addView(r1)
            r1 = 28
            boolean r2 = r5.hasValue(r1)
            r6 = 0
            if (r2 == 0) goto L2bf
            int r1 = r5.getResourceId(r1, r6)
            rf.l$c r2 = r8.f75072e
            if (r2 == 0) goto L2ac
            r11 = 1
            r2.f75084f = r11
        L2ac:
            android.view.MenuInflater r2 = r0.getMenuInflater()
            r2.inflate(r1, r13)
            rf.l$c r1 = r8.f75072e
            if (r1 == 0) goto L2bb
            r6 = 0
            r1.f75084f = r6
            goto L2bc
        L2bb:
            r6 = 0
        L2bc:
            r8.j(r6)
        L2bf:
            r1 = 9
            boolean r2 = r5.hasValue(r1)
            if (r2 == 0) goto L2e1
            int r1 = r5.getResourceId(r1, r6)
            android.view.LayoutInflater r2 = r8.f75074f
            android.widget.LinearLayout r3 = r8.f75066b
            android.view.View r1 = r2.inflate(r1, r3, r6)
            android.widget.LinearLayout r2 = r8.f75066b
            r2.addView(r1)
            com.google.android.material.internal.NavigationMenuView r1 = r8.f75064a
            int r2 = r1.getPaddingBottom()
            r1.setPadding(r6, r6, r6, r2)
        L2e1:
            r17.g()
            uf.k r1 = new uf.k
            r1.<init>(r0)
            r0.f54910H = r1
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            uf.k r0 = r0.f54910H
            r1.addOnGlobalLayoutListener(r0)
            return
    }

    private android.view.MenuInflater getMenuInflater() {
            r2 = this;
            o.g r0 = r2.f54924y
            if (r0 != 0) goto Lf
            o.g r0 = new o.g
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.f54924y = r0
        Lf:
            o.g r2 = r2.f54924y
            return r2
    }

    @Override // p404tf.b
    public final void a(p089e.C4946b r6) {
            r5 = this;
            android.util.Pair r0 = r5.i()
            java.lang.Object r0 = r0.second
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            int r0 = r0.f30802a
            tf.j r1 = r5.f54917W
            e.b r2 = r1.f76255f
            r1.f76255f = r6
            r3 = 0
            float r4 = r6.f56990c
            if (r2 != 0) goto L16
            goto L20
        L16:
            int r6 = r6.f56991d
            if (r6 != 0) goto L1c
            r6 = 1
            goto L1d
        L1c:
            r6 = r3
        L1d:
            r1.c(r4, r0, r6)
        L20:
            boolean r6 = r5.f54914T
            if (r6 == 0) goto L3d
            android.animation.TimeInterpolator r6 = r1.f76250a
            float r6 = r6.getInterpolation(r4)
            int r0 = r5.f54915U
            int r6 = Xe.b.c(r6, r3, r0)
            r5.f54913Q = r6
            int r6 = r5.getWidth()
            int r0 = r5.getHeight()
            r5.h(r6, r0)
        L3d:
            return
    }

    @Override // p404tf.b
    public final void b() {
            r2 = this;
            r2.i()
            tf.j r0 = r2.f54917W
            r0.a()
            boolean r0 = r2.f54914T
            if (r0 == 0) goto L1e
            int r0 = r2.f54913Q
            if (r0 == 0) goto L1e
            r0 = 0
            r2.f54913Q = r0
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            r2.h(r0, r1)
        L1e:
            return
    }

    @Override // p404tf.b
    public final void c(p089e.C4946b r1) {
            r0 = this;
            r0.i()
            tf.j r0 = r0.f54917W
            r0.f76255f = r1
            return
    }

    @Override // p404tf.b
    public final void d() {
            r6 = this;
            android.util.Pair r0 = r6.i()
            java.lang.Object r1 = r0.first
            androidx.drawerlayout.widget.DrawerLayout r1 = (androidx.drawerlayout.widget.DrawerLayout) r1
            tf.j r2 = r6.f54917W
            e.b r3 = r2.f76255f
            r4 = 0
            r2.f76255f = r4
            if (r3 == 0) goto L2e
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 34
            if (r4 >= r5) goto L18
            goto L2e
        L18:
            java.lang.Object r0 = r0.second
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            int r0 = r0.f30802a
            int r4 = p424uf.c.f76883a
            uf.b r4 = new uf.b
            r4.<init>(r1, r6)
            uf.a r6 = new uf.a
            r6.<init>(r1)
            r2.b(r3, r0, r4, r6)
            return
        L2e:
            r0 = 1
            r1.c(r6, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r3) {
            r2 = this;
            Bf.o r0 = r2.f54916V
            boolean r1 = r0.b()
            if (r1 == 0) goto L1d
            android.graphics.Path r0 = r0.f1418e
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1d
            r3.save()
            r3.clipPath(r0)
            super.dispatchDraw(r3)
            r3.restore()
            return
        L1d:
            super.dispatchDraw(r3)
            return
    }

    @Override // p365rf.r
    public final void e(p468x2.V r5) {
            r4 = this;
            rf.l r4 = r4.f54921j
            r4.getClass()
            int r0 = r5.d()
            int r1 = r4.f75067b0
            r2 = 0
            if (r1 == r0) goto L2a
            r4.f75067b0 = r0
            android.widget.LinearLayout r0 = r4.f75066b
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto L19
            goto L20
        L19:
            boolean r0 = r4.f75063Z
            if (r0 == 0) goto L20
            int r0 = r4.f75067b0
            goto L21
        L20:
            r0 = r2
        L21:
            com.google.android.material.internal.NavigationMenuView r1 = r4.f75064a
            int r3 = r1.getPaddingBottom()
            r1.setPadding(r2, r0, r2, r3)
        L2a:
            com.google.android.material.internal.NavigationMenuView r0 = r4.f75064a
            int r1 = r0.getPaddingTop()
            int r3 = r5.a()
            r0.setPadding(r2, r1, r2, r3)
            android.widget.LinearLayout r4 = r4.f75066b
            p468x2.E.c(r4, r5)
            return
    }

    public final android.content.res.ColorStateList f(int r6) {
            r5 = this;
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r1 = r5.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r2 = 1
            boolean r6 = r1.resolveAttribute(r6, r0, r2)
            if (r6 != 0) goto L15
            goto L30
        L15:
            android.content.Context r6 = r5.getContext()
            int r1 = r0.resourceId
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r1)
            android.content.Context r5 = r5.getContext()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r1 = 2130968941(0x7f04016d, float:1.754655E38)
            boolean r5 = r5.resolveAttribute(r1, r0, r2)
            if (r5 != 0) goto L32
        L30:
            r5 = 0
            return r5
        L32:
            int r5 = r0.data
            int r0 = r6.getDefaultColor()
            android.content.res.ColorStateList r1 = new android.content.res.ColorStateList
            int[] r2 = com.google.android.material.navigation.NavigationView.f54909d0
            int[] r3 = com.google.android.material.navigation.NavigationView.f54908c0
            int[] r4 = android.widget.FrameLayout.EMPTY_STATE_SET
            int[][] r3 = new int[][]{r2, r3, r4}
            int r6 = r6.getColorForState(r2, r0)
            int[] r5 = new int[]{r6, r5, r0}
            r1.<init>(r3, r5)
            return r1
    }

    public final android.graphics.drawable.InsetDrawable g(p330q.X r10, android.content.res.ColorStateList r11) {
            r9 = this;
            android.content.res.TypedArray r10 = r10.f68786b
            r0 = 17
            r1 = 0
            int r0 = r10.getResourceId(r0, r1)
            r2 = 18
            int r2 = r10.getResourceId(r2, r1)
            Bf.g r4 = new Bf.g
            android.content.Context r9 = r9.getContext()
            Bf.j$a r9 = Bf.j.a(r9, r0, r2)
            Bf.j r9 = r9.a()
            r4.<init>(r9)
            r4.m(r11)
            r9 = 22
            int r5 = r10.getDimensionPixelSize(r9, r1)
            r9 = 23
            int r6 = r10.getDimensionPixelSize(r9, r1)
            r9 = 21
            int r7 = r10.getDimensionPixelSize(r9, r1)
            r9 = 20
            int r8 = r10.getDimensionPixelSize(r9, r1)
            android.graphics.drawable.InsetDrawable r3 = new android.graphics.drawable.InsetDrawable
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
    }

    public p404tf.j getBackHelper() {
            r0 = this;
            tf.j r0 = r0.f54917W
            return r0
    }

    public android.view.MenuItem getCheckedItem() {
            r0 = this;
            rf.l r0 = r0.f54921j
            rf.l$c r0 = r0.f75072e
            androidx.appcompat.view.menu.h r0 = r0.f75083e
            return r0
    }

    public int getDividerInsetEnd() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75059V
            return r0
    }

    public int getDividerInsetStart() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75058U
            return r0
    }

    public int getHeaderCount() {
            r0 = this;
            rf.l r0 = r0.f54921j
            android.widget.LinearLayout r0 = r0.f75066b
            int r0 = r0.getChildCount()
            return r0
    }

    public android.graphics.drawable.Drawable getItemBackground() {
            r0 = this;
            rf.l r0 = r0.f54921j
            android.graphics.drawable.Drawable r0 = r0.f75080y
            return r0
    }

    public int getItemHorizontalPadding() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75054L
            return r0
    }

    public int getItemIconPadding() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75056Q
            return r0
    }

    public android.content.res.ColorStateList getItemIconTintList() {
            r0 = this;
            rf.l r0 = r0.f54921j
            android.content.res.ColorStateList r0 = r0.f75079x
            return r0
    }

    public int getItemMaxLines() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75065a0
            return r0
    }

    public android.content.res.ColorStateList getItemTextColor() {
            r0 = this;
            rf.l r0 = r0.f54921j
            android.content.res.ColorStateList r0 = r0.l
            return r0
    }

    public int getItemVerticalPadding() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75055M
            return r0
    }

    public android.view.Menu getMenu() {
            r0 = this;
            rf.k r0 = r0.f54920h
            return r0
    }

    public int getSubheaderInsetEnd() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75061X
            return r0
    }

    public int getSubheaderInsetStart() {
            r0 = this;
            rf.l r0 = r0.f54921j
            int r0 = r0.f75060W
            return r0
    }

    public final void h(int r6, int r7) {
            r5 = this;
            android.view.ViewParent r0 = r5.getParent()
            boolean r0 = r0 instanceof androidx.drawerlayout.widget.DrawerLayout
            if (r0 == 0) goto L82
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            boolean r0 = r0 instanceof androidx.drawerlayout.widget.DrawerLayout.f
            if (r0 == 0) goto L82
            int r0 = r5.f54913Q
            if (r0 > 0) goto L18
            boolean r0 = r5.f54914T
            if (r0 == 0) goto L82
        L18:
            android.graphics.drawable.Drawable r0 = r5.getBackground()
            boolean r0 = r0 instanceof Bf.g
            if (r0 == 0) goto L82
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            int r0 = r0.f30802a
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r5.getLayoutDirection()
            int r0 = android.view.Gravity.getAbsoluteGravity(r0, r1)
            r1 = 3
            r2 = 1
            if (r0 != r1) goto L38
            r0 = r2
            goto L39
        L38:
            r0 = 0
        L39:
            android.graphics.drawable.Drawable r1 = r5.getBackground()
            Bf.g r1 = (Bf.g) r1
            Bf.g$b r3 = r1.f1316a
            Bf.j r3 = r3.f1329a
            Bf.j$a r3 = r3.g()
            int r4 = r5.f54913Q
            float r4 = (float) r4
            r3.c(r4)
            r4 = 0
            if (r0 == 0) goto L57
            r3.f(r4)
            r3.d(r4)
            goto L5d
        L57:
            r3.g(r4)
            r3.e(r4)
        L5d:
            Bf.j r0 = r3.a()
            r1.setShapeAppearanceModel(r0)
            Bf.o r1 = r5.f54916V
            r1.f1416c = r0
            r1.c()
            r1.a(r5)
            android.graphics.RectF r0 = new android.graphics.RectF
            float r6 = (float) r6
            float r7 = (float) r7
            r0.<init>(r4, r4, r6, r7)
            r1.f1417d = r0
            r1.c()
            r1.a(r5)
            r1.f1415b = r2
            r1.a(r5)
        L82:
            return
    }

    public final android.util.Pair<androidx.drawerlayout.widget.DrawerLayout, androidx.drawerlayout.widget.DrawerLayout.f> i() {
            r2 = this;
            android.view.ViewParent r0 = r2.getParent()
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r1 = r0 instanceof androidx.drawerlayout.widget.DrawerLayout
            if (r1 == 0) goto L1a
            boolean r1 = r2 instanceof androidx.drawerlayout.widget.DrawerLayout.f
            if (r1 == 0) goto L1a
            android.util.Pair r1 = new android.util.Pair
            androidx.drawerlayout.widget.DrawerLayout r0 = (androidx.drawerlayout.widget.DrawerLayout) r0
            androidx.drawerlayout.widget.DrawerLayout$f r2 = (androidx.drawerlayout.widget.DrawerLayout.f) r2
            r1.<init>(r0, r2)
            return r1
        L1a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "NavigationView back progress requires the direct parent view to be a DrawerLayout."
            r2.<init>(r0)
            throw r2
    }

    @Override // p365rf.r, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            N5.b0.l(r4)
            android.view.ViewParent r0 = r4.getParent()
            boolean r1 = r0 instanceof androidx.drawerlayout.widget.DrawerLayout
            if (r1 == 0) goto L33
            tf.d r1 = r4.f54918a0
            tf.d$a r2 = r1.f76257a
            if (r2 == 0) goto L33
            androidx.drawerlayout.widget.DrawerLayout r0 = (androidx.drawerlayout.widget.DrawerLayout) r0
            com.google.android.material.navigation.NavigationView$a r2 = r4.f54919b0
            if (r2 != 0) goto L1e
            r0.getClass()
            goto L26
        L1e:
            java.util.ArrayList r3 = r0.f30778U
            if (r3 != 0) goto L23
            goto L26
        L23:
            r3.remove(r2)
        L26:
            r0.a(r2)
            boolean r4 = androidx.drawerlayout.widget.DrawerLayout.l(r4)
            if (r4 == 0) goto L33
            r4 = 1
            r1.a(r4)
        L33:
            return
    }

    @Override // p365rf.r, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            uf.k r1 = r2.f54910H
            r0.removeOnGlobalLayoutListener(r1)
            android.view.ViewParent r0 = r2.getParent()
            boolean r1 = r0 instanceof androidx.drawerlayout.widget.DrawerLayout
            if (r1 == 0) goto L26
            androidx.drawerlayout.widget.DrawerLayout r0 = (androidx.drawerlayout.widget.DrawerLayout) r0
            com.google.android.material.navigation.NavigationView$a r2 = r2.f54919b0
            if (r2 != 0) goto L1e
            r0.getClass()
            return
        L1e:
            java.util.ArrayList r0 = r0.f30778U
            if (r0 != 0) goto L23
            goto L26
        L23:
            r0.remove(r2)
        L26:
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1073741824(0x40000000, float:2.0)
            int r3 = r4.l
            if (r0 == r1) goto L14
            if (r0 == 0) goto Lf
            goto L20
        Lf:
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            goto L20
        L14:
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r5 = java.lang.Math.min(r5, r3)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r2)
        L20:
            super.onMeasure(r5, r6)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.navigation.NavigationView.d
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.navigation.NavigationView$d r2 = (com.google.android.material.navigation.NavigationView.d) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            rf.k r1 = r1.f54920h
            android.os.Bundle r2 = r2.f54927c
            r1.t(r2)
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            com.google.android.material.navigation.NavigationView$d r1 = new com.google.android.material.navigation.NavigationView$d
            r1.<init>(r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f54927c = r0
            rf.k r2 = r2.f54920h
            r2.v(r0)
            return r1
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            r0.h(r1, r2)
            return
    }

    public void setBottomInsetScrimEnabled(boolean r1) {
            r0 = this;
            r0.f54912M = r1
            return
    }

    public void setCheckedItem(int r2) {
            r1 = this;
            rf.k r0 = r1.f54920h
            android.view.MenuItem r2 = r0.findItem(r2)
            if (r2 == 0) goto L11
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            rf.l r1 = r1.f54921j
            rf.l$c r1 = r1.f75072e
            r1.x(r2)
        L11:
            return
    }

    public void setCheckedItem(android.view.MenuItem r2) {
            r1 = this;
            rf.k r0 = r1.f54920h
            int r2 = r2.getItemId()
            android.view.MenuItem r2 = r0.findItem(r2)
            if (r2 == 0) goto L16
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            rf.l r1 = r1.f54921j
            rf.l$c r1 = r1.f75072e
            r1.x(r2)
            return
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Called setCheckedItem(MenuItem) with an item that is not in the current menu."
            r1.<init>(r2)
            throw r1
    }

    public void setDividerInsetEnd(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75059V = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setDividerInsetStart(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75058U = r1
            r1 = 0
            r0.j(r1)
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            N5.b0.j(r0, r1)
            return
    }

    public void setForceCompatClippingEnabled(boolean r3) {
            r2 = this;
            Bf.o r0 = r2.f54916V
            boolean r1 = r0.f1414a
            if (r3 == r1) goto Lb
            r0.f1414a = r3
            r0.a(r2)
        Lb:
            return
    }

    public void setItemBackground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75080y = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemBackgroundResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setItemBackground(r2)
            return
    }

    public void setItemHorizontalPadding(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75054L = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemHorizontalPaddingResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            rf.l r1 = r1.f54921j
            r1.f75054L = r2
            r2 = 0
            r1.j(r2)
            return
    }

    public void setItemIconPadding(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75056Q = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemIconPaddingResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            rf.l r1 = r1.f54921j
            r1.f75056Q = r2
            r2 = 0
            r1.j(r2)
            return
    }

    public void setItemIconSize(int r2) {
            r1 = this;
            rf.l r1 = r1.f54921j
            int r0 = r1.f75057T
            if (r0 == r2) goto Lf
            r1.f75057T = r2
            r2 = 1
            r1.f75062Y = r2
            r2 = 0
            r1.j(r2)
        Lf:
            return
    }

    public void setItemIconTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75079x = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemMaxLines(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75065a0 = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemTextAppearance(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75077j = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75078k = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.l = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemVerticalPadding(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75055M = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setItemVerticalPaddingResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            rf.l r1 = r1.f54921j
            r1.f75055M = r2
            r2 = 0
            r1.j(r2)
            return
    }

    public void setNavigationItemSelectedListener(com.google.android.material.navigation.NavigationView.c r1) {
            r0 = this;
            r0.f54922k = r1
            return
    }

    @Override // android.view.View
    public void setOverScrollMode(int r1) {
            r0 = this;
            super.setOverScrollMode(r1)
            rf.l r0 = r0.f54921j
            if (r0 == 0) goto L10
            r0.f75071d0 = r1
            com.google.android.material.internal.NavigationMenuView r0 = r0.f75064a
            if (r0 == 0) goto L10
            r0.setOverScrollMode(r1)
        L10:
            return
    }

    public void setSubheaderInsetEnd(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75061X = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setSubheaderInsetStart(int r1) {
            r0 = this;
            rf.l r0 = r0.f54921j
            r0.f75060W = r1
            r1 = 0
            r0.j(r1)
            return
    }

    public void setTopInsetScrimEnabled(boolean r1) {
            r0 = this;
            r0.f54911L = r1
            return
    }
}
