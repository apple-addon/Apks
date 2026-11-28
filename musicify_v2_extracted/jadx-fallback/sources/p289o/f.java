package p289o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends android.view.ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f66257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p289o.b f66258b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements o.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ActionMode.Callback f66259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.Context f66260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList<p289o.f> f66261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final F.b0<android.view.Menu, android.view.Menu> f66262d;

        public a(android.content.Context r1, android.view.ActionMode.Callback r2) {
                r0 = this;
                r0.<init>()
                r0.f66260b = r1
                r0.f66259a = r2
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f66261c = r1
                F.b0 r1 = new F.b0
                r1.<init>()
                r0.f66262d = r1
                return
        }

        @Override // o.b.a
        public final boolean G(p289o.b r4, androidx.appcompat.view.menu.f r5) {
                r3 = this;
                o.f r4 = r3.a(r4)
                F.b0<android.view.Menu, android.view.Menu> r0 = r3.f66262d
                java.lang.Object r1 = r0.get(r5)
                android.view.Menu r1 = (android.view.Menu) r1
                if (r1 != 0) goto L18
                p.e r1 = new p.e
                android.content.Context r2 = r3.f66260b
                r1.<init>(r2, r5)
                r0.put(r5, r1)
            L18:
                android.view.ActionMode$Callback r3 = r3.f66259a
                boolean r3 = r3.onCreateActionMode(r4, r1)
                return r3
        }

        @Override // o.b.a
        public final void M(p289o.b r1) {
                r0 = this;
                o.f r1 = r0.a(r1)
                android.view.ActionMode$Callback r0 = r0.f66259a
                r0.onDestroyActionMode(r1)
                return
        }

        public final p289o.f a(p289o.b r6) {
                r5 = this;
                java.util.ArrayList<o.f> r0 = r5.f66261c
                int r1 = r0.size()
                r2 = 0
            L7:
                if (r2 >= r1) goto L19
                java.lang.Object r3 = r0.get(r2)
                o.f r3 = (p289o.f) r3
                if (r3 == 0) goto L16
                o.b r4 = r3.f66258b
                if (r4 != r6) goto L16
                return r3
            L16:
                int r2 = r2 + 1
                goto L7
            L19:
                o.f r1 = new o.f
                android.content.Context r5 = r5.f66260b
                r1.<init>(r5, r6)
                r0.add(r1)
                return r1
        }

        @Override // o.b.a
        public final boolean x(p289o.b r4, androidx.appcompat.view.menu.f r5) {
                r3 = this;
                o.f r4 = r3.a(r4)
                F.b0<android.view.Menu, android.view.Menu> r0 = r3.f66262d
                java.lang.Object r1 = r0.get(r5)
                android.view.Menu r1 = (android.view.Menu) r1
                if (r1 != 0) goto L18
                p.e r1 = new p.e
                android.content.Context r2 = r3.f66260b
                r1.<init>(r2, r5)
                r0.put(r5, r1)
            L18:
                android.view.ActionMode$Callback r3 = r3.f66259a
                boolean r3 = r3.onPrepareActionMode(r4, r1)
                return r3
        }

        @Override // o.b.a
        public final boolean z0(p289o.b r3, android.view.MenuItem r4) {
                r2 = this;
                o.f r3 = r2.a(r3)
                p.c r0 = new p.c
                android.content.Context r1 = r2.f66260b
                p2.b r4 = (p313p2.b) r4
                r0.<init>(r1, r4)
                android.view.ActionMode$Callback r2 = r2.f66259a
                boolean r2 = r2.onActionItemClicked(r3, r0)
                return r2
        }
    }

    public f(android.content.Context r1, p289o.b r2) {
            r0 = this;
            r0.<init>()
            r0.f66257a = r1
            r0.f66258b = r2
            return
    }

    @Override // android.view.ActionMode
    public final void finish() {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.c()
            return
    }

    @Override // android.view.ActionMode
    public final android.view.View getCustomView() {
            r0 = this;
            o.b r0 = r0.f66258b
            android.view.View r0 = r0.d()
            return r0
    }

    @Override // android.view.ActionMode
    public final android.view.Menu getMenu() {
            r2 = this;
            p.e r0 = new p.e
            o.b r1 = r2.f66258b
            androidx.appcompat.view.menu.f r1 = r1.e()
            android.content.Context r2 = r2.f66257a
            r0.<init>(r2, r1)
            return r0
    }

    @Override // android.view.ActionMode
    public final android.view.MenuInflater getMenuInflater() {
            r0 = this;
            o.b r0 = r0.f66258b
            android.view.MenuInflater r0 = r0.f()
            return r0
    }

    @Override // android.view.ActionMode
    public final java.lang.CharSequence getSubtitle() {
            r0 = this;
            o.b r0 = r0.f66258b
            java.lang.CharSequence r0 = r0.g()
            return r0
    }

    @Override // android.view.ActionMode
    public final java.lang.Object getTag() {
            r0 = this;
            o.b r0 = r0.f66258b
            java.lang.Object r0 = r0.f66243a
            return r0
    }

    @Override // android.view.ActionMode
    public final java.lang.CharSequence getTitle() {
            r0 = this;
            o.b r0 = r0.f66258b
            java.lang.CharSequence r0 = r0.h()
            return r0
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
            r0 = this;
            o.b r0 = r0.f66258b
            boolean r0 = r0.f66244b
            return r0
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.i()
            return
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
            r0 = this;
            o.b r0 = r0.f66258b
            boolean r0 = r0.j()
            return r0
    }

    @Override // android.view.ActionMode
    public final void setCustomView(android.view.View r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.k(r1)
            return
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.l(r1)
            return
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(java.lang.CharSequence r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.m(r1)
            return
    }

    @Override // android.view.ActionMode
    public final void setTag(java.lang.Object r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.f66243a = r1
            return
    }

    @Override // android.view.ActionMode
    public final void setTitle(int r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.n(r1)
            return
    }

    @Override // android.view.ActionMode
    public final void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.o(r1)
            return
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean r1) {
            r0 = this;
            o.b r0 = r0.f66258b
            r0.p(r1)
            return
    }
}
