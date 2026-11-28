package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.view.menu.a implements p468x2.AbstractC6758b.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f29790H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f29791L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29792M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f29793Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f29794T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final android.util.SparseBooleanArray f29795U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public androidx.appcompat.widget.a.e f29796V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public androidx.appcompat.widget.a.C0343a f29797W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public androidx.appcompat.widget.a.c f29798X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public androidx.appcompat.widget.a.b f29799Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final androidx.appcompat.widget.a.f f29800Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f29801a0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.appcompat.widget.a.d f29802k;
    public android.graphics.drawable.Drawable l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f29803x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29804y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0343a extends androidx.appcompat.view.menu.i {
        public final /* synthetic */ androidx.appcompat.widget.a l;

        public C0343a(androidx.appcompat.widget.a r7, android.content.Context r8, androidx.appcompat.view.menu.m r9, android.view.View r10) {
                r6 = this;
                r6.l = r7
                r5 = 0
                r1 = 2130968613(0x7f040025, float:1.7545885E38)
                r0 = r6
                r2 = r8
                r4 = r9
                r3 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                androidx.appcompat.view.menu.h r6 = r4.f29514A
                int r6 = r6.f29478x
                r8 = 32
                r6 = r6 & r8
                if (r6 != r8) goto L17
                goto L21
            L17:
                androidx.appcompat.widget.a$d r6 = r7.f29802k
                if (r6 != 0) goto L1f
                androidx.appcompat.view.menu.k r6 = r7.f29378h
                android.view.View r6 = (android.view.View) r6
            L1f:
                r0.f29486e = r6
            L21:
                androidx.appcompat.widget.a$f r6 = r7.f29800Z
                r0.f29489h = r6
                p.d r7 = r0.f29490i
                if (r7 == 0) goto L2c
                r7.d(r6)
            L2c:
                return
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
                r2 = this;
                r0 = 0
                androidx.appcompat.widget.a r1 = r2.l
                r1.f29797W = r0
                r0 = 0
                r1.f29801a0 = r0
                super.c()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends androidx.appcompat.view.menu.ActionMenuItemView.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.a f29805a;

        public b(androidx.appcompat.widget.a r1) {
                r0 = this;
                r0.<init>()
                r0.f29805a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.appcompat.widget.a.e f29806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.a f29807b;

        public c(androidx.appcompat.widget.a r1, androidx.appcompat.widget.a.e r2) {
                r0 = this;
                r0.<init>()
                r0.f29807b = r1
                r0.f29806a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                androidx.appcompat.widget.a r0 = r3.f29807b
                androidx.appcompat.view.menu.f r1 = r0.f29373c
                if (r1 == 0) goto Ld
                androidx.appcompat.view.menu.f$a r2 = r1.f29433e
                if (r2 == 0) goto Ld
                r2.b(r1)
            Ld:
                androidx.appcompat.view.menu.k r1 = r0.f29378h
                android.view.View r1 = (android.view.View) r1
                if (r1 == 0) goto L2d
                android.os.IBinder r1 = r1.getWindowToken()
                if (r1 == 0) goto L2d
                androidx.appcompat.widget.a$e r3 = r3.f29806a
                boolean r1 = r3.b()
                if (r1 == 0) goto L22
                goto L2b
            L22:
                android.view.View r1 = r3.f29486e
                if (r1 != 0) goto L27
                goto L2d
            L27:
                r1 = 0
                r3.d(r1, r1, r1, r1)
            L2b:
                r0.f29796V = r3
            L2d:
                r3 = 0
                r0.f29798X = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends p330q.C5736o implements androidx.appcompat.widget.ActionMenuView.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.a f29808d;

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0344a extends p330q.I {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ androidx.appcompat.widget.a.d f29809k;

            public C0344a(androidx.appcompat.widget.a.d r1, androidx.appcompat.widget.a.d r2) {
                    r0 = this;
                    r0.f29809k = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p330q.I
            public final p310p.f b() {
                    r0 = this;
                    androidx.appcompat.widget.a$d r0 = r0.f29809k
                    androidx.appcompat.widget.a r0 = r0.f29808d
                    androidx.appcompat.widget.a$e r0 = r0.f29796V
                    if (r0 != 0) goto La
                    r0 = 0
                    return r0
                La:
                    p.d r0 = r0.a()
                    return r0
            }

            @Override // p330q.I
            public final boolean c() {
                    r0 = this;
                    androidx.appcompat.widget.a$d r0 = r0.f29809k
                    androidx.appcompat.widget.a r0 = r0.f29808d
                    r0.n()
                    r0 = 1
                    return r0
            }

            @Override // p330q.I
            public final boolean d() {
                    r1 = this;
                    androidx.appcompat.widget.a$d r1 = r1.f29809k
                    androidx.appcompat.widget.a r1 = r1.f29808d
                    androidx.appcompat.widget.a$c r0 = r1.f29798X
                    if (r0 == 0) goto La
                    r1 = 0
                    return r1
                La:
                    r1.b()
                    r1 = 1
                    return r1
            }
        }

        public d(androidx.appcompat.widget.a r2, android.content.Context r3) {
                r1 = this;
                r1.f29808d = r2
                r2 = 0
                r0 = 2130968612(0x7f040024, float:1.7545883E38)
                r1.<init>(r3, r2, r0)
                r2 = 1
                r1.setClickable(r2)
                r1.setFocusable(r2)
                r3 = 0
                r1.setVisibility(r3)
                r1.setEnabled(r2)
                java.lang.CharSequence r2 = r1.getContentDescription()
                p330q.b0.a(r1, r2)
                androidx.appcompat.widget.a$d$a r2 = new androidx.appcompat.widget.a$d$a
                r2.<init>(r1, r1)
                r1.setOnTouchListener(r2)
                return
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean b() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.view.View
        public final boolean performClick() {
                r2 = this;
                boolean r0 = super.performClick()
                r1 = 1
                if (r0 == 0) goto L8
                return r1
            L8:
                r0 = 0
                r2.playSoundEffect(r0)
                androidx.appcompat.widget.a r2 = r2.f29808d
                r2.n()
                return r1
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int r4, int r5, int r6, int r7) {
                r3 = this;
                boolean r4 = super.setFrame(r4, r5, r6, r7)
                android.graphics.drawable.Drawable r5 = r3.getDrawable()
                android.graphics.drawable.Drawable r6 = r3.getBackground()
                if (r5 == 0) goto L3f
                if (r6 == 0) goto L3f
                int r5 = r3.getWidth()
                int r7 = r3.getHeight()
                int r0 = java.lang.Math.max(r5, r7)
                int r0 = r0 / 2
                int r1 = r3.getPaddingLeft()
                int r2 = r3.getPaddingRight()
                int r1 = r1 - r2
                int r2 = r3.getPaddingTop()
                int r3 = r3.getPaddingBottom()
                int r2 = r2 - r3
                int r5 = r5 + r1
                int r5 = r5 / 2
                int r7 = r7 + r2
                int r7 = r7 / 2
                int r3 = r5 - r0
                int r1 = r7 - r0
                int r5 = r5 + r0
                int r7 = r7 + r0
                r6.setHotspotBounds(r3, r1, r5, r7)
            L3f:
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends androidx.appcompat.view.menu.i {
        public final /* synthetic */ androidx.appcompat.widget.a l;

        public e(androidx.appcompat.widget.a r7, android.content.Context r8, androidx.appcompat.view.menu.f r9, android.view.View r10) {
                r6 = this;
                r6.l = r7
                r1 = 2130968613(0x7f040025, float:1.7545885E38)
                r5 = 1
                r0 = r6
                r2 = r8
                r4 = r9
                r3 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                r6 = 8388613(0x800005, float:1.175495E-38)
                r0.f29487f = r6
                androidx.appcompat.widget.a$f r6 = r7.f29800Z
                r0.f29489h = r6
                p.d r7 = r0.f29490i
                if (r7 == 0) goto L1d
                r7.d(r6)
            L1d:
                return
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
                r3 = this;
                androidx.appcompat.widget.a r0 = r3.l
                androidx.appcompat.view.menu.f r1 = r0.f29373c
                if (r1 == 0) goto La
                r2 = 1
                r1.c(r2)
            La:
                r1 = 0
                r0.f29796V = r1
                super.c()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements androidx.appcompat.view.menu.j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.a f29810a;

        public f(androidx.appcompat.widget.a r1) {
                r0 = this;
                r0.<init>()
                r0.f29810a = r1
                return
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(androidx.appcompat.view.menu.f r3, boolean r4) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.appcompat.view.menu.m
                if (r0 == 0) goto L11
                r0 = r3
                androidx.appcompat.view.menu.m r0 = (androidx.appcompat.view.menu.m) r0
                androidx.appcompat.view.menu.f r0 = r0.f29515z
                androidx.appcompat.view.menu.f r0 = r0.k()
                r1 = 0
                r0.c(r1)
            L11:
                androidx.appcompat.widget.a r2 = r2.f29810a
                androidx.appcompat.view.menu.j$a r2 = r2.f29375e
                if (r2 == 0) goto L1a
                r2.c(r3, r4)
            L1a:
                return
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(androidx.appcompat.view.menu.f r3) {
                r2 = this;
                androidx.appcompat.widget.a r2 = r2.f29810a
                androidx.appcompat.view.menu.f r0 = r2.f29373c
                r1 = 0
                if (r3 != r0) goto L8
                return r1
            L8:
                r0 = r3
                androidx.appcompat.view.menu.m r0 = (androidx.appcompat.view.menu.m) r0
                androidx.appcompat.view.menu.h r0 = r0.f29514A
                int r0 = r0.f29457a
                r2.f29801a0 = r0
                androidx.appcompat.view.menu.j$a r2 = r2.f29375e
                if (r2 == 0) goto L1a
                boolean r2 = r2.d(r3)
                return r2
            L1a:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static class g implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<androidx.appcompat.widget.a.g> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29811a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0345a implements android.os.Parcelable.Creator<androidx.appcompat.widget.a.g> {
            @Override // android.os.Parcelable.Creator
            public final androidx.appcompat.widget.a.g createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.appcompat.widget.a$g r0 = new androidx.appcompat.widget.a$g
                    r0.<init>()
                    int r1 = r1.readInt()
                    r0.f29811a = r1
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.appcompat.widget.a.g[] newArray(int r1) {
                    r0 = this;
                    androidx.appcompat.widget.a$g[] r0 = new androidx.appcompat.widget.a.g[r1]
                    return r0
            }
        }

        static {
                androidx.appcompat.widget.a$g$a r0 = new androidx.appcompat.widget.a$g$a
                r0.<init>()
                androidx.appcompat.widget.a.g.CREATOR = r0
                return
        }

        public g() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                int r0 = r0.f29811a
                r1.writeInt(r0)
                return
        }
    }

    public a(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f29371a = r1
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r0.f29374d = r1
            r1 = 2131558403(0x7f0d0003, float:1.874212E38)
            r0.f29376f = r1
            r1 = 2131558402(0x7f0d0002, float:1.8742119E38)
            r0.f29377g = r1
            android.util.SparseBooleanArray r1 = new android.util.SparseBooleanArray
            r1.<init>()
            r0.f29795U = r1
            androidx.appcompat.widget.a$f r1 = new androidx.appcompat.widget.a$f
            r1.<init>(r0)
            r0.f29800Z = r1
            return
    }

    public final android.view.View a(androidx.appcompat.view.menu.h r4, android.view.View r5, android.view.ViewGroup r6) {
            r3 = this;
            android.view.View r0 = r4.getActionView()
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r2 = r4.c()
            if (r2 == 0) goto L3e
        Ld:
            boolean r0 = r5 instanceof androidx.appcompat.view.menu.k.a
            if (r0 == 0) goto L14
            androidx.appcompat.view.menu.k$a r5 = (androidx.appcompat.view.menu.k.a) r5
            goto L1e
        L14:
            int r5 = r3.f29377g
            android.view.LayoutInflater r0 = r3.f29374d
            android.view.View r5 = r0.inflate(r5, r6, r1)
            androidx.appcompat.view.menu.k$a r5 = (androidx.appcompat.view.menu.k.a) r5
        L1e:
            r5.c(r4)
            androidx.appcompat.view.menu.k r0 = r3.f29378h
            androidx.appcompat.widget.ActionMenuView r0 = (androidx.appcompat.widget.ActionMenuView) r0
            r2 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r2 = (androidx.appcompat.view.menu.ActionMenuItemView) r2
            r2.setItemInvoker(r0)
            androidx.appcompat.widget.a$b r0 = r3.f29799Y
            if (r0 != 0) goto L36
            androidx.appcompat.widget.a$b r0 = new androidx.appcompat.widget.a$b
            r0.<init>(r3)
            r3.f29799Y = r0
        L36:
            androidx.appcompat.widget.a$b r3 = r3.f29799Y
            r2.setPopupCallback(r3)
            r0 = r5
            android.view.View r0 = (android.view.View) r0
        L3e:
            boolean r3 = r4.f29456C
            if (r3 == 0) goto L44
            r1 = 8
        L44:
            r0.setVisibility(r1)
            androidx.appcompat.widget.ActionMenuView r6 = (androidx.appcompat.widget.ActionMenuView) r6
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            r6.getClass()
            boolean r4 = r3 instanceof androidx.appcompat.widget.ActionMenuView.c
            if (r4 != 0) goto L5b
            androidx.appcompat.widget.ActionMenuView$c r3 = androidx.appcompat.widget.ActionMenuView.m(r3)
            r0.setLayoutParams(r3)
        L5b:
            return r0
    }

    public final boolean b() {
            r3 = this;
            androidx.appcompat.widget.a$c r0 = r3.f29798X
            r1 = 1
            if (r0 == 0) goto L12
            androidx.appcompat.view.menu.k r2 = r3.f29378h
            if (r2 == 0) goto L12
            android.view.View r2 = (android.view.View) r2
            r2.removeCallbacks(r0)
            r0 = 0
            r3.f29798X = r0
            return r1
        L12:
            androidx.appcompat.widget.a$e r3 = r3.f29796V
            if (r3 == 0) goto L22
            boolean r0 = r3.b()
            if (r0 == 0) goto L21
            p.d r3 = r3.f29490i
            r3.dismiss()
        L21:
            return r1
        L22:
            r3 = 0
            return r3
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f r3, boolean r4) {
            r2 = this;
            r2.b()
            androidx.appcompat.widget.a$a r0 = r2.f29797W
            if (r0 == 0) goto L12
            boolean r1 = r0.b()
            if (r1 == 0) goto L12
            p.d r0 = r0.f29490i
            r0.dismiss()
        L12:
            androidx.appcompat.view.menu.j$a r2 = r2.f29375e
            if (r2 == 0) goto L19
            r2.c(r3, r4)
        L19:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.appcompat.widget.a.g
            if (r0 != 0) goto L5
            goto L1c
        L5:
            androidx.appcompat.widget.a$g r2 = (androidx.appcompat.widget.a.g) r2
            int r2 = r2.f29811a
            if (r2 <= 0) goto L1c
            androidx.appcompat.view.menu.f r0 = r1.f29373c
            android.view.MenuItem r2 = r0.findItem(r2)
            if (r2 == 0) goto L1c
            android.view.SubMenu r2 = r2.getSubMenu()
            androidx.appcompat.view.menu.m r2 = (androidx.appcompat.view.menu.m) r2
            r1.g(r2)
        L1c:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(androidx.appcompat.view.menu.m r10) {
            r9 = this;
            boolean r0 = r10.hasVisibleItems()
            r1 = 0
            if (r0 != 0) goto L8
            goto L3c
        L8:
            r0 = r10
        L9:
            androidx.appcompat.view.menu.f r2 = r0.f29515z
            androidx.appcompat.view.menu.f r3 = r9.f29373c
            if (r2 == r3) goto L13
            r0 = r2
            androidx.appcompat.view.menu.m r0 = (androidx.appcompat.view.menu.m) r0
            goto L9
        L13:
            androidx.appcompat.view.menu.k r2 = r9.f29378h
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 0
            if (r2 != 0) goto L1b
            goto L3a
        L1b:
            int r4 = r2.getChildCount()
            r5 = r1
        L20:
            if (r5 >= r4) goto L3a
            android.view.View r6 = r2.getChildAt(r5)
            boolean r7 = r6 instanceof androidx.appcompat.view.menu.k.a
            if (r7 == 0) goto L37
            r7 = r6
            androidx.appcompat.view.menu.k$a r7 = (androidx.appcompat.view.menu.k.a) r7
            androidx.appcompat.view.menu.h r7 = r7.getItemData()
            androidx.appcompat.view.menu.h r8 = r0.f29514A
            if (r7 != r8) goto L37
            r3 = r6
            goto L3a
        L37:
            int r5 = r5 + 1
            goto L20
        L3a:
            if (r3 != 0) goto L3d
        L3c:
            return r1
        L3d:
            androidx.appcompat.view.menu.h r0 = r10.f29514A
            int r0 = r0.f29457a
            r9.f29801a0 = r0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r10.f29434f
            int r0 = r0.size()
            r2 = r1
        L4a:
            r4 = 1
            if (r2 >= r0) goto L62
            android.view.MenuItem r5 = r10.getItem(r2)
            boolean r6 = r5.isVisible()
            if (r6 == 0) goto L5f
            android.graphics.drawable.Drawable r5 = r5.getIcon()
            if (r5 == 0) goto L5f
            r0 = r4
            goto L63
        L5f:
            int r2 = r2 + 1
            goto L4a
        L62:
            r0 = r1
        L63:
            androidx.appcompat.widget.a$a r2 = new androidx.appcompat.widget.a$a
            android.content.Context r5 = r9.f29372b
            r2.<init>(r9, r5, r10, r3)
            r9.f29797W = r2
            r2.f29488g = r0
            p.d r2 = r2.f29490i
            if (r2 == 0) goto L75
            r2.q(r0)
        L75:
            androidx.appcompat.widget.a$a r0 = r9.f29797W
            boolean r2 = r0.b()
            if (r2 == 0) goto L7e
            goto L85
        L7e:
            android.view.View r2 = r0.f29486e
            if (r2 == 0) goto L8d
            r0.d(r1, r1, r1, r1)
        L85:
            androidx.appcompat.view.menu.j$a r9 = r9.f29375e
            if (r9 == 0) goto L8c
            r9.d(r10)
        L8c:
            return r4
        L8d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "MenuPopupHelper cannot be used without an anchor"
            r9.<init>(r10)
            throw r9
    }

    @Override // androidx.appcompat.view.menu.j
    public final android.os.Parcelable h() {
            r1 = this;
            androidx.appcompat.widget.a$g r0 = new androidx.appcompat.widget.a$g
            r0.<init>()
            int r1 = r1.f29801a0
            r0.f29811a = r1
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean r11) {
            r10 = this;
            androidx.appcompat.view.menu.k r11 = r10.f29378h
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            r0 = 0
            r1 = 0
            if (r11 != 0) goto La
            goto L78
        La:
            androidx.appcompat.view.menu.f r2 = r10.f29373c
            if (r2 == 0) goto L62
            r2.i()
            androidx.appcompat.view.menu.f r2 = r10.f29373c
            java.util.ArrayList r2 = r2.l()
            int r3 = r2.size()
            r4 = r1
            r5 = r4
        L1d:
            if (r4 >= r3) goto L63
            java.lang.Object r6 = r2.get(r4)
            androidx.appcompat.view.menu.h r6 = (androidx.appcompat.view.menu.h) r6
            int r7 = r6.f29478x
            r8 = 32
            r7 = r7 & r8
            if (r7 != r8) goto L5f
            android.view.View r7 = r11.getChildAt(r5)
            boolean r8 = r7 instanceof androidx.appcompat.view.menu.k.a
            if (r8 == 0) goto L3c
            r8 = r7
            androidx.appcompat.view.menu.k$a r8 = (androidx.appcompat.view.menu.k.a) r8
            androidx.appcompat.view.menu.h r8 = r8.getItemData()
            goto L3d
        L3c:
            r8 = r0
        L3d:
            android.view.View r9 = r10.a(r6, r7, r11)
            if (r6 == r8) goto L49
            r9.setPressed(r1)
            r9.jumpDrawablesToCurrentState()
        L49:
            if (r9 == r7) goto L5d
            android.view.ViewParent r6 = r9.getParent()
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            if (r6 == 0) goto L56
            r6.removeView(r9)
        L56:
            androidx.appcompat.view.menu.k r6 = r10.f29378h
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r6.addView(r9, r5)
        L5d:
            int r5 = r5 + 1
        L5f:
            int r4 = r4 + 1
            goto L1d
        L62:
            r5 = r1
        L63:
            int r2 = r11.getChildCount()
            if (r5 >= r2) goto L78
            android.view.View r2 = r11.getChildAt(r5)
            androidx.appcompat.widget.a$d r3 = r10.f29802k
            if (r2 != r3) goto L74
            int r5 = r5 + 1
            goto L63
        L74:
            r11.removeViewAt(r5)
            goto L63
        L78:
            androidx.appcompat.view.menu.k r11 = r10.f29378h
            android.view.View r11 = (android.view.View) r11
            r11.requestLayout()
            androidx.appcompat.view.menu.f r11 = r10.f29373c
            if (r11 == 0) goto L9f
            r11.i()
            java.util.ArrayList<androidx.appcompat.view.menu.h> r11 = r11.f29437i
            int r2 = r11.size()
            r3 = r1
        L8d:
            if (r3 >= r2) goto L9f
            java.lang.Object r4 = r11.get(r3)
            androidx.appcompat.view.menu.h r4 = (androidx.appcompat.view.menu.h) r4
            x2.b r4 = r4.f29454A
            if (r4 == 0) goto L9c
            r4.setSubUiVisibilityListener(r10)
        L9c:
            int r3 = r3 + 1
            goto L8d
        L9f:
            androidx.appcompat.view.menu.f r11 = r10.f29373c
            if (r11 == 0) goto La8
            r11.i()
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r11.f29438j
        La8:
            boolean r11 = r10.f29804y
            r2 = 1
            if (r11 == 0) goto Lc3
            if (r0 == 0) goto Lc3
            int r11 = r0.size()
            if (r11 != r2) goto Lc0
            java.lang.Object r11 = r0.get(r1)
            androidx.appcompat.view.menu.h r11 = (androidx.appcompat.view.menu.h) r11
            boolean r11 = r11.f29456C
            r1 = r11 ^ 1
            goto Lc3
        Lc0:
            if (r11 <= 0) goto Lc3
            r1 = r2
        Lc3:
            if (r1 == 0) goto Lf8
            androidx.appcompat.widget.a$d r11 = r10.f29802k
            if (r11 != 0) goto Ld2
            androidx.appcompat.widget.a$d r11 = new androidx.appcompat.widget.a$d
            android.content.Context r0 = r10.f29371a
            r11.<init>(r10, r0)
            r10.f29802k = r11
        Ld2:
            androidx.appcompat.widget.a$d r11 = r10.f29802k
            android.view.ViewParent r11 = r11.getParent()
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            androidx.appcompat.view.menu.k r0 = r10.f29378h
            if (r11 == r0) goto L10b
            if (r11 == 0) goto Le5
            androidx.appcompat.widget.a$d r0 = r10.f29802k
            r11.removeView(r0)
        Le5:
            androidx.appcompat.view.menu.k r11 = r10.f29378h
            androidx.appcompat.widget.ActionMenuView r11 = (androidx.appcompat.widget.ActionMenuView) r11
            androidx.appcompat.widget.a$d r0 = r10.f29802k
            r11.getClass()
            androidx.appcompat.widget.ActionMenuView$c r1 = androidx.appcompat.widget.ActionMenuView.l()
            r1.f29583a = r2
            r11.addView(r0, r1)
            goto L10b
        Lf8:
            androidx.appcompat.widget.a$d r11 = r10.f29802k
            if (r11 == 0) goto L10b
            android.view.ViewParent r11 = r11.getParent()
            androidx.appcompat.view.menu.k r0 = r10.f29378h
            if (r11 != r0) goto L10b
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            androidx.appcompat.widget.a$d r11 = r10.f29802k
            r0.removeView(r11)
        L10b:
            androidx.appcompat.view.menu.k r11 = r10.f29378h
            androidx.appcompat.widget.ActionMenuView r11 = (androidx.appcompat.widget.ActionMenuView) r11
            boolean r10 = r10.f29804y
            r11.setOverflowReserved(r10)
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
            r17 = this;
            r0 = r17
            androidx.appcompat.view.menu.f r1 = r0.f29373c
            r3 = 0
            if (r1 == 0) goto L10
            java.util.ArrayList r1 = r1.l()
            int r4 = r1.size()
            goto L12
        L10:
            r4 = r3
            r1 = 0
        L12:
            int r5 = r0.f29793Q
            int r6 = r0.f29792M
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            androidx.appcompat.view.menu.k r8 = r0.f29378h
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            r9 = r3
            r10 = r9
            r11 = r10
            r12 = r11
        L22:
            r13 = 2
            r14 = 1
            if (r9 >= r4) goto L4a
            java.lang.Object r15 = r1.get(r9)
            androidx.appcompat.view.menu.h r15 = (androidx.appcompat.view.menu.h) r15
            int r3 = r15.f29479y
            r2 = r3 & 2
            if (r2 != r13) goto L35
            int r11 = r11 + 1
            goto L3d
        L35:
            r2 = r3 & 1
            if (r2 != r14) goto L3c
            int r12 = r12 + 1
            goto L3d
        L3c:
            r10 = r14
        L3d:
            boolean r2 = r0.f29794T
            if (r2 == 0) goto L46
            boolean r2 = r15.f29456C
            if (r2 == 0) goto L46
            r5 = 0
        L46:
            int r9 = r9 + 1
            r3 = 0
            goto L22
        L4a:
            boolean r2 = r0.f29804y
            if (r2 == 0) goto L55
            if (r10 != 0) goto L53
            int r12 = r12 + r11
            if (r12 <= r5) goto L55
        L53:
            int r5 = r5 + (-1)
        L55:
            int r5 = r5 - r11
            android.util.SparseBooleanArray r2 = r0.f29795U
            r2.clear()
            r3 = 0
            r9 = 0
        L5d:
            if (r3 >= r4) goto Lfb
            java.lang.Object r10 = r1.get(r3)
            androidx.appcompat.view.menu.h r10 = (androidx.appcompat.view.menu.h) r10
            int r11 = r10.f29479y
            r12 = r11 & 2
            if (r12 != r13) goto L6d
            r12 = r14
            goto L6e
        L6d:
            r12 = 0
        L6e:
            int r15 = r10.f29458b
            if (r12 == 0) goto L8d
            r12 = 0
            android.view.View r11 = r0.a(r10, r12, r8)
            r11.measure(r7, r7)
            int r11 = r11.getMeasuredWidth()
            int r6 = r6 - r11
            if (r9 != 0) goto L82
            r9 = r11
        L82:
            if (r15 == 0) goto L87
            r2.put(r15, r14)
        L87:
            r10.e(r14)
        L8a:
            r0 = 0
            goto Lf3
        L8d:
            r11 = r11 & 1
            if (r11 != r14) goto Lef
            boolean r11 = r2.get(r15)
            if (r5 > 0) goto L99
            if (r11 == 0) goto L9d
        L99:
            if (r6 <= 0) goto L9d
            r12 = r14
            goto L9e
        L9d:
            r12 = 0
        L9e:
            r13 = 0
            if (r12 == 0) goto Lb8
            android.view.View r14 = r0.a(r10, r13, r8)
            r14.measure(r7, r7)
            int r14 = r14.getMeasuredWidth()
            int r6 = r6 - r14
            if (r9 != 0) goto Lb0
            r9 = r14
        Lb0:
            int r14 = r6 + r9
            if (r14 <= 0) goto Lb6
            r14 = 1
            goto Lb7
        Lb6:
            r14 = 0
        Lb7:
            r12 = r12 & r14
        Lb8:
            if (r12 == 0) goto Lc1
            if (r15 == 0) goto Lc1
            r14 = 1
            r2.put(r15, r14)
            goto Le7
        Lc1:
            if (r11 == 0) goto Le7
            r11 = 0
            r2.put(r15, r11)
            r11 = 0
        Lc8:
            if (r11 >= r3) goto Le7
            java.lang.Object r14 = r1.get(r11)
            androidx.appcompat.view.menu.h r14 = (androidx.appcompat.view.menu.h) r14
            int r13 = r14.f29458b
            if (r13 != r15) goto Le1
            int r13 = r14.f29478x
            r0 = 32
            r13 = r13 & r0
            if (r13 != r0) goto Ldd
            int r5 = r5 + 1
        Ldd:
            r0 = 0
            r14.e(r0)
        Le1:
            int r11 = r11 + 1
            r13 = 0
            r0 = r17
            goto Lc8
        Le7:
            if (r12 == 0) goto Leb
            int r5 = r5 + (-1)
        Leb:
            r10.e(r12)
            goto L8a
        Lef:
            r0 = 0
            r10.e(r0)
        Lf3:
            int r3 = r3 + 1
            r13 = 2
            r0 = r17
            r14 = 1
            goto L5d
        Lfb:
            r16 = r14
            return r16
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(android.content.Context r5, androidx.appcompat.view.menu.f r6) {
            r4 = this;
            r4.f29372b = r5
            android.view.LayoutInflater.from(r5)
            r4.f29373c = r6
            android.content.res.Resources r6 = r5.getResources()
            o.a r5 = p289o.a.a(r5)
            boolean r0 = r4.f29790H
            if (r0 != 0) goto L16
            r0 = 1
            r4.f29804y = r0
        L16:
            android.content.Context r0 = r5.f66242a
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            int r0 = r0 / 2
            r4.f29791L = r0
            int r5 = r5.b()
            r4.f29793Q = r5
            int r5 = r4.f29791L
            boolean r0 = r4.f29804y
            r1 = 0
            if (r0 == 0) goto L5f
            androidx.appcompat.widget.a$d r0 = r4.f29802k
            if (r0 != 0) goto L57
            androidx.appcompat.widget.a$d r0 = new androidx.appcompat.widget.a$d
            android.content.Context r2 = r4.f29371a
            r0.<init>(r4, r2)
            r4.f29802k = r0
            boolean r2 = r4.f29803x
            r3 = 0
            if (r2 == 0) goto L4e
            android.graphics.drawable.Drawable r2 = r4.l
            r0.setImageDrawable(r2)
            r4.l = r1
            r4.f29803x = r3
        L4e:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            androidx.appcompat.widget.a$d r1 = r4.f29802k
            r1.measure(r0, r0)
        L57:
            androidx.appcompat.widget.a$d r0 = r4.f29802k
            int r0 = r0.getMeasuredWidth()
            int r5 = r5 - r0
            goto L61
        L5f:
            r4.f29802k = r1
        L61:
            r4.f29792M = r5
            android.util.DisplayMetrics r4 = r6.getDisplayMetrics()
            float r4 = r4.density
            return
    }

    public final boolean m() {
            r0 = this;
            androidx.appcompat.widget.a$e r0 = r0.f29796V
            if (r0 == 0) goto Lc
            boolean r0 = r0.b()
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final boolean n() {
            r4 = this;
            boolean r0 = r4.f29804y
            if (r0 == 0) goto L3c
            boolean r0 = r4.m()
            if (r0 != 0) goto L3c
            androidx.appcompat.view.menu.f r0 = r4.f29373c
            if (r0 == 0) goto L3c
            androidx.appcompat.view.menu.k r1 = r4.f29378h
            if (r1 == 0) goto L3c
            androidx.appcompat.widget.a$c r1 = r4.f29798X
            if (r1 != 0) goto L3c
            r0.i()
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29438j
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            androidx.appcompat.widget.a$e r0 = new androidx.appcompat.widget.a$e
            android.content.Context r1 = r4.f29372b
            androidx.appcompat.view.menu.f r2 = r4.f29373c
            androidx.appcompat.widget.a$d r3 = r4.f29802k
            r0.<init>(r4, r1, r2, r3)
            androidx.appcompat.widget.a$c r1 = new androidx.appcompat.widget.a$c
            r1.<init>(r4, r0)
            r4.f29798X = r1
            androidx.appcompat.view.menu.k r4 = r4.f29378h
            android.view.View r4 = (android.view.View) r4
            r4.post(r1)
            r4 = 1
            return r4
        L3c:
            r4 = 0
            return r4
    }
}
