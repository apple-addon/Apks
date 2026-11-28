package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends androidx.recyclerview.widget.RecyclerView.n implements androidx.recyclerview.widget.p.g, androidx.recyclerview.widget.RecyclerView.y.b {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f33085M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public androidx.recyclerview.widget.LinearLayoutManager.c f33086Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public androidx.recyclerview.widget.z f33087T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f33088U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f33089V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f33090W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f33091X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final boolean f33092Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f33093Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f33094a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f33095b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public androidx.recyclerview.widget.LinearLayoutManager.d f33096c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final androidx.recyclerview.widget.LinearLayoutManager.a f33097d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final androidx.recyclerview.widget.LinearLayoutManager.b f33098e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f33099f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f33100g0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.z f33101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33105e;

        public a() {
                r0 = this;
                r0.<init>()
                r0.d()
                return
        }

        public final void a() {
                r1 = this;
                boolean r0 = r1.f33104d
                if (r0 == 0) goto Lb
                androidx.recyclerview.widget.z r0 = r1.f33101a
                int r0 = r0.g()
                goto L11
            Lb:
                androidx.recyclerview.widget.z r0 = r1.f33101a
                int r0 = r0.k()
            L11:
                r1.f33103c = r0
                return
        }

        public final void b(android.view.View r2, int r3) {
                r1 = this;
                boolean r0 = r1.f33104d
                if (r0 == 0) goto L14
                androidx.recyclerview.widget.z r0 = r1.f33101a
                int r2 = r0.b(r2)
                androidx.recyclerview.widget.z r0 = r1.f33101a
                int r0 = r0.m()
                int r0 = r0 + r2
                r1.f33103c = r0
                goto L1c
            L14:
                androidx.recyclerview.widget.z r0 = r1.f33101a
                int r2 = r0.e(r2)
                r1.f33103c = r2
            L1c:
                r1.f33102b = r3
                return
        }

        public final void c(android.view.View r5, int r6) {
                r4 = this;
                androidx.recyclerview.widget.z r0 = r4.f33101a
                int r0 = r0.m()
                if (r0 < 0) goto Lc
                r4.b(r5, r6)
                return
            Lc:
                r4.f33102b = r6
                boolean r6 = r4.f33104d
                r1 = 0
                if (r6 == 0) goto L55
                androidx.recyclerview.widget.z r6 = r4.f33101a
                int r6 = r6.g()
                int r6 = r6 - r0
                androidx.recyclerview.widget.z r0 = r4.f33101a
                int r0 = r0.b(r5)
                int r6 = r6 - r0
                androidx.recyclerview.widget.z r0 = r4.f33101a
                int r0 = r0.g()
                int r0 = r0 - r6
                r4.f33103c = r0
                if (r6 <= 0) goto L94
                androidx.recyclerview.widget.z r0 = r4.f33101a
                int r0 = r0.c(r5)
                int r2 = r4.f33103c
                int r2 = r2 - r0
                androidx.recyclerview.widget.z r0 = r4.f33101a
                int r0 = r0.k()
                androidx.recyclerview.widget.z r3 = r4.f33101a
                int r5 = r3.e(r5)
                int r5 = r5 - r0
                int r5 = java.lang.Math.min(r5, r1)
                int r5 = r5 + r0
                int r2 = r2 - r5
                if (r2 >= 0) goto L94
                int r5 = r4.f33103c
                int r0 = -r2
                int r6 = java.lang.Math.min(r6, r0)
                int r6 = r6 + r5
                r4.f33103c = r6
                return
            L55:
                androidx.recyclerview.widget.z r6 = r4.f33101a
                int r6 = r6.e(r5)
                androidx.recyclerview.widget.z r2 = r4.f33101a
                int r2 = r2.k()
                int r2 = r6 - r2
                r4.f33103c = r6
                if (r2 <= 0) goto L94
                androidx.recyclerview.widget.z r3 = r4.f33101a
                int r3 = r3.c(r5)
                int r3 = r3 + r6
                androidx.recyclerview.widget.z r6 = r4.f33101a
                int r6 = r6.g()
                int r6 = r6 - r0
                androidx.recyclerview.widget.z r0 = r4.f33101a
                int r5 = r0.b(r5)
                int r6 = r6 - r5
                androidx.recyclerview.widget.z r5 = r4.f33101a
                int r5 = r5.g()
                int r6 = java.lang.Math.min(r1, r6)
                int r5 = r5 - r6
                int r5 = r5 - r3
                if (r5 >= 0) goto L94
                int r6 = r4.f33103c
                int r5 = -r5
                int r5 = java.lang.Math.min(r2, r5)
                int r6 = r6 - r5
                r4.f33103c = r6
            L94:
                return
        }

        public final void d() {
                r1 = this;
                r0 = -1
                r1.f33102b = r0
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1.f33103c = r0
                r0 = 0
                r1.f33104d = r0
                r1.f33105e = r0
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnchorInfo{mPosition="
                r0.<init>(r1)
                int r1 = r2.f33102b
                r0.append(r1)
                java.lang.String r1 = ", mCoordinate="
                r0.append(r1)
                int r1 = r2.f33103c
                r0.append(r1)
                java.lang.String r1 = ", mLayoutFromEnd="
                r0.append(r1)
                boolean r1 = r2.f33104d
                r0.append(r1)
                java.lang.String r1 = ", mValid="
                r0.append(r1)
                boolean r2 = r2.f33105e
                r1 = 125(0x7d, float:1.75E-43)
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33109d;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33115f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f33116g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f33117h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f33118i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f33119j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.util.List<androidx.recyclerview.widget.RecyclerView.D> f33120k;
        public boolean l;

        public final void a(android.view.View r8) {
                r7 = this;
                java.util.List<androidx.recyclerview.widget.RecyclerView$D> r0 = r7.f33120k
                int r0 = r0.size()
                r1 = 0
                r2 = 2147483647(0x7fffffff, float:NaN)
                r3 = 0
            Lb:
                if (r3 >= r0) goto L41
                java.util.List<androidx.recyclerview.widget.RecyclerView$D> r4 = r7.f33120k
                java.lang.Object r4 = r4.get(r3)
                androidx.recyclerview.widget.RecyclerView$D r4 = (androidx.recyclerview.widget.RecyclerView.D) r4
                android.view.View r4 = r4.f33215a
                android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
                androidx.recyclerview.widget.RecyclerView$o r5 = (androidx.recyclerview.widget.RecyclerView.o) r5
                if (r4 == r8) goto L3e
                androidx.recyclerview.widget.RecyclerView$D r6 = r5.f33269a
                boolean r6 = r6.j()
                if (r6 == 0) goto L28
                goto L3e
            L28:
                androidx.recyclerview.widget.RecyclerView$D r5 = r5.f33269a
                int r5 = r5.d()
                int r6 = r7.f33113d
                int r5 = r5 - r6
                int r6 = r7.f33114e
                int r5 = r5 * r6
                if (r5 >= 0) goto L37
                goto L3e
            L37:
                if (r5 >= r2) goto L3e
                r1 = r4
                if (r5 != 0) goto L3d
                goto L41
            L3d:
                r2 = r5
            L3e:
                int r3 = r3 + 1
                goto Lb
            L41:
                if (r1 != 0) goto L47
                r8 = -1
                r7.f33113d = r8
                return
            L47:
                android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
                androidx.recyclerview.widget.RecyclerView$o r8 = (androidx.recyclerview.widget.RecyclerView.o) r8
                androidx.recyclerview.widget.RecyclerView$D r8 = r8.f33269a
                int r8 = r8.d()
                r7.f33113d = r8
                return
        }

        public final android.view.View b(androidx.recyclerview.widget.RecyclerView.u r5) {
                r4 = this;
                java.util.List<androidx.recyclerview.widget.RecyclerView$D> r0 = r4.f33120k
                if (r0 == 0) goto L37
                int r5 = r0.size()
                r0 = 0
            L9:
                if (r0 >= r5) goto L35
                java.util.List<androidx.recyclerview.widget.RecyclerView$D> r1 = r4.f33120k
                java.lang.Object r1 = r1.get(r0)
                androidx.recyclerview.widget.RecyclerView$D r1 = (androidx.recyclerview.widget.RecyclerView.D) r1
                android.view.View r1 = r1.f33215a
                android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                androidx.recyclerview.widget.RecyclerView$o r2 = (androidx.recyclerview.widget.RecyclerView.o) r2
                androidx.recyclerview.widget.RecyclerView$D r3 = r2.f33269a
                boolean r3 = r3.j()
                if (r3 == 0) goto L24
                goto L32
            L24:
                int r3 = r4.f33113d
                androidx.recyclerview.widget.RecyclerView$D r2 = r2.f33269a
                int r2 = r2.d()
                if (r3 != r2) goto L32
                r4.a(r1)
                return r1
            L32:
                int r0 = r0 + 1
                goto L9
            L35:
                r4 = 0
                return r4
            L37:
                int r0 = r4.f33113d
                android.view.View r5 = r5.e(r0)
                int r0 = r4.f33113d
                int r1 = r4.f33114e
                int r0 = r0 + r1
                r4.f33113d = r0
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static class d implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<androidx.recyclerview.widget.LinearLayoutManager.d> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33123c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<androidx.recyclerview.widget.LinearLayoutManager.d> {
            @Override // android.os.Parcelable.Creator
            public final androidx.recyclerview.widget.LinearLayoutManager.d createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    androidx.recyclerview.widget.LinearLayoutManager$d r1 = new androidx.recyclerview.widget.LinearLayoutManager$d
                    r1.<init>()
                    int r0 = r2.readInt()
                    r1.f33121a = r0
                    int r0 = r2.readInt()
                    r1.f33122b = r0
                    int r2 = r2.readInt()
                    r0 = 1
                    if (r2 != r0) goto L19
                    goto L1a
                L19:
                    r0 = 0
                L1a:
                    r1.f33123c = r0
                    return r1
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.recyclerview.widget.LinearLayoutManager.d[] newArray(int r1) {
                    r0 = this;
                    androidx.recyclerview.widget.LinearLayoutManager$d[] r0 = new androidx.recyclerview.widget.LinearLayoutManager.d[r1]
                    return r0
            }
        }

        static {
                androidx.recyclerview.widget.LinearLayoutManager$d$a r0 = new androidx.recyclerview.widget.LinearLayoutManager$d$a
                r0.<init>()
                androidx.recyclerview.widget.LinearLayoutManager.d.CREATOR = r0
                return
        }

        public d() {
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
                int r2 = r0.f33121a
                r1.writeInt(r2)
                int r2 = r0.f33122b
                r1.writeInt(r2)
                boolean r0 = r0.f33123c
                r1.writeInt(r0)
                return
        }
    }

    public LinearLayoutManager() {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            return
    }

    public LinearLayoutManager(int r4) {
            r3 = this;
            r3.<init>()
            r0 = 1
            r3.f33085M = r0
            r1 = 0
            r3.f33089V = r1
            r3.f33090W = r1
            r3.f33091X = r1
            r3.f33092Y = r0
            r0 = -1
            r3.f33093Z = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.f33094a0 = r0
            r0 = 0
            r3.f33096c0 = r0
            androidx.recyclerview.widget.LinearLayoutManager$a r2 = new androidx.recyclerview.widget.LinearLayoutManager$a
            r2.<init>()
            r3.f33097d0 = r2
            androidx.recyclerview.widget.LinearLayoutManager$b r2 = new androidx.recyclerview.widget.LinearLayoutManager$b
            r2.<init>()
            r3.f33098e0 = r2
            r2 = 2
            r3.f33099f0 = r2
            int[] r2 = new int[r2]
            r3.f33100g0 = r2
            r3.v1(r4)
            r3.o(r0)
            boolean r4 = r3.f33089V
            if (r4 != 0) goto L39
            return
        L39:
            r3.f33089V = r1
            r3.F0()
            return
    }

    @android.annotation.SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f33085M = r0
            r1 = 0
            r2.f33089V = r1
            r2.f33090W = r1
            r2.f33091X = r1
            r2.f33092Y = r0
            r0 = -1
            r2.f33093Z = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.f33094a0 = r0
            r0 = 0
            r2.f33096c0 = r0
            androidx.recyclerview.widget.LinearLayoutManager$a r1 = new androidx.recyclerview.widget.LinearLayoutManager$a
            r1.<init>()
            r2.f33097d0 = r1
            androidx.recyclerview.widget.LinearLayoutManager$b r1 = new androidx.recyclerview.widget.LinearLayoutManager$b
            r1.<init>()
            r2.f33098e0 = r1
            r1 = 2
            r2.f33099f0 = r1
            int[] r1 = new int[r1]
            r2.f33100g0 = r1
            androidx.recyclerview.widget.RecyclerView$n$c r3 = androidx.recyclerview.widget.RecyclerView.n.W(r3, r4, r5, r6)
            int r4 = r3.f33265a
            r2.v1(r4)
            boolean r4 = r3.f33267c
            r2.o(r0)
            boolean r5 = r2.f33089V
            if (r4 != r5) goto L41
            goto L46
        L41:
            r2.f33089V = r4
            r2.F0()
        L46:
            boolean r3 = r3.f33268d
            r2.w1(r3)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int A(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.W0(r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int B(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.X0(r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int C(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.Y0(r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.view.View E(int r3) {
            r2 = this;
            int r0 = r2.J()
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            r1 = 0
            android.view.View r1 = r2.I(r1)
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            int r1 = r3 - r1
            if (r1 < 0) goto L22
            if (r1 >= r0) goto L22
            android.view.View r0 = r2.I(r1)
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r0)
            if (r1 != r3) goto L22
            return r0
        L22:
            android.view.View r2 = super.E(r3)
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public androidx.recyclerview.widget.RecyclerView.o F() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$o r1 = new androidx.recyclerview.widget.RecyclerView$o
            r0 = -2
            r1.<init>(r0, r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int G0(int r3, androidx.recyclerview.widget.RecyclerView.u r4, androidx.recyclerview.widget.RecyclerView.z r5) {
            r2 = this;
            int r0 = r2.f33085M
            r1 = 1
            if (r0 != r1) goto L7
            r2 = 0
            return r2
        L7:
            int r2 = r2.t1(r3, r4, r5)
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void H0(int r2) {
            r1 = this;
            r1.f33093Z = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f33094a0 = r2
            androidx.recyclerview.widget.LinearLayoutManager$d r2 = r1.f33096c0
            if (r2 == 0) goto Ld
            r0 = -1
            r2.f33121a = r0
        Ld:
            r1.F0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int I0(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            int r0 = r1.f33085M
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.t1(r2, r3, r4)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean P0() {
            r5 = this;
            int r0 = r5.f33262y
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r2) goto L27
            int r0 = r5.f33261x
            if (r0 == r2) goto L27
            int r0 = r5.J()
            r2 = r1
        L10:
            if (r2 >= r0) goto L27
            android.view.View r3 = r5.I(r2)
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            int r4 = r3.width
            if (r4 >= 0) goto L24
            int r3 = r3.height
            if (r3 >= 0) goto L24
            r5 = 1
            return r5
        L24:
            int r2 = r2 + 1
            goto L10
        L27:
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public void R0(androidx.recyclerview.widget.RecyclerView r2, int r3) {
            r1 = this;
            androidx.recyclerview.widget.t r0 = new androidx.recyclerview.widget.t
            android.content.Context r2 = r2.getContext()
            r0.<init>(r2)
            r0.f33290a = r3
            r1.S0(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean T0() {
            r1 = this;
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = r1.f33096c0
            if (r0 != 0) goto Lc
            boolean r0 = r1.f33088U
            boolean r1 = r1.f33091X
            if (r0 != r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public void U0(androidx.recyclerview.widget.RecyclerView.z r3, int[] r4) {
            r2 = this;
            int r3 = r3.f33303a
            r0 = -1
            r1 = 0
            if (r3 == r0) goto Ld
            androidx.recyclerview.widget.z r3 = r2.f33087T
            int r3 = r3.l()
            goto Le
        Ld:
            r3 = r1
        Le:
            androidx.recyclerview.widget.LinearLayoutManager$c r2 = r2.f33086Q
            int r2 = r2.f33115f
            if (r2 != r0) goto L16
            r2 = r1
            goto L18
        L16:
            r2 = r3
            r3 = r1
        L18:
            r4[r1] = r3
            r3 = 1
            r4[r3] = r2
            return
    }

    public void V0(androidx.recyclerview.widget.RecyclerView.z r1, androidx.recyclerview.widget.LinearLayoutManager.c r2, androidx.recyclerview.widget.o.b r3) {
            r0 = this;
            int r0 = r2.f33113d
            if (r0 < 0) goto L14
            int r1 = r1.b()
            if (r0 >= r1) goto L14
            r1 = 0
            int r2 = r2.f33116g
            int r1 = java.lang.Math.max(r1, r2)
            r3.a(r0, r1)
        L14:
            return
    }

    public final int W0(androidx.recyclerview.widget.RecyclerView.z r7) {
            r6 = this;
            int r0 = r6.J()
            if (r0 != 0) goto L8
            r6 = 0
            return r6
        L8:
            r6.a1()
            androidx.recyclerview.widget.z r1 = r6.f33087T
            boolean r0 = r6.f33092Y
            r0 = r0 ^ 1
            android.view.View r2 = r6.d1(r0)
            android.view.View r3 = r6.c1(r0)
            boolean r5 = r6.f33092Y
            r4 = r6
            r0 = r7
            int r6 = androidx.recyclerview.widget.E.a(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public final int X0(androidx.recyclerview.widget.RecyclerView.z r8) {
            r7 = this;
            int r0 = r7.J()
            if (r0 != 0) goto L8
            r7 = 0
            return r7
        L8:
            r7.a1()
            androidx.recyclerview.widget.z r1 = r7.f33087T
            boolean r0 = r7.f33092Y
            r0 = r0 ^ 1
            android.view.View r2 = r7.d1(r0)
            android.view.View r3 = r7.c1(r0)
            boolean r5 = r7.f33092Y
            boolean r6 = r7.f33090W
            r4 = r7
            r0 = r8
            int r7 = androidx.recyclerview.widget.E.b(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final int Y0(androidx.recyclerview.widget.RecyclerView.z r7) {
            r6 = this;
            int r0 = r6.J()
            if (r0 != 0) goto L8
            r6 = 0
            return r6
        L8:
            r6.a1()
            androidx.recyclerview.widget.z r1 = r6.f33087T
            boolean r0 = r6.f33092Y
            r0 = r0 ^ 1
            android.view.View r2 = r6.d1(r0)
            android.view.View r3 = r6.c1(r0)
            boolean r5 = r6.f33092Y
            r4 = r6
            r0 = r7
            int r6 = androidx.recyclerview.widget.E.c(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean Z() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final int Z0(int r5) {
            r4 = this;
            r0 = -1
            r1 = 1
            if (r5 == r1) goto L3f
            r2 = 2
            if (r5 == r2) goto L32
            r2 = 17
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r2) goto L2c
            r2 = 33
            if (r5 == r2) goto L26
            r0 = 66
            if (r5 == r0) goto L20
            r0 = 130(0x82, float:1.82E-43)
            if (r5 == r0) goto L1a
            return r3
        L1a:
            int r4 = r4.f33085M
            if (r4 != r1) goto L1f
            return r1
        L1f:
            return r3
        L20:
            int r4 = r4.f33085M
            if (r4 != 0) goto L25
            return r1
        L25:
            return r3
        L26:
            int r4 = r4.f33085M
            if (r4 != r1) goto L2b
            return r0
        L2b:
            return r3
        L2c:
            int r4 = r4.f33085M
            if (r4 != 0) goto L31
            return r0
        L31:
            return r3
        L32:
            int r5 = r4.f33085M
            if (r5 != r1) goto L37
            return r1
        L37:
            boolean r4 = r4.n1()
            if (r4 == 0) goto L3e
            return r0
        L3e:
            return r1
        L3f:
            int r5 = r4.f33085M
            if (r5 != r1) goto L44
            return r0
        L44:
            boolean r4 = r4.n1()
            if (r4 == 0) goto L4b
            return r1
        L4b:
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    @android.annotation.SuppressLint({"UnknownNullness"})
    public android.graphics.PointF a(int r4) {
            r3 = this;
            int r0 = r3.J()
            if (r0 != 0) goto L8
            r3 = 0
            return r3
        L8:
            r0 = 0
            android.view.View r1 = r3.I(r0)
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            r2 = 1
            if (r4 >= r1) goto L15
            r0 = r2
        L15:
            boolean r4 = r3.f33090W
            if (r0 == r4) goto L1a
            r2 = -1
        L1a:
            int r3 = r3.f33085M
            r4 = 0
            if (r3 != 0) goto L26
            android.graphics.PointF r3 = new android.graphics.PointF
            float r0 = (float) r2
            r3.<init>(r0, r4)
            return r3
        L26:
            android.graphics.PointF r3 = new android.graphics.PointF
            float r0 = (float) r2
            r3.<init>(r4, r0)
            return r3
    }

    public final void a1() {
            r2 = this;
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r2.f33086Q
            if (r0 != 0) goto L16
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = new androidx.recyclerview.widget.LinearLayoutManager$c
            r0.<init>()
            r1 = 1
            r0.f33110a = r1
            r1 = 0
            r0.f33117h = r1
            r0.f33118i = r1
            r1 = 0
            r0.f33120k = r1
            r2.f33086Q = r0
        L16:
            return
    }

    public final int b1(androidx.recyclerview.widget.RecyclerView.u r8, androidx.recyclerview.widget.LinearLayoutManager.c r9, androidx.recyclerview.widget.RecyclerView.z r10, boolean r11) {
            r7 = this;
            int r0 = r9.f33112c
            int r1 = r9.f33116g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L10
            if (r0 >= 0) goto Ld
            int r1 = r1 + r0
            r9.f33116g = r1
        Ld:
            r7.q1(r8, r9)
        L10:
            int r1 = r9.f33112c
            int r3 = r9.f33117h
            int r1 = r1 + r3
        L15:
            boolean r3 = r9.l
            if (r3 != 0) goto L1b
            if (r1 <= 0) goto L6b
        L1b:
            int r3 = r9.f33113d
            if (r3 < 0) goto L6b
            int r4 = r10.b()
            if (r3 >= r4) goto L6b
            androidx.recyclerview.widget.LinearLayoutManager$b r3 = r7.f33098e0
            r4 = 0
            r3.f33106a = r4
            r3.f33107b = r4
            r3.f33108c = r4
            r3.f33109d = r4
            r7.o1(r8, r10, r9, r3)
            boolean r4 = r3.f33107b
            if (r4 == 0) goto L38
            goto L6b
        L38:
            int r4 = r9.f33111b
            int r5 = r3.f33106a
            int r6 = r9.f33115f
            int r6 = r6 * r5
            int r6 = r6 + r4
            r9.f33111b = r6
            boolean r4 = r3.f33108c
            if (r4 == 0) goto L4e
            java.util.List<androidx.recyclerview.widget.RecyclerView$D> r4 = r9.f33120k
            if (r4 != 0) goto L4e
            boolean r4 = r10.f33309g
            if (r4 != 0) goto L54
        L4e:
            int r4 = r9.f33112c
            int r4 = r4 - r5
            r9.f33112c = r4
            int r1 = r1 - r5
        L54:
            int r4 = r9.f33116g
            if (r4 == r2) goto L65
            int r4 = r4 + r5
            r9.f33116g = r4
            int r5 = r9.f33112c
            if (r5 >= 0) goto L62
            int r4 = r4 + r5
            r9.f33116g = r4
        L62:
            r7.q1(r8, r9)
        L65:
            if (r11 == 0) goto L15
            boolean r3 = r3.f33109d
            if (r3 == 0) goto L15
        L6b:
            int r7 = r9.f33112c
            int r0 = r0 - r7
            return r0
    }

    public final android.view.View c1(boolean r4) {
            r3 = this;
            boolean r0 = r3.f33090W
            r1 = 1
            if (r0 == 0) goto Lf
            r0 = 0
            int r2 = r3.J()
            android.view.View r3 = r3.h1(r0, r2, r4, r1)
            return r3
        Lf:
            int r0 = r3.J()
            int r0 = r0 - r1
            r2 = -1
            android.view.View r3 = r3.h1(r0, r2, r4, r1)
            return r3
    }

    public final android.view.View d1(boolean r4) {
            r3 = this;
            boolean r0 = r3.f33090W
            r1 = 1
            if (r0 == 0) goto L10
            int r0 = r3.J()
            int r0 = r0 - r1
            r2 = -1
            android.view.View r3 = r3.h1(r0, r2, r4, r1)
            return r3
        L10:
            r0 = 0
            int r2 = r3.J()
            android.view.View r3 = r3.h1(r0, r2, r4, r1)
            return r3
    }

    public final int e1() {
            r3 = this;
            int r0 = r3.J()
            r1 = 1
            r2 = 0
            android.view.View r3 = r3.h1(r2, r0, r2, r1)
            if (r3 != 0) goto Le
            r3 = -1
            return r3
        Le:
            int r3 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            return r3
    }

    @Override // androidx.recyclerview.widget.p.g
    public final void f(android.view.View r6, android.view.View r7) {
            r5 = this;
            java.lang.String r0 = "Cannot drop a view during a scroll or layout calculation"
            r5.o(r0)
            r5.a1()
            r5.s1()
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r6)
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r7)
            r2 = -1
            r3 = 1
            if (r0 >= r1) goto L19
            r0 = r3
            goto L1a
        L19:
            r0 = r2
        L1a:
            boolean r4 = r5.f33090W
            if (r4 == 0) goto L49
            if (r0 != r3) goto L38
            androidx.recyclerview.widget.z r0 = r5.f33087T
            int r0 = r0.g()
            androidx.recyclerview.widget.z r2 = r5.f33087T
            int r7 = r2.e(r7)
            androidx.recyclerview.widget.z r2 = r5.f33087T
            int r6 = r2.c(r6)
            int r6 = r6 + r7
            int r0 = r0 - r6
            r5.u1(r1, r0)
            return
        L38:
            androidx.recyclerview.widget.z r6 = r5.f33087T
            int r6 = r6.g()
            androidx.recyclerview.widget.z r0 = r5.f33087T
            int r7 = r0.b(r7)
            int r6 = r6 - r7
            r5.u1(r1, r6)
            return
        L49:
            if (r0 != r2) goto L55
            androidx.recyclerview.widget.z r6 = r5.f33087T
            int r6 = r6.e(r7)
            r5.u1(r1, r6)
            return
        L55:
            androidx.recyclerview.widget.z r0 = r5.f33087T
            int r7 = r0.b(r7)
            androidx.recyclerview.widget.z r0 = r5.f33087T
            int r6 = r0.c(r6)
            int r7 = r7 - r6
            r5.u1(r1, r7)
            return
    }

    public final int f1() {
            r4 = this;
            int r0 = r4.J()
            r1 = 1
            int r0 = r0 - r1
            r2 = -1
            r3 = 0
            android.view.View r4 = r4.h1(r0, r2, r3, r1)
            if (r4 != 0) goto Lf
            return r2
        Lf:
            int r4 = androidx.recyclerview.widget.RecyclerView.n.V(r4)
            return r4
    }

    public final android.view.View g1(int r4, int r5) {
            r3 = this;
            r3.a1()
            if (r5 <= r4) goto L6
            goto L8
        L6:
            if (r5 >= r4) goto L35
        L8:
            androidx.recyclerview.widget.z r0 = r3.f33087T
            android.view.View r1 = r3.I(r4)
            int r0 = r0.e(r1)
            androidx.recyclerview.widget.z r1 = r3.f33087T
            int r1 = r1.k()
            if (r0 >= r1) goto L1f
            r0 = 16644(0x4104, float:2.3323E-41)
            r1 = 16388(0x4004, float:2.2964E-41)
            goto L23
        L1f:
            r0 = 4161(0x1041, float:5.831E-42)
            r1 = 4097(0x1001, float:5.741E-42)
        L23:
            int r2 = r3.f33085M
            if (r2 != 0) goto L2e
            androidx.recyclerview.widget.I r3 = r3.f33253c
            android.view.View r3 = r3.a(r4, r5, r0, r1)
            return r3
        L2e:
            androidx.recyclerview.widget.I r3 = r3.f33254d
            android.view.View r3 = r3.a(r4, r5, r0, r1)
            return r3
        L35:
            android.view.View r3 = r3.I(r4)
            return r3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void h0(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.u r2) {
            r0 = this;
            boolean r1 = r0.f33095b0
            if (r1 == 0) goto La
            r0.A0(r2)
            r2.b()
        La:
            return
    }

    public final android.view.View h1(int r2, int r3, boolean r4, boolean r5) {
            r1 = this;
            r1.a1()
            r0 = 320(0x140, float:4.48E-43)
            if (r4 == 0) goto La
            r4 = 24579(0x6003, float:3.4443E-41)
            goto Lb
        La:
            r4 = r0
        Lb:
            if (r5 == 0) goto Le
            goto Lf
        Le:
            r0 = 0
        Lf:
            int r5 = r1.f33085M
            if (r5 != 0) goto L1a
            androidx.recyclerview.widget.I r1 = r1.f33253c
            android.view.View r1 = r1.a(r2, r3, r4, r0)
            return r1
        L1a:
            androidx.recyclerview.widget.I r1 = r1.f33254d
            android.view.View r1 = r1.a(r2, r3, r4, r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public android.view.View i0(android.view.View r3, int r4, androidx.recyclerview.widget.RecyclerView.u r5, androidx.recyclerview.widget.RecyclerView.z r6) {
            r2 = this;
            r2.s1()
            int r3 = r2.J()
            if (r3 != 0) goto La
            goto L73
        La:
            int r3 = r2.Z0(r4)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 != r4) goto L13
            goto L73
        L13:
            r2.a1()
            androidx.recyclerview.widget.z r0 = r2.f33087T
            int r0 = r0.l()
            float r0 = (float) r0
            r1 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r0 = r0 * r1
            int r0 = (int) r0
            r1 = 0
            r2.x1(r3, r0, r1, r6)
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r2.f33086Q
            r0.f33116g = r4
            r0.f33110a = r1
            r4 = 1
            r2.b1(r5, r0, r6, r4)
            r5 = -1
            if (r3 != r5) goto L4a
            boolean r6 = r2.f33090W
            if (r6 == 0) goto L41
            int r6 = r2.J()
            int r6 = r6 - r4
            android.view.View r4 = r2.g1(r6, r5)
            goto L60
        L41:
            int r4 = r2.J()
            android.view.View r4 = r2.g1(r1, r4)
            goto L60
        L4a:
            boolean r6 = r2.f33090W
            if (r6 == 0) goto L57
            int r4 = r2.J()
            android.view.View r4 = r2.g1(r1, r4)
            goto L60
        L57:
            int r6 = r2.J()
            int r6 = r6 - r4
            android.view.View r4 = r2.g1(r6, r5)
        L60:
            if (r3 != r5) goto L67
            android.view.View r2 = r2.m1()
            goto L6b
        L67:
            android.view.View r2 = r2.l1()
        L6b:
            boolean r3 = r2.hasFocusable()
            if (r3 == 0) goto L75
            if (r4 != 0) goto L74
        L73:
            r2 = 0
        L74:
            return r2
        L75:
            return r4
    }

    public android.view.View i1(androidx.recyclerview.widget.RecyclerView.u r17, androidx.recyclerview.widget.RecyclerView.z r18, boolean r19, boolean r20) {
            r16 = this;
            r0 = r16
            r0.a1()
            int r1 = r0.J()
            r2 = 0
            r3 = 1
            if (r20 == 0) goto L15
            int r1 = r0.J()
            int r1 = r1 - r3
            r4 = -1
            r5 = r4
            goto L18
        L15:
            r4 = r1
            r1 = r2
            r5 = r3
        L18:
            int r6 = r18.b()
            androidx.recyclerview.widget.z r7 = r0.f33087T
            int r7 = r7.k()
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.g()
            r9 = 0
            r10 = r9
            r11 = r10
        L2b:
            if (r1 == r4) goto L7c
            android.view.View r12 = r0.I(r1)
            int r13 = androidx.recyclerview.widget.RecyclerView.n.V(r12)
            androidx.recyclerview.widget.z r14 = r0.f33087T
            int r14 = r14.e(r12)
            androidx.recyclerview.widget.z r15 = r0.f33087T
            int r15 = r15.b(r12)
            if (r13 < 0) goto L7a
            if (r13 >= r6) goto L7a
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r13 = (androidx.recyclerview.widget.RecyclerView.o) r13
            androidx.recyclerview.widget.RecyclerView$D r13 = r13.f33269a
            boolean r13 = r13.j()
            if (r13 == 0) goto L57
            if (r11 != 0) goto L7a
            r11 = r12
            goto L7a
        L57:
            if (r15 > r7) goto L5d
            if (r14 >= r7) goto L5d
            r13 = r3
            goto L5e
        L5d:
            r13 = r2
        L5e:
            if (r14 < r8) goto L64
            if (r15 <= r8) goto L64
            r14 = r3
            goto L65
        L64:
            r14 = r2
        L65:
            if (r13 != 0) goto L6b
            if (r14 == 0) goto L6a
            goto L6b
        L6a:
            return r12
        L6b:
            if (r19 == 0) goto L73
            if (r14 == 0) goto L70
            goto L75
        L70:
            if (r9 != 0) goto L7a
            goto L79
        L73:
            if (r13 == 0) goto L77
        L75:
            r10 = r12
            goto L7a
        L77:
            if (r9 != 0) goto L7a
        L79:
            r9 = r12
        L7a:
            int r1 = r1 + r5
            goto L2b
        L7c:
            if (r9 == 0) goto L7f
            return r9
        L7f:
            if (r10 == 0) goto L82
            return r10
        L82:
            return r11
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void j0(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            super.j0(r2)
            int r0 = r1.J()
            if (r0 <= 0) goto L17
            int r0 = r1.e1()
            r2.setFromIndex(r0)
            int r1 = r1.f1()
            r2.setToIndex(r1)
        L17:
            return
    }

    public final int j1(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4, boolean r5) {
            r1 = this;
            androidx.recyclerview.widget.z r0 = r1.f33087T
            int r0 = r0.g()
            int r0 = r0 - r2
            if (r0 <= 0) goto L23
            int r0 = -r0
            int r3 = r1.t1(r0, r3, r4)
            int r3 = -r3
            int r2 = r2 + r3
            if (r5 == 0) goto L22
            androidx.recyclerview.widget.z r4 = r1.f33087T
            int r4 = r4.g()
            int r4 = r4 - r2
            if (r4 <= 0) goto L22
            androidx.recyclerview.widget.z r1 = r1.f33087T
            r1.p(r4)
            int r4 = r4 + r3
            return r4
        L22:
            return r3
        L23:
            r1 = 0
            return r1
    }

    public final int k1(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4, boolean r5) {
            r1 = this;
            androidx.recyclerview.widget.z r0 = r1.f33087T
            int r0 = r0.k()
            int r0 = r2 - r0
            if (r0 <= 0) goto L23
            int r3 = r1.t1(r0, r3, r4)
            int r3 = -r3
            int r2 = r2 + r3
            if (r5 == 0) goto L22
            androidx.recyclerview.widget.z r4 = r1.f33087T
            int r4 = r4.k()
            int r2 = r2 - r4
            if (r2 <= 0) goto L22
            androidx.recyclerview.widget.z r1 = r1.f33087T
            int r4 = -r2
            r1.p(r4)
            int r3 = r3 - r2
        L22:
            return r3
        L23:
            r1 = 0
            return r1
    }

    public final android.view.View l1() {
            r1 = this;
            boolean r0 = r1.f33090W
            if (r0 == 0) goto L6
            r0 = 0
            goto Lc
        L6:
            int r0 = r1.J()
            int r0 = r0 + (-1)
        Lc:
            android.view.View r1 = r1.I(r0)
            return r1
    }

    public final android.view.View m1() {
            r1 = this;
            boolean r0 = r1.f33090W
            if (r0 == 0) goto Lb
            int r0 = r1.J()
            int r0 = r0 + (-1)
            goto Lc
        Lb:
            r0 = 0
        Lc:
            android.view.View r1 = r1.I(r0)
            return r1
    }

    public final boolean n1() {
            r1 = this;
            int r1 = r1.U()
            r0 = 1
            if (r1 != r0) goto L8
            return r0
        L8:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void o(java.lang.String r2) {
            r1 = this;
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = r1.f33096c0
            if (r0 != 0) goto L7
            super.o(r2)
        L7:
            return
    }

    public void o1(androidx.recyclerview.widget.RecyclerView.u r7, androidx.recyclerview.widget.RecyclerView.z r8, androidx.recyclerview.widget.LinearLayoutManager.c r9, androidx.recyclerview.widget.LinearLayoutManager.b r10) {
            r6 = this;
            android.view.View r7 = r9.b(r7)
            r8 = 1
            if (r7 != 0) goto La
            r10.f33107b = r8
            return
        La:
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            java.util.List<androidx.recyclerview.widget.RecyclerView$D> r1 = r9.f33120k
            r2 = -1
            r3 = 0
            if (r1 != 0) goto L29
            boolean r1 = r6.f33090W
            int r4 = r9.f33115f
            if (r4 != r2) goto L1e
            r4 = r8
            goto L1f
        L1e:
            r4 = r3
        L1f:
            if (r1 != r4) goto L25
            r6.m(r7)
            goto L3b
        L25:
            r6.n(r7, r3, r3)
            goto L3b
        L29:
            boolean r1 = r6.f33090W
            int r4 = r9.f33115f
            if (r4 != r2) goto L31
            r4 = r8
            goto L32
        L31:
            r4 = r3
        L32:
            if (r1 != r4) goto L38
            r6.n(r7, r2, r8)
            goto L3b
        L38:
            r6.n(r7, r3, r8)
        L3b:
            r6.c0(r7)
            androidx.recyclerview.widget.z r1 = r6.f33087T
            int r1 = r1.c(r7)
            r10.f33106a = r1
            int r1 = r6.f33085M
            if (r1 != r8) goto L7f
            boolean r1 = r6.n1()
            if (r1 == 0) goto L60
            int r1 = r6.f33249H
            int r3 = r6.getPaddingRight()
            int r1 = r1 - r3
            androidx.recyclerview.widget.z r6 = r6.f33087T
            int r6 = r6.d(r7)
            int r6 = r1 - r6
            goto L6e
        L60:
            int r1 = r6.getPaddingLeft()
            androidx.recyclerview.widget.z r6 = r6.f33087T
            int r6 = r6.d(r7)
            int r6 = r6 + r1
            r5 = r1
            r1 = r6
            r6 = r5
        L6e:
            int r3 = r9.f33115f
            if (r3 != r2) goto L79
            int r9 = r9.f33111b
            int r2 = r10.f33106a
            int r2 = r9 - r2
            goto La4
        L79:
            int r2 = r9.f33111b
            int r9 = r10.f33106a
            int r9 = r9 + r2
            goto La4
        L7f:
            int r1 = r6.getPaddingTop()
            androidx.recyclerview.widget.z r6 = r6.f33087T
            int r6 = r6.d(r7)
            int r6 = r6 + r1
            int r3 = r9.f33115f
            if (r3 != r2) goto L9a
            int r9 = r9.f33111b
            int r2 = r10.f33106a
            int r2 = r9 - r2
            r5 = r9
            r9 = r6
            r6 = r2
        L97:
            r2 = r1
            r1 = r5
            goto La4
        L9a:
            int r9 = r9.f33111b
            int r2 = r10.f33106a
            int r2 = r2 + r9
            r5 = r9
            r9 = r6
            r6 = r5
            r5 = r2
            goto L97
        La4:
            androidx.recyclerview.widget.RecyclerView.n.b0(r7, r6, r2, r1, r9)
            androidx.recyclerview.widget.RecyclerView$D r6 = r0.f33269a
            boolean r6 = r6.j()
            if (r6 != 0) goto Lb7
            androidx.recyclerview.widget.RecyclerView$D r6 = r0.f33269a
            boolean r6 = r6.m()
            if (r6 == 0) goto Lb9
        Lb7:
            r10.f33108c = r8
        Lb9:
            boolean r6 = r7.hasFocusable()
            r10.f33109d = r6
            return
    }

    public void p1(androidx.recyclerview.widget.RecyclerView.u r1, androidx.recyclerview.widget.RecyclerView.z r2, androidx.recyclerview.widget.LinearLayoutManager.a r3, int r4) {
            r0 = this;
            return
    }

    public final void q1(androidx.recyclerview.widget.RecyclerView.u r6, androidx.recyclerview.widget.LinearLayoutManager.c r7) {
            r5 = this;
            boolean r0 = r7.f33110a
            if (r0 == 0) goto Lb3
            boolean r0 = r7.l
            if (r0 == 0) goto La
            goto Lb3
        La:
            int r0 = r7.f33116g
            int r1 = r7.f33118i
            int r7 = r7.f33115f
            r2 = -1
            r3 = 0
            if (r7 != r2) goto L68
            int r7 = r5.J()
            if (r0 >= 0) goto L1c
            goto Lb3
        L1c:
            androidx.recyclerview.widget.z r2 = r5.f33087T
            int r2 = r2.f()
            int r2 = r2 - r0
            int r2 = r2 + r1
            boolean r0 = r5.f33090W
            if (r0 == 0) goto L47
            r0 = r3
        L29:
            if (r0 >= r7) goto Lb3
            android.view.View r1 = r5.I(r0)
            androidx.recyclerview.widget.z r4 = r5.f33087T
            int r4 = r4.e(r1)
            if (r4 < r2) goto L43
            androidx.recyclerview.widget.z r4 = r5.f33087T
            int r1 = r4.o(r1)
            if (r1 >= r2) goto L40
            goto L43
        L40:
            int r0 = r0 + 1
            goto L29
        L43:
            r5.r1(r6, r3, r0)
            return
        L47:
            int r7 = r7 + (-1)
            r0 = r7
        L4a:
            if (r0 < 0) goto Lb3
            android.view.View r1 = r5.I(r0)
            androidx.recyclerview.widget.z r3 = r5.f33087T
            int r3 = r3.e(r1)
            if (r3 < r2) goto L64
            androidx.recyclerview.widget.z r3 = r5.f33087T
            int r1 = r3.o(r1)
            if (r1 >= r2) goto L61
            goto L64
        L61:
            int r0 = r0 + (-1)
            goto L4a
        L64:
            r5.r1(r6, r7, r0)
            return
        L68:
            if (r0 >= 0) goto L6b
            goto Lb3
        L6b:
            int r0 = r0 - r1
            int r7 = r5.J()
            boolean r1 = r5.f33090W
            if (r1 == 0) goto L95
            int r7 = r7 + (-1)
            r1 = r7
        L77:
            if (r1 < 0) goto Lb3
            android.view.View r2 = r5.I(r1)
            androidx.recyclerview.widget.z r3 = r5.f33087T
            int r3 = r3.b(r2)
            if (r3 > r0) goto L91
            androidx.recyclerview.widget.z r3 = r5.f33087T
            int r2 = r3.n(r2)
            if (r2 <= r0) goto L8e
            goto L91
        L8e:
            int r1 = r1 + (-1)
            goto L77
        L91:
            r5.r1(r6, r7, r1)
            return
        L95:
            r1 = r3
        L96:
            if (r1 >= r7) goto Lb3
            android.view.View r2 = r5.I(r1)
            androidx.recyclerview.widget.z r4 = r5.f33087T
            int r4 = r4.b(r2)
            if (r4 > r0) goto Lb0
            androidx.recyclerview.widget.z r4 = r5.f33087T
            int r2 = r4.n(r2)
            if (r2 <= r0) goto Lad
            goto Lb0
        Lad:
            int r1 = r1 + 1
            goto L96
        Lb0:
            r5.r1(r6, r3, r1)
        Lb3:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
            r0 = this;
            int r0 = r0.f33085M
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void r1(androidx.recyclerview.widget.RecyclerView.u r1, int r2, int r3) {
            r0 = this;
            if (r2 != r3) goto L3
            goto L17
        L3:
            if (r3 <= r2) goto Lf
            int r3 = r3 + (-1)
        L7:
            if (r3 < r2) goto L17
            r0.C0(r3, r1)
            int r3 = r3 + (-1)
            goto L7
        Lf:
            if (r2 <= r3) goto L17
            r0.C0(r2, r1)
            int r2 = r2 + (-1)
            goto Lf
        L17:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean s() {
            r1 = this;
            int r1 = r1.f33085M
            r0 = 1
            if (r1 != r0) goto L6
            return r0
        L6:
            r1 = 0
            return r1
    }

    public final void s1() {
            r2 = this;
            int r0 = r2.f33085M
            r1 = 1
            if (r0 == r1) goto L12
            boolean r0 = r2.n1()
            if (r0 != 0) goto Lc
            goto L12
        Lc:
            boolean r0 = r2.f33089V
            r0 = r0 ^ r1
            r2.f33090W = r0
            return
        L12:
            boolean r0 = r2.f33089V
            r2.f33090W = r0
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public void t0(androidx.recyclerview.widget.RecyclerView.u r18, androidx.recyclerview.widget.RecyclerView.z r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            androidx.recyclerview.widget.LinearLayoutManager$d r3 = r0.f33096c0
            r4 = -1
            if (r3 != 0) goto Lf
            int r3 = r0.f33093Z
            if (r3 == r4) goto L19
        Lf:
            int r3 = r2.b()
            if (r3 != 0) goto L19
            r17.A0(r18)
            return
        L19:
            androidx.recyclerview.widget.LinearLayoutManager$d r3 = r0.f33096c0
            if (r3 == 0) goto L23
            int r3 = r3.f33121a
            if (r3 < 0) goto L23
            r0.f33093Z = r3
        L23:
            r0.a1()
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r5 = 0
            r3.f33110a = r5
            r0.s1()
            androidx.recyclerview.widget.RecyclerView r3 = r0.f33252b
            if (r3 != 0) goto L33
            goto L43
        L33:
            android.view.View r3 = r3.getFocusedChild()
            if (r3 == 0) goto L43
            androidx.recyclerview.widget.f r7 = r0.f33251a
            java.util.ArrayList r7 = r7.f33406c
            boolean r7 = r7.contains(r3)
            if (r7 == 0) goto L44
        L43:
            r3 = 0
        L44:
            androidx.recyclerview.widget.LinearLayoutManager$a r7 = r0.f33097d0
            boolean r8 = r7.f33105e
            r9 = 1
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 == 0) goto L7d
            int r8 = r0.f33093Z
            if (r8 != r4) goto L7d
            androidx.recyclerview.widget.LinearLayoutManager$d r8 = r0.f33096c0
            if (r8 == 0) goto L56
            goto L7d
        L56:
            if (r3 == 0) goto L230
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.e(r3)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.g()
            if (r8 >= r11) goto L74
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.b(r3)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.k()
            if (r8 > r11) goto L230
        L74:
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            r7.c(r3, r8)
            goto L230
        L7d:
            r7.d()
            boolean r3 = r0.f33090W
            boolean r8 = r0.f33091X
            r3 = r3 ^ r8
            r7.f33104d = r3
            boolean r3 = r2.f33309g
            if (r3 != 0) goto L181
            int r3 = r0.f33093Z
            if (r3 != r4) goto L91
            goto L181
        L91:
            if (r3 < 0) goto L17d
            int r8 = r2.b()
            if (r3 < r8) goto L9b
            goto L17d
        L9b:
            int r3 = r0.f33093Z
            r7.f33102b = r3
            androidx.recyclerview.widget.LinearLayoutManager$d r8 = r0.f33096c0
            if (r8 == 0) goto Lcb
            int r11 = r8.f33121a
            if (r11 < 0) goto Lcb
            boolean r3 = r8.f33123c
            r7.f33104d = r3
            if (r3 == 0) goto Lbc
            androidx.recyclerview.widget.z r3 = r0.f33087T
            int r3 = r3.g()
            androidx.recyclerview.widget.LinearLayoutManager$d r8 = r0.f33096c0
            int r8 = r8.f33122b
            int r3 = r3 - r8
            r7.f33103c = r3
            goto L22e
        Lbc:
            androidx.recyclerview.widget.z r3 = r0.f33087T
            int r3 = r3.k()
            androidx.recyclerview.widget.LinearLayoutManager$d r8 = r0.f33096c0
            int r8 = r8.f33122b
            int r3 = r3 + r8
            r7.f33103c = r3
            goto L22e
        Lcb:
            int r8 = r0.f33094a0
            if (r8 != r10) goto L15d
            android.view.View r3 = r0.E(r3)
            if (r3 == 0) goto L13a
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.c(r3)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.l()
            if (r8 <= r11) goto Le8
            r7.a()
            goto L22e
        Le8:
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.e(r3)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.k()
            int r8 = r8 - r11
            if (r8 >= 0) goto L103
            androidx.recyclerview.widget.z r3 = r0.f33087T
            int r3 = r3.k()
            r7.f33103c = r3
            r7.f33104d = r5
            goto L22e
        L103:
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.g()
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.b(r3)
            int r8 = r8 - r11
            if (r8 >= 0) goto L11e
            androidx.recyclerview.widget.z r3 = r0.f33087T
            int r3 = r3.g()
            r7.f33103c = r3
            r7.f33104d = r9
            goto L22e
        L11e:
            boolean r8 = r7.f33104d
            if (r8 == 0) goto L130
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r3 = r8.b(r3)
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.m()
            int r8 = r8 + r3
            goto L136
        L130:
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.e(r3)
        L136:
            r7.f33103c = r8
            goto L22e
        L13a:
            int r3 = r0.J()
            if (r3 <= 0) goto L158
            android.view.View r3 = r0.I(r5)
            int r3 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            int r8 = r0.f33093Z
            if (r8 >= r3) goto L14e
            r3 = r9
            goto L14f
        L14e:
            r3 = r5
        L14f:
            boolean r8 = r0.f33090W
            if (r3 != r8) goto L155
            r3 = r9
            goto L156
        L155:
            r3 = r5
        L156:
            r7.f33104d = r3
        L158:
            r7.a()
            goto L22e
        L15d:
            boolean r3 = r0.f33090W
            r7.f33104d = r3
            if (r3 == 0) goto L170
            androidx.recyclerview.widget.z r3 = r0.f33087T
            int r3 = r3.g()
            int r8 = r0.f33094a0
            int r3 = r3 - r8
            r7.f33103c = r3
            goto L22e
        L170:
            androidx.recyclerview.widget.z r3 = r0.f33087T
            int r3 = r3.k()
            int r8 = r0.f33094a0
            int r3 = r3 + r8
            r7.f33103c = r3
            goto L22e
        L17d:
            r0.f33093Z = r4
            r0.f33094a0 = r10
        L181:
            int r3 = r0.J()
            if (r3 != 0) goto L189
            goto L21e
        L189:
            androidx.recyclerview.widget.RecyclerView r3 = r0.f33252b
            if (r3 != 0) goto L18e
            goto L19e
        L18e:
            android.view.View r3 = r3.getFocusedChild()
            if (r3 == 0) goto L19e
            androidx.recyclerview.widget.f r8 = r0.f33251a
            java.util.ArrayList r8 = r8.f33406c
            boolean r8 = r8.contains(r3)
            if (r8 == 0) goto L19f
        L19e:
            r3 = 0
        L19f:
            if (r3 == 0) goto L1cc
            android.view.ViewGroup$LayoutParams r8 = r3.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r8 = (androidx.recyclerview.widget.RecyclerView.o) r8
            androidx.recyclerview.widget.RecyclerView$D r11 = r8.f33269a
            boolean r11 = r11.j()
            if (r11 != 0) goto L1cc
            androidx.recyclerview.widget.RecyclerView$D r11 = r8.f33269a
            int r11 = r11.d()
            if (r11 < 0) goto L1cc
            androidx.recyclerview.widget.RecyclerView$D r8 = r8.f33269a
            int r8 = r8.d()
            int r11 = r2.b()
            if (r8 >= r11) goto L1cc
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            r7.c(r3, r8)
            goto L22e
        L1cc:
            boolean r3 = r0.f33088U
            boolean r8 = r0.f33091X
            if (r3 == r8) goto L1d3
            goto L21e
        L1d3:
            boolean r3 = r7.f33104d
            android.view.View r3 = r0.i1(r1, r2, r3, r8)
            if (r3 == 0) goto L21e
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            r7.b(r3, r8)
            boolean r8 = r2.f33309g
            if (r8 != 0) goto L22e
            boolean r8 = r0.T0()
            if (r8 == 0) goto L22e
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.e(r3)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r3 = r11.b(r3)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.k()
            androidx.recyclerview.widget.z r12 = r0.f33087T
            int r12 = r12.g()
            if (r3 > r11) goto L20a
            if (r8 >= r11) goto L20a
            r13 = r9
            goto L20b
        L20a:
            r13 = r5
        L20b:
            if (r8 < r12) goto L211
            if (r3 <= r12) goto L211
            r3 = r9
            goto L212
        L211:
            r3 = r5
        L212:
            if (r13 != 0) goto L216
            if (r3 == 0) goto L22e
        L216:
            boolean r3 = r7.f33104d
            if (r3 == 0) goto L21b
            r11 = r12
        L21b:
            r7.f33103c = r11
            goto L22e
        L21e:
            r7.a()
            boolean r3 = r0.f33091X
            if (r3 == 0) goto L22b
            int r3 = r2.b()
            int r3 = r3 - r9
            goto L22c
        L22b:
            r3 = r5
        L22c:
            r7.f33102b = r3
        L22e:
            r7.f33105e = r9
        L230:
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r8 = r3.f33119j
            if (r8 < 0) goto L238
            r8 = r9
            goto L239
        L238:
            r8 = r4
        L239:
            r3.f33115f = r8
            int[] r3 = r0.f33100g0
            r3[r5] = r5
            r3[r9] = r5
            r0.U0(r2, r3)
            r8 = r3[r5]
            int r8 = java.lang.Math.max(r5, r8)
            androidx.recyclerview.widget.z r11 = r0.f33087T
            int r11 = r11.k()
            int r11 = r11 + r8
            r3 = r3[r9]
            int r3 = java.lang.Math.max(r5, r3)
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.h()
            int r8 = r8 + r3
            boolean r3 = r2.f33309g
            if (r3 == 0) goto L29a
            int r3 = r0.f33093Z
            if (r3 == r4) goto L29a
            int r12 = r0.f33094a0
            if (r12 == r10) goto L29a
            android.view.View r3 = r0.E(r3)
            if (r3 == 0) goto L29a
            boolean r10 = r0.f33090W
            if (r10 == 0) goto L285
            androidx.recyclerview.widget.z r10 = r0.f33087T
            int r10 = r10.g()
            androidx.recyclerview.widget.z r12 = r0.f33087T
            int r3 = r12.b(r3)
            int r10 = r10 - r3
            int r3 = r0.f33094a0
        L283:
            int r10 = r10 - r3
            goto L295
        L285:
            androidx.recyclerview.widget.z r10 = r0.f33087T
            int r3 = r10.e(r3)
            androidx.recyclerview.widget.z r10 = r0.f33087T
            int r10 = r10.k()
            int r3 = r3 - r10
            int r10 = r0.f33094a0
            goto L283
        L295:
            if (r10 <= 0) goto L299
            int r11 = r11 + r10
            goto L29a
        L299:
            int r8 = r8 - r10
        L29a:
            boolean r3 = r7.f33104d
            if (r3 == 0) goto L2a4
            boolean r3 = r0.f33090W
            if (r3 == 0) goto L2a8
        L2a2:
            r4 = r9
            goto L2a8
        L2a4:
            boolean r3 = r0.f33090W
            if (r3 == 0) goto L2a2
        L2a8:
            r0.p1(r1, r2, r7, r4)
            r17.D(r18)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            androidx.recyclerview.widget.z r4 = r0.f33087T
            int r4 = r4.i()
            if (r4 != 0) goto L2c2
            androidx.recyclerview.widget.z r4 = r0.f33087T
            int r4 = r4.f()
            if (r4 != 0) goto L2c2
            r4 = r9
            goto L2c3
        L2c2:
            r4 = r5
        L2c3:
            r3.l = r4
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.getClass()
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33118i = r5
            boolean r3 = r7.f33104d
            if (r3 == 0) goto L317
            int r3 = r7.f33102b
            int r4 = r7.f33103c
            r0.z1(r3, r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33117h = r11
            r0.b1(r1, r3, r2, r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r4 = r3.f33111b
            int r10 = r3.f33113d
            int r3 = r3.f33112c
            if (r3 <= 0) goto L2eb
            int r8 = r8 + r3
        L2eb:
            int r3 = r7.f33102b
            int r11 = r7.f33103c
            r0.y1(r3, r11)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33117h = r8
            int r8 = r3.f33113d
            int r11 = r3.f33114e
            int r8 = r8 + r11
            r3.f33113d = r8
            r0.b1(r1, r3, r2, r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r8 = r3.f33111b
            int r3 = r3.f33112c
            if (r3 <= 0) goto L35c
            r0.z1(r10, r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r4 = r0.f33086Q
            r4.f33117h = r3
            r0.b1(r1, r4, r2, r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r4 = r3.f33111b
            goto L35c
        L317:
            int r3 = r7.f33102b
            int r4 = r7.f33103c
            r0.y1(r3, r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33117h = r8
            r0.b1(r1, r3, r2, r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r8 = r3.f33111b
            int r4 = r3.f33113d
            int r3 = r3.f33112c
            if (r3 <= 0) goto L330
            int r11 = r11 + r3
        L330:
            int r3 = r7.f33102b
            int r10 = r7.f33103c
            r0.z1(r3, r10)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33117h = r11
            int r10 = r3.f33113d
            int r11 = r3.f33114e
            int r10 = r10 + r11
            r3.f33113d = r10
            r0.b1(r1, r3, r2, r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r10 = r3.f33111b
            int r3 = r3.f33112c
            if (r3 <= 0) goto L35b
            r0.y1(r4, r8)
            androidx.recyclerview.widget.LinearLayoutManager$c r4 = r0.f33086Q
            r4.f33117h = r3
            r0.b1(r1, r4, r2, r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            int r8 = r3.f33111b
        L35b:
            r4 = r10
        L35c:
            int r3 = r0.J()
            if (r3 <= 0) goto L381
            boolean r3 = r0.f33090W
            boolean r10 = r0.f33091X
            r3 = r3 ^ r10
            if (r3 == 0) goto L376
            int r3 = r0.j1(r8, r1, r2, r9)
            int r4 = r4 + r3
            int r8 = r8 + r3
            int r3 = r0.k1(r4, r1, r2, r5)
        L373:
            int r4 = r4 + r3
            int r8 = r8 + r3
            goto L381
        L376:
            int r3 = r0.k1(r4, r1, r2, r9)
            int r4 = r4 + r3
            int r8 = r8 + r3
            int r3 = r0.j1(r8, r1, r2, r5)
            goto L373
        L381:
            boolean r3 = r2.f33313k
            if (r3 == 0) goto L41b
            int r3 = r0.J()
            if (r3 == 0) goto L41b
            boolean r3 = r2.f33309g
            if (r3 != 0) goto L41b
            boolean r3 = r0.T0()
            if (r3 != 0) goto L397
            goto L41b
        L397:
            java.util.List<androidx.recyclerview.widget.RecyclerView$D> r3 = r1.f33283d
            int r10 = r3.size()
            android.view.View r11 = r0.I(r5)
            int r11 = androidx.recyclerview.widget.RecyclerView.n.V(r11)
            r12 = r5
            r13 = r12
            r14 = r13
        L3a8:
            if (r12 >= r10) goto L3d9
            java.lang.Object r15 = r3.get(r12)
            androidx.recyclerview.widget.RecyclerView$D r15 = (androidx.recyclerview.widget.RecyclerView.D) r15
            boolean r16 = r15.j()
            if (r16 == 0) goto L3b7
            goto L3d5
        L3b7:
            int r9 = r15.d()
            if (r9 >= r11) goto L3bf
            r9 = 1
            goto L3c0
        L3bf:
            r9 = r5
        L3c0:
            boolean r6 = r0.f33090W
            android.view.View r15 = r15.f33215a
            if (r9 == r6) goto L3ce
            androidx.recyclerview.widget.z r6 = r0.f33087T
            int r6 = r6.c(r15)
            int r13 = r13 + r6
            goto L3d5
        L3ce:
            androidx.recyclerview.widget.z r6 = r0.f33087T
            int r6 = r6.c(r15)
            int r14 = r14 + r6
        L3d5:
            int r12 = r12 + 1
            r9 = 1
            goto L3a8
        L3d9:
            androidx.recyclerview.widget.LinearLayoutManager$c r6 = r0.f33086Q
            r6.f33120k = r3
            if (r13 <= 0) goto L3f9
            android.view.View r3 = r0.m1()
            int r3 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            r0.z1(r3, r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33117h = r13
            r3.f33112c = r5
            r4 = 0
            r3.a(r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r0.b1(r1, r3, r2, r5)
        L3f9:
            if (r14 <= 0) goto L416
            android.view.View r3 = r0.l1()
            int r3 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            r0.y1(r3, r8)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r3.f33117h = r14
            r3.f33112c = r5
            r4 = 0
            r3.a(r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r3 = r0.f33086Q
            r0.b1(r1, r3, r2, r5)
            goto L417
        L416:
            r4 = 0
        L417:
            androidx.recyclerview.widget.LinearLayoutManager$c r1 = r0.f33086Q
            r1.f33120k = r4
        L41b:
            boolean r1 = r2.f33309g
            if (r1 != 0) goto L428
            androidx.recyclerview.widget.z r1 = r0.f33087T
            int r2 = r1.l()
            r1.f33604b = r2
            goto L42b
        L428:
            r7.d()
        L42b:
            boolean r1 = r0.f33091X
            r0.f33088U = r1
            return
    }

    public final int t1(int r6, androidx.recyclerview.widget.RecyclerView.u r7, androidx.recyclerview.widget.RecyclerView.z r8) {
            r5 = this;
            int r0 = r5.J()
            r1 = 0
            if (r0 == 0) goto L39
            if (r6 != 0) goto La
            goto L39
        La:
            r5.a1()
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r5.f33086Q
            r2 = 1
            r0.f33110a = r2
            if (r6 <= 0) goto L16
            r0 = r2
            goto L17
        L16:
            r0 = -1
        L17:
            int r3 = java.lang.Math.abs(r6)
            r5.x1(r0, r3, r2, r8)
            androidx.recyclerview.widget.LinearLayoutManager$c r2 = r5.f33086Q
            int r4 = r2.f33116g
            int r7 = r5.b1(r7, r2, r8, r1)
            int r7 = r7 + r4
            if (r7 >= 0) goto L2a
            goto L39
        L2a:
            if (r3 <= r7) goto L2e
            int r6 = r0 * r7
        L2e:
            androidx.recyclerview.widget.z r7 = r5.f33087T
            int r8 = -r6
            r7.p(r8)
            androidx.recyclerview.widget.LinearLayoutManager$c r5 = r5.f33086Q
            r5.f33119j = r6
            return r6
        L39:
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public void u0(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            r1 = 0
            r0.f33096c0 = r1
            r1 = -1
            r0.f33093Z = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f33094a0 = r1
            androidx.recyclerview.widget.LinearLayoutManager$a r0 = r0.f33097d0
            r0.d()
            return
    }

    public void u1(int r1, int r2) {
            r0 = this;
            r0.f33093Z = r1
            r0.f33094a0 = r2
            androidx.recyclerview.widget.LinearLayoutManager$d r1 = r0.f33096c0
            if (r1 == 0) goto Lb
            r2 = -1
            r1.f33121a = r2
        Lb:
            r0.F0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void v(int r2, int r3, androidx.recyclerview.widget.RecyclerView.z r4, androidx.recyclerview.widget.o.b r5) {
            r1 = this;
            int r0 = r1.f33085M
            if (r0 != 0) goto L5
            goto L6
        L5:
            r2 = r3
        L6:
            int r3 = r1.J()
            if (r3 == 0) goto L24
            if (r2 != 0) goto Lf
            goto L24
        Lf:
            r1.a1()
            r3 = 1
            if (r2 <= 0) goto L17
            r0 = r3
            goto L18
        L17:
            r0 = -1
        L18:
            int r2 = java.lang.Math.abs(r2)
            r1.x1(r0, r2, r3, r4)
            androidx.recyclerview.widget.LinearLayoutManager$c r2 = r1.f33086Q
            r1.V0(r4, r2, r5)
        L24:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public void v0(android.os.Parcelable r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager.d
            if (r0 == 0) goto L12
            androidx.recyclerview.widget.LinearLayoutManager$d r3 = (androidx.recyclerview.widget.LinearLayoutManager.d) r3
            r2.f33096c0 = r3
            int r0 = r2.f33093Z
            r1 = -1
            if (r0 == r1) goto Lf
            r3.f33121a = r1
        Lf:
            r2.F0()
        L12:
            return
    }

    public final void v1(int r3) {
            r2 = this;
            if (r3 == 0) goto L12
            r0 = 1
            if (r3 != r0) goto L6
            goto L12
        L6:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid orientation:"
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
        L12:
            r0 = 0
            r2.o(r0)
            int r0 = r2.f33085M
            if (r3 != r0) goto L20
            androidx.recyclerview.widget.z r0 = r2.f33087T
            if (r0 != 0) goto L1f
            goto L20
        L1f:
            return
        L20:
            androidx.recyclerview.widget.z r0 = androidx.recyclerview.widget.z.a(r2, r3)
            r2.f33087T = r0
            androidx.recyclerview.widget.LinearLayoutManager$a r1 = r2.f33097d0
            r1.f33101a = r0
            r2.f33085M = r3
            r2.F0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void w(int r6, androidx.recyclerview.widget.o.b r7) {
            r5 = this;
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = r5.f33096c0
            r1 = -1
            r2 = 0
            if (r0 == 0) goto Ld
            int r3 = r0.f33121a
            if (r3 < 0) goto Ld
            boolean r0 = r0.f33123c
            goto L1c
        Ld:
            r5.s1()
            boolean r0 = r5.f33090W
            int r3 = r5.f33093Z
            if (r3 != r1) goto L1c
            if (r0 == 0) goto L1b
            int r3 = r6 + (-1)
            goto L1c
        L1b:
            r3 = r2
        L1c:
            if (r0 == 0) goto L1f
            goto L20
        L1f:
            r1 = 1
        L20:
            r0 = r2
        L21:
            int r4 = r5.f33099f0
            if (r0 >= r4) goto L30
            if (r3 < 0) goto L30
            if (r3 >= r6) goto L30
            r7.a(r3, r2)
            int r3 = r3 + r1
            int r0 = r0 + 1
            goto L21
        L30:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public android.os.Parcelable w0() {
            r3 = this;
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = r3.f33096c0
            if (r0 == 0) goto L16
            androidx.recyclerview.widget.LinearLayoutManager$d r3 = new androidx.recyclerview.widget.LinearLayoutManager$d
            r3.<init>()
            int r1 = r0.f33121a
            r3.f33121a = r1
            int r1 = r0.f33122b
            r3.f33122b = r1
            boolean r0 = r0.f33123c
            r3.f33123c = r0
            return r3
        L16:
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = new androidx.recyclerview.widget.LinearLayoutManager$d
            r0.<init>()
            int r1 = r3.J()
            if (r1 <= 0) goto L61
            r3.a1()
            boolean r1 = r3.f33088U
            boolean r2 = r3.f33090W
            r1 = r1 ^ r2
            r0.f33123c = r1
            if (r1 == 0) goto L47
            android.view.View r1 = r3.l1()
            androidx.recyclerview.widget.z r2 = r3.f33087T
            int r2 = r2.g()
            androidx.recyclerview.widget.z r3 = r3.f33087T
            int r3 = r3.b(r1)
            int r2 = r2 - r3
            r0.f33122b = r2
            int r3 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            r0.f33121a = r3
            return r0
        L47:
            android.view.View r1 = r3.m1()
            int r2 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            r0.f33121a = r2
            androidx.recyclerview.widget.z r2 = r3.f33087T
            int r1 = r2.e(r1)
            androidx.recyclerview.widget.z r3 = r3.f33087T
            int r3 = r3.k()
            int r1 = r1 - r3
            r0.f33122b = r1
            return r0
        L61:
            r3 = -1
            r0.f33121a = r3
            return r0
    }

    public void w1(boolean r2) {
            r1 = this;
            r0 = 0
            r1.o(r0)
            boolean r0 = r1.f33091X
            if (r0 != r2) goto L9
            return
        L9:
            r1.f33091X = r2
            r1.F0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int x(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.W0(r1)
            return r0
    }

    public final void x1(int r5, int r6, boolean r7, androidx.recyclerview.widget.RecyclerView.z r8) {
            r4 = this;
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r4.f33086Q
            androidx.recyclerview.widget.z r1 = r4.f33087T
            int r1 = r1.i()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L16
            androidx.recyclerview.widget.z r1 = r4.f33087T
            int r1 = r1.f()
            if (r1 != 0) goto L16
            r1 = r3
            goto L17
        L16:
            r1 = r2
        L17:
            r0.l = r1
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r4.f33086Q
            r0.f33115f = r5
            int[] r0 = r4.f33100g0
            r0[r2] = r2
            r0[r3] = r2
            r4.U0(r8, r0)
            r8 = r0[r2]
            int r8 = java.lang.Math.max(r2, r8)
            r0 = r0[r3]
            int r0 = java.lang.Math.max(r2, r0)
            if (r5 != r3) goto L35
            r2 = r3
        L35:
            androidx.recyclerview.widget.LinearLayoutManager$c r5 = r4.f33086Q
            if (r2 == 0) goto L3b
            r1 = r0
            goto L3c
        L3b:
            r1 = r8
        L3c:
            r5.f33117h = r1
            if (r2 == 0) goto L41
            goto L42
        L41:
            r8 = r0
        L42:
            r5.f33118i = r8
            r8 = -1
            if (r2 == 0) goto L7e
            androidx.recyclerview.widget.z r0 = r4.f33087T
            int r0 = r0.h()
            int r0 = r0 + r1
            r5.f33117h = r0
            android.view.View r5 = r4.l1()
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r4.f33086Q
            boolean r1 = r4.f33090W
            if (r1 == 0) goto L5b
            r3 = r8
        L5b:
            r0.f33114e = r3
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r1 = r4.f33086Q
            int r2 = r1.f33114e
            int r8 = r8 + r2
            r0.f33113d = r8
            androidx.recyclerview.widget.z r8 = r4.f33087T
            int r8 = r8.b(r5)
            r1.f33111b = r8
            androidx.recyclerview.widget.z r8 = r4.f33087T
            int r5 = r8.b(r5)
            androidx.recyclerview.widget.z r8 = r4.f33087T
            int r8 = r8.g()
            int r5 = r5 - r8
            goto Lba
        L7e:
            android.view.View r5 = r4.m1()
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r4.f33086Q
            int r1 = r0.f33117h
            androidx.recyclerview.widget.z r2 = r4.f33087T
            int r2 = r2.k()
            int r2 = r2 + r1
            r0.f33117h = r2
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r4.f33086Q
            boolean r1 = r4.f33090W
            if (r1 == 0) goto L96
            goto L97
        L96:
            r3 = r8
        L97:
            r0.f33114e = r3
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            androidx.recyclerview.widget.LinearLayoutManager$c r1 = r4.f33086Q
            int r2 = r1.f33114e
            int r8 = r8 + r2
            r0.f33113d = r8
            androidx.recyclerview.widget.z r8 = r4.f33087T
            int r8 = r8.e(r5)
            r1.f33111b = r8
            androidx.recyclerview.widget.z r8 = r4.f33087T
            int r5 = r8.e(r5)
            int r5 = -r5
            androidx.recyclerview.widget.z r8 = r4.f33087T
            int r8 = r8.k()
            int r5 = r5 + r8
        Lba:
            androidx.recyclerview.widget.LinearLayoutManager$c r4 = r4.f33086Q
            r4.f33112c = r6
            if (r7 == 0) goto Lc3
            int r6 = r6 - r5
            r4.f33112c = r6
        Lc3:
            r4.f33116g = r5
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int y(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.X0(r1)
            return r0
    }

    public final void y1(int r3, int r4) {
            r2 = this;
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r2.f33086Q
            androidx.recyclerview.widget.z r1 = r2.f33087T
            int r1 = r1.g()
            int r1 = r1 - r4
            r0.f33112c = r1
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r2.f33086Q
            boolean r2 = r2.f33090W
            r1 = 1
            if (r2 == 0) goto L14
            r2 = -1
            goto L15
        L14:
            r2 = r1
        L15:
            r0.f33114e = r2
            r0.f33113d = r3
            r0.f33115f = r1
            r0.f33111b = r4
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f33116g = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @android.annotation.SuppressLint({"UnknownNullness"})
    public int z(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.Y0(r1)
            return r0
    }

    public final void z1(int r3, int r4) {
            r2 = this;
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r2.f33086Q
            androidx.recyclerview.widget.z r1 = r2.f33087T
            int r1 = r1.k()
            int r1 = r4 - r1
            r0.f33112c = r1
            androidx.recyclerview.widget.LinearLayoutManager$c r0 = r2.f33086Q
            r0.f33113d = r3
            boolean r2 = r2.f33090W
            r3 = -1
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = r3
        L18:
            r0.f33114e = r2
            r0.f33115f = r3
            r0.f33111b = r4
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f33116g = r2
            return
    }
}
