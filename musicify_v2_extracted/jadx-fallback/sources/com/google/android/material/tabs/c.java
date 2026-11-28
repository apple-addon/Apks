package com.google.android.material.tabs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.tabs.TabLayout f55174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.viewpager2.widget.ViewPager2 f55175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f55177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.tabs.c.b f55178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView.f<?> f55179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f55180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.tabs.c.C0639c f55181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.material.tabs.c.d f55182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.material.tabs.c.a f55183j;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.RecyclerView.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.tabs.c f55184a;

        public a(com.google.android.material.tabs.c r1) {
                r0 = this;
                r0.f55184a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
                r0 = this;
                com.google.android.material.tabs.c r0 = r0.f55184a
                r0.c()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int r1, int r2) {
                r0 = this;
                com.google.android.material.tabs.c r0 = r0.f55184a
                r0.c()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.android.material.tabs.c r0 = r0.f55184a
                r0.c()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int r1, int r2) {
                r0 = this;
                com.google.android.material.tabs.c r0 = r0.f55184a
                r0.c()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int r1, int r2) {
                r0 = this;
                com.google.android.material.tabs.c r0 = r0.f55184a
                r0.c()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int r1, int r2) {
                r0 = this;
                com.google.android.material.tabs.c r0 = r0.f55184a
                r0.c()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void b(com.google.android.material.tabs.TabLayout.g r1, int r2);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0639c extends androidx.viewpager2.widget.ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> f55185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55187c;

        public C0639c(com.google.android.material.tabs.TabLayout r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f55185a = r0
                r2 = 0
                r1.f55187c = r2
                r1.f55186b = r2
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void a(int r2) {
                r1 = this;
                int r0 = r1.f55187c
                r1.f55186b = r0
                r1.f55187c = r2
                java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> r2 = r1.f55185a
                java.lang.Object r2 = r2.get()
                com.google.android.material.tabs.TabLayout r2 = (com.google.android.material.tabs.TabLayout) r2
                if (r2 == 0) goto L14
                int r1 = r1.f55187c
                r2.f55139z0 = r1
            L14:
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void b(float r7, int r8, int r9) {
                r6 = this;
                java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> r9 = r6.f55185a
                java.lang.Object r9 = r9.get()
                r0 = r9
                com.google.android.material.tabs.TabLayout r0 = (com.google.android.material.tabs.TabLayout) r0
                if (r0 == 0) goto L29
                int r9 = r6.f55187c
                r1 = 0
                r2 = 2
                r3 = 1
                if (r9 != r2) goto L1a
                int r4 = r6.f55186b
                if (r4 != r3) goto L17
                goto L1a
            L17:
                r4 = r3
                r3 = r1
                goto L1b
            L1a:
                r4 = r3
            L1b:
                if (r9 != r2) goto L23
                int r6 = r6.f55186b
                if (r6 == 0) goto L22
                goto L23
            L22:
                r4 = r1
            L23:
                r5 = 0
                r2 = r7
                r1 = r8
                r0.n(r1, r2, r3, r4, r5)
            L29:
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int r4) {
                r3 = this;
                java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> r0 = r3.f55185a
                java.lang.Object r0 = r0.get()
                com.google.android.material.tabs.TabLayout r0 = (com.google.android.material.tabs.TabLayout) r0
                if (r0 == 0) goto L2c
                int r1 = r0.getSelectedTabPosition()
                if (r1 == r4) goto L2c
                int r1 = r0.getTabCount()
                if (r4 >= r1) goto L2c
                int r1 = r3.f55187c
                if (r1 == 0) goto L24
                r2 = 2
                if (r1 != r2) goto L22
                int r3 = r3.f55186b
                if (r3 != 0) goto L22
                goto L24
            L22:
                r3 = 0
                goto L25
            L24:
                r3 = 1
            L25:
                com.google.android.material.tabs.TabLayout$g r4 = r0.h(r4)
                r0.l(r4, r3)
            L2c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements com.google.android.material.tabs.TabLayout.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.viewpager2.widget.ViewPager2 f55188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f55189b;

        public d(androidx.viewpager2.widget.ViewPager2 r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f55188a = r1
                r0.f55189b = r2
                return
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a(com.google.android.material.tabs.TabLayout.g r2) {
                r1 = this;
                int r2 = r2.f55153d
                boolean r0 = r1.f55189b
                androidx.viewpager2.widget.ViewPager2 r1 = r1.f55188a
                r1.d(r2, r0)
                return
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(com.google.android.material.tabs.TabLayout.g r1) {
                r0 = this;
                return
        }
    }

    public c(com.google.android.material.tabs.TabLayout r1, androidx.viewpager2.widget.ViewPager2 r2, boolean r3, com.google.android.material.tabs.c.b r4) {
            r0 = this;
            r0.<init>()
            r0.f55174a = r1
            r0.f55175b = r2
            r1 = 1
            r0.f55176c = r1
            r0.f55177d = r3
            r0.f55178e = r4
            return
    }

    public final void a() {
            r8 = this;
            boolean r0 = r8.f55180g
            if (r0 != 0) goto L50
            androidx.viewpager2.widget.ViewPager2 r0 = r8.f55175b
            androidx.recyclerview.widget.RecyclerView$f r1 = r0.getAdapter()
            r8.f55179f = r1
            if (r1 == 0) goto L48
            r1 = 1
            r8.f55180g = r1
            com.google.android.material.tabs.c$c r1 = new com.google.android.material.tabs.c$c
            com.google.android.material.tabs.TabLayout r2 = r8.f55174a
            r1.<init>(r2)
            r8.f55181h = r1
            r0.b(r1)
            com.google.android.material.tabs.c$d r1 = new com.google.android.material.tabs.c$d
            boolean r3 = r8.f55177d
            r1.<init>(r0, r3)
            r8.f55182i = r1
            r2.a(r1)
            boolean r1 = r8.f55176c
            if (r1 == 0) goto L39
            com.google.android.material.tabs.c$a r1 = new com.google.android.material.tabs.c$a
            r1.<init>(r8)
            r8.f55183j = r1
            androidx.recyclerview.widget.RecyclerView$f<?> r3 = r8.f55179f
            r3.t(r1)
        L39:
            r8.c()
            int r3 = r0.getCurrentItem()
            r4 = 0
            r5 = 1
            r6 = 1
            r7 = 1
            r2.n(r3, r4, r5, r6, r7)
            return
        L48:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "TabLayoutMediator attached before ViewPager2 has an adapter"
            r8.<init>(r0)
            throw r8
        L50:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "TabLayoutMediator is already attached"
            r8.<init>(r0)
            throw r8
    }

    public final void b() {
            r3 = this;
            boolean r0 = r3.f55176c
            r1 = 0
            if (r0 == 0) goto L10
            androidx.recyclerview.widget.RecyclerView$f<?> r0 = r3.f55179f
            if (r0 == 0) goto L10
            com.google.android.material.tabs.c$a r2 = r3.f55183j
            r0.v(r2)
            r3.f55183j = r1
        L10:
            com.google.android.material.tabs.c$d r0 = r3.f55182i
            com.google.android.material.tabs.TabLayout r2 = r3.f55174a
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$c> r2 = r2.f55128q0
            r2.remove(r0)
            com.google.android.material.tabs.c$c r0 = r3.f55181h
            androidx.viewpager2.widget.ViewPager2 r2 = r3.f55175b
            androidx.viewpager2.widget.a r2 = r2.f33964c
            java.util.ArrayList r2 = r2.f33991a
            r2.remove(r0)
            r3.f55182i = r1
            r3.f55181h = r1
            r3.f55179f = r1
            r0 = 0
            r3.f55180g = r0
            return
    }

    public final void c() {
            r6 = this;
            com.google.android.material.tabs.TabLayout r0 = r6.f55174a
            r0.k()
            androidx.recyclerview.widget.RecyclerView$f<?> r1 = r6.f55179f
            if (r1 == 0) goto L3f
            int r1 = r1.d()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L20
            com.google.android.material.tabs.TabLayout$g r4 = r0.i()
            com.google.android.material.tabs.c$b r5 = r6.f55178e
            r5.b(r4, r3)
            r0.b(r4, r2)
            int r3 = r3 + 1
            goto Lf
        L20:
            if (r1 <= 0) goto L3f
            int r1 = r0.getTabCount()
            r2 = 1
            int r1 = r1 - r2
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f55175b
            int r6 = r6.getCurrentItem()
            int r6 = java.lang.Math.min(r6, r1)
            int r1 = r0.getSelectedTabPosition()
            if (r6 == r1) goto L3f
            com.google.android.material.tabs.TabLayout$g r6 = r0.h(r6)
            r0.l(r6, r2)
        L3f:
            return
    }
}
