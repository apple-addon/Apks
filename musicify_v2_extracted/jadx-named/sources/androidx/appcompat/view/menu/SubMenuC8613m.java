package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p118F9.C1357c;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC8613m extends C8606f implements SubMenu {

    /* JADX INFO: renamed from: A */
    public final C8608h f29942A;

    /* JADX INFO: renamed from: z */
    public final C8606f f29943z;

    public SubMenuC8613m(Context context, C8606f c8606f, C8608h c8608h) {
        super(context);
        this.f29943z = c8606f;
        this.f29942A = c8608h;
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: d */
    public final boolean mo11236d(C8608h c8608h) {
        return this.f29943z.mo11236d(c8608h);
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: e */
    public final boolean mo11237e(C8606f c8606f, MenuItem menuItem) {
        return super.mo11237e(c8606f, menuItem) || this.f29943z.mo11237e(c8606f, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: f */
    public final boolean mo11238f(C8608h c8608h) {
        return this.f29943z.mo11238f(c8608h);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f29942A;
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: j */
    public final String mo11242j() {
        C8608h c8608h = this.f29942A;
        int i10 = c8608h != null ? c8608h.f29882a : 0;
        if (i10 == 0) {
            return null;
        }
        return C1357c.m2282a(i10, "android:menu:actionviewstates:");
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: k */
    public final C8606f mo11243k() {
        return this.f29943z.mo11243k();
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: m */
    public final boolean mo11245m() {
        return this.f29943z.mo11245m();
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: n */
    public final boolean mo11246n() {
        return this.f29943z.mo11246n();
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: o */
    public final boolean mo11247o() {
        return this.f29943z.mo11247o();
    }

    @Override // androidx.appcompat.view.menu.C8606f, android.view.Menu
    public final void setGroupDividerEnabled(boolean z10) {
        this.f29943z.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m11255w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m11255w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m11255w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f29942A.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C8606f, android.view.Menu
    public final void setQwertyMode(boolean z10) {
        this.f29943z.setQwertyMode(z10);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        m11255w(0, null, i10, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        m11255w(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i10) {
        this.f29942A.setIcon(i10);
        return this;
    }
}
