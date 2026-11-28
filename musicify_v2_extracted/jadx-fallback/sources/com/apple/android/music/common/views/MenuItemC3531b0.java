package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemC3531b0 implements android.view.MenuItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.CharSequence f42554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.drawable.Drawable f42560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.content.Intent f42561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.View f42562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.view.MenuItem.OnActionExpandListener f42563k;

    public MenuItemC3531b0(int r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f42555c = r0
            r1.f42558f = r0
            r1.f42553a = r2
            return
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
            r2 = this;
            android.view.View r0 = r2.f42562j
            r1 = 0
            if (r0 == 0) goto L10
            android.view.MenuItem$OnActionExpandListener r0 = r2.f42563k
            if (r0 == 0) goto Lc
            r0.onMenuItemActionCollapse(r2)
        Lc:
            r2.f42559g = r1
            r2 = 1
            return r2
        L10:
            return r1
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
            r1 = this;
            android.view.View r0 = r1.f42562j
            if (r0 == 0) goto Lf
            android.view.MenuItem$OnActionExpandListener r0 = r1.f42563k
            if (r0 == 0) goto Lb
            r0.onMenuItemActionExpand(r1)
        Lb:
            r0 = 1
            r1.f42559g = r0
            return r0
        Lf:
            r1 = 0
            return r1
    }

    @Override // android.view.MenuItem
    public final android.view.ActionProvider getActionProvider() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.View getActionView() {
            r0 = this;
            android.view.View r0 = r0.f42562j
            return r0
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
            r0 = this;
            r0 = 48
            return r0
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final android.graphics.drawable.Drawable getIcon() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f42560h
            return r0
    }

    @Override // android.view.MenuItem
    public final android.content.Intent getIntent() {
            r0 = this;
            android.content.Intent r0 = r0.f42561i
            return r0
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
            r0 = this;
            int r0 = r0.f42553a
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
            r0 = this;
            r0 = 48
            return r0
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.SubMenu getSubMenu() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getTitle() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f42554b
            return r0
    }

    @Override // android.view.MenuItem
    public final java.lang.CharSequence getTitleCondensed() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
            r0 = this;
            boolean r0 = r0.f42559g
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
            r0 = this;
            boolean r0 = r0.f42557e
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
            r0 = this;
            boolean r0 = r0.f42556d
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.f42555c
            return r0
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
            r0 = this;
            boolean r0 = r0.f42558f
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionProvider(android.view.ActionProvider r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionView(int r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setActionView(android.view.View r1) {
            r0 = this;
            r0.f42562j = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setAlphabeticShortcut(char r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setCheckable(boolean r1) {
            r0 = this;
            r0.f42557e = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setChecked(boolean r1) {
            r0 = this;
            r0.f42556d = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setEnabled(boolean r1) {
            r0 = this;
            r0.f42555c = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIcon(int r1) {
            r0 = this;
            r1 = 0
            r0.f42560h = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIcon(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f42560h = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setIntent(android.content.Intent r1) {
            r0 = this;
            r0.f42561i = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setNumericShortcut(char r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener r1) {
            r0 = this;
            r0.f42563k = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShortcut(char r1, char r2) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int r1) {
            r0 = this;
            return
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setShowAsActionFlags(int r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitle(int r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitle(java.lang.CharSequence r1) {
            r0 = this;
            r0.f42554b = r1
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setTitleCondensed(java.lang.CharSequence r1) {
            r0 = this;
            return r0
    }

    @Override // android.view.MenuItem
    public final android.view.MenuItem setVisible(boolean r1) {
            r0 = this;
            r0.f42558f = r1
            return r0
    }
}
