package p806p;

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
import p809p2.InterfaceMenuItemC21507b;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: p.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21288a implements InterfaceMenuItemC21507b {

    /* JADX INFO: renamed from: a */
    public CharSequence f69137a;

    /* JADX INFO: renamed from: b */
    public CharSequence f69138b;

    /* JADX INFO: renamed from: c */
    public Intent f69139c;

    /* JADX INFO: renamed from: d */
    public char f69140d;

    /* JADX INFO: renamed from: e */
    public int f69141e;

    /* JADX INFO: renamed from: f */
    public char f69142f;

    /* JADX INFO: renamed from: g */
    public int f69143g;

    /* JADX INFO: renamed from: h */
    public Drawable f69144h;

    /* JADX INFO: renamed from: i */
    public Context f69145i;

    /* JADX INFO: renamed from: j */
    public CharSequence f69146j;

    /* JADX INFO: renamed from: k */
    public CharSequence f69147k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f69148l;

    /* JADX INFO: renamed from: m */
    public PorterDuff.Mode f69149m;

    /* JADX INFO: renamed from: n */
    public boolean f69150n;

    /* JADX INFO: renamed from: o */
    public boolean f69151o;

    /* JADX INFO: renamed from: p */
    public int f69152p;

    /* JADX INFO: renamed from: a */
    public final void m28047a() {
        Drawable drawable = this.f69144h;
        if (drawable != null) {
            if (this.f69150n || this.f69151o) {
                this.f69144h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f69144h = drawableMutate;
                if (this.f69150n) {
                    drawableMutate.setTintList(this.f69148l);
                }
                if (this.f69151o) {
                    this.f69144h.setTintMode(this.f69149m);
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

    @Override // p809p2.InterfaceMenuItemC21507b
    /* JADX INFO: renamed from: f */
    public final AbstractC24880b mo11267f() {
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

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f69143g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f69142f;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f69146j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f69144h;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f69148l;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f69149m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f69139c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f69141e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f69140d;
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
        return this.f69137a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f69138b;
        return charSequence != null ? charSequence : this.f69137a;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f69147k;
    }

    @Override // p809p2.InterfaceMenuItemC21507b
    /* JADX INFO: renamed from: h */
    public final InterfaceMenuItemC21507b mo11268h(AbstractC24880b abstractC24880b) {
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
        return (this.f69152p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f69152p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f69152p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f69152p & 8) == 0;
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
        this.f69142f = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f69152p = (z10 ? 1 : 0) | (this.f69152p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f69152p = (z10 ? 2 : 0) | (this.f69152p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f69146j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f69152p = (z10 ? 16 : 0) | (this.f69152p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f69144h = drawable;
        m28047a();
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f69148l = colorStateList;
        this.f69150n = true;
        m28047a();
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f69149m = mode;
        this.f69151o = true;
        m28047a();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f69139c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        this.f69140d = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f69140d = c10;
        this.f69142f = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f69137a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f69138b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f69147k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f69152p = (this.f69152p & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f69142f = Character.toLowerCase(c10);
        this.f69143g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final InterfaceMenuItemC21507b setContentDescription(CharSequence charSequence) {
        this.f69146j = charSequence;
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i10) {
        this.f69140d = c10;
        this.f69141e = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f69137a = this.f69145i.getResources().getString(i10);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final InterfaceMenuItemC21507b setTooltipText(CharSequence charSequence) {
        this.f69147k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f69144h = this.f69145i.getDrawable(i10);
        m28047a();
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f69140d = c10;
        this.f69141e = KeyEvent.normalizeMetaState(i10);
        this.f69142f = Character.toLowerCase(c11);
        this.f69143g = KeyEvent.normalizeMetaState(i11);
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
