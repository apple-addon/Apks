package p310p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p310p.b implements android.view.MenuItem {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p313p2.b f67476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.reflect.Method f67477e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p468x2.AbstractC6758b implements android.view.ActionProvider.VisibilityListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p468x2.AbstractC6758b.InterfaceC0882b f67478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.ActionProvider f67479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p310p.c f67480c;

        public a(p310p.c r1, android.content.Context r2, android.view.ActionProvider r3) {
                r0 = this;
                r0.f67480c = r1
                r0.<init>(r2)
                r0.f67479b = r3
                return
        }

        @Override // p468x2.AbstractC6758b
        public final boolean hasSubMenu() {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                boolean r0 = r0.hasSubMenu()
                return r0
        }

        @Override // p468x2.AbstractC6758b
        public final boolean isVisible() {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                boolean r0 = r0.isVisible()
                return r0
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public final void onActionProviderVisibilityChanged(boolean r1) {
                r0 = this;
                x2.b$b r0 = r0.f67478a
                if (r0 == 0) goto L10
                androidx.appcompat.view.menu.h$a r0 = (androidx.appcompat.view.menu.h.a) r0
                androidx.appcompat.view.menu.h r0 = r0.f29481a
                androidx.appcompat.view.menu.f r0 = r0.f29469n
                r1 = 1
                r0.f29436h = r1
                r0.p(r1)
            L10:
                return
        }

        @Override // p468x2.AbstractC6758b
        public final android.view.View onCreateActionView() {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                android.view.View r0 = r0.onCreateActionView()
                return r0
        }

        @Override // p468x2.AbstractC6758b
        public final android.view.View onCreateActionView(android.view.MenuItem r1) {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                android.view.View r0 = r0.onCreateActionView(r1)
                return r0
        }

        @Override // p468x2.AbstractC6758b
        public final boolean onPerformDefaultAction() {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                boolean r0 = r0.onPerformDefaultAction()
                return r0
        }

        @Override // p468x2.AbstractC6758b
        public final void onPrepareSubMenu(android.view.SubMenu r2) {
                r1 = this;
                p.c r0 = r1.f67480c
                android.view.SubMenu r2 = r0.n(r2)
                android.view.ActionProvider r1 = r1.f67479b
                r1.onPrepareSubMenu(r2)
                return
        }

        @Override // p468x2.AbstractC6758b
        public final boolean overridesItemVisibility() {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                boolean r0 = r0.overridesItemVisibility()
                return r0
        }

        @Override // p468x2.AbstractC6758b
        public final void refreshVisibility() {
                r0 = this;
                android.view.ActionProvider r0 = r0.f67479b
                r0.refreshVisibility()
                return
        }

        @Override // p468x2.AbstractC6758b
        public final void setVisibilityListener(p468x2.AbstractC6758b.InterfaceC0882b r1) {
                r0 = this;
                r0.f67478a = r1
                if (r1 == 0) goto L6
                r1 = r0
                goto L7
            L6:
                r1 = 0
            L7:
                android.view.ActionProvider r0 = r0.f67479b
                r0.setVisibilityListener(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.widget.FrameLayout implements p289o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.CollapsibleActionView f67481a;

        public b(android.view.View r2) {
                r1 = this;
                android.content.Context r0 = r2.getContext()
                r1.<init>(r0)
                r0 = r2
                android.view.CollapsibleActionView r0 = (android.view.CollapsibleActionView) r0
                r1.f67481a = r0
                r1.addView(r2)
                return
        }

        @Override // p289o.c
        public final void b() {
                r0 = this;
                android.view.CollapsibleActionView r0 = r0.f67481a
                r0.onActionViewExpanded()
                return
        }

        @Override // p289o.c
        public final void e() {
                r0 = this;
                android.view.CollapsibleActionView r0 = r0.f67481a
                r0.onActionViewCollapsed()
                return
        }
    }

    /* JADX INFO: renamed from: p.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class MenuItemOnActionExpandListenerC0792c implements android.view.MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.MenuItem.OnActionExpandListener f67482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p310p.c f67483b;

        public MenuItemOnActionExpandListenerC0792c(p310p.c r1, android.view.MenuItem.OnActionExpandListener r2) {
                r0 = this;
                r0.<init>()
                r0.f67483b = r1
                r0.f67482a = r2
                return
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public final boolean onMenuItemActionCollapse(android.view.MenuItem r2) {
                r1 = this;
                p.c r0 = r1.f67483b
                android.view.MenuItem r2 = r0.m(r2)
                android.view.MenuItem$OnActionExpandListener r1 = r1.f67482a
                boolean r1 = r1.onMenuItemActionCollapse(r2)
                return r1
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public final boolean onMenuItemActionExpand(android.view.MenuItem r2) {
                r1 = this;
                p.c r0 = r1.f67483b
                android.view.MenuItem r2 = r0.m(r2)
                android.view.MenuItem$OnActionExpandListener r1 = r1.f67482a
                boolean r1 = r1.onMenuItemActionExpand(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements android.view.MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.MenuItem.OnMenuItemClickListener f67484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p310p.c f67485b;

        public d(p310p.c r1, android.view.MenuItem.OnMenuItemClickListener r2) {
                r0 = this;
                r0.<init>()
                r0.f67485b = r1
                r0.f67484a = r2
                return
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(android.view.MenuItem r2) {
                r1 = this;
                p.c r0 = r1.f67485b
                android.view.MenuItem r2 = r0.m(r2)
                android.view.MenuItem$OnMenuItemClickListener r1 = r1.f67484a
                boolean r1 = r1.onMenuItemClick(r2)
                return r1
        }
    }

    public c(android.content.Context r1, p313p2.b r2) {
            r0 = this;
            r0.<init>(r1)
            if (r2 == 0) goto L8
            r0.f67476d = r2
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Wrapped Object can not be null."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.collapseActionView()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.expandActionView()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.ActionProvider getActionProvider() {
            r1 = this;
            p2.b r1 = r1.f67476d
            x2.b r1 = r1.f()
            boolean r0 = r1 instanceof p.c.a
            if (r0 == 0) goto Lf
            p.c$a r1 = (p.c.a) r1
            android.view.ActionProvider r1 = r1.f67479b
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.View getActionView() {
            r1 = this;
            p2.b r1 = r1.f67476d
            android.view.View r1 = r1.getActionView()
            boolean r0 = r1 instanceof p.c.b
            if (r0 == 0) goto L10
            p.c$b r1 = (p.c.b) r1
            android.view.CollapsibleActionView r1 = r1.f67481a
            android.view.View r1 = (android.view.View) r1
        L10:
            return r1
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
            r0 = this;
            p2.b r0 = r0.f67476d
            int r0 = r0.getAlphabeticModifiers()
            return r0
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
            r0 = this;
            p2.b r0 = r0.f67476d
            char r0 = r0.getAlphabeticShortcut()
            return r0
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getContentDescription() {
            r0 = this;
            p2.b r0 = r0.f67476d
            java.lang.CharSequence r0 = r0.getContentDescription()
            return r0
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
            r0 = this;
            p2.b r0 = r0.f67476d
            int r0 = r0.getGroupId()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.graphics.drawable.Drawable getIcon() {
            r0 = this;
            p2.b r0 = r0.f67476d
            android.graphics.drawable.Drawable r0 = r0.getIcon()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.content.res.ColorStateList getIconTintList() {
            r0 = this;
            p2.b r0 = r0.f67476d
            android.content.res.ColorStateList r0 = r0.getIconTintList()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.graphics.PorterDuff.Mode getIconTintMode() {
            r0 = this;
            p2.b r0 = r0.f67476d
            android.graphics.PorterDuff$Mode r0 = r0.getIconTintMode()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.content.Intent getIntent() {
            r0 = this;
            p2.b r0 = r0.f67476d
            android.content.Intent r0 = r0.getIntent()
            return r0
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
            r0 = this;
            p2.b r0 = r0.f67476d
            int r0 = r0.getItemId()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
            r0 = this;
            p2.b r0 = r0.f67476d
            android.view.ContextMenu$ContextMenuInfo r0 = r0.getMenuInfo()
            return r0
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
            r0 = this;
            p2.b r0 = r0.f67476d
            int r0 = r0.getNumericModifiers()
            return r0
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
            r0 = this;
            p2.b r0 = r0.f67476d
            char r0 = r0.getNumericShortcut()
            return r0
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
            r0 = this;
            p2.b r0 = r0.f67476d
            int r0 = r0.getOrder()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.SubMenu getSubMenu() {
            r1 = this;
            p2.b r0 = r1.f67476d
            android.view.SubMenu r0 = r0.getSubMenu()
            android.view.SubMenu r1 = r1.n(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getTitle() {
            r0 = this;
            p2.b r0 = r0.f67476d
            java.lang.CharSequence r0 = r0.getTitle()
            return r0
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getTitleCondensed() {
            r0 = this;
            p2.b r0 = r0.f67476d
            java.lang.CharSequence r0 = r0.getTitleCondensed()
            return r0
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getTooltipText() {
            r0 = this;
            p2.b r0 = r0.f67476d
            java.lang.CharSequence r0 = r0.getTooltipText()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.hasSubMenu()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.isActionViewExpanded()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.isCheckable()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.isChecked()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.isEnabled()
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
            r0 = this;
            p2.b r0 = r0.f67476d
            boolean r0 = r0.isVisible()
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionProvider(android.view.ActionProvider r3) {
            r2 = this;
            p.c$a r0 = new p.c$a
            java.lang.Object r1 = r2.f67473a
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r2, r1, r3)
            if (r3 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            p2.b r3 = r2.f67476d
            r3.h(r0)
            return r2
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionView(int r3) {
            r2 = this;
            p2.b r0 = r2.f67476d
            r0.setActionView(r3)
            android.view.View r3 = r0.getActionView()
            boolean r1 = r3 instanceof android.view.CollapsibleActionView
            if (r1 == 0) goto L15
            p.c$b r1 = new p.c$b
            r1.<init>(r3)
            r0.setActionView(r1)
        L15:
            return r2
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionView(android.view.View r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.view.CollapsibleActionView
            if (r0 == 0) goto La
            p.c$b r0 = new p.c$b
            r0.<init>(r2)
            r2 = r0
        La:
            p2.b r0 = r1.f67476d
            r0.setActionView(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setAlphabeticShortcut(char r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setAlphabeticShortcut(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setAlphabeticShortcut(char r2, int r3) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setAlphabeticShortcut(r2, r3)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setCheckable(boolean r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setCheckable(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setChecked(boolean r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setChecked(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setContentDescription(java.lang.CharSequence r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setContentDescription(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setEnabled(boolean r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setEnabled(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIcon(int r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setIcon(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setIcon(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIconTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setIconTintList(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setIconTintMode(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIntent(android.content.Intent r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setIntent(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setNumericShortcut(char r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setNumericShortcut(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setNumericShortcut(char r2, int r3) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setNumericShortcut(r2, r3)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener r2) {
            r1 = this;
            if (r2 == 0) goto L8
            p.c$c r0 = new p.c$c
            r0.<init>(r1, r2)
            goto L9
        L8:
            r0 = 0
        L9:
            p2.b r2 = r1.f67476d
            r2.setOnActionExpandListener(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener r2) {
            r1 = this;
            if (r2 == 0) goto L8
            p.c$d r0 = new p.c$d
            r0.<init>(r1, r2)
            goto L9
        L8:
            r0 = 0
        L9:
            p2.b r2 = r1.f67476d
            r2.setOnMenuItemClickListener(r0)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShortcut(char r2, char r3) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setShortcut(r2, r3)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShortcut(char r2, char r3, int r4, int r5) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setShortcut(r2, r3, r4, r5)
            return r1
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int r1) {
            r0 = this;
            p2.b r0 = r0.f67476d
            r0.setShowAsAction(r1)
            return
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShowAsActionFlags(int r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setShowAsActionFlags(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitle(int r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setTitle(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitle(java.lang.CharSequence r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setTitle(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitleCondensed(java.lang.CharSequence r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setTitleCondensed(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTooltipText(java.lang.CharSequence r2) {
            r1 = this;
            p2.b r0 = r1.f67476d
            r0.setTooltipText(r2)
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setVisible(boolean r1) {
            r0 = this;
            p2.b r0 = r0.f67476d
            android.view.MenuItem r0 = r0.setVisible(r1)
            return r0
    }
}
