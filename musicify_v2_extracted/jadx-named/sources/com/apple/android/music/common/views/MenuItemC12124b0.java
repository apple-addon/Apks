package com.apple.android.music.common.views;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.common.views.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemC12124b0 implements MenuItem {

    /* JADX INFO: renamed from: a */
    public final int f43759a;

    /* JADX INFO: renamed from: b */
    public CharSequence f43760b;

    /* JADX INFO: renamed from: d */
    public boolean f43762d;

    /* JADX INFO: renamed from: e */
    public boolean f43763e;

    /* JADX INFO: renamed from: g */
    public boolean f43765g;

    /* JADX INFO: renamed from: h */
    public Drawable f43766h;

    /* JADX INFO: renamed from: i */
    public Intent f43767i;

    /* JADX INFO: renamed from: j */
    public View f43768j;

    /* JADX INFO: renamed from: k */
    public MenuItem.OnActionExpandListener f43769k;

    /* JADX INFO: renamed from: c */
    public boolean f43761c = true;

    /* JADX INFO: renamed from: f */
    public boolean f43764f = true;

    public MenuItemC12124b0(int i10) {
        this.f43759a = i10;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if (this.f43768j == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f43769k;
        if (onActionExpandListener != null) {
            onActionExpandListener.onMenuItemActionCollapse(this);
        }
        this.f43765g = false;
        return true;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (this.f43768j == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f43769k;
        if (onActionExpandListener != null) {
            onActionExpandListener.onMenuItemActionExpand(this);
        }
        this.f43765g = true;
        return true;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return this.f43768j;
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
        return this.f43766h;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f43767i;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f43759a;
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
        return this.f43760b;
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
        return this.f43765g;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return this.f43763e;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return this.f43762d;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return this.f43761c;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return this.f43764f;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f43763e = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f43762d = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f43761c = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f43766h = drawable;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f43767i = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f43769k = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f43764f = z10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        this.f43768j = view;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f43766h = null;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f43760b = charSequence;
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
