package p289o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p289o.b implements androidx.appcompat.view.menu.f.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.content.Context f66251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.appcompat.widget.ActionBarContextView f66252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k.h.d f66253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f66254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f66256h;

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f r1, android.view.MenuItem r2) {
            r0 = this;
            k.h$d r1 = r0.f66253e
            o.b$a r1 = r1.f61622a
            boolean r0 = r1.z0(r0, r2)
            return r0
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f r1) {
            r0 = this;
            r0.i()
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            androidx.appcompat.widget.a r0 = r0.f68793d
            if (r0 == 0) goto Lc
            r0.n()
        Lc:
            return
    }

    @Override // p289o.b
    public final void c() {
            r1 = this;
            boolean r0 = r1.f66255g
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r1.f66255g = r0
            k.h$d r0 = r1.f66253e
            r0.M(r1)
            return
    }

    @Override // p289o.b
    public final android.view.View d() {
            r0 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r0.f66254f
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // p289o.b
    public final androidx.appcompat.view.menu.f e() {
            r0 = this;
            androidx.appcompat.view.menu.f r0 = r0.f66256h
            return r0
    }

    @Override // p289o.b
    public final android.view.MenuInflater f() {
            r1 = this;
            o.g r0 = new o.g
            androidx.appcompat.widget.ActionBarContextView r1 = r1.f66252d
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1)
            return r0
    }

    @Override // p289o.b
    public final java.lang.CharSequence g() {
            r0 = this;
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            java.lang.CharSequence r0 = r0.getSubtitle()
            return r0
    }

    @Override // p289o.b
    public final java.lang.CharSequence h() {
            r0 = this;
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            java.lang.CharSequence r0 = r0.getTitle()
            return r0
    }

    @Override // p289o.b
    public final void i() {
            r2 = this;
            androidx.appcompat.view.menu.f r0 = r2.f66256h
            k.h$d r1 = r2.f66253e
            r1.x(r2, r0)
            return
    }

    @Override // p289o.b
    public final boolean j() {
            r0 = this;
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            boolean r0 = r0.f29531U
            return r0
    }

    @Override // p289o.b
    public final void k(android.view.View r2) {
            r1 = this;
            androidx.appcompat.widget.ActionBarContextView r0 = r1.f66252d
            r0.setCustomView(r2)
            if (r2 == 0) goto Ld
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            goto Le
        Ld:
            r0 = 0
        Le:
            r1.f66254f = r0
            return
    }

    @Override // p289o.b
    public final void l(int r2) {
            r1 = this;
            android.content.Context r0 = r1.f66251c
            java.lang.String r2 = r0.getString(r2)
            r1.m(r2)
            return
    }

    @Override // p289o.b
    public final void m(java.lang.CharSequence r1) {
            r0 = this;
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            r0.setSubtitle(r1)
            return
    }

    @Override // p289o.b
    public final void n(int r2) {
            r1 = this;
            android.content.Context r0 = r1.f66251c
            java.lang.String r2 = r0.getString(r2)
            r1.o(r2)
            return
    }

    @Override // p289o.b
    public final void o(java.lang.CharSequence r1) {
            r0 = this;
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            r0.setTitle(r1)
            return
    }

    @Override // p289o.b
    public final void p(boolean r1) {
            r0 = this;
            r0.f66244b = r1
            androidx.appcompat.widget.ActionBarContextView r0 = r0.f66252d
            r0.setTitleOptional(r1)
            return
    }
}
