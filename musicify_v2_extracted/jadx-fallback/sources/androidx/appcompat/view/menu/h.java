package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p313p2.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p468x2.AbstractC6758b f29454A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public android.view.MenuItem.OnActionExpandListener f29455B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f29456C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.CharSequence f29461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.CharSequence f29462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.Intent f29463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f29464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f29466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29467k;
    public android.graphics.drawable.Drawable l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.appcompat.view.menu.f f29469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.appcompat.view.menu.m f29470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public android.view.MenuItem.OnMenuItemClickListener f29471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.lang.CharSequence f29472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.lang.CharSequence f29473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public android.content.res.ColorStateList f29474s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f29475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f29476u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f29477v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public android.view.View f29480z;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p468x2.AbstractC6758b.InterfaceC0882b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.h f29481a;

        public a(androidx.appcompat.view.menu.h r1) {
                r0 = this;
                r0.<init>()
                r0.f29481a = r1
                return
        }
    }

    public h(androidx.appcompat.view.menu.f r3, int r4, int r5, int r6, int r7, java.lang.CharSequence r8, int r9) {
            r2 = this;
            r2.<init>()
            r0 = 4096(0x1000, float:5.74E-42)
            r2.f29465i = r0
            r2.f29467k = r0
            r0 = 0
            r2.f29468m = r0
            r1 = 0
            r2.f29474s = r1
            r2.f29475t = r1
            r2.f29476u = r0
            r2.f29477v = r0
            r2.w = r0
            r1 = 16
            r2.f29478x = r1
            r2.f29456C = r0
            r2.f29469n = r3
            r2.f29457a = r5
            r2.f29458b = r4
            r2.f29459c = r6
            r2.f29460d = r7
            r2.f29461e = r8
            r2.f29479y = r9
            return
    }

    public static void a(int r0, int r1, java.lang.String r2, java.lang.StringBuilder r3) {
            r0 = r0 & r1
            if (r0 != r1) goto L6
            r3.append(r2)
        L6:
            return
    }

    public final android.graphics.drawable.Drawable b(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 == 0) goto L27
            boolean r0 = r1.w
            if (r0 == 0) goto L27
            boolean r0 = r1.f29476u
            if (r0 != 0) goto Le
            boolean r0 = r1.f29477v
            if (r0 == 0) goto L27
        Le:
            android.graphics.drawable.Drawable r2 = r2.mutate()
            boolean r0 = r1.f29476u
            if (r0 == 0) goto L1b
            android.content.res.ColorStateList r0 = r1.f29474s
            r2.setTintList(r0)
        L1b:
            boolean r0 = r1.f29477v
            if (r0 == 0) goto L24
            android.graphics.PorterDuff$Mode r0 = r1.f29475t
            r2.setTintMode(r0)
        L24:
            r0 = 0
            r1.w = r0
        L27:
            return r2
    }

    public final boolean c() {
            r2 = this;
            int r0 = r2.f29479y
            r0 = r0 & 8
            r1 = 0
            if (r0 == 0) goto L1b
            android.view.View r0 = r2.f29480z
            if (r0 != 0) goto L15
            x2.b r0 = r2.f29454A
            if (r0 == 0) goto L15
            android.view.View r0 = r0.onCreateActionView(r2)
            r2.f29480z = r0
        L15:
            android.view.View r2 = r2.f29480z
            if (r2 == 0) goto L1b
            r2 = 1
            return r2
        L1b:
            return r1
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
            r2 = this;
            int r0 = r2.f29479y
            r0 = r0 & 8
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.view.View r0 = r2.f29480z
            if (r0 != 0) goto Le
            r2 = 1
            return r2
        Le:
            android.view.MenuItem$OnActionExpandListener r0 = r2.f29455B
            if (r0 == 0) goto L1a
            boolean r0 = r0.onMenuItemActionCollapse(r2)
            if (r0 == 0) goto L19
            goto L1a
        L19:
            return r1
        L1a:
            androidx.appcompat.view.menu.f r0 = r2.f29469n
            boolean r2 = r0.d(r2)
            return r2
    }

    public final void d(boolean r2) {
            r1 = this;
            int r0 = r1.f29478x
            r0 = r0 & (-5)
            if (r2 == 0) goto L8
            r2 = 4
            goto L9
        L8:
            r2 = 0
        L9:
            r2 = r2 | r0
            r1.f29478x = r2
            return
    }

    public final void e(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.f29478x
            r1 = r1 | 32
            r0.f29478x = r1
            return
        L9:
            int r1 = r0.f29478x
            r1 = r1 & (-33)
            r0.f29478x = r1
            return
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 != 0) goto L7
            goto L12
        L7:
            android.view.MenuItem$OnActionExpandListener r0 = r1.f29455B
            if (r0 == 0) goto L14
            boolean r0 = r0.onMenuItemActionExpand(r1)
            if (r0 == 0) goto L12
            goto L14
        L12:
            r1 = 0
            return r1
        L14:
            androidx.appcompat.view.menu.f r0 = r1.f29469n
            boolean r1 = r0.f(r1)
            return r1
    }

    @Override // p313p2.b
    public final p468x2.AbstractC6758b f() {
            r0 = this;
            x2.b r0 = r0.f29454A
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.ActionProvider getActionProvider() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "This is not supported, use MenuItemCompat.getActionProvider()"
            r1.<init>(r0)
            throw r1
    }

    @Override // android.view.MenuItem
    public final android.view.View getActionView() {
            r1 = this;
            android.view.View r0 = r1.f29480z
            if (r0 == 0) goto L5
            return r0
        L5:
            x2.b r0 = r1.f29454A
            if (r0 == 0) goto L10
            android.view.View r0 = r0.onCreateActionView(r1)
            r1.f29480z = r0
            return r0
        L10:
            r1 = 0
            return r1
    }

    @Override // p313p2.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
            r0 = this;
            int r0 = r0.f29467k
            return r0
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
            r0 = this;
            char r0 = r0.f29466j
            return r0
    }

    @Override // p313p2.b, android.view.MenuItem
    public final java.lang.CharSequence getContentDescription() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29472q
            return r0
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
            r0 = this;
            int r0 = r0.f29458b
            return r0
    }

    @Override // android.view.MenuItem
    public final android.graphics.drawable.Drawable getIcon() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.l
            if (r0 == 0) goto L9
            android.graphics.drawable.Drawable r2 = r2.b(r0)
            return r2
        L9:
            int r0 = r2.f29468m
            if (r0 == 0) goto L1f
            androidx.appcompat.view.menu.f r1 = r2.f29469n
            android.content.Context r1 = r1.f29429a
            android.graphics.drawable.Drawable r0 = Bj.a.f(r1, r0)
            r1 = 0
            r2.f29468m = r1
            r2.l = r0
            android.graphics.drawable.Drawable r2 = r2.b(r0)
            return r2
        L1f:
            r2 = 0
            return r2
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.content.res.ColorStateList getIconTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f29474s
            return r0
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.graphics.PorterDuff.Mode getIconTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f29475t
            return r0
    }

    @Override // android.view.MenuItem
    public final android.content.Intent getIntent() {
            r0 = this;
            android.content.Intent r0 = r0.f29463g
            return r0
    }

    @Override // android.view.MenuItem
    @android.view.ViewDebug.CapturedViewProperty
    public final int getItemId() {
            r0 = this;
            int r0 = r0.f29457a
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p313p2.b, android.view.MenuItem
    public final int getNumericModifiers() {
            r0 = this;
            int r0 = r0.f29465i
            return r0
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
            r0 = this;
            char r0 = r0.f29464h
            return r0
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
            r0 = this;
            int r0 = r0.f29459c
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.SubMenu getSubMenu() {
            r0 = this;
            androidx.appcompat.view.menu.m r0 = r0.f29470o
            return r0
    }

    @Override // android.view.MenuItem
    @android.view.ViewDebug.CapturedViewProperty
    public final java.lang.CharSequence getTitle() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29461e
            return r0
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getTitleCondensed() {
            r1 = this;
            java.lang.CharSequence r0 = r1.f29462f
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.CharSequence r1 = r1.f29461e
            return r1
    }

    @Override // p313p2.b, android.view.MenuItem
    public final java.lang.CharSequence getTooltipText() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29473r
            return r0
    }

    @Override // p313p2.b
    public final p313p2.b h(p468x2.AbstractC6758b r2) {
            r1 = this;
            x2.b r0 = r1.f29454A
            if (r0 == 0) goto L7
            r0.reset()
        L7:
            r0 = 0
            r1.f29480z = r0
            r1.f29454A = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 1
            r2.p(r0)
            x2.b r2 = r1.f29454A
            if (r2 == 0) goto L1e
            androidx.appcompat.view.menu.h$a r0 = new androidx.appcompat.view.menu.h$a
            r0.<init>(r1)
            r2.setVisibilityListener(r0)
        L1e:
            return r1
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
            r0 = this;
            androidx.appcompat.view.menu.m r0 = r0.f29470o
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
            r0 = this;
            boolean r0 = r0.f29456C
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
            r1 = this;
            int r1 = r1.f29478x
            r0 = 1
            r1 = r1 & r0
            if (r1 != r0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
            r1 = this;
            int r1 = r1.f29478x
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
            r0 = this;
            int r0 = r0.f29478x
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
            r3 = this;
            x2.b r0 = r3.f29454A
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1c
            boolean r0 = r0.overridesItemVisibility()
            if (r0 == 0) goto L1c
            int r0 = r3.f29478x
            r0 = r0 & 8
            if (r0 != 0) goto L1b
            x2.b r3 = r3.f29454A
            boolean r3 = r3.isVisible()
            if (r3 == 0) goto L1b
            return r2
        L1b:
            return r1
        L1c:
            int r3 = r3.f29478x
            r3 = r3 & 8
            if (r3 != 0) goto L23
            return r2
        L23:
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionProvider(android.view.ActionProvider r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "This is not supported, use MenuItemCompat.setActionProvider()"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionView(int r4) {
            r3 = this;
            androidx.appcompat.view.menu.f r0 = r3.f29469n
            android.content.Context r0 = r0.f29429a
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            android.widget.LinearLayout r2 = new android.widget.LinearLayout
            r2.<init>(r0)
            r0 = 0
            android.view.View r4 = r1.inflate(r4, r2, r0)
            r3.f29480z = r4
            r0 = 0
            r3.f29454A = r0
            if (r4 == 0) goto L27
            int r0 = r4.getId()
            r1 = -1
            if (r0 != r1) goto L27
            int r0 = r3.f29457a
            if (r0 <= 0) goto L27
            r4.setId(r0)
        L27:
            androidx.appcompat.view.menu.f r4 = r3.f29469n
            r0 = 1
            r4.f29439k = r0
            r4.p(r0)
            return r3
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionView(android.view.View r3) {
            r2 = this;
            r2.f29480z = r3
            r0 = 0
            r2.f29454A = r0
            if (r3 == 0) goto L15
            int r0 = r3.getId()
            r1 = -1
            if (r0 != r1) goto L15
            int r0 = r2.f29457a
            if (r0 <= 0) goto L15
            r3.setId(r0)
        L15:
            androidx.appcompat.view.menu.f r3 = r2.f29469n
            r0 = 1
            r3.f29439k = r0
            r3.p(r0)
            return r2
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setAlphabeticShortcut(char r2) {
            r1 = this;
            char r0 = r1.f29466j
            if (r0 != r2) goto L5
            return r1
        L5:
            char r2 = java.lang.Character.toLowerCase(r2)
            r1.f29466j = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.view.MenuItem setAlphabeticShortcut(char r2, int r3) {
            r1 = this;
            char r0 = r1.f29466j
            if (r0 != r2) goto L9
            int r0 = r1.f29467k
            if (r0 != r3) goto L9
            return r1
        L9:
            char r2 = java.lang.Character.toLowerCase(r2)
            r1.f29466j = r2
            int r2 = android.view.KeyEvent.normalizeMetaState(r3)
            r1.f29467k = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r3 = 0
            r2.p(r3)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setCheckable(boolean r3) {
            r2 = this;
            int r0 = r2.f29478x
            r1 = r0 & (-2)
            r3 = r3 | r1
            r2.f29478x = r3
            if (r0 == r3) goto Lf
            androidx.appcompat.view.menu.f r3 = r2.f29469n
            r0 = 0
            r3.p(r0)
        Lf:
            return r2
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setChecked(boolean r10) {
            r9 = this;
            int r0 = r9.f29478x
            r1 = r0 & 4
            r2 = 2
            r3 = 0
            if (r1 == 0) goto L51
            androidx.appcompat.view.menu.f r10 = r9.f29469n
            r10.getClass()
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r10.f29434f
            int r1 = r0.size()
            r10.y()
            r4 = r3
        L17:
            if (r4 >= r1) goto L4d
            java.lang.Object r5 = r0.get(r4)
            androidx.appcompat.view.menu.h r5 = (androidx.appcompat.view.menu.h) r5
            int r6 = r5.f29458b
            int r7 = r9.f29458b
            if (r6 != r7) goto L4a
            int r6 = r5.f29478x
            r6 = r6 & 4
            if (r6 == 0) goto L4a
            boolean r6 = r5.isCheckable()
            if (r6 != 0) goto L32
            goto L4a
        L32:
            if (r5 != r9) goto L36
            r6 = 1
            goto L37
        L36:
            r6 = r3
        L37:
            int r7 = r5.f29478x
            r8 = r7 & (-3)
            if (r6 == 0) goto L3f
            r6 = r2
            goto L40
        L3f:
            r6 = r3
        L40:
            r6 = r6 | r8
            r5.f29478x = r6
            if (r7 == r6) goto L4a
            androidx.appcompat.view.menu.f r5 = r5.f29469n
            r5.p(r3)
        L4a:
            int r4 = r4 + 1
            goto L17
        L4d:
            r10.x()
            return r9
        L51:
            r1 = r0 & (-3)
            if (r10 == 0) goto L56
            goto L57
        L56:
            r2 = r3
        L57:
            r10 = r1 | r2
            r9.f29478x = r10
            if (r0 == r10) goto L62
            androidx.appcompat.view.menu.f r10 = r9.f29469n
            r10.p(r3)
        L62:
            return r9
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ android.view.MenuItem setContentDescription(java.lang.CharSequence r1) {
            r0 = this;
            r0.setContentDescription(r1)
            return r0
    }

    @Override // p313p2.b, android.view.MenuItem
    public final p313p2.b setContentDescription(java.lang.CharSequence r2) {
            r1 = this;
            r1.f29472q = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setEnabled(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L9
            int r2 = r1.f29478x
            r2 = r2 | 16
            r1.f29478x = r2
            goto Lf
        L9:
            int r2 = r1.f29478x
            r2 = r2 & (-17)
            r1.f29478x = r2
        Lf:
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIcon(int r2) {
            r1 = this;
            r0 = 0
            r1.l = r0
            r1.f29468m = r2
            r2 = 1
            r1.w = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            r0 = 0
            r1.f29468m = r0
            r1.l = r2
            r2 = 1
            r1.w = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r2.p(r0)
            return r1
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.view.MenuItem setIconTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            r1.f29474s = r2
            r2 = 1
            r1.f29476u = r2
            r1.w = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            r1.f29475t = r2
            r2 = 1
            r1.f29477v = r2
            r1.w = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIntent(android.content.Intent r1) {
            r0 = this;
            r0.f29463g = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setNumericShortcut(char r2) {
            r1 = this;
            char r0 = r1.f29464h
            if (r0 != r2) goto L5
            return r1
        L5:
            r1.f29464h = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.view.MenuItem setNumericShortcut(char r2, int r3) {
            r1 = this;
            char r0 = r1.f29464h
            if (r0 != r2) goto L9
            int r0 = r1.f29465i
            if (r0 != r3) goto L9
            return r1
        L9:
            r1.f29464h = r2
            int r2 = android.view.KeyEvent.normalizeMetaState(r3)
            r1.f29465i = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r3 = 0
            r2.p(r3)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener r1) {
            r0 = this;
            r0.f29455B = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener r1) {
            r0 = this;
            r0.f29471p = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShortcut(char r1, char r2) {
            r0 = this;
            r0.f29464h = r1
            char r1 = java.lang.Character.toLowerCase(r2)
            r0.f29466j = r1
            androidx.appcompat.view.menu.f r1 = r0.f29469n
            r2 = 0
            r1.p(r2)
            return r0
    }

    @Override // p313p2.b, android.view.MenuItem
    public final android.view.MenuItem setShortcut(char r1, char r2, int r3, int r4) {
            r0 = this;
            r0.f29464h = r1
            int r1 = android.view.KeyEvent.normalizeMetaState(r3)
            r0.f29465i = r1
            char r1 = java.lang.Character.toLowerCase(r2)
            r0.f29466j = r1
            int r1 = android.view.KeyEvent.normalizeMetaState(r4)
            r0.f29467k = r1
            androidx.appcompat.view.menu.f r1 = r0.f29469n
            r2 = 0
            r1.p(r2)
            return r0
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int r4) {
            r3 = this;
            r0 = r4 & 3
            r1 = 1
            if (r0 == 0) goto L13
            if (r0 == r1) goto L13
            r2 = 2
            if (r0 != r2) goto Lb
            goto L13
        Lb:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive."
            r3.<init>(r4)
            throw r3
        L13:
            r3.f29479y = r4
            androidx.appcompat.view.menu.f r3 = r3.f29469n
            r3.f29439k = r1
            r3.p(r1)
            return
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShowAsActionFlags(int r1) {
            r0 = this;
            r0.setShowAsAction(r1)
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitle(int r2) {
            r1 = this;
            androidx.appcompat.view.menu.f r0 = r1.f29469n
            android.content.Context r0 = r0.f29429a
            java.lang.String r2 = r0.getString(r2)
            r1.setTitle(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitle(java.lang.CharSequence r3) {
            r2 = this;
            r2.f29461e = r3
            androidx.appcompat.view.menu.f r0 = r2.f29469n
            r1 = 0
            r0.p(r1)
            androidx.appcompat.view.menu.m r0 = r2.f29470o
            if (r0 == 0) goto Lf
            r0.setHeaderTitle(r3)
        Lf:
            return r2
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitleCondensed(java.lang.CharSequence r2) {
            r1 = this;
            r1.f29462f = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ android.view.MenuItem setTooltipText(java.lang.CharSequence r1) {
            r0 = this;
            r0.setTooltipText(r1)
            return r0
    }

    @Override // p313p2.b, android.view.MenuItem
    public final p313p2.b setTooltipText(java.lang.CharSequence r2) {
            r1 = this;
            r1.f29473r = r2
            androidx.appcompat.view.menu.f r2 = r1.f29469n
            r0 = 0
            r2.p(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setVisible(boolean r3) {
            r2 = this;
            int r0 = r2.f29478x
            r1 = r0 & (-9)
            if (r3 == 0) goto L8
            r3 = 0
            goto La
        L8:
            r3 = 8
        La:
            r3 = r3 | r1
            r2.f29478x = r3
            if (r0 == r3) goto L17
            androidx.appcompat.view.menu.f r3 = r2.f29469n
            r0 = 1
            r3.f29436h = r0
            r3.p(r0)
        L17:
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29461e
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.toString()
            return r0
        L9:
            r0 = 0
            return r0
    }
}
