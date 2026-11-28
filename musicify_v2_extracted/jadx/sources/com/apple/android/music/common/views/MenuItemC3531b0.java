package com.apple.android.music.common.views;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.common.views.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemC3531b0 implements MenuItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f42554b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42557e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f42560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Intent f42561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f42562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f42563k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42555c = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42558f = true;

    public MenuItemC3531b0(int i10) {
        this.f42553a = i10;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if (this.f42562j == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f42563k;
        if (onActionExpandListener != null) {
            onActionExpandListener.onMenuItemActionCollapse(this);
        }
        this.f42559g = false;
        return true;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (this.f42562j == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f42563k;
        if (onActionExpandListener != null) {
            onActionExpandListener.onMenuItemActionExpand(this);
        }
        this.f42559g = true;
        return true;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return this.f42562j;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return '0';
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f42560h;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f42561i;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f42553a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return '0';
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f42554b;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        return null;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f42559g;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return this.f42557e;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return this.f42556d;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return this.f42555c;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return this.f42558f;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f42557e = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f42556d = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f42555c = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f42560h = drawable;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f42561i = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f42563k = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f42558f = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        this.f42562j = view;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f42560h = null;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f42554b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        return this;
    }
}
