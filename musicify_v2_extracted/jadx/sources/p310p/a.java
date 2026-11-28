package p310p;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p313p2.b;
import p468x2.AbstractC6758b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f67458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f67459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f67460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f67461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f67463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f67464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f67465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f67466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f67467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f67468k;
    public ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f67469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f67470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f67471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f67472p;

    public final void a() {
        Drawable drawable = this.f67465h;
        if (drawable != null) {
            if (this.f67470n || this.f67471o) {
                this.f67465h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f67465h = drawableMutate;
                if (this.f67470n) {
                    drawableMutate.setTintList(this.l);
                }
                if (this.f67471o) {
                    this.f67465h.setTintMode(this.f67469m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // p313p2.b
    public final AbstractC6758b f() {
        return null;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f67464g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f67463f;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f67467j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f67465h;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.l;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f67469m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f67460c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f67462e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f67461d;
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
        return this.f67458a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f67459b;
        return charSequence != null ? charSequence : this.f67458a;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f67468k;
    }

    @Override // p313p2.b
    public final b h(AbstractC6758b abstractC6758b) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f67472p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f67472p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f67472p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f67472p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        this.f67463f = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f67472p = (z10 ? 1 : 0) | (this.f67472p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f67472p = (z10 ? 2 : 0) | (this.f67472p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f67467j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f67472p = (z10 ? 16 : 0) | (this.f67472p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f67465h = drawable;
        a();
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.l = colorStateList;
        this.f67470n = true;
        a();
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f67469m = mode;
        this.f67471o = true;
        a();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f67460c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        this.f67461d = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f67461d = c10;
        this.f67463f = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f67458a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f67459b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f67468k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f67472p = (this.f67472p & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f67463f = Character.toLowerCase(c10);
        this.f67464g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final b setContentDescription(CharSequence charSequence) {
        this.f67467j = charSequence;
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i10) {
        this.f67461d = c10;
        this.f67462e = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f67458a = this.f67466i.getResources().getString(i10);
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final b setTooltipText(CharSequence charSequence) {
        this.f67468k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f67465h = this.f67466i.getDrawable(i10);
        a();
        return this;
    }

    @Override // p313p2.b, android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f67461d = c10;
        this.f67462e = KeyEvent.normalizeMetaState(i10);
        this.f67463f = Character.toLowerCase(c11);
        this.f67464g = KeyEvent.normalizeMetaState(i11);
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
}
