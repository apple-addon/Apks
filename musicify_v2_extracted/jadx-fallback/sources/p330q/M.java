package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends p330q.K implements p330q.L {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public androidx.appcompat.view.menu.b.c f68734c0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.widget.PopupWindow r0, android.transition.Transition r1) {
                r0.setEnterTransition(r1)
                return
        }

        public static void b(android.widget.PopupWindow r0, android.transition.Transition r1) {
                r0.setExitTransition(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(android.widget.PopupWindow r0, boolean r1) {
                r0.setTouchModal(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends p330q.G {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final int f68735H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public p330q.L f68736L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f68737M;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f68738y;

        public c(android.content.Context r3, boolean r4) {
                r2 = this;
                r2.<init>(r3, r4)
                android.content.res.Resources r3 = r3.getResources()
                android.content.res.Configuration r3 = r3.getConfiguration()
                r4 = 1
                int r3 = r3.getLayoutDirection()
                r0 = 22
                r1 = 21
                if (r4 != r3) goto L1b
                r2.f68738y = r1
                r2.f68735H = r0
                return
            L1b:
                r2.f68738y = r0
                r2.f68735H = r1
                return
        }

        @Override // p330q.G, android.view.View
        public final boolean onHoverEvent(android.view.MotionEvent r5) {
                r4 = this;
                q.L r0 = r4.f68736L
                if (r0 == 0) goto L5a
                android.widget.ListAdapter r0 = r4.getAdapter()
                boolean r1 = r0 instanceof android.widget.HeaderViewListAdapter
                if (r1 == 0) goto L19
                android.widget.HeaderViewListAdapter r0 = (android.widget.HeaderViewListAdapter) r0
                int r1 = r0.getHeadersCount()
                android.widget.ListAdapter r0 = r0.getWrappedAdapter()
                androidx.appcompat.view.menu.e r0 = (androidx.appcompat.view.menu.e) r0
                goto L1c
            L19:
                androidx.appcompat.view.menu.e r0 = (androidx.appcompat.view.menu.e) r0
                r1 = 0
            L1c:
                int r2 = r5.getAction()
                r3 = 10
                if (r2 == r3) goto L43
                float r2 = r5.getX()
                int r2 = (int) r2
                float r3 = r5.getY()
                int r3 = (int) r3
                int r2 = r4.pointToPosition(r2, r3)
                r3 = -1
                if (r2 == r3) goto L43
                int r2 = r2 - r1
                if (r2 < 0) goto L43
                int r1 = r0.getCount()
                if (r2 >= r1) goto L43
                androidx.appcompat.view.menu.h r1 = r0.c(r2)
                goto L44
            L43:
                r1 = 0
            L44:
                androidx.appcompat.view.menu.h r2 = r4.f68737M
                if (r2 == r1) goto L5a
                androidx.appcompat.view.menu.f r0 = r0.f29422a
                if (r2 == 0) goto L51
                q.L r3 = r4.f68736L
                r3.m(r0, r2)
            L51:
                r4.f68737M = r1
                if (r1 == 0) goto L5a
                q.L r2 = r4.f68736L
                r2.d(r0, r1)
            L5a:
                boolean r4 = super.onHoverEvent(r5)
                return r4
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int r5, android.view.KeyEvent r6) {
                r4 = this;
                android.view.View r0 = r4.getSelectedView()
                androidx.appcompat.view.menu.ListMenuItemView r0 = (androidx.appcompat.view.menu.ListMenuItemView) r0
                r1 = 1
                if (r0 == 0) goto L29
                int r2 = r4.f68738y
                if (r5 != r2) goto L29
                boolean r5 = r0.isEnabled()
                if (r5 == 0) goto L28
                androidx.appcompat.view.menu.h r5 = r0.getItemData()
                boolean r5 = r5.hasSubMenu()
                if (r5 == 0) goto L28
                int r5 = r4.getSelectedItemPosition()
                long r2 = r4.getSelectedItemId()
                r4.performItemClick(r0, r5, r2)
            L28:
                return r1
            L29:
                if (r0 == 0) goto L4d
                int r0 = r4.f68735H
                if (r5 != r0) goto L4d
                r5 = -1
                r4.setSelection(r5)
                android.widget.ListAdapter r4 = r4.getAdapter()
                boolean r5 = r4 instanceof android.widget.HeaderViewListAdapter
                if (r5 == 0) goto L44
                android.widget.HeaderViewListAdapter r4 = (android.widget.HeaderViewListAdapter) r4
                android.widget.ListAdapter r4 = r4.getWrappedAdapter()
                androidx.appcompat.view.menu.e r4 = (androidx.appcompat.view.menu.e) r4
                goto L46
            L44:
                androidx.appcompat.view.menu.e r4 = (androidx.appcompat.view.menu.e) r4
            L46:
                androidx.appcompat.view.menu.f r4 = r4.f29422a
                r5 = 0
                r4.c(r5)
                return r1
            L4d:
                boolean r4 = super.onKeyDown(r5, r6)
                return r4
        }

        public void setHoverListener(p330q.L r1) {
                r0 = this;
                r0.f68736L = r1
                return
        }

        @Override // p330q.G, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(android.graphics.drawable.Drawable r1) {
                r0 = this;
                super.setSelector(r1)
                return
        }
    }

    @Override // p330q.L
    public final void d(androidx.appcompat.view.menu.f r1, androidx.appcompat.view.menu.h r2) {
            r0 = this;
            androidx.appcompat.view.menu.b$c r0 = r0.f68734c0
            if (r0 == 0) goto L7
            r0.d(r1, r2)
        L7:
            return
    }

    @Override // p330q.L
    public final void m(androidx.appcompat.view.menu.f r1, androidx.appcompat.view.menu.h r2) {
            r0 = this;
            androidx.appcompat.view.menu.b$c r0 = r0.f68734c0
            if (r0 == 0) goto L7
            r0.m(r1, r2)
        L7:
            return
    }

    @Override // p330q.K
    public final p330q.G q(android.content.Context r2, boolean r3) {
            r1 = this;
            q.M$c r0 = new q.M$c
            r0.<init>(r2, r3)
            r0.setHoverListener(r1)
            return r0
    }
}
