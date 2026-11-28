package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class d extends androidx.recyclerview.widget.RecyclerView.f<Z6.d.b> implements Z6.f.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Z6.f f28203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.C3568x f28204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p119f8.g f28205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.common.R0 f28210k;
    public p338q8.InterfaceC6171w0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public N8.d f28211m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p239l7.b f28212n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final java.lang.String f28213o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView.t f28214p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.apple.android.music.common.views.C3551l0 f28215q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Z6.d.a f28216r;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z6.d f28217a;

        public a(Z6.d r1) {
                r0 = this;
                r0.<init>()
                r0.f28217a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                Z6.d r1 = r1.f28217a
                N8.d r1 = r1.f28211m
                if (r1 == 0) goto Lf
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto Lf
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r1.a(r2)
            Lf:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                Z6.d r1 = r1.f28217a
                N8.d r1 = r1.f28211m
                if (r1 == 0) goto Lf
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto Lf
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r1.m(r2)
            Lf:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public java.lang.Object f28218A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public androidx.databinding.ViewDataBinding f28219u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public java.util.ArrayList f28220v;
        public java.lang.String w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.t f28221x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public com.apple.android.music.common.views.C3551l0 f28222y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView f28223z;

        public static androidx.recyclerview.widget.RecyclerView t(android.view.View r3) {
                boolean r0 = r3 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L7
                androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
                return r3
            L7:
                boolean r0 = r3 instanceof android.view.ViewGroup
                if (r0 != 0) goto Lc
                goto L23
            Lc:
                android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                int r0 = r3.getChildCount()
                r1 = 0
            L13:
                if (r1 >= r0) goto L23
                android.view.View r2 = r3.getChildAt(r1)
                androidx.recyclerview.widget.RecyclerView r2 = t(r2)
                if (r2 == 0) goto L20
                return r2
            L20:
                int r1 = r1 + 1
                goto L13
            L23:
                r3 = 0
                return r3
        }

        public static java.lang.String u(com.apple.android.music.model.CollectionItemView r4) {
                boolean r0 = r4 instanceof com.apple.android.music.model.PageModule
                java.lang.String r1 = ":"
                if (r0 == 0) goto L70
                r0 = r4
                com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
                java.lang.String r2 = r4.getId()
                if (r2 != 0) goto L2d
                java.lang.String r2 = r4.getSectionName()
                if (r2 != 0) goto L2d
                java.lang.String r2 = r4.getNameRaw()
                if (r2 != 0) goto L2d
                java.lang.String r2 = r0.getRecoId()
                if (r2 != 0) goto L2d
                java.lang.String r2 = r0.getModuleType()
                if (r2 != 0) goto L2d
                java.lang.String r2 = r0.getTitle()
                if (r2 == 0) goto L70
            L2d:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = r4.getId()
                r2.append(r3)
                r2.append(r1)
                java.lang.String r3 = r4.getSectionName()
                r2.append(r3)
                r2.append(r1)
                java.lang.String r4 = r4.getNameRaw()
                r2.append(r4)
                r2.append(r1)
                java.lang.String r4 = r0.getRecoId()
                r2.append(r4)
                r2.append(r1)
                java.lang.String r4 = r0.getModuleType()
                r2.append(r4)
                r2.append(r1)
                java.lang.String r4 = r0.getTitle()
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                return r4
            L70:
                java.lang.String r0 = r4.getId()
                if (r0 != 0) goto L85
                java.lang.String r0 = r4.getNameRaw()
                if (r0 != 0) goto L85
                java.lang.String r0 = r4.getSectionName()
                if (r0 == 0) goto L83
                goto L85
            L83:
                r4 = 0
                return r4
            L85:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = r4.getId()
                r0.append(r2)
                r0.append(r1)
                java.lang.String r2 = r4.getNameRaw()
                r0.append(r2)
                r0.append(r1)
                java.lang.String r4 = r4.getSectionName()
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }

        public final void s(com.apple.android.music.model.CollectionItemView r5, com.apple.android.music.common.R0 r6, p338q8.InterfaceC6171w0 r7, p119f8.g r8) {
                r4 = this;
                androidx.databinding.ViewDataBinding r0 = r4.f28219u
                r1 = 92
                r0.j0(r1, r5)
                boolean r1 = r5.isGroupedCollection()
                java.util.ArrayList r2 = r4.f28220v
                if (r1 == 0) goto L38
                boolean r1 = r5 instanceof com.apple.android.music.model.PageModule
                if (r1 == 0) goto L38
                r1 = r5
                com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
                java.util.List r3 = r1.getContentItems()
                if (r3 == 0) goto L38
                java.util.List r5 = r1.getContentItems()
                java.util.Iterator r5 = r5.iterator()
            L24:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L3f
                java.lang.Object r1 = r5.next()
                com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
                java.lang.String r1 = r1.getId()
                r2.add(r1)
                goto L24
            L38:
                java.lang.String r5 = r5.getId()
                r2.add(r5)
            L3f:
                r5 = 95
                r0.j0(r5, r6)
                int r5 = r4.c()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r6 = 336(0x150, float:4.71E-43)
                r0.j0(r6, r5)
                r5 = 45
                r0.j0(r5, r7)
                r5 = 0
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r6 = 294(0x126, float:4.12E-43)
                r0.j0(r6, r5)
                r5 = 420(0x1a4, float:5.89E-43)
                r0.j0(r5, r8)
                androidx.recyclerview.widget.RecyclerView$t r4 = r4.f28221x
                r5 = 357(0x165, float:5.0E-43)
                r0.j0(r5, r4)
                r0.n()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.D
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = super.toString()
                r0.append(r1)
                java.lang.String r1 = " context = "
                r0.append(r1)
                java.lang.String r2 = r2.w
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        public final java.lang.String v() {
                r1 = this;
                java.lang.Object r1 = r1.f28218A
                boolean r0 = r1 instanceof com.apple.android.music.model.CollectionItemView
                if (r0 == 0) goto Ld
                com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
                java.lang.String r1 = u(r1)
                return r1
            Ld:
                boolean r0 = r1 instanceof java.util.List
                if (r0 == 0) goto L25
                java.util.List r1 = (java.util.List) r1
                int r0 = r1.size()
                if (r0 <= 0) goto L2c
                r0 = 0
                java.lang.Object r1 = r1.get(r0)
                com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
                java.lang.String r1 = u(r1)
                return r1
            L25:
                if (r1 == 0) goto L2c
                java.lang.String r1 = r1.toString()
                return r1
            L2c:
                r1 = 0
                return r1
        }

        public final void w(java.lang.Object r3) {
                r2 = this;
                r2.f28218A = r3
                androidx.recyclerview.widget.RecyclerView r3 = r2.f28223z
                if (r3 == 0) goto L2f
                com.apple.android.music.common.views.l0 r0 = r2.f28222y
                if (r0 == 0) goto L2f
                java.lang.String r2 = r2.v()
                if (r2 != 0) goto L11
                goto L2f
            L11:
                androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
                if (r3 != 0) goto L18
                goto L2f
            L18:
                java.util.HashMap r1 = r0.f42611b
                java.lang.Object r1 = r1.get(r2)
                android.os.Parcelable r1 = (android.os.Parcelable) r1
                if (r1 == 0) goto L26
                r3.v0(r1)
                goto L2a
            L26:
                r1 = 0
                r3.H0(r1)
            L2a:
                java.util.HashSet r3 = r0.f42610a
                r3.remove(r2)
            L2f:
                return
        }
    }

    public d(android.content.Context r2, Z6.f r3, com.apple.android.music.common.C3568x r4, com.apple.android.music.common.views.C3551l0 r5) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Unknown!"
            r1.f28213o = r0
            Z6.d$a r0 = new Z6.d$a
            r0.<init>(r1)
            r1.f28216r = r0
            r1.f28203d = r3
            r1.f28204e = r4
            q8.W2 r3 = new q8.W2
            r3.<init>()
            r1.l = r3
            if (r2 == 0) goto L5b
            boolean r3 = r2 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r4 = 0
            if (r3 == 0) goto L3b
            r3 = r2
            com.apple.android.music.common.activity.TopNavigationActivity r3 = (com.apple.android.music.common.activity.TopNavigationActivity) r3
            com.apple.android.music.common.BaseActivityFragment r3 = r3.Y0()
            if (r3 == 0) goto L46
            boolean r0 = r3 instanceof com.apple.android.music.library.fragments.LibraryDetailsFragment
            if (r0 != 0) goto L46
            boolean r0 = r3 instanceof com.apple.android.music.library2.LibraryTabbedContentFragment
            if (r0 != 0) goto L46
            boolean r0 = r3 instanceof com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment
            if (r0 == 0) goto L36
            goto L46
        L36:
            N8.d r4 = r3.getMetricImpressionLogger()
            goto L46
        L3b:
            boolean r3 = r2 instanceof N8.q
            if (r3 == 0) goto L46
            r3 = r2
            N8.q r3 = (N8.q) r3
            N8.d r4 = r3.getMetricImpressionLogger()
        L46:
            if (r4 == 0) goto L4a
            r1.f28211m = r4
        L4a:
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.f28213o = r2
            androidx.recyclerview.widget.RecyclerView$t r2 = new androidx.recyclerview.widget.RecyclerView$t
            r2.<init>()
            r1.f28214p = r2
        L5b:
            r1.f28215q = r5
            return
    }

    public void A(Z6.f r2) {
            r1 = this;
            Z6.f r0 = r1.f28203d
            if (r0 == 0) goto L7
            r0.removeObserver(r1)
        L7:
            if (r2 == 0) goto Lc
            r2.addObserver(r1)
        Lc:
            r1.f28203d = r2
            return
    }

    public void B(boolean r3) {
            r2 = this;
            r2.f28206g = r3
            r3 = 1
            java.lang.String r0 = "BRVAdapter1"
            java.lang.String r1 = "notifyDataSetChanged:"
            p080dc.c.d(r0, r1, r3)
            r2.g()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            Z6.f r0 = r0.f28203d
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r2) {
            r1 = this;
            Z6.f r0 = r1.f28203d
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r2)
            com.apple.android.music.common.x r1 = r1.f28204e
            int r1 = r1.d(r2, r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public void k(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            N8.d r0 = r1.f28211m
            if (r0 == 0) goto Lc
            r0.a(r2)
            Z6.d$a r0 = r1.f28216r
            r2.addOnAttachStateChangeListener(r0)
        Lc:
            Z6.f r2 = r1.f28203d
            if (r2 == 0) goto L13
            r2.addObserver(r1)
        L13:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public /* bridge */ /* synthetic */ void l(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
            r0 = this;
            Z6.d$b r1 = (Z6.d.b) r1
            r0.y(r1, r2)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
            r3 = this;
            com.apple.android.music.common.x r0 = r3.f28204e
            int r5 = r0.b(r5)
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 0
            q8.w0 r2 = r3.l
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r0, r5, r4, r1, r2)
            Z6.d$b r5 = new Z6.d$b
            android.view.View r0 = r4.f30564d
            r5.<init>(r0)
            java.lang.String r0 = ""
            r5.w = r0
            r5.f28219u = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f28220v = r0
            java.lang.String r0 = r3.f28213o
            r5.w = r0
            androidx.recyclerview.widget.RecyclerView$t r0 = r3.f28214p
            r5.f28221x = r0
            com.apple.android.music.common.views.l0 r3 = r3.f28215q
            r5.f28222y = r3
            android.view.View r4 = r4.f30564d
            androidx.recyclerview.widget.RecyclerView r4 = Z6.d.b.t(r4)
            r5.f28223z = r4
            if (r4 == 0) goto L49
            if (r3 == 0) goto L49
            com.apple.android.music.common.views.k0 r0 = new com.apple.android.music.common.views.k0
            r0.<init>(r3, r5)
            r4.j(r0)
        L49:
            return r5
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            N8.d r0 = r1.f28211m
            if (r0 == 0) goto Lc
            r0.m(r2)
            Z6.d$a r0 = r1.f28216r
            r2.removeOnAttachStateChangeListener(r0)
        Lc:
            Z6.f r2 = r1.f28203d
            if (r2 == 0) goto L13
            r2.removeObserver(r1)
        L13:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(androidx.recyclerview.widget.RecyclerView.D r2) {
            r1 = this;
            Z6.d$b r2 = (Z6.d.b) r2
            androidx.recyclerview.widget.RecyclerView r1 = r2.f28223z
            if (r1 == 0) goto Ld
            com.apple.android.music.common.views.l0 r0 = r2.f28222y
            if (r0 == 0) goto Ld
            r0.a(r1, r2)
        Ld:
            r1 = 0
            r2.f28218A = r1
            return
    }

    public final com.apple.android.music.common.R0 w(android.content.Context r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f28210k
            if (r0 != 0) goto L1d
            q8.w0 r0 = r2.l
            if (r0 == 0) goto L10
            Z6.f r1 = r2.f28203d
            com.apple.android.music.common.R0 r0 = r0.f(r3, r1)
            r2.f28210k = r0
        L10:
            com.apple.android.music.common.R0 r0 = r2.f28210k
            if (r0 != 0) goto L1d
            com.apple.android.music.common.r r0 = new com.apple.android.music.common.r
            Z6.f r1 = r2.f28203d
            r0.<init>(r3, r1)
            r2.f28210k = r0
        L1d:
            com.apple.android.music.common.R0 r2 = r2.f28210k
            return r2
    }

    public final void x(int r11, com.apple.android.music.model.CollectionItemView r12) {
            r10 = this;
            N8.d r0 = r10.f28211m
            if (r0 == 0) goto Lbb
            if (r12 == 0) goto Lbb
            boolean r0 = r12.isImpressionEnabled()
            if (r0 == 0) goto Lbb
            boolean r0 = r12.isGroupedCollection()
            if (r0 != 0) goto L8a
            N8.d r0 = r10.f28211m
            if (r0 != 0) goto L18
            goto Lbb
        L18:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            java.lang.String r2 = r12.getId()
            r3 = 0
            java.lang.String r4 = java.lang.String.valueOf(r3)
            int r5 = r12.getContentType()
            N8.c$c r6 = N8.c.Companion
            r6.getClass()
            java.lang.String r5 = N8.c.C0128c.a(r5)
            boolean r6 = r12 instanceof com.apple.android.music.model.Playlist
            r7 = 0
            if (r6 != 0) goto L46
            boolean r6 = r12 instanceof com.apple.android.music.model.Album
            if (r6 == 0) goto L43
            goto L46
        L43:
            r12 = r7
            r6 = r12
            goto L52
        L46:
            java.lang.String r6 = r12.getTitle()
            int r12 = r12.getContentType()
            java.lang.String r12 = N8.c.C0128c.a(r12)
        L52:
            N8.d r10 = r10.f28211m
            N8.c r8 = new N8.c
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r8.f13212a = r2
            r8.f13213b = r3
            r8.f13214c = r4
            r8.f13215d = r5
            r8.f13216e = r11
            r8.f13217f = r0
            r8.f13218g = r7
            r8.f13220i = r7
            r8.f13221j = r7
            r8.f13224n = r6
            r8.f13225o = r12
            r8.f13222k = r1
            r8.f13226p = r7
            r8.f13227q = r7
            r8.f13228r = r3
            r8.f13229s = r3
            r8.l = r7
            r8.f13223m = r7
            r8.f13219h = r7
            r8.f13230t = r7
            r10.h(r8, r7)
            return
        L8a:
            boolean r0 = r12 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto Lbb
            com.apple.android.music.model.PageModule r12 = (com.apple.android.music.model.PageModule) r12
            java.util.List r0 = r12.getContentItems()
            if (r0 == 0) goto Lbb
            java.util.List r12 = r12.getContentItems()
            java.util.Iterator r12 = r12.iterator()
        L9e:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r12.next()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            N8.d r1 = r10.f28211m
            java.lang.String r5 = r0.getId()
            int r4 = r0.getContentType()
            r6 = 0
            r3 = 0
            r2 = r11
            r1.g(r2, r3, r4, r5, r6)
            goto L9e
        Lbb:
            return
    }

    public void y(Z6.d.b r6, int r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding r0 = r6.f28219u
            android.view.View r0 = r0.f30564d
            android.content.Context r0 = r0.getContext()
            boolean r1 = r5.f28207h
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.databinding.ViewDataBinding r2 = r6.f28219u
            r3 = 13
            r2.j0(r3, r1)
            boolean r1 = r5.f28206g
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3 = 219(0xdb, float:3.07E-43)
            r2.j0(r3, r1)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r3 = 254(0xfe, float:3.56E-43)
            r2.j0(r3, r1)
            boolean r1 = r5.f28208i
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3 = 239(0xef, float:3.35E-43)
            r2.j0(r3, r1)
            int r1 = r5.f28209j
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3 = 175(0xaf, float:2.45E-43)
            r2.j0(r3, r1)
            q8.w0 r1 = r5.l
            Z6.f r3 = r5.f28203d
            boolean r1 = r1.n(r3)
            if (r1 == 0) goto L9b
            Z6.f r1 = r5.f28203d
            java.util.List r1 = r1.getGroupedCollectionItemAtIndex(r7)
            java.util.Iterator r3 = r1.iterator()
        L51:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L61
            java.lang.Object r4 = r3.next()
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r5.x(r7, r4)
            goto L51
        L61:
            com.apple.android.music.common.R0 r7 = r5.w(r0)
            q8.w0 r0 = r5.l
            f8.g r5 = r5.f28205f
            r3 = 85
            r2.j0(r3, r1)
            r3 = 95
            r2.j0(r3, r7)
            int r7 = r6.c()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r3 = 336(0x150, float:4.71E-43)
            r2.j0(r3, r7)
            r7 = 45
            r2.j0(r7, r0)
            r7 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r0 = 294(0x126, float:4.12E-43)
            r2.j0(r0, r7)
            r7 = 420(0x1a4, float:5.89E-43)
            r2.j0(r7, r5)
            r2.n()
            r6.w(r1)
            return
        L9b:
            Z6.f r1 = r5.f28203d
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r7)
            boolean r3 = r1 instanceof com.apple.android.music.model.Playlist
            if (r3 == 0) goto Lb5
            r3 = r1
            com.apple.android.music.model.Playlist r3 = (com.apple.android.music.model.Playlist) r3
            boolean r3 = r3.isCollaborative()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4 = 210(0xd2, float:2.94E-43)
            r2.j0(r4, r3)
        Lb5:
            l7.b r3 = r5.f28212n
            if (r3 == 0) goto Ldf
            if (r1 == 0) goto Ldf
            boolean r4 = r5.f28206g
            if (r4 != 0) goto Lc3
            boolean r4 = r5.f28207h
            if (r4 == 0) goto Ldf
        Lc3:
            boolean r3 = r3.d(r7)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4 = 206(0xce, float:2.89E-43)
            r2.j0(r4, r3)
            l7.b r3 = r5.f28212n
            boolean r3 = r3.m(r7)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4 = 233(0xe9, float:3.27E-43)
            r2.j0(r4, r3)
        Ldf:
            if (r1 == 0) goto Lef
            com.apple.android.music.common.R0 r0 = r5.w(r0)
            q8.w0 r2 = r5.l
            f8.g r3 = r5.f28205f
            r6.s(r1, r0, r2, r3)
            r5.x(r7, r1)
        Lef:
            if (r1 == 0) goto L108
            android.view.View r5 = r6.f33215a
            android.view.ViewGroup$LayoutParams r7 = r5.getLayoutParams()
            boolean r7 = r7 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.c
            if (r7 == 0) goto L108
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r5
            boolean r7 = r1 instanceof com.apple.android.music.model.ConnectPost
            if (r7 != 0) goto L108
            r7 = 1
            r5.f33349f = r7
        L108:
            r6.w(r1)
            return
    }

    public final void z(com.apple.android.music.common.R0 r2) {
            r1 = this;
            r1.f28210k = r2
            boolean r0 = r2 instanceof p239l7.b
            if (r0 == 0) goto La
            l7.b r2 = (p239l7.b) r2
            r1.f28212n = r2
        La:
            return
    }
}
