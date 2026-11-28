package p806p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p809p2.InterfaceSubMenuC21508c;

/* JADX INFO: renamed from: p.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC21294g extends MenuC21292e implements SubMenu {

    /* JADX INFO: renamed from: e */
    public final InterfaceSubMenuC21508c f69168e;

    public SubMenuC21294g(Context context, InterfaceSubMenuC21508c interfaceSubMenuC21508c) {
        super(context, interfaceSubMenuC21508c);
        this.f69168e = interfaceSubMenuC21508c;
    }

    @Override // android.view.SubMenu
    public final void clearHeader() {
        this.f69168e.clearHeader();
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return m28051m(this.f69168e.getItem());
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        this.f69168e.setHeaderIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        this.f69168e.setHeaderTitle(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        this.f69168e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i10) {
        this.f69168e.setIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        this.f69168e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f69168e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f69168e.setIcon(drawable);
        return this;
    }
}
