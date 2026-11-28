package com.airbnb.epoxy.stickyheader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "a", "b", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StickyHeaderLinearLayoutManager extends androidx.recyclerview.widget.LinearLayoutManager {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.airbnb.epoxy.AbstractC3229f f37539h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f37540i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final java.util.ArrayList f37541j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.a f37542k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public android.view.View f37543l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f37544m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f37545n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f37546o0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends androidx.recyclerview.widget.RecyclerView.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37547a;

        public a(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1) {
                r0 = this;
                r0.f37547a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
                r5 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r5 = r5.f37547a
                java.util.ArrayList r0 = r5.f37541j0
                r0.clear()
                com.airbnb.epoxy.f r0 = r5.f37539h0
                r1 = 0
                if (r0 == 0) goto L11
                int r0 = r0.d()
                goto L12
            L11:
                r0 = r1
            L12:
                r2 = r1
            L13:
                java.util.ArrayList r3 = r5.f37541j0
                if (r2 >= r0) goto L2d
                com.airbnb.epoxy.f r4 = r5.f37539h0
                if (r4 == 0) goto L20
                boolean r4 = r4.z(r2)
                goto L21
            L20:
                r4 = r1
            L21:
                if (r4 == 0) goto L2a
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                r3.add(r4)
            L2a:
                int r2 = r2 + 1
                goto L13
            L2d:
                android.view.View r0 = r5.f37543l0
                if (r0 == 0) goto L41
                int r0 = r5.f37544m0
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                boolean r0 = r3.contains(r0)
                if (r0 != 0) goto L41
                r0 = 0
                r5.K1(r0)
            L41:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int r6, int r7) {
                r5 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r5 = r5.f37547a
                java.util.ArrayList r0 = r5.f37541j0
                int r0 = r0.size()
                java.util.ArrayList r1 = r5.f37541j0
                r2 = -1
                if (r0 <= 0) goto L2a
                int r3 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.B1(r5, r6)
            L11:
                if (r3 == r2) goto L2a
                if (r3 >= r0) goto L2a
                java.lang.Object r4 = r1.get(r3)
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                int r4 = r4 + r7
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r1.set(r3, r4)
                int r3 = r3 + 1
                goto L11
            L2a:
                int r7 = r7 + r6
            L2b:
                if (r6 >= r7) goto L51
                com.airbnb.epoxy.f r0 = r5.f37539h0
                if (r0 == 0) goto L36
                boolean r0 = r0.z(r6)
                goto L37
            L36:
                r0 = 0
            L37:
                if (r0 == 0) goto L4e
                int r0 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.B1(r5, r6)
                if (r0 == r2) goto L47
                java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
                r1.add(r0, r3)
                goto L4e
            L47:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                r1.add(r0)
            L4e:
                int r6 = r6 + 1
                goto L2b
            L51:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int r7, int r8) {
                r6 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r6.f37547a
                java.util.ArrayList r1 = r0.f37541j0
                int r1 = r1.size()
                if (r1 <= 0) goto L83
                java.util.ArrayList r2 = r0.f37541j0
                r3 = -1
                if (r7 >= r8) goto L4a
                int r0 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.B1(r0, r7)
            L13:
                if (r0 == r3) goto L83
                if (r0 >= r1) goto L83
                java.lang.Object r4 = r2.get(r0)
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                if (r4 < r7) goto L35
                int r5 = r7 + 1
                if (r4 >= r5) goto L35
                int r5 = r8 - r7
                int r4 = r4 - r5
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r2.set(r0, r4)
                r6.g(r0)
                goto L47
            L35:
                int r5 = r7 + 1
                if (r4 < r5) goto L83
                if (r4 > r8) goto L83
                int r4 = r4 + (-1)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r2.set(r0, r4)
                r6.g(r0)
            L47:
                int r0 = r0 + 1
                goto L13
            L4a:
                int r0 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.B1(r0, r8)
            L4e:
                if (r0 == r3) goto L83
                if (r0 >= r1) goto L83
                java.lang.Object r4 = r2.get(r0)
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                if (r4 < r7) goto L70
                int r5 = r7 + 1
                if (r4 >= r5) goto L70
                int r5 = r8 - r7
                int r5 = r5 + r4
                java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
                r2.set(r0, r4)
                r6.g(r0)
                goto L80
            L70:
                if (r8 > r4) goto L83
                if (r4 > r7) goto L83
                int r4 = r4 + 1
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r2.set(r0, r4)
                r6.g(r0)
            L80:
                int r0 = r0 + 1
                goto L4e
            L83:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int r7, int r8) {
                r6 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r6 = r6.f37547a
                java.util.ArrayList r0 = r6.f37541j0
                int r0 = r0.size()
                if (r0 <= 0) goto L54
                int r1 = r7 + r8
                int r2 = r1 + (-1)
                r3 = -1
                java.util.ArrayList r4 = r6.f37541j0
                if (r7 > r2) goto L23
            L13:
                int r5 = r6.G1(r2)
                if (r5 == r3) goto L1e
                r4.remove(r5)
                int r0 = r0 + (-1)
            L1e:
                if (r2 == r7) goto L23
                int r2 = r2 + (-1)
                goto L13
            L23:
                android.view.View r7 = r6.f37543l0
                if (r7 == 0) goto L37
                int r7 = r6.f37544m0
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                boolean r7 = r4.contains(r7)
                if (r7 != 0) goto L37
                r7 = 0
                r6.K1(r7)
            L37:
                int r6 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.B1(r6, r1)
            L3b:
                if (r6 == r3) goto L54
                if (r6 >= r0) goto L54
                java.lang.Object r7 = r4.get(r6)
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                int r7 = r7 - r8
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                r4.set(r6, r7)
                int r6 = r6 + 1
                goto L3b
            L54:
                return
        }

        public final void g(int r3) {
                r2 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r2 = r2.f37547a
                java.util.ArrayList r0 = r2.f37541j0
                java.lang.Object r3 = r0.remove(r3)
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                int r0 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.B1(r2, r3)
                r1 = -1
                java.util.ArrayList r2 = r2.f37541j0
                if (r0 == r1) goto L1f
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.add(r0, r3)
                return
            L1f:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.add(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Parcelable f37548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37550c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements android.os.Parcelable.Creator<com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b> {
            @Override // android.os.Parcelable.Creator
            public final com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b createFromParcel(android.os.Parcel r3) {
                    r2 = this;
                    java.lang.String r2 = "parcel"
                    kotlin.jvm.internal.l.g(r3, r2)
                    com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b r2 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b
                    java.lang.Class<com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b> r0 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b.class
                    java.lang.ClassLoader r0 = r0.getClassLoader()
                    android.os.Parcelable r0 = r3.readParcelable(r0)
                    int r1 = r3.readInt()
                    int r3 = r3.readInt()
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // android.os.Parcelable.Creator
            public final com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b[] newArray(int r1) {
                    r0 = this;
                    com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b[] r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b[r1]
                    return r0
            }
        }

        static {
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b$a r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b$a
                r0.<init>()
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b.CREATOR = r0
                return
        }

        public b(android.os.Parcelable r2, int r3, int r4) {
                r1 = this;
                java.lang.String r0 = "superState"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f37548a = r2
                r1.f37549b = r3
                r1.f37550c = r4
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b r5 = (com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b) r5
                android.os.Parcelable r1 = r5.f37548a
                android.os.Parcelable r3 = r4.f37548a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f37549b
                int r3 = r5.f37549b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                int r4 = r4.f37550c
                int r5 = r5.f37550c
                if (r4 == r5) goto L25
                return r2
            L25:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                android.os.Parcelable r0 = r3.f37548a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f37549b
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f37550c
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SavedState(superState="
                r0.<init>(r1)
                android.os.Parcelable r1 = r2.f37548a
                r0.append(r1)
                java.lang.String r1 = ", scrollPosition="
                r0.append(r1)
                int r1 = r2.f37549b
                r0.append(r1)
                java.lang.String r1 = ", scrollOffset="
                r0.append(r1)
                int r2 = r2.f37550c
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                java.lang.String r0 = "out"
                kotlin.jvm.internal.l.g(r2, r0)
                android.os.Parcelable r0 = r1.f37548a
                r2.writeParcelable(r0, r3)
                int r3 = r1.f37549b
                r2.writeInt(r3)
                int r1 = r1.f37550c
                r2.writeInt(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37552b;

        public c(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.z r2) {
                r0 = this;
                r0.f37551a = r1
                r0.f37552b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37551a
                androidx.recyclerview.widget.RecyclerView$z r1 = r1.f37552b
                int r1 = r0.W0(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37554b;

        public d(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.z r2) {
                r0 = this;
                r0.f37553a = r1
                r0.f37554b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37553a
                androidx.recyclerview.widget.RecyclerView$z r1 = r1.f37554b
                int r1 = r0.X0(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37556b;

        public e(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.z r2) {
                r0 = this;
                r0.f37555a = r1
                r0.f37556b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37555a
                androidx.recyclerview.widget.RecyclerView$z r1 = r1.f37556b
                int r1 = r0.Y0(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<android.graphics.PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37558b;

        public f(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, int r2) {
                r0 = this;
                r0.f37557a = r1
                r0.f37558b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final android.graphics.PointF invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37557a
                int r1 = r1.f37558b
                android.graphics.PointF r1 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.A1(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37560b;

        public g(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.z r2) {
                r0 = this;
                r0.f37559a = r1
                r0.f37560b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37559a
                androidx.recyclerview.widget.RecyclerView$z r1 = r1.f37560b
                int r1 = r0.W0(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37562b;

        public h(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.z r2) {
                r0 = this;
                r0.f37561a = r1
                r0.f37562b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37561a
                androidx.recyclerview.widget.RecyclerView$z r1 = r1.f37562b
                int r1 = r0.X0(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37564b;

        public i(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.z r2) {
                r0 = this;
                r0.f37563a = r1
                r0.f37564b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r1 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r1.f37563a
                androidx.recyclerview.widget.RecyclerView$z r1 = r1.f37564b
                int r1 = r0.Y0(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<android.view.View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f37566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f37567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.u f37568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37569e;

        public j(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, android.view.View r2, int r3, androidx.recyclerview.widget.RecyclerView.u r4, androidx.recyclerview.widget.RecyclerView.z r5) {
                r0 = this;
                r0.f37565a = r1
                r0.f37566b = r2
                r0.f37567c = r3
                r0.f37568d = r4
                r0.f37569e = r5
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final android.view.View invoke() {
                r4 = this;
                android.view.View r0 = r4.f37566b
                androidx.recyclerview.widget.RecyclerView$u r1 = r4.f37568d
                androidx.recyclerview.widget.RecyclerView$z r2 = r4.f37569e
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r3 = r4.f37565a
                int r4 = r4.f37567c
                android.view.View r4 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.C1(r3, r0, r4, r1, r2)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.u f37571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37572c;

        public k(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
                r0 = this;
                r0.f37570a = r1
                r0.f37571b = r2
                r0.f37572c = r3
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0 = r2.f37570a
                androidx.recyclerview.widget.RecyclerView$u r1 = r2.f37571b
                androidx.recyclerview.widget.RecyclerView$z r2 = r2.f37572c
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.D1(r0, r1, r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.u f37575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37576d;

        public l(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
                r0 = this;
                r0.f37573a = r1
                r0.f37574b = r2
                r0.f37575c = r3
                r0.f37576d = r4
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r3 = this;
                androidx.recyclerview.widget.RecyclerView$u r0 = r3.f37575c
                androidx.recyclerview.widget.RecyclerView$z r1 = r3.f37576d
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r2 = r3.f37573a
                int r3 = r3.f37574b
                int r3 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.E1(r2, r3, r0, r1)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f37577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.u f37579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.z f37580d;

        public m(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r1, int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
                r0 = this;
                r0.f37577a = r1
                r0.f37578b = r2
                r0.f37579c = r3
                r0.f37580d = r4
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Integer invoke() {
                r3 = this;
                androidx.recyclerview.widget.RecyclerView$u r0 = r3.f37579c
                androidx.recyclerview.widget.RecyclerView$z r1 = r3.f37580d
                com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r2 = r3.f37577a
                int r3 = r3.f37578b
                int r3 = com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.F1(r2, r3, r0, r1)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                return r3
        }
    }

    public StickyHeaderLinearLayoutManager(android.content.Context r1) {
            r0 = this;
            r1 = 1
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f37541j0 = r1
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$a r1 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$a
            r1.<init>(r0)
            r0.f37542k0 = r1
            r1 = -1
            r0.f37544m0 = r1
            r0.f37545n0 = r1
            return
    }

    public static final /* synthetic */ android.graphics.PointF A1(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0, int r1) {
            android.graphics.PointF r0 = super.a(r1)
            return r0
    }

    public static final int B1(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r5, int r6) {
            java.util.ArrayList r5 = r5.f37541j0
            int r0 = r5.size()
            int r0 = r0 + (-1)
            r1 = 0
        L9:
            if (r1 > r0) goto L31
            int r2 = r1 + r0
            int r2 = r2 / 2
            if (r2 <= 0) goto L21
            int r3 = r2 + (-1)
            java.lang.Object r4 = r5.get(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 < r6) goto L21
            r0 = r3
            goto L9
        L21:
            java.lang.Object r1 = r5.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 >= r6) goto L30
            int r1 = r2 + 1
            goto L9
        L30:
            return r2
        L31:
            r5 = -1
            return r5
    }

    public static final /* synthetic */ android.view.View C1(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0, android.view.View r1, int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            android.view.View r0 = super.i0(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ void D1(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0, androidx.recyclerview.widget.RecyclerView.u r1, androidx.recyclerview.widget.RecyclerView.z r2) {
            super.t0(r1, r2)
            return
    }

    public static final /* synthetic */ int E1(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0, int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            int r0 = super.G0(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ int F1(com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r0, int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            int r0 = super.I0(r1, r2, r3)
            return r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int A(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$g r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$g
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int B(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$h r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$h
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int C(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$i r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$i
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$l r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$l
            r0.<init>(r1, r2, r3, r4)
            java.lang.Object r2 = r1.J1(r0)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 == 0) goto L1f
            r4 = 0
            r1.M1(r3, r4)
        L1f:
            return r2
    }

    public final int G1(int r5) {
            r4 = this;
            java.util.ArrayList r4 = r4.f37541j0
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L9:
            if (r1 > r0) goto L2e
            int r2 = r1 + r0
            int r2 = r2 / 2
            java.lang.Object r3 = r4.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 <= r5) goto L1e
            int r0 = r2 + (-1)
            goto L9
        L1e:
            java.lang.Object r1 = r4.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 >= r5) goto L2d
            int r1 = r2 + 1
            goto L9
        L2d:
            return r2
        L2e:
            r4 = -1
            return r4
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void H0(int r2) {
            r1 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.u1(r2, r0)
            return
    }

    public final int H1(int r5) {
            r4 = this;
            java.util.ArrayList r4 = r4.f37541j0
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L9:
            if (r1 > r0) goto L36
            int r2 = r1 + r0
            int r2 = r2 / 2
            java.lang.Object r3 = r4.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 <= r5) goto L1e
            int r0 = r2 + (-1)
            goto L9
        L1e:
            int r1 = r4.size()
            int r1 = r1 + (-1)
            if (r2 >= r1) goto L35
            int r1 = r2 + 1
            java.lang.Object r3 = r4.get(r1)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 > r5) goto L35
            goto L9
        L35:
            return r2
        L36:
            r4 = -1
            return r4
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r4, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$m r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$m
            r0.<init>(r1, r2, r3, r4)
            java.lang.Object r2 = r1.J1(r0)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 == 0) goto L1f
            r4 = 0
            r1.M1(r3, r4)
        L1f:
            return r2
    }

    public final void I1(android.view.View r5) {
            r4 = this;
            r4.c0(r5)
            int r0 = r4.f33085M
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L1c
            int r0 = r4.getPaddingLeft()
            int r1 = r4.f33249H
            int r4 = r4.getPaddingRight()
            int r1 = r1 - r4
            int r4 = r5.getMeasuredHeight()
            r5.layout(r0, r2, r1, r4)
            return
        L1c:
            int r0 = r4.getPaddingTop()
            int r1 = r5.getMeasuredWidth()
            int r3 = r4.f33250L
            int r4 = r4.getPaddingBottom()
            int r3 = r3 - r4
            r5.layout(r2, r0, r1, r3)
            return
    }

    public final <T> T J1(p308oi.a<? extends T> r3) {
            r2 = this;
            android.view.View r0 = r2.f37543l0
            if (r0 == 0) goto L11
            androidx.recyclerview.widget.f r1 = r2.f33251a
            int r0 = r1.j(r0)
            if (r0 < 0) goto L11
            androidx.recyclerview.widget.f r1 = r2.f33251a
            r1.c(r0)
        L11:
            java.lang.Object r3 = r3.invoke()
            android.view.View r0 = r2.f37543l0
            if (r0 == 0) goto L1d
            r1 = -1
            r2.p(r0, r1)
        L1d:
            return r3
    }

    public final void K1(androidx.recyclerview.widget.RecyclerView.u r4) {
            r3 = this;
            android.view.View r0 = r3.f37543l0
            if (r0 != 0) goto L5
            goto L32
        L5:
            r1 = 0
            r3.f37543l0 = r1
            r1 = -1
            r3.f37544m0 = r1
            r1 = 0
            r0.setTranslationX(r1)
            r0.setTranslationY(r1)
            com.airbnb.epoxy.f r1 = r3.f37539h0
            if (r1 == 0) goto L19
            r1.G(r0)
        L19:
            androidx.recyclerview.widget.RecyclerView$D r1 = androidx.recyclerview.widget.RecyclerView.O(r0)
            int r2 = r1.f33224j
            r2 = r2 & (-129(0xffffffffffffff7f, float:NaN))
            r1.f33224j = r2
            r1.o()
            r2 = 4
            r1.a(r2)
            r3.D0(r0)
            if (r4 == 0) goto L32
            r4.j(r0)
        L32:
            return
    }

    public final void L1(androidx.recyclerview.widget.RecyclerView.f<?> r3) {
            r2 = this;
            com.airbnb.epoxy.f r0 = r2.f37539h0
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$a r1 = r2.f37542k0
            if (r0 == 0) goto L9
            r0.v(r1)
        L9:
            boolean r0 = r3 instanceof com.airbnb.epoxy.AbstractC3229f
            if (r0 == 0) goto L1a
            com.airbnb.epoxy.f r3 = (com.airbnb.epoxy.AbstractC3229f) r3
            r2.f37539h0 = r3
            if (r3 == 0) goto L16
            r3.t(r1)
        L16:
            r1.a()
            return
        L1a:
            r3 = 0
            r2.f37539h0 = r3
            java.util.ArrayList r2 = r2.f37541j0
            r2.clear()
            return
    }

    public final void M1(androidx.recyclerview.widget.RecyclerView.u r19, boolean r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            java.util.ArrayList r2 = r0.f37541j0
            int r3 = r2.size()
            int r4 = r0.J()
            if (r3 <= 0) goto L311
            if (r4 <= 0) goto L311
            r7 = 0
            r5 = r7
        L14:
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = -1
            if (r5 >= r4) goto L9c
            android.view.View r6 = r0.I(r5)
            kotlin.jvm.internal.l.d(r6)
            android.view.ViewGroup$LayoutParams r12 = r6.getLayoutParams()
            java.lang.String r13 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams"
            kotlin.jvm.internal.l.e(r12, r13)
            androidx.recyclerview.widget.RecyclerView$o r12 = (androidx.recyclerview.widget.RecyclerView.o) r12
            androidx.recyclerview.widget.RecyclerView$D r13 = r12.f33269a
            boolean r13 = r13.j()
            if (r13 != 0) goto L98
            androidx.recyclerview.widget.RecyclerView$D r13 = r12.f33269a
            boolean r13 = r13.h()
            if (r13 != 0) goto L98
            int r13 = r0.f33085M
            if (r13 != r8) goto L6a
            boolean r13 = r0.f33089V
            if (r13 == 0) goto L59
            int r13 = r6.getTop()
            float r13 = (float) r13
            float r14 = r6.getTranslationY()
            float r14 = r14 + r13
            int r13 = r0.f33250L
            float r13 = (float) r13
            float r15 = r0.f37540i0
            float r13 = r13 + r15
            int r13 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            if (r13 > 0) goto L98
            goto L8f
        L59:
            int r13 = r6.getBottom()
            float r13 = (float) r13
            float r14 = r6.getTranslationY()
            float r13 = r13 - r14
            float r14 = r0.f37540i0
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r13 < 0) goto L98
            goto L8f
        L6a:
            boolean r13 = r0.f33089V
            if (r13 == 0) goto L81
            int r13 = r6.getLeft()
            float r13 = (float) r13
            float r14 = r6.getTranslationX()
            float r14 = r14 + r13
            int r13 = r0.f33249H
            float r13 = (float) r13
            float r13 = r13 + r9
            int r13 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            if (r13 > 0) goto L98
            goto L8f
        L81:
            int r13 = r6.getRight()
            float r13 = (float) r13
            float r14 = r6.getTranslationX()
            float r13 = r13 - r14
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 < 0) goto L98
        L8f:
            androidx.recyclerview.widget.RecyclerView$D r4 = r12.f33269a
            int r4 = r4.c()
            r12 = r4
            r13 = r5
            goto L9f
        L98:
            int r5 = r5 + 1
            goto L14
        L9c:
            r6 = r10
            r12 = r11
            r13 = r12
        L9f:
            if (r6 == 0) goto L311
            if (r12 == r11) goto L311
            int r4 = r0.H1(r12)
            if (r4 == r11) goto Lb4
            java.lang.Object r5 = r2.get(r4)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            goto Lb5
        Lb4:
            r5 = r11
        Lb5:
            int r4 = r4 + r8
            if (r3 <= r4) goto Lc4
            java.lang.Object r2 = r2.get(r4)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r14 = r2
            goto Lc5
        Lc4:
            r14 = r11
        Lc5:
            if (r5 == r11) goto L311
            if (r5 != r12) goto L11c
            int r2 = r0.f33085M
            if (r2 != r8) goto Lf7
            boolean r2 = r0.f33089V
            if (r2 == 0) goto Le6
            int r2 = r6.getBottom()
            float r2 = (float) r2
            float r3 = r6.getTranslationY()
            float r2 = r2 - r3
            int r3 = r0.f33250L
            float r3 = (float) r3
            float r4 = r0.f37540i0
            float r3 = r3 + r4
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L311
            goto L11c
        Le6:
            int r2 = r6.getTop()
            float r2 = (float) r2
            float r3 = r6.getTranslationY()
            float r3 = r3 + r2
            float r2 = r0.f37540i0
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L311
            goto L11c
        Lf7:
            boolean r2 = r0.f33089V
            if (r2 == 0) goto L10e
            int r2 = r6.getRight()
            float r2 = (float) r2
            float r3 = r6.getTranslationX()
            float r2 = r2 - r3
            int r3 = r0.f33249H
            float r3 = (float) r3
            float r3 = r3 + r9
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L311
            goto L11c
        L10e:
            int r2 = r6.getLeft()
            float r2 = (float) r2
            float r3 = r6.getTranslationX()
            float r3 = r3 + r2
            int r2 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r2 >= 0) goto L311
        L11c:
            int r2 = r5 + 1
            if (r14 == r2) goto L311
            android.view.View r2 = r0.f37543l0
            if (r2 == 0) goto L138
            com.airbnb.epoxy.f r3 = r0.f37539h0
            if (r3 == 0) goto L135
            androidx.recyclerview.widget.RecyclerView$D r2 = androidx.recyclerview.widget.RecyclerView.O(r2)
            int r2 = r2.f33220f
            int r3 = r3.f(r5)
            if (r2 != r3) goto L135
            goto L138
        L135:
            r18.K1(r19)
        L138:
            android.view.View r2 = r0.f37543l0
            if (r2 != 0) goto L188
            android.view.View r2 = r1.e(r5)
            java.lang.String r3 = "recycler.getViewForPosition(position)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.airbnb.epoxy.f r3 = r0.f37539h0
            if (r3 == 0) goto L14c
            r3.F(r2)
        L14c:
            r0.m(r2)
            r0.I1(r2)
            android.view.ViewParent r3 = r2.getParent()
            androidx.recyclerview.widget.RecyclerView r4 = r0.f33252b
            if (r3 != r4) goto L175
            int r3 = r4.indexOfChild(r2)
            if (r3 == r11) goto L175
            androidx.recyclerview.widget.RecyclerView$D r3 = androidx.recyclerview.widget.RecyclerView.O(r2)
            r4 = 128(0x80, float:1.8E-43)
            r3.a(r4)
            androidx.recyclerview.widget.RecyclerView r4 = r0.f33252b
            androidx.recyclerview.widget.J r4 = r4.f33181g
            r4.d(r3)
            r0.f37543l0 = r2
            r0.f37544m0 = r5
            goto L188
        L175:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "View should be fully attached to be ignored"
            r2.<init>(r3)
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33252b
            java.lang.String r0 = H.C1151a.c(r0, r2)
            r1.<init>(r0)
            throw r1
        L188:
            if (r20 != 0) goto L195
            android.view.View r2 = r0.f37543l0
            kotlin.jvm.internal.l.d(r2)
            int r2 = androidx.recyclerview.widget.RecyclerView.n.V(r2)
            if (r2 == r5) goto L20d
        L195:
            android.view.View r15 = r0.f37543l0
            kotlin.jvm.internal.l.d(r15)
            r1.getClass()
            androidx.recyclerview.widget.RecyclerView$D r2 = androidx.recyclerview.widget.RecyclerView.O(r15)
            androidx.recyclerview.widget.RecyclerView r3 = r1.f33287h
            if (r2 == 0) goto L2ff
            androidx.recyclerview.widget.a r4 = r3.f33177e
            int r4 = r4.f(r5, r7)
            if (r4 < 0) goto L2d5
            androidx.recyclerview.widget.RecyclerView$f r6 = r3.f33204y
            int r6 = r6.d()
            if (r4 >= r6) goto L2d5
            r16 = r3
            r3 = r4
            r4 = r5
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r20 = r16
            r1.m(r2, r3, r4, r5)
            android.view.View r1 = r2.f33215a
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            if (r3 != 0) goto L1d5
            android.view.ViewGroup$LayoutParams r3 = r20.generateDefaultLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r3 = (androidx.recyclerview.widget.RecyclerView.o) r3
            r1.setLayoutParams(r3)
            goto L1e9
        L1d5:
            r5 = r20
            boolean r6 = r5.checkLayoutParams(r3)
            if (r6 != 0) goto L1e7
            android.view.ViewGroup$LayoutParams r3 = r5.generateLayoutParams(r3)
            androidx.recyclerview.widget.RecyclerView$o r3 = (androidx.recyclerview.widget.RecyclerView.o) r3
            r1.setLayoutParams(r3)
            goto L1e9
        L1e7:
            androidx.recyclerview.widget.RecyclerView$o r3 = (androidx.recyclerview.widget.RecyclerView.o) r3
        L1e9:
            r3.f33271c = r8
            r3.f33269a = r2
            android.view.ViewParent r1 = r1.getParent()
            if (r1 != 0) goto L1f5
            r1 = r8
            goto L1f6
        L1f5:
            r1 = r7
        L1f6:
            r3.f33272d = r1
            r0.f37544m0 = r4
            r0.I1(r15)
            int r1 = r0.f37545n0
            if (r1 == r11) goto L20d
            android.view.ViewTreeObserver r1 = r15.getViewTreeObserver()
            q6.a r2 = new q6.a
            r2.<init>(r15, r0)
            r1.addOnGlobalLayoutListener(r2)
        L20d:
            android.view.View r1 = r0.f37543l0
            if (r1 == 0) goto L318
            if (r14 == r11) goto L21d
            int r14 = r14 - r12
            int r14 = r14 + r13
            android.view.View r2 = r0.I(r14)
            android.view.View r3 = r0.f37543l0
            if (r2 != r3) goto L21e
        L21d:
            r2 = r10
        L21e:
            int r3 = r0.f33085M
            if (r3 != 0) goto L275
            boolean r3 = r0.f33089V
            if (r3 == 0) goto L22f
            int r3 = r0.f33249H
            int r4 = r1.getWidth()
            int r3 = r3 - r4
            float r3 = (float) r3
            float r9 = r9 + r3
        L22f:
            if (r2 == 0) goto L275
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L23c
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L23d
        L23c:
            r3 = r10
        L23d:
            if (r3 == 0) goto L242
            int r3 = r3.leftMargin
            goto L243
        L242:
            r3 = r7
        L243:
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L24e
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L24f
        L24e:
            r4 = r10
        L24f:
            if (r4 == 0) goto L254
            int r4 = r4.rightMargin
            goto L255
        L254:
            r4 = r7
        L255:
            boolean r5 = r0.f33089V
            if (r5 == 0) goto L266
            int r3 = r2.getRight()
            int r3 = r3 + r4
            float r3 = (float) r3
            int r4 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r4 >= 0) goto L264
            goto L275
        L264:
            r9 = r3
            goto L275
        L266:
            int r4 = r2.getLeft()
            int r4 = r4 - r3
            int r3 = r1.getWidth()
            int r4 = r4 - r3
            float r3 = (float) r4
            int r4 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r4 <= 0) goto L264
        L275:
            r1.setTranslationX(r9)
            int r3 = r0.f33085M
            if (r3 != r8) goto L2cf
            float r3 = r0.f37540i0
            boolean r4 = r0.f33089V
            if (r4 == 0) goto L28b
            int r4 = r0.f33250L
            int r5 = r1.getHeight()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r3 = r3 + r4
        L28b:
            if (r2 == 0) goto L2d1
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L298
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L299
        L298:
            r4 = r10
        L299:
            if (r4 == 0) goto L29e
            int r4 = r4.bottomMargin
            goto L29f
        L29e:
            r4 = r7
        L29f:
            android.view.ViewGroup$LayoutParams r5 = r2.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L2aa
            r10 = r5
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
        L2aa:
            if (r10 == 0) goto L2ae
            int r7 = r10.topMargin
        L2ae:
            boolean r0 = r0.f33089V
            if (r0 == 0) goto L2bf
            int r0 = r2.getBottom()
            int r0 = r0 + r4
            float r0 = (float) r0
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 >= 0) goto L2bd
            goto L2d1
        L2bd:
            r3 = r0
            goto L2d1
        L2bf:
            int r0 = r2.getTop()
            int r0 = r0 - r7
            int r2 = r1.getHeight()
            int r0 = r0 - r2
            float r0 = (float) r0
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 <= 0) goto L2bd
            goto L2d1
        L2cf:
            float r3 = r0.f37540i0
        L2d1:
            r1.setTranslationY(r3)
            return
        L2d5:
            r17 = r5
            r5 = r3
            r3 = r4
            r4 = r17
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Inconsistency detected. Invalid item position "
            java.lang.String r2 = "(offset:"
            java.lang.String r6 = ").state:"
            java.lang.StringBuilder r1 = A.e.d(r1, r4, r2, r3, r6)
            androidx.recyclerview.widget.RecyclerView$z r2 = r5.f33143K0
            int r2 = r2.b()
            r1.append(r2)
            java.lang.String r2 = r5.C()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2ff:
            r5 = r3
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter"
            r1.<init>(r2)
            java.lang.String r1 = H.C1151a.c(r5, r1)
            r0.<init>(r1)
            throw r0
        L311:
            android.view.View r1 = r0.f37543l0
            if (r1 == 0) goto L318
            r18.K1(r19)
        L318:
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.y.b
    public final android.graphics.PointF a(int r2) {
            r1 = this;
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$f r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$f
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void f0(androidx.recyclerview.widget.RecyclerView.f r1) {
            r0 = this;
            r0.L1(r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void g0(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            r0.L1(r1)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final android.view.View i0(android.view.View r8, int r9, androidx.recyclerview.widget.RecyclerView.u r10, androidx.recyclerview.widget.RecyclerView.z r11) {
            r7 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r11, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$j r1 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$j
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = r2.J1(r1)
            android.view.View r7 = (android.view.View) r7
            return r7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void t0(androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            r1 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$k r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$k
            r0.<init>(r1, r2, r3)
            r1.J1(r0)
            boolean r3 = r3.f33309g
            if (r3 != 0) goto L1a
            r3 = 1
            r1.M1(r2, r3)
        L1a:
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void u1(int r6, int r7) {
            r5 = this;
            r0 = -1
            r5.f37545n0 = r0
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.f37546o0 = r1
            int r2 = r5.H1(r6)
            if (r2 == r0) goto L46
            int r3 = r5.G1(r6)
            if (r3 == r0) goto L14
            goto L46
        L14:
            int r3 = r6 + (-1)
            int r4 = r5.G1(r3)
            if (r4 == r0) goto L20
            super.u1(r3, r7)
            return
        L20:
            android.view.View r0 = r5.f37543l0
            if (r0 == 0) goto L3e
            int r0 = r5.f37544m0
            int r0 = r5.G1(r0)
            if (r2 != r0) goto L3e
            if (r7 == r1) goto L2f
            goto L30
        L2f:
            r7 = 0
        L30:
            android.view.View r0 = r5.f37543l0
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.getHeight()
            int r0 = r0 + r7
            super.u1(r6, r0)
            return
        L3e:
            r5.f37545n0 = r6
            r5.f37546o0 = r7
            super.u1(r6, r7)
            return
        L46:
            super.u1(r6, r7)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void v0(android.os.Parcelable r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b r2 = (com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager.b) r2
            int r0 = r2.f37549b
            r1.f37545n0 = r0
            int r0 = r2.f37550c
            r1.f37546o0 = r0
            android.os.Parcelable r2 = r2.f37548a
            super.v0(r2)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final android.os.Parcelable w0() {
            r3 = this;
            android.os.Parcelable r0 = super.w0()
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b r1 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b
            int r2 = r3.f37545n0
            int r3 = r3.f37546o0
            r1.<init>(r0, r2, r3)
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int x(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$c r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$c
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int y(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$d r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$d
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int z(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$e r0 = new com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$e
            r0.<init>(r1, r2)
            java.lang.Object r1 = r1.J1(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }
}
