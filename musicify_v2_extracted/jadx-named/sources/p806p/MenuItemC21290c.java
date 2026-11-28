package p806p;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import java.lang.reflect.Method;
import p784o.InterfaceC20924c;
import p809p2.InterfaceMenuItemC21507b;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: p.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemC21290c extends AbstractC21289b implements MenuItem {

    /* JADX INFO: renamed from: d */
    public final InterfaceMenuItemC21507b f69156d;

    /* JADX INFO: renamed from: e */
    public Method f69157e;

    /* JADX INFO: renamed from: p.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC24880b implements ActionProvider.VisibilityListener {

        /* JADX INFO: renamed from: a */
        public AbstractC24880b.b f69158a;

        /* JADX INFO: renamed from: b */
        public final ActionProvider f69159b;

        public a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f69159b = actionProvider;
        }

        @Override // p943x2.AbstractC24880b
        public final boolean hasSubMenu() {
            return this.f69159b.hasSubMenu();
        }

        @Override // p943x2.AbstractC24880b
        public final boolean isVisible() {
            return this.f69159b.isVisible();
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public final void onActionProviderVisibilityChanged(boolean z10) {
            AbstractC24880b.b bVar = this.f69158a;
            if (bVar != null) {
                C8606f c8606f = C8608h.this.f29895n;
                c8606f.f29859h = true;
                c8606f.mo11248p(true);
            }
        }

        @Override // p943x2.AbstractC24880b
        public final View onCreateActionView(MenuItem menuItem) {
            return this.f69159b.onCreateActionView(menuItem);
        }

        @Override // p943x2.AbstractC24880b
        public final boolean onPerformDefaultAction() {
            return this.f69159b.onPerformDefaultAction();
        }

        @Override // p943x2.AbstractC24880b
        public final void onPrepareSubMenu(SubMenu subMenu) {
            this.f69159b.onPrepareSubMenu(MenuItemC21290c.this.m28052n(subMenu));
        }

        @Override // p943x2.AbstractC24880b
        public final boolean overridesItemVisibility() {
            return this.f69159b.overridesItemVisibility();
        }

        @Override // p943x2.AbstractC24880b
        public final void refreshVisibility() {
            this.f69159b.refreshVisibility();
        }

        @Override // p943x2.AbstractC24880b
        public final void setVisibilityListener(AbstractC24880b.b bVar) {
            this.f69158a = bVar;
            this.f69159b.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // p943x2.AbstractC24880b
        public final View onCreateActionView() {
            return this.f69159b.onCreateActionView();
        }
    }

    /* JADX INFO: renamed from: p.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends FrameLayout implements InterfaceC20924c {

        /* JADX INFO: renamed from: a */
        public final CollapsibleActionView f69161a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(View view) {
            super(view.getContext());
            this.f69161a = (CollapsibleActionView) view;
            addView(view);
        }

        @Override // p784o.InterfaceC20924c
        /* JADX INFO: renamed from: b */
        public final void mo11300b() {
            this.f69161a.onActionViewExpanded();
        }

        @Override // p784o.InterfaceC20924c
        /* JADX INFO: renamed from: e */
        public final void mo11301e() {
            this.f69161a.onActionViewCollapsed();
        }
    }

    /* JADX INFO: renamed from: p.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a */
        public final MenuItem.OnActionExpandListener f69162a;

        public c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f69162a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f69162a.onMenuItemActionCollapse(MenuItemC21290c.this.m28051m(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public final boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f69162a.onMenuItemActionExpand(MenuItemC21290c.this.m28051m(menuItem));
        }
    }

    /* JADX INFO: renamed from: p.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a */
        public final MenuItem.OnMenuItemClickListener f69164a;

        public d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f69164a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            return this.f69164a.onMenuItemClick(MenuItemC21290c.this.m28051m(menuItem));
        }
    }

    public MenuItemC21290c(Context context, InterfaceMenuItemC21507b interfaceMenuItemC21507b) {
        super(context);
        if (interfaceMenuItemC21507b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f69156d = interfaceMenuItemC21507b;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return this.f69156d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return this.f69156d.expandActionView();
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        AbstractC24880b abstractC24880bMo11267f = this.f69156d.mo11267f();
        if (abstractC24880bMo11267f instanceof a) {
            return ((a) abstractC24880bMo11267f).f69159b;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View actionView = this.f69156d.getActionView();
        return actionView instanceof b ? (View) ((b) actionView).f69161a : actionView;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f69156d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f69156d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f69156d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f69156d.getGroupId();
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f69156d.getIcon();
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f69156d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f69156d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f69156d.getIntent();
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f69156d.getItemId();
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f69156d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f69156d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f69156d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f69156d.getOrder();
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return m28052n(this.f69156d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f69156d.getTitle();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        return this.f69156d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f69156d.getTooltipText();
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f69156d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f69156d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return this.f69156d.isCheckable();
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return this.f69156d.isChecked();
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return this.f69156d.isEnabled();
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return this.f69156d.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a((Context) this.f69153a, actionProvider);
        if (actionProvider == null) {
            aVar = null;
        }
        this.f69156d.mo11268h(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f69156d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        this.f69156d.setAlphabeticShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f69156d.setCheckable(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f69156d.setChecked(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f69156d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f69156d.setEnabled(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f69156d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f69156d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f69156d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f69156d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        this.f69156d.setNumericShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f69156d.setOnActionExpandListener(onActionExpandListener != null ? new c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f69156d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f69156d.setShortcut(c10, c11);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        this.f69156d.setShowAsAction(i10);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        this.f69156d.setShowAsActionFlags(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f69156d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f69156d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f69156d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        return this.f69156d.setVisible(z10);
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f69156d.setAlphabeticShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f69156d.setIcon(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i10) {
        this.f69156d.setNumericShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f69156d.setShortcut(c10, c11, i10, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f69156d.setTitle(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        InterfaceMenuItemC21507b interfaceMenuItemC21507b = this.f69156d;
        interfaceMenuItemC21507b.setActionView(i10);
        View actionView = interfaceMenuItemC21507b.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            interfaceMenuItemC21507b.setActionView(new b(actionView));
        }
        return this;
    }
}
