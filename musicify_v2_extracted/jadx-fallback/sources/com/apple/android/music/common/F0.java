package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class F0 extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.apple.android.music.common.F0.a f40441k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.HashSet f40448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f40449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.music.common.F0.d f40450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f40451j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.apple.android.music.common.F0.d {
        @Override // com.apple.android.music.common.F0.d
        public final boolean a(int r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.common.F0.b> {
        private static final /* synthetic */ com.apple.android.music.common.F0.b[] $VALUES = null;
        public static final com.apple.android.music.common.F0.b END = null;
        public static final com.apple.android.music.common.F0.b MIDDLE = null;
        public static final com.apple.android.music.common.F0.b SOLO = null;
        public static final com.apple.android.music.common.F0.b START = null;

        static {
                com.apple.android.music.common.F0$b r0 = new com.apple.android.music.common.F0$b
                java.lang.String r1 = "SOLO"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.F0.b.SOLO = r0
                com.apple.android.music.common.F0$b r1 = new com.apple.android.music.common.F0$b
                java.lang.String r2 = "START"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.common.F0.b.START = r1
                com.apple.android.music.common.F0$b r2 = new com.apple.android.music.common.F0$b
                java.lang.String r3 = "MIDDLE"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.common.F0.b.MIDDLE = r2
                com.apple.android.music.common.F0$b r3 = new com.apple.android.music.common.F0$b
                java.lang.String r4 = "END"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.common.F0.b.END = r3
                com.apple.android.music.common.F0$b[] r0 = new com.apple.android.music.common.F0.b[]{r0, r1, r2, r3}
                com.apple.android.music.common.F0.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.F0.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.F0$b> r0 = com.apple.android.music.common.F0.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.F0$b r1 = (com.apple.android.music.common.F0.b) r1
                return r1
        }

        public static com.apple.android.music.common.F0.b[] values() {
                com.apple.android.music.common.F0$b[] r0 = com.apple.android.music.common.F0.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.F0$b[] r0 = (com.apple.android.music.common.F0.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f40452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f40453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f40454c;

        public c(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f40452a = r1
                r0.f40453b = r2
                r0.f40454c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        boolean a(int r1);
    }

    static {
            com.apple.android.music.common.F0$a r0 = new com.apple.android.music.common.F0$a
            r0.<init>()
            com.apple.android.music.common.F0.f40441k = r0
            return
    }

    public F0(int r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f40447f = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f40448g = r0
            com.apple.android.music.common.F0$a r0 = com.apple.android.music.common.F0.f40441k
            r1.f40450i = r0
            r0 = 1
            r1.f40451j = r0
            r1.i(r2, r4, r3, r4)
            return
    }

    public F0(int r2, int r3, int r4, int r5) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f40447f = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f40448g = r0
            com.apple.android.music.common.F0$a r0 = com.apple.android.music.common.F0.f40441k
            r1.f40450i = r0
            r0 = 1
            r1.f40451j = r0
            r1.i(r2, r3, r4, r5)
            return
    }

    public F0(android.content.Context r2, int r3) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f40447f = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f40448g = r0
            com.apple.android.music.common.F0$a r0 = com.apple.android.music.common.F0.f40441k
            r1.f40450i = r0
            r0 = 1
            r1.f40451j = r0
            r1.j(r2, r3)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void f(android.graphics.Rect r6, android.view.View r7, androidx.recyclerview.widget.RecyclerView r8, androidx.recyclerview.widget.RecyclerView.z r9) {
            r5 = this;
            super.f(r6, r7, r8, r9)
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            boolean r9 = r9 instanceof androidx.recyclerview.widget.GridLayoutManager.b
            r0 = 0
            r1 = 1
            if (r9 == 0) goto L5b
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r9 = (androidx.recyclerview.widget.GridLayoutManager.b) r9
            r8.getClass()
            int r2 = androidx.recyclerview.widget.RecyclerView.M(r7)
            boolean r3 = r5.f40451j
            if (r3 == 0) goto L4f
            int r9 = r9.f33066f
            int r3 = r5.f40442a
            if (r9 != r3) goto L3b
            com.apple.android.music.common.F0$d r6 = r5.f40450i
            r6.getClass()
            r6 = r1
        L2a:
            int r7 = r5.f40442a
            if (r6 > r7) goto L117
            java.util.HashSet r7 = r5.f40448g
            int r8 = r2 + r6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r7.add(r8)
            int r6 = r6 + r1
            goto L2a
        L3b:
            java.util.HashSet r9 = r5.f40448g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r9 = r9.contains(r2)
            if (r9 == 0) goto L4a
            r6.top = r0
            goto L5b
        L4a:
            int r9 = r5.f40446e
            r6.top = r9
            goto L5b
        L4f:
            com.apple.android.music.common.F0$d r9 = r5.f40450i
            boolean r9 = r9.a(r2)
            if (r9 == 0) goto L5b
            int r9 = r5.f40446e
            r6.top = r9
        L5b:
            androidx.recyclerview.widget.RecyclerView$n r8 = r8.getLayoutManager()
            boolean r9 = r8 instanceof androidx.recyclerview.widget.GridLayoutManager
            r2 = -1
            if (r9 == 0) goto L78
            androidx.recyclerview.widget.GridLayoutManager r8 = (androidx.recyclerview.widget.GridLayoutManager) r8
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r9 = (androidx.recyclerview.widget.GridLayoutManager.b) r9
            com.apple.android.music.common.F0$c r0 = new com.apple.android.music.common.F0$c
            int r8 = r8.f33058i0
            int r3 = r9.f33065e
            int r9 = r9.f33066f
            r0.<init>(r8, r3, r9)
            goto La5
        L78:
            boolean r9 = r8 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r9 == 0) goto L83
            com.apple.android.music.common.F0$c r8 = new com.apple.android.music.common.F0$c
            r8.<init>(r1, r0, r1)
            r0 = r8
            goto La5
        L83:
            boolean r9 = r8 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r9 == 0) goto L153
            androidx.recyclerview.widget.StaggeredGridLayoutManager r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r8
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            com.apple.android.music.common.F0$c r0 = new com.apple.android.music.common.F0$c
            int r8 = r8.f33316M
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r3 = r9.f33348e
            if (r3 != 0) goto L99
            r3 = r2
            goto L9b
        L99:
            int r3 = r3.f33370e
        L9b:
            boolean r9 = r9.f33349f
            if (r9 == 0) goto La1
            r9 = r8
            goto La2
        La1:
            r9 = r1
        La2:
            r0.<init>(r8, r3, r9)
        La5:
            int r8 = r0.f40454c
            int r9 = r0.f40453b
            int r0 = r0.f40452a
            if (r0 != r8) goto Lb0
            com.apple.android.music.common.F0$b r0 = com.apple.android.music.common.F0.b.SOLO
            goto Lbe
        Lb0:
            if (r9 != 0) goto Lb5
            com.apple.android.music.common.F0$b r0 = com.apple.android.music.common.F0.b.START
            goto Lbe
        Lb5:
            int r3 = r9 + r8
            if (r3 != r0) goto Lbc
            com.apple.android.music.common.F0$b r0 = com.apple.android.music.common.F0.b.END
            goto Lbe
        Lbc:
            com.apple.android.music.common.F0$b r0 = com.apple.android.music.common.F0.b.MIDDLE
        Lbe:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r3 = r3.getBoolean(r4)
            int r8 = r8 - r1
            com.apple.android.music.common.F0$b r4 = com.apple.android.music.common.F0.b.START
            if (r0 != r4) goto Lec
            if (r3 == 0) goto Le1
            int r7 = r5.f40443b
            r6.right = r7
            int[] r5 = r5.f40449h
            r5 = r5[r8]
            r6.left = r5
            return
        Le1:
            int r7 = r5.f40443b
            r6.left = r7
            int[] r5 = r5.f40449h
            r5 = r5[r8]
            r6.right = r5
            return
        Lec:
            com.apple.android.music.common.F0$b r4 = com.apple.android.music.common.F0.b.SOLO
            if (r0 != r4) goto L10e
            int r7 = androidx.recyclerview.widget.RecyclerView.M(r7)
            int r4 = r5.f40447f
            if (r7 < r4) goto L10e
            if (r4 == r2) goto L10e
            if (r3 == 0) goto L105
            int r7 = r5.f40444c
            r6.right = r7
            int r5 = r5.f40443b
            r6.left = r5
            return
        L105:
            int r7 = r5.f40444c
            r6.left = r7
            int r5 = r5.f40443b
            r6.right = r5
            return
        L10e:
            com.apple.android.music.common.F0$b r7 = com.apple.android.music.common.F0.b.END
            if (r0 == r7) goto L118
            com.apple.android.music.common.F0$b r2 = com.apple.android.music.common.F0.b.MIDDLE
            if (r0 != r2) goto L117
            goto L118
        L117:
            return
        L118:
            if (r0 != r7) goto L126
            if (r3 == 0) goto L121
            int r7 = r5.f40443b
            r6.left = r7
            goto L137
        L121:
            int r7 = r5.f40443b
            r6.right = r7
            goto L137
        L126:
            if (r3 == 0) goto L130
            int r8 = r8 + r9
            int[] r7 = r5.f40449h
            r7 = r7[r8]
            r6.left = r7
            goto L137
        L130:
            int r8 = r8 + r9
            int[] r7 = r5.f40449h
            r7 = r7[r8]
            r6.right = r7
        L137:
            if (r3 == 0) goto L146
            int r7 = r5.f40445d
            int r7 = r7 * 2
            int r9 = r9 - r1
            int[] r5 = r5.f40449h
            r5 = r5[r9]
            int r7 = r7 - r5
            r6.right = r7
            return
        L146:
            int r7 = r5.f40445d
            int r7 = r7 * 2
            int r9 = r9 - r1
            int[] r5 = r5.f40449h
            r5 = r5[r9]
            int r7 = r7 - r5
            r6.left = r7
            return
        L153:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r6 = "Bad layout params"
            r5.<init>(r6)
            throw r5
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void g(android.graphics.Canvas r1, androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            r0 = this;
            return
    }

    public final void i(int r7, int r8, int r9, int r10) {
            r6 = this;
            r0 = 1
            r6.f40442a = r7
            r6.f40444c = r8
            r6.f40443b = r10
            int r9 = r9 / 2
            r6.f40445d = r9
            r6.f40446e = r9
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r7 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r7 = r7.getResources()
            android.util.DisplayMetrics r7 = r7.getDisplayMetrics()
            int r7 = r7.widthPixels
            int r8 = r6.f40442a
            int[] r9 = new int[r8]
            r6.f40449h = r9
            r10 = 0
            if (r8 > r0) goto L2b
            int r6 = r6.f40443b
            r9[r10] = r6
            return
        L2b:
            int r1 = r6.f40443b
            int r2 = r1 * 2
            int r2 = r7 - r2
            int r3 = r6.f40445d
            int r4 = r3 * 2
            int r5 = r8 + (-1)
            int r5 = r5 * r4
            int r2 = r2 - r5
            int r2 = r2 / r8
            int r7 = r7 / r8
            int r1 = r1 + r2
            int r1 = r1 + r3
            int r8 = r7 - r1
            int r8 = r8 + r3
            r9[r10] = r8
            r8 = r0
        L43:
            int r9 = r6.f40442a
            if (r8 >= r9) goto L59
            int r9 = r6.f40445d
            int r10 = r9 * 2
            int r10 = r10 + r2
            int r1 = r1 + r10
            int[] r10 = r6.f40449h
            int r3 = r8 + 1
            int r4 = r3 * r7
            int r4 = r4 - r1
            int r4 = r4 + r9
            r10[r8] = r4
            r8 = r3
            goto L43
        L59:
            return
    }

    public final void j(android.content.Context r3, int r4) {
            r2 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L25
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131166195(0x7f0703f3, float:1.7946628E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            android.content.res.Resources r3 = r3.getResources()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r3 = r3.getDimension(r1)
            int r3 = (int) r3
            goto L32
        L25:
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = r3.getDimension(r0)
            int r0 = (int) r3
            r3 = r0
        L32:
            r2.i(r4, r3, r0, r3)
            return
    }
}
