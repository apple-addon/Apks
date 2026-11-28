package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p310p.d implements android.view.View.OnKeyListener, android.widget.PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.view.View f29380H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.View f29381L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29382M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f29383Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f29384T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f29385U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f29386V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f29387W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f29388X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public androidx.appcompat.view.menu.j.a f29389Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public android.view.ViewTreeObserver f29390Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public androidx.appcompat.view.menu.i.a f29391a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f29392b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f29393b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.Handler f29397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f29398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList f29399h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.appcompat.view.menu.b.a f29400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.appcompat.view.menu.b.ViewOnAttachStateChangeListenerC0342b f29401k;
    public final androidx.appcompat.view.menu.b.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29402x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29403y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.b f29404a;

        public a(androidx.appcompat.view.menu.b r1) {
                r0 = this;
                r0.<init>()
                r0.f29404a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r2 = this;
                androidx.appcompat.view.menu.b r2 = r2.f29404a
                boolean r0 = r2.b()
                if (r0 == 0) goto L41
                java.util.ArrayList r0 = r2.f29399h
                int r1 = r0.size()
                if (r1 <= 0) goto L41
                r1 = 0
                java.lang.Object r1 = r0.get(r1)
                androidx.appcompat.view.menu.b$d r1 = (androidx.appcompat.view.menu.b.d) r1
                q.M r1 = r1.f29407a
                boolean r1 = r1.f68716a0
                if (r1 != 0) goto L41
                android.view.View r1 = r2.f29381L
                if (r1 == 0) goto L3e
                boolean r1 = r1.isShown()
                if (r1 != 0) goto L28
                goto L3e
            L28:
                java.util.Iterator r2 = r0.iterator()
            L2c:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L41
                java.lang.Object r0 = r2.next()
                androidx.appcompat.view.menu.b$d r0 = (androidx.appcompat.view.menu.b.d) r0
                q.M r0 = r0.f29407a
                r0.a()
                goto L2c
            L3e:
                r2.dismiss()
            L41:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnAttachStateChangeListenerC0342b implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.b f29405a;

        public ViewOnAttachStateChangeListenerC0342b(androidx.appcompat.view.menu.b r1) {
                r0 = this;
                r0.<init>()
                r0.f29405a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r1) {
                r0 = this;
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r3) {
                r2 = this;
                androidx.appcompat.view.menu.b r0 = r2.f29405a
                android.view.ViewTreeObserver r1 = r0.f29390Z
                if (r1 == 0) goto L19
                boolean r1 = r1.isAlive()
                if (r1 != 0) goto L12
                android.view.ViewTreeObserver r1 = r3.getViewTreeObserver()
                r0.f29390Z = r1
            L12:
                android.view.ViewTreeObserver r1 = r0.f29390Z
                androidx.appcompat.view.menu.b$a r0 = r0.f29400j
                r1.removeGlobalOnLayoutListener(r0)
            L19:
                r3.removeOnAttachStateChangeListener(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements p330q.L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.b f29406a;

        public c(androidx.appcompat.view.menu.b r1) {
                r0 = this;
                r0.<init>()
                r0.f29406a = r1
                return
        }

        @Override // p330q.L
        public final void d(androidx.appcompat.view.menu.f r8, androidx.appcompat.view.menu.h r9) {
                r7 = this;
                androidx.appcompat.view.menu.b r0 = r7.f29406a
                android.os.Handler r1 = r0.f29397f
                r2 = 0
                r1.removeCallbacksAndMessages(r2)
                java.util.ArrayList r1 = r0.f29399h
                int r3 = r1.size()
                r4 = 0
            Lf:
                r5 = -1
                if (r4 >= r3) goto L20
                java.lang.Object r6 = r1.get(r4)
                androidx.appcompat.view.menu.b$d r6 = (androidx.appcompat.view.menu.b.d) r6
                androidx.appcompat.view.menu.f r6 = r6.f29408b
                if (r8 != r6) goto L1d
                goto L21
            L1d:
                int r4 = r4 + 1
                goto Lf
            L20:
                r4 = r5
            L21:
                if (r4 != r5) goto L24
                return
            L24:
                int r4 = r4 + 1
                int r3 = r1.size()
                if (r4 >= r3) goto L33
                java.lang.Object r1 = r1.get(r4)
                r2 = r1
                androidx.appcompat.view.menu.b$d r2 = (androidx.appcompat.view.menu.b.d) r2
            L33:
                androidx.appcompat.view.menu.c r1 = new androidx.appcompat.view.menu.c
                r1.<init>(r7, r2, r9, r8)
                long r2 = android.os.SystemClock.uptimeMillis()
                r4 = 200(0xc8, double:9.9E-322)
                long r2 = r2 + r4
                android.os.Handler r7 = r0.f29397f
                r7.postAtTime(r1, r8, r2)
                return
        }

        @Override // p330q.L
        public final void m(androidx.appcompat.view.menu.f r1, androidx.appcompat.view.menu.h r2) {
                r0 = this;
                androidx.appcompat.view.menu.b r0 = r0.f29406a
                android.os.Handler r0 = r0.f29397f
                r0.removeCallbacksAndMessages(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p330q.M f29407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.appcompat.view.menu.f f29408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29409c;

        public d(p330q.M r1, androidx.appcompat.view.menu.f r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f29407a = r1
                r0.f29408b = r2
                r0.f29409c = r3
                return
        }
    }

    public b(android.content.Context r2, android.view.View r3, int r4, boolean r5) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f29398g = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f29399h = r0
            androidx.appcompat.view.menu.b$a r0 = new androidx.appcompat.view.menu.b$a
            r0.<init>(r1)
            r1.f29400j = r0
            androidx.appcompat.view.menu.b$b r0 = new androidx.appcompat.view.menu.b$b
            r0.<init>(r1)
            r1.f29401k = r0
            androidx.appcompat.view.menu.b$c r0 = new androidx.appcompat.view.menu.b$c
            r0.<init>(r1)
            r1.l = r0
            r0 = 0
            r1.f29402x = r0
            r1.f29403y = r0
            r1.f29392b = r2
            r1.f29380H = r3
            r1.f29395d = r4
            r1.f29396e = r5
            r1.f29387W = r0
            int r3 = r3.getLayoutDirection()
            r4 = 1
            if (r3 != r4) goto L3d
            goto L3e
        L3d:
            r0 = r4
        L3e:
            r1.f29382M = r0
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r3 = r2.getDisplayMetrics()
            int r3 = r3.widthPixels
            int r3 = r3 / 2
            r4 = 2131165207(0x7f070017, float:1.7944625E38)
            int r2 = r2.getDimensionPixelSize(r4)
            int r2 = java.lang.Math.max(r3, r2)
            r1.f29394c = r2
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
            r1.f29397f = r2
            return
    }

    @Override // p310p.f
    public final void a() {
            r3 = this;
            boolean r0 = r3.b()
            if (r0 == 0) goto L7
            goto L41
        L7:
            java.util.ArrayList r0 = r3.f29398g
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            androidx.appcompat.view.menu.f r2 = (androidx.appcompat.view.menu.f) r2
            r3.x(r2)
            goto Ld
        L1d:
            r0.clear()
            android.view.View r0 = r3.f29380H
            r3.f29381L = r0
            if (r0 == 0) goto L41
            android.view.ViewTreeObserver r1 = r3.f29390Z
            if (r1 != 0) goto L2c
            r1 = 1
            goto L2d
        L2c:
            r1 = 0
        L2d:
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r3.f29390Z = r0
            if (r1 == 0) goto L3a
            androidx.appcompat.view.menu.b$a r1 = r3.f29400j
            r0.addOnGlobalLayoutListener(r1)
        L3a:
            android.view.View r0 = r3.f29381L
            androidx.appcompat.view.menu.b$b r3 = r3.f29401k
            r0.addOnAttachStateChangeListener(r3)
        L41:
            return
    }

    @Override // p310p.f
    public final boolean b() {
            r2 = this;
            java.util.ArrayList r2 = r2.f29399h
            int r0 = r2.size()
            r1 = 0
            if (r0 <= 0) goto L1b
            java.lang.Object r2 = r2.get(r1)
            androidx.appcompat.view.menu.b$d r2 = (androidx.appcompat.view.menu.b.d) r2
            q.M r2 = r2.f29407a
            q.q r2 = r2.f68718b0
            boolean r2 = r2.isShowing()
            if (r2 == 0) goto L1b
            r2 = 1
            return r2
        L1b:
            return r1
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f r7, boolean r8) {
            r6 = this;
            java.util.ArrayList r0 = r6.f29399h
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.appcompat.view.menu.b$d r4 = (androidx.appcompat.view.menu.b.d) r4
            androidx.appcompat.view.menu.f r4 = r4.f29408b
            if (r7 != r4) goto L15
            goto L19
        L15:
            int r3 = r3 + 1
            goto L8
        L18:
            r3 = -1
        L19:
            if (r3 >= 0) goto L1d
            goto La9
        L1d:
            int r1 = r3 + 1
            int r4 = r0.size()
            if (r1 >= r4) goto L30
            java.lang.Object r1 = r0.get(r1)
            androidx.appcompat.view.menu.b$d r1 = (androidx.appcompat.view.menu.b.d) r1
            androidx.appcompat.view.menu.f r1 = r1.f29408b
            r1.c(r2)
        L30:
            java.lang.Object r1 = r0.remove(r3)
            androidx.appcompat.view.menu.b$d r1 = (androidx.appcompat.view.menu.b.d) r1
            androidx.appcompat.view.menu.f r3 = r1.f29408b
            r3.r(r6)
            boolean r3 = r6.f29393b0
            q.M r1 = r1.f29407a
            r4 = 0
            if (r3 == 0) goto L4c
            q.q r3 = r1.f68718b0
            q.M.a.b(r3, r4)
            q.q r3 = r1.f68718b0
            r3.setAnimationStyle(r2)
        L4c:
            r1.dismiss()
            int r1 = r0.size()
            r3 = 1
            if (r1 <= 0) goto L63
            int r5 = r1 + (-1)
            java.lang.Object r5 = r0.get(r5)
            androidx.appcompat.view.menu.b$d r5 = (androidx.appcompat.view.menu.b.d) r5
            int r5 = r5.f29409c
            r6.f29382M = r5
            goto L70
        L63:
            android.view.View r5 = r6.f29380H
            int r5 = r5.getLayoutDirection()
            if (r5 != r3) goto L6d
            r5 = r2
            goto L6e
        L6d:
            r5 = r3
        L6e:
            r6.f29382M = r5
        L70:
            if (r1 != 0) goto L9c
            r6.dismiss()
            androidx.appcompat.view.menu.j$a r8 = r6.f29389Y
            if (r8 == 0) goto L7c
            r8.c(r7, r3)
        L7c:
            android.view.ViewTreeObserver r7 = r6.f29390Z
            if (r7 == 0) goto L8f
            boolean r7 = r7.isAlive()
            if (r7 == 0) goto L8d
            android.view.ViewTreeObserver r7 = r6.f29390Z
            androidx.appcompat.view.menu.b$a r8 = r6.f29400j
            r7.removeGlobalOnLayoutListener(r8)
        L8d:
            r6.f29390Z = r4
        L8f:
            android.view.View r7 = r6.f29381L
            androidx.appcompat.view.menu.b$b r8 = r6.f29401k
            r7.removeOnAttachStateChangeListener(r8)
            androidx.appcompat.view.menu.i$a r6 = r6.f29391a0
            r6.onDismiss()
            return
        L9c:
            if (r8 == 0) goto La9
            java.lang.Object r6 = r0.get(r2)
            androidx.appcompat.view.menu.b$d r6 = (androidx.appcompat.view.menu.b.d) r6
            androidx.appcompat.view.menu.f r6 = r6.f29408b
            r6.c(r2)
        La9:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void d(androidx.appcompat.view.menu.j.a r1) {
            r0 = this;
            r0.f29389Y = r1
            return
    }

    @Override // p310p.f
    public final void dismiss() {
            r3 = this;
            java.util.ArrayList r3 = r3.f29399h
            int r0 = r3.size()
            if (r0 <= 0) goto L28
            androidx.appcompat.view.menu.b$d[] r1 = new androidx.appcompat.view.menu.b.d[r0]
            java.lang.Object[] r3 = r3.toArray(r1)
            androidx.appcompat.view.menu.b$d[] r3 = (androidx.appcompat.view.menu.b.d[]) r3
            int r0 = r0 + (-1)
        L12:
            if (r0 < 0) goto L28
            r1 = r3[r0]
            q.M r2 = r1.f29407a
            q.q r2 = r2.f68718b0
            boolean r2 = r2.isShowing()
            if (r2 == 0) goto L25
            q.M r1 = r1.f29407a
            r1.dismiss()
        L25:
            int r0 = r0 + (-1)
            goto L12
        L28:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(android.os.Parcelable r1) {
            r0 = this;
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(androidx.appcompat.view.menu.m r5) {
            r4 = this;
            java.util.ArrayList r0 = r4.f29399h
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            androidx.appcompat.view.menu.b$d r1 = (androidx.appcompat.view.menu.b.d) r1
            androidx.appcompat.view.menu.f r3 = r1.f29408b
            if (r5 != r3) goto L6
            q.M r4 = r1.f29407a
            q.G r4 = r4.f68719c
            r4.requestFocus()
            return r2
        L1f:
            boolean r0 = r5.hasVisibleItems()
            if (r0 == 0) goto L30
            r4.m(r5)
            androidx.appcompat.view.menu.j$a r4 = r4.f29389Y
            if (r4 == 0) goto L2f
            r4.d(r5)
        L2f:
            return r2
        L30:
            r4 = 0
            return r4
    }

    @Override // androidx.appcompat.view.menu.j
    public final android.os.Parcelable h() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f29399h
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r1.next()
            androidx.appcompat.view.menu.b$d r2 = (androidx.appcompat.view.menu.b.d) r2
            q.M r2 = r2.f29407a
            q.G r2 = r2.f68719c
            android.widget.ListAdapter r2 = r2.getAdapter()
            boolean r0 = r2 instanceof android.widget.HeaderViewListAdapter
            if (r0 == 0) goto L27
            android.widget.HeaderViewListAdapter r2 = (android.widget.HeaderViewListAdapter) r2
            android.widget.ListAdapter r2 = r2.getWrappedAdapter()
            androidx.appcompat.view.menu.e r2 = (androidx.appcompat.view.menu.e) r2
            goto L29
        L27:
            androidx.appcompat.view.menu.e r2 = (androidx.appcompat.view.menu.e) r2
        L29:
            r2.notifyDataSetChanged()
            goto L6
        L2d:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p310p.d
    public final void m(androidx.appcompat.view.menu.f r2) {
            r1 = this;
            android.content.Context r0 = r1.f29392b
            r2.b(r1, r0)
            boolean r0 = r1.b()
            if (r0 == 0) goto Lf
            r1.x(r2)
            return
        Lf:
            java.util.ArrayList r1 = r1.f29398g
            r1.add(r2)
            return
    }

    @Override // p310p.f
    public final p330q.G o() {
            r1 = this;
            java.util.ArrayList r1 = r1.f29399h
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto La
            r1 = 0
            return r1
        La:
            r0 = 1
            java.lang.Object r1 = J3.C1330c.b(r0, r1)
            androidx.appcompat.view.menu.b$d r1 = (androidx.appcompat.view.menu.b.d) r1
            q.M r1 = r1.f29407a
            q.G r1 = r1.f68719c
            return r1
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
            r5 = this;
            java.util.ArrayList r5 = r5.f29399h
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L1e
            java.lang.Object r3 = r5.get(r2)
            androidx.appcompat.view.menu.b$d r3 = (androidx.appcompat.view.menu.b.d) r3
            q.M r4 = r3.f29407a
            q.q r4 = r4.f68718b0
            boolean r4 = r4.isShowing()
            if (r4 != 0) goto L1b
            goto L1f
        L1b:
            int r2 = r2 + 1
            goto L8
        L1e:
            r3 = 0
        L1f:
            if (r3 == 0) goto L26
            androidx.appcompat.view.menu.f r5 = r3.f29408b
            r5.c(r1)
        L26:
            return
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(android.view.View r1, int r2, android.view.KeyEvent r3) {
            r0 = this;
            int r1 = r3.getAction()
            r3 = 1
            if (r1 != r3) goto Lf
            r1 = 82
            if (r2 != r1) goto Lf
            r0.dismiss()
            return r3
        Lf:
            r0 = 0
            return r0
    }

    @Override // p310p.d
    public final void p(android.view.View r2) {
            r1 = this;
            android.view.View r0 = r1.f29380H
            if (r0 == r2) goto L12
            r1.f29380H = r2
            int r0 = r1.f29402x
            int r2 = r2.getLayoutDirection()
            int r2 = android.view.Gravity.getAbsoluteGravity(r0, r2)
            r1.f29403y = r2
        L12:
            return
    }

    @Override // p310p.d
    public final void q(boolean r1) {
            r0 = this;
            r0.f29387W = r1
            return
    }

    @Override // p310p.d
    public final void r(int r2) {
            r1 = this;
            int r0 = r1.f29402x
            if (r0 == r2) goto L12
            r1.f29402x = r2
            android.view.View r0 = r1.f29380H
            int r0 = r0.getLayoutDirection()
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r0)
            r1.f29403y = r2
        L12:
            return
    }

    @Override // p310p.d
    public final void s(int r2) {
            r1 = this;
            r0 = 1
            r1.f29383Q = r0
            r1.f29385U = r2
            return
    }

    @Override // p310p.d
    public final void t(android.widget.PopupWindow.OnDismissListener r1) {
            r0 = this;
            androidx.appcompat.view.menu.i$a r1 = (androidx.appcompat.view.menu.i.a) r1
            r0.f29391a0 = r1
            return
    }

    @Override // p310p.d
    public final void u(boolean r1) {
            r0 = this;
            r0.f29388X = r1
            return
    }

    @Override // p310p.d
    public final void v(int r2) {
            r1 = this;
            r0 = 1
            r1.f29384T = r0
            r1.f29386V = r2
            return
    }

    public final void x(androidx.appcompat.view.menu.f r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            android.content.Context r2 = r0.f29392b
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r2)
            androidx.appcompat.view.menu.e r4 = new androidx.appcompat.view.menu.e
            boolean r5 = r0.f29396e
            r6 = 2131558411(0x7f0d000b, float:1.8742137E38)
            r4.<init>(r1, r3, r5, r6)
            boolean r5 = r0.b()
            r6 = 1
            if (r5 != 0) goto L22
            boolean r5 = r0.f29387W
            if (r5 == 0) goto L22
            r4.f29424c = r6
            goto L2e
        L22:
            boolean r5 = r0.b()
            if (r5 == 0) goto L2e
            boolean r5 = p310p.d.w(r1)
            r4.f29424c = r5
        L2e:
            int r5 = r0.f29394c
            int r5 = p310p.d.n(r4, r2, r5)
            q.M r7 = new q.M
            int r8 = r0.f29395d
            r9 = 0
            r7.<init>(r2, r9, r8)
            androidx.appcompat.view.menu.b$c r2 = r0.l
            r7.f68734c0 = r2
            r7.f68706M = r0
            q.q r2 = r7.f68718b0
            r2.setOnDismissListener(r0)
            android.view.View r2 = r0.f29380H
            r7.f68705L = r2
            int r2 = r0.f29403y
            r7.f68727x = r2
            r7.f68716a0 = r6
            q.q r2 = r7.f68718b0
            r2.setFocusable(r6)
            q.q r2 = r7.f68718b0
            r8 = 2
            r2.setInputMethodMode(r8)
            r7.n(r4)
            r7.r(r5)
            int r2 = r0.f29403y
            r7.f68727x = r2
            java.util.ArrayList r2 = r0.f29399h
            int r4 = r2.size()
            r10 = 0
            if (r4 <= 0) goto Le4
            java.lang.Object r4 = J3.C1330c.b(r6, r2)
            androidx.appcompat.view.menu.b$d r4 = (androidx.appcompat.view.menu.b.d) r4
            androidx.appcompat.view.menu.f r11 = r4.f29408b
            java.util.ArrayList<androidx.appcompat.view.menu.h> r12 = r11.f29434f
            int r12 = r12.size()
            r13 = r10
        L7e:
            if (r13 >= r12) goto L94
            android.view.MenuItem r14 = r11.getItem(r13)
            boolean r15 = r14.hasSubMenu()
            if (r15 == 0) goto L91
            android.view.SubMenu r15 = r14.getSubMenu()
            if (r1 != r15) goto L91
            goto L95
        L91:
            int r13 = r13 + 1
            goto L7e
        L94:
            r14 = r9
        L95:
            if (r14 != 0) goto L9b
            r16 = r6
            r6 = r9
            goto Le8
        L9b:
            q.M r11 = r4.f29407a
            q.G r11 = r11.f68719c
            android.widget.ListAdapter r12 = r11.getAdapter()
            boolean r13 = r12 instanceof android.widget.HeaderViewListAdapter
            if (r13 == 0) goto Lb4
            android.widget.HeaderViewListAdapter r12 = (android.widget.HeaderViewListAdapter) r12
            int r13 = r12.getHeadersCount()
            android.widget.ListAdapter r12 = r12.getWrappedAdapter()
            androidx.appcompat.view.menu.e r12 = (androidx.appcompat.view.menu.e) r12
            goto Lb7
        Lb4:
            androidx.appcompat.view.menu.e r12 = (androidx.appcompat.view.menu.e) r12
            r13 = r10
        Lb7:
            int r15 = r12.getCount()
            r16 = r6
            r6 = r10
        Lbe:
            r8 = -1
            if (r6 >= r15) goto Lcc
            androidx.appcompat.view.menu.h r9 = r12.c(r6)
            if (r14 != r9) goto Lc8
            goto Lcd
        Lc8:
            int r6 = r6 + 1
            r9 = 0
            goto Lbe
        Lcc:
            r6 = r8
        Lcd:
            if (r6 != r8) goto Ld0
            goto Le7
        Ld0:
            int r6 = r6 + r13
            int r8 = r11.getFirstVisiblePosition()
            int r6 = r6 - r8
            if (r6 < 0) goto Le7
            int r8 = r11.getChildCount()
            if (r6 < r8) goto Ldf
            goto Le7
        Ldf:
            android.view.View r6 = r11.getChildAt(r6)
            goto Le8
        Le4:
            r16 = r6
            r4 = 0
        Le7:
            r6 = 0
        Le8:
            if (r6 == 0) goto L160
            q.q r8 = r7.f68718b0
            q.M.b.a(r8, r10)
            q.q r8 = r7.f68718b0
            r9 = 0
            q.M.a.a(r8, r9)
            int r8 = r2.size()
            int r8 = r8 + (-1)
            java.lang.Object r8 = r2.get(r8)
            androidx.appcompat.view.menu.b$d r8 = (androidx.appcompat.view.menu.b.d) r8
            q.M r8 = r8.f29407a
            q.G r8 = r8.f68719c
            r9 = 2
            int[] r9 = new int[r9]
            r8.getLocationOnScreen(r9)
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            android.view.View r12 = r0.f29381L
            r12.getWindowVisibleDisplayFrame(r11)
            int r12 = r0.f29382M
            r13 = r16
            if (r12 != r13) goto L12d
            r9 = r9[r10]
            int r8 = r8.getWidth()
            int r8 = r8 + r9
            int r8 = r8 + r5
            int r9 = r11.right
            if (r8 <= r9) goto L12a
        L127:
            r13 = r10
            r8 = 1
            goto L133
        L12a:
            r8 = 1
            r13 = 1
            goto L133
        L12d:
            r8 = r9[r10]
            int r8 = r8 - r5
            if (r8 >= 0) goto L127
            goto L12a
        L133:
            if (r13 != r8) goto L137
            r8 = 1
            goto L138
        L137:
            r8 = r10
        L138:
            r0.f29382M = r13
            r7.f68705L = r6
            int r9 = r0.f29403y
            r11 = 5
            r9 = r9 & r11
            if (r9 != r11) goto L14c
            if (r8 == 0) goto L145
            goto L155
        L145:
            int r5 = r6.getWidth()
            int r5 = 0 - r5
            goto L155
        L14c:
            if (r8 == 0) goto L153
            int r5 = r6.getWidth()
            goto L155
        L153:
            int r5 = 0 - r5
        L155:
            r7.f68722f = r5
            r8 = 1
            r7.l = r8
            r7.f68726k = r8
            r7.i(r10)
            goto L17e
        L160:
            boolean r5 = r0.f29383Q
            if (r5 == 0) goto L168
            int r5 = r0.f29385U
            r7.f68722f = r5
        L168:
            boolean r5 = r0.f29384T
            if (r5 == 0) goto L171
            int r5 = r0.f29386V
            r7.i(r5)
        L171:
            android.graphics.Rect r5 = r0.f67486a
            if (r5 == 0) goto L17b
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>(r5)
            goto L17c
        L17b:
            r9 = 0
        L17c:
            r7.f68714Z = r9
        L17e:
            androidx.appcompat.view.menu.b$d r5 = new androidx.appcompat.view.menu.b$d
            int r6 = r0.f29382M
            r5.<init>(r7, r1, r6)
            r2.add(r5)
            r7.a()
            q.G r2 = r7.f68719c
            r2.setOnKeyListener(r0)
            if (r4 != 0) goto L1bb
            boolean r0 = r0.f29388X
            if (r0 == 0) goto L1bb
            java.lang.CharSequence r0 = r1.f29440m
            if (r0 == 0) goto L1bb
            r0 = 2131558418(0x7f0d0012, float:1.8742151E38)
            android.view.View r0 = r3.inflate(r0, r2, r10)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r3 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r3 = r0.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r0.setEnabled(r10)
            java.lang.CharSequence r1 = r1.f29440m
            r3.setText(r1)
            r9 = 0
            r2.addHeaderView(r0, r9, r10)
            r7.a()
        L1bb:
            return
    }
}
