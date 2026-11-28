package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends android.view.ViewGroup implements androidx.appcompat.view.menu.k {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int[] f76925k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f76926l0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f76927H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f76928L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.graphics.drawable.Drawable f76929M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.content.res.ColorStateList f76930Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f76931T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final android.util.SparseArray<Ze.a> f76932U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f76933V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f76934W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p433v5.C6335b f76935a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f76936a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf.g.a f76937b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f76938b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p448w2.d f76939c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f76940c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.util.SparseArray<android.view.View.OnTouchListener> f76941d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f76942d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76943e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f76944e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p424uf.d[] f76945f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Bf.j f76946f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f76947g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f76948g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f76949h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public android.content.res.ColorStateList f76950h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public p424uf.h f76951i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.content.res.ColorStateList f76952j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f76953j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f76954k;
    public android.content.res.ColorStateList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.content.res.ColorStateList f76955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f76956y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p424uf.g f76957a;

        public a(p424uf.g r1) {
                r0 = this;
                r0.<init>()
                r0.f76957a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                uf.d r3 = (p424uf.d) r3
                androidx.appcompat.view.menu.h r3 = r3.getItemData()
                uf.g r2 = r2.f76957a
                androidx.appcompat.view.menu.f r0 = r2.f76953j0
                uf.h r2 = r2.f76951i0
                r1 = 0
                boolean r2 = r0.q(r3, r2, r1)
                if (r2 != 0) goto L17
                r2 = 1
                r3.setChecked(r2)
            L17:
                return
        }
    }

    static {
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            p424uf.g.f76925k0 = r0
            r0 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r0 = new int[]{r0}
            p424uf.g.f76926l0 = r0
            return
    }

    public g(android.content.Context r4) {
            r3 = this;
            r3.<init>(r4)
            w2.d r4 = new w2.d
            r0 = 5
            r4.<init>(r0)
            r3.f76939c = r4
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>(r0)
            r3.f76941d = r4
            r4 = 0
            r3.f76947g = r4
            r3.f76949h = r4
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>(r0)
            r3.f76932U = r1
            r0 = -1
            r3.f76933V = r0
            r3.f76934W = r0
            r3.f76936a0 = r0
            r3.f76948g0 = r4
            android.content.res.ColorStateList r0 = r3.c()
            r3.f76955x = r0
            boolean r0 = r3.isInEditMode()
            if (r0 == 0) goto L37
            r4 = 0
            r3.f76935a = r4
            goto L73
        L37:
            v5.b r0 = new v5.b
            r0.<init>()
            r3.f76935a = r0
            r0.P(r4)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131427401(0x7f0b0049, float:1.8476417E38)
            int r1 = r1.getInteger(r2)
            r2 = 2130969610(0x7f04040a, float:1.7547907E38)
            int r4 = p404tf.k.c(r4, r2, r1)
            long r1 = (long) r4
            r0.N(r1)
            android.content.Context r4 = r3.getContext()
            o3.b r1 = Xe.b.f26356b
            r2 = 2130969623(0x7f040417, float:1.7547933E38)
            android.animation.TimeInterpolator r4 = p404tf.k.d(r4, r2, r1)
            r0.O(r4)
            rf.v r4 = new rf.v
            r4.<init>()
            r0.M(r4)
        L73:
            uf.g$a r4 = new uf.g$a
            r4.<init>(r3)
            r3.f76937b = r4
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r4 = 1
            r3.setImportantForAccessibility(r4)
            return
    }

    private p424uf.d getNewItem() {
            r1 = this;
            w2.d r0 = r1.f76939c
            java.lang.Object r0 = r0.a()
            uf.d r0 = (p424uf.d) r0
            if (r0 != 0) goto L13
            android.content.Context r0 = r1.getContext()
            cf.a r1 = r1.e(r0)
            return r1
        L13:
            return r0
    }

    private void setBadgeIfNeeded(p424uf.d r3) {
            r2 = this;
            int r0 = r3.getId()
            r1 = -1
            if (r0 == r1) goto L14
            android.util.SparseArray<Ze.a> r2 = r2.f76932U
            java.lang.Object r2 = r2.get(r0)
            Ze.a r2 = (Ze.a) r2
            if (r2 == 0) goto L14
            r3.setBadge(r2)
        L14:
            return
    }

    @Override // androidx.appcompat.view.menu.k
    public final void a(androidx.appcompat.view.menu.f r1) {
            r0 = this;
            r0.f76953j0 = r1
            return
    }

    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public final void b() {
            r10 = this;
            r10.removeAllViews()
            uf.d[] r0 = r10.f76945f
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L4b
            int r4 = r0.length
            r5 = r3
        Lc:
            if (r5 >= r4) goto L4b
            r6 = r0[r5]
            if (r6 == 0) goto L48
            w2.d r7 = r10.f76939c
            r7.b(r6)
            Ze.a r7 = r6.f76915k0
            if (r7 == 0) goto L41
            android.widget.ImageView r7 = r6.f76887H
            if (r7 == 0) goto L3f
            r6.setClipChildren(r1)
            r6.setClipToPadding(r1)
            Ze.a r8 = r6.f76915k0
            if (r8 != 0) goto L2a
            goto L3f
        L2a:
            android.widget.FrameLayout r9 = r8.d()
            if (r9 == 0) goto L38
            android.widget.FrameLayout r7 = r8.d()
            r7.setForeground(r2)
            goto L3f
        L38:
            android.view.ViewOverlay r7 = r7.getOverlay()
            r7.remove(r8)
        L3f:
            r6.f76915k0 = r2
        L41:
            r6.f76893V = r2
            r7 = 0
            r6.f76904e0 = r7
            r6.f76895a = r3
        L48:
            int r5 = r5 + 1
            goto Lc
        L4b:
            androidx.appcompat.view.menu.f r0 = r10.f76953j0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29434f
            int r0 = r0.size()
            if (r0 != 0) goto L5c
            r10.f76947g = r3
            r10.f76949h = r3
            r10.f76945f = r2
            return
        L5c:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2 = r3
        L62:
            androidx.appcompat.view.menu.f r4 = r10.f76953j0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r4 = r4.f29434f
            int r4 = r4.size()
            if (r2 >= r4) goto L80
            androidx.appcompat.view.menu.f r4 = r10.f76953j0
            android.view.MenuItem r4 = r4.getItem(r2)
            int r4 = r4.getItemId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.add(r4)
            int r2 = r2 + 1
            goto L62
        L80:
            r2 = r3
        L81:
            android.util.SparseArray<Ze.a> r4 = r10.f76932U
            int r5 = r4.size()
            if (r2 >= r5) goto L9d
            int r5 = r4.keyAt(r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            boolean r6 = r0.contains(r6)
            if (r6 != 0) goto L9a
            r4.delete(r5)
        L9a:
            int r2 = r2 + 1
            goto L81
        L9d:
            androidx.appcompat.view.menu.f r0 = r10.f76953j0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29434f
            int r0 = r0.size()
            uf.d[] r0 = new p424uf.d[r0]
            r10.f76945f = r0
            int r0 = r10.f76943e
            androidx.appcompat.view.menu.f r2 = r10.f76953j0
            java.util.ArrayList r2 = r2.l()
            int r2 = r2.size()
            r4 = -1
            if (r0 != r4) goto Lbc
            r0 = 3
            if (r2 <= r0) goto Lc0
            goto Lbe
        Lbc:
            if (r0 != 0) goto Lc0
        Lbe:
            r0 = r1
            goto Lc1
        Lc0:
            r0 = r3
        Lc1:
            r2 = r3
        Lc2:
            androidx.appcompat.view.menu.f r5 = r10.f76953j0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r5 = r5.f29434f
            int r5 = r5.size()
            if (r2 >= r5) goto L189
            uf.h r5 = r10.f76951i0
            r5.f76959b = r1
            androidx.appcompat.view.menu.f r5 = r10.f76953j0
            android.view.MenuItem r5 = r5.getItem(r2)
            r5.setCheckable(r1)
            uf.h r5 = r10.f76951i0
            r5.f76959b = r3
            uf.d r5 = r10.getNewItem()
            uf.d[] r6 = r10.f76945f
            r6[r2] = r5
            android.content.res.ColorStateList r6 = r10.f76952j
            r5.setIconTintList(r6)
            int r6 = r10.f76954k
            r5.setIconSize(r6)
            android.content.res.ColorStateList r6 = r10.f76955x
            r5.setTextColor(r6)
            int r6 = r10.f76956y
            r5.setTextAppearanceInactive(r6)
            int r6 = r10.f76927H
            r5.setTextAppearanceActive(r6)
            boolean r6 = r10.f76928L
            r5.setTextAppearanceActiveBoldEnabled(r6)
            android.content.res.ColorStateList r6 = r10.l
            r5.setTextColor(r6)
            int r6 = r10.f76933V
            if (r6 == r4) goto L10f
            r5.setItemPaddingTop(r6)
        L10f:
            int r6 = r10.f76934W
            if (r6 == r4) goto L116
            r5.setItemPaddingBottom(r6)
        L116:
            int r6 = r10.f76936a0
            if (r6 == r4) goto L11d
            r5.setActiveIndicatorLabelPadding(r6)
        L11d:
            int r6 = r10.f76940c0
            r5.setActiveIndicatorWidth(r6)
            int r6 = r10.f76942d0
            r5.setActiveIndicatorHeight(r6)
            int r6 = r10.f76944e0
            r5.setActiveIndicatorMarginHorizontal(r6)
            Bf.g r6 = r10.d()
            r5.setActiveIndicatorDrawable(r6)
            boolean r6 = r10.f76948g0
            r5.setActiveIndicatorResizeable(r6)
            boolean r6 = r10.f76938b0
            r5.setActiveIndicatorEnabled(r6)
            android.graphics.drawable.Drawable r6 = r10.f76929M
            if (r6 == 0) goto L145
            r5.setItemBackground(r6)
            goto L14a
        L145:
            int r6 = r10.f76931T
            r5.setItemBackground(r6)
        L14a:
            android.content.res.ColorStateList r6 = r10.f76930Q
            r5.setItemRippleColor(r6)
            r5.setShifting(r0)
            int r6 = r10.f76943e
            r5.setLabelVisibilityMode(r6)
            androidx.appcompat.view.menu.f r6 = r10.f76953j0
            android.view.MenuItem r6 = r6.getItem(r2)
            androidx.appcompat.view.menu.h r6 = (androidx.appcompat.view.menu.h) r6
            r5.c(r6)
            r5.setItemPosition(r2)
            android.util.SparseArray<android.view.View$OnTouchListener> r7 = r10.f76941d
            int r6 = r6.f29457a
            java.lang.Object r7 = r7.get(r6)
            android.view.View$OnTouchListener r7 = (android.view.View.OnTouchListener) r7
            r5.setOnTouchListener(r7)
            uf.g$a r7 = r10.f76937b
            r5.setOnClickListener(r7)
            int r7 = r10.f76947g
            if (r7 == 0) goto L17f
            if (r6 != r7) goto L17f
            r10.f76949h = r2
        L17f:
            r10.setBadgeIfNeeded(r5)
            r10.addView(r5)
            int r2 = r2 + 1
            goto Lc2
        L189:
            androidx.appcompat.view.menu.f r0 = r10.f76953j0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29434f
            int r0 = r0.size()
            int r0 = r0 - r1
            int r2 = r10.f76949h
            int r0 = java.lang.Math.min(r0, r2)
            r10.f76949h = r0
            androidx.appcompat.view.menu.f r10 = r10.f76953j0
            android.view.MenuItem r10 = r10.getItem(r0)
            r10.setChecked(r1)
            return
    }

    public final android.content.res.ColorStateList c() {
            r6 = this;
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r1 = r6.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r2 = 16842808(0x1010038, float:2.3693715E-38)
            r3 = 1
            boolean r1 = r1.resolveAttribute(r2, r0, r3)
            if (r1 != 0) goto L18
            goto L33
        L18:
            android.content.Context r1 = r6.getContext()
            int r2 = r0.resourceId
            android.content.res.ColorStateList r1 = p235l2.a.b(r1, r2)
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources$Theme r6 = r6.getTheme()
            r2 = 2130968941(0x7f04016d, float:1.754655E38)
            boolean r6 = r6.resolveAttribute(r2, r0, r3)
            if (r6 != 0) goto L35
        L33:
            r6 = 0
            return r6
        L35:
            int r6 = r0.data
            int r0 = r1.getDefaultColor()
            android.content.res.ColorStateList r2 = new android.content.res.ColorStateList
            int[] r3 = p424uf.g.f76926l0
            int[] r4 = p424uf.g.f76925k0
            int[] r5 = android.view.ViewGroup.EMPTY_STATE_SET
            int[][] r4 = new int[][]{r3, r4, r5}
            int r1 = r1.getColorForState(r3, r0)
            int[] r6 = new int[]{r1, r6, r0}
            r2.<init>(r4, r6)
            return r2
    }

    public final Bf.g d() {
            r2 = this;
            Bf.j r0 = r2.f76946f0
            if (r0 == 0) goto L15
            android.content.res.ColorStateList r0 = r2.f76950h0
            if (r0 == 0) goto L15
            Bf.g r0 = new Bf.g
            Bf.j r1 = r2.f76946f0
            r0.<init>(r1)
            android.content.res.ColorStateList r2 = r2.f76950h0
            r0.m(r2)
            return r0
        L15:
            r2 = 0
            return r2
    }

    public abstract p061cf.a e(android.content.Context r1);

    public int getActiveIndicatorLabelPadding() {
            r0 = this;
            int r0 = r0.f76936a0
            return r0
    }

    public android.util.SparseArray<Ze.a> getBadgeDrawables() {
            r0 = this;
            android.util.SparseArray<Ze.a> r0 = r0.f76932U
            return r0
    }

    public android.content.res.ColorStateList getIconTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f76952j
            return r0
    }

    public android.content.res.ColorStateList getItemActiveIndicatorColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f76950h0
            return r0
    }

    public boolean getItemActiveIndicatorEnabled() {
            r0 = this;
            boolean r0 = r0.f76938b0
            return r0
    }

    public int getItemActiveIndicatorHeight() {
            r0 = this;
            int r0 = r0.f76942d0
            return r0
    }

    public int getItemActiveIndicatorMarginHorizontal() {
            r0 = this;
            int r0 = r0.f76944e0
            return r0
    }

    public Bf.j getItemActiveIndicatorShapeAppearance() {
            r0 = this;
            Bf.j r0 = r0.f76946f0
            return r0
    }

    public int getItemActiveIndicatorWidth() {
            r0 = this;
            int r0 = r0.f76940c0
            return r0
    }

    public android.graphics.drawable.Drawable getItemBackground() {
            r2 = this;
            uf.d[] r0 = r2.f76945f
            if (r0 == 0) goto Lf
            int r1 = r0.length
            if (r1 <= 0) goto Lf
            r2 = 0
            r2 = r0[r2]
            android.graphics.drawable.Drawable r2 = r2.getBackground()
            return r2
        Lf:
            android.graphics.drawable.Drawable r2 = r2.f76929M
            return r2
    }

    @java.lang.Deprecated
    public int getItemBackgroundRes() {
            r0 = this;
            int r0 = r0.f76931T
            return r0
    }

    public int getItemIconSize() {
            r0 = this;
            int r0 = r0.f76954k
            return r0
    }

    public int getItemPaddingBottom() {
            r0 = this;
            int r0 = r0.f76934W
            return r0
    }

    public int getItemPaddingTop() {
            r0 = this;
            int r0 = r0.f76933V
            return r0
    }

    public android.content.res.ColorStateList getItemRippleColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f76930Q
            return r0
    }

    public int getItemTextAppearanceActive() {
            r0 = this;
            int r0 = r0.f76927H
            return r0
    }

    public int getItemTextAppearanceInactive() {
            r0 = this;
            int r0 = r0.f76956y
            return r0
    }

    public android.content.res.ColorStateList getItemTextColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.l
            return r0
    }

    public int getLabelVisibilityMode() {
            r0 = this;
            int r0 = r0.f76943e
            return r0
    }

    public androidx.appcompat.view.menu.f getMenu() {
            r0 = this;
            androidx.appcompat.view.menu.f r0 = r0.f76953j0
            return r0
    }

    public int getSelectedItemId() {
            r0 = this;
            int r0 = r0.f76947g
            return r0
    }

    public int getSelectedItemPosition() {
            r0 = this;
            int r0 = r0.f76949h
            return r0
    }

    public int getWindowAnimations() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r2) {
            r1 = this;
            super.onInitializeAccessibilityNodeInfo(r2)
            androidx.appcompat.view.menu.f r1 = r1.f76953j0
            java.util.ArrayList r1 = r1.l()
            int r1 = r1.size()
            r0 = 1
            y2.j$d r1 = y2.j.d.a(r0, r1, r0)
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r1 = r1.f84818a
            r2.setCollectionInfo(r1)
            return
    }

    public void setActiveIndicatorLabelPadding(int r4) {
            r3 = this;
            r3.f76936a0 = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setActiveIndicatorLabelPadding(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setIconTintList(android.content.res.ColorStateList r4) {
            r3 = this;
            r3.f76952j = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setIconTintList(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemActiveIndicatorColor(android.content.res.ColorStateList r5) {
            r4 = this;
            r4.f76950h0 = r5
            uf.d[] r5 = r4.f76945f
            if (r5 == 0) goto L16
            int r0 = r5.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L16
            r2 = r5[r1]
            Bf.g r3 = r4.d()
            r2.setActiveIndicatorDrawable(r3)
            int r1 = r1 + 1
            goto L8
        L16:
            return
    }

    public void setItemActiveIndicatorEnabled(boolean r4) {
            r3 = this;
            r3.f76938b0 = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setActiveIndicatorEnabled(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemActiveIndicatorHeight(int r4) {
            r3 = this;
            r3.f76942d0 = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setActiveIndicatorHeight(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemActiveIndicatorMarginHorizontal(int r4) {
            r3 = this;
            r3.f76944e0 = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setActiveIndicatorMarginHorizontal(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemActiveIndicatorResizeable(boolean r4) {
            r3 = this;
            r3.f76948g0 = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setActiveIndicatorResizeable(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemActiveIndicatorShapeAppearance(Bf.j r5) {
            r4 = this;
            r4.f76946f0 = r5
            uf.d[] r5 = r4.f76945f
            if (r5 == 0) goto L16
            int r0 = r5.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L16
            r2 = r5[r1]
            Bf.g r3 = r4.d()
            r2.setActiveIndicatorDrawable(r3)
            int r1 = r1 + 1
            goto L8
        L16:
            return
    }

    public void setItemActiveIndicatorWidth(int r4) {
            r3 = this;
            r3.f76940c0 = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setActiveIndicatorWidth(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemBackground(android.graphics.drawable.Drawable r4) {
            r3 = this;
            r3.f76929M = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setItemBackground(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemBackgroundRes(int r4) {
            r3 = this;
            r3.f76931T = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setItemBackground(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemIconSize(int r4) {
            r3 = this;
            r3.f76954k = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setIconSize(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemPaddingBottom(int r4) {
            r3 = this;
            r3.f76934W = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setItemPaddingBottom(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemPaddingTop(int r4) {
            r3 = this;
            r3.f76933V = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setItemPaddingTop(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemRippleColor(android.content.res.ColorStateList r4) {
            r3 = this;
            r3.f76930Q = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setItemRippleColor(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemTextAppearanceActive(int r6) {
            r5 = this;
            r5.f76927H = r6
            uf.d[] r0 = r5.f76945f
            if (r0 == 0) goto L19
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            r3.setTextAppearanceActive(r6)
            android.content.res.ColorStateList r4 = r5.l
            if (r4 == 0) goto L16
            r3.setTextColor(r4)
        L16:
            int r2 = r2 + 1
            goto L8
        L19:
            return
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean r4) {
            r3 = this;
            r3.f76928L = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setTextAppearanceActiveBoldEnabled(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setItemTextAppearanceInactive(int r6) {
            r5 = this;
            r5.f76956y = r6
            uf.d[] r0 = r5.f76945f
            if (r0 == 0) goto L19
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            r3.setTextAppearanceInactive(r6)
            android.content.res.ColorStateList r4 = r5.l
            if (r4 == 0) goto L16
            r3.setTextColor(r4)
        L16:
            int r2 = r2 + 1
            goto L8
        L19:
            return
    }

    public void setItemTextColor(android.content.res.ColorStateList r4) {
            r3 = this;
            r3.l = r4
            uf.d[] r3 = r3.f76945f
            if (r3 == 0) goto L12
            int r0 = r3.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L12
            r2 = r3[r1]
            r2.setTextColor(r4)
            int r1 = r1 + 1
            goto L8
        L12:
            return
    }

    public void setLabelVisibilityMode(int r1) {
            r0 = this;
            r0.f76943e = r1
            return
    }

    public void setPresenter(p424uf.h r1) {
            r0 = this;
            r0.f76951i0 = r1
            return
    }
}
