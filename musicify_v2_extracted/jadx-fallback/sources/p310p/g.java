package p310p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p310p.e implements android.view.SubMenu {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p313p2.c f67488e;

    public g(android.content.Context r1, p313p2.c r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f67488e = r2
            return
    }

    @Override // android.view.SubMenu
    public final void clearHeader() {
            r0 = this;
            p2.c r0 = r0.f67488e
            r0.clearHeader()
            return
    }

    @Override // android.view.SubMenu
    public final android.view.MenuItem getItem() {
            r1 = this;
            p2.c r0 = r1.f67488e
            android.view.MenuItem r0 = r0.getItem()
            android.view.MenuItem r1 = r1.m(r0)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setHeaderIcon(int r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setHeaderIcon(r2)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setHeaderIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setHeaderIcon(r2)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setHeaderTitle(int r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setHeaderTitle(r2)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setHeaderTitle(java.lang.CharSequence r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setHeaderTitle(r2)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setHeaderView(android.view.View r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setHeaderView(r2)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setIcon(int r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setIcon(r2)
            return r1
    }

    @Override // android.view.SubMenu
    public final android.view.SubMenu setIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            p2.c r0 = r1.f67488e
            r0.setIcon(r2)
            return r1
    }
}
