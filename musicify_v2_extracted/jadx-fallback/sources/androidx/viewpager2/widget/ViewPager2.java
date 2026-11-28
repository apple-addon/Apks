package androidx.viewpager2.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends android.view.ViewGroup {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public B5.c f33955H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public androidx.viewpager2.widget.c f33956L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView.k f33957M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f33958Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f33959T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f33960U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public androidx.viewpager2.widget.ViewPager2.h f33961V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Rect f33962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Rect f33963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager2.widget.a f33964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.viewpager2.widget.ViewPager2.a f33967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.viewpager2.widget.ViewPager2.f f33968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33969h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.os.Parcelable f33970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.viewpager2.widget.ViewPager2.k f33971k;
    public androidx.viewpager2.widget.ViewPager2.j l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.viewpager2.widget.d f33972x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.viewpager2.widget.a f33973y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.viewpager2.widget.ViewPager2.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33974a;

        public a(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.f33974a = r1
                r0.<init>()
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e, androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r1 = r1.f33974a
                r0 = 1
                r1.f33966e = r0
                androidx.viewpager2.widget.d r1 = r1.f33972x
                r1.l = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends androidx.viewpager2.widget.ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33975a;

        public b(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.f33975a = r1
                r0.<init>()
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void a(int r1) {
                r0 = this;
                if (r1 != 0) goto L7
                androidx.viewpager2.widget.ViewPager2 r0 = r0.f33975a
                r0.f()
            L7:
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int r2) {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r1 = r1.f33975a
                int r0 = r1.f33965d
                if (r0 == r2) goto Ld
                r1.f33965d = r2
                androidx.viewpager2.widget.ViewPager2$h r1 = r1.f33961V
                r1.a()
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.viewpager2.widget.ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33976a;

        public c(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.f33976a = r1
                r0.<init>()
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int r1) {
                r0 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r0.f33976a
                r0.clearFocus()
                boolean r1 = r0.hasFocus()
                if (r1 == 0) goto L11
                androidx.viewpager2.widget.ViewPager2$k r0 = r0.f33971k
                r1 = 2
                r0.requestFocus(r1)
            L11:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends androidx.recyclerview.widget.RecyclerView.h {
        @Override // androidx.recyclerview.widget.RecyclerView.h
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int r1, int r2, java.lang.Object r3) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int r1, int r2) {
                r0 = this;
                r0.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends androidx.recyclerview.widget.LinearLayoutManager {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33977h0;

        public f(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.f33977h0 = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final boolean E0(androidx.recyclerview.widget.RecyclerView r1, android.view.View r2, android.graphics.Rect r3, boolean r4, boolean r5) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void U0(androidx.recyclerview.widget.RecyclerView.z r4, int[] r5) {
                r3 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r3.f33977h0
                int r1 = r0.getOffscreenPageLimit()
                r2 = -1
                if (r1 != r2) goto Ld
                super.U0(r4, r5)
                return
            Ld:
                int r3 = r0.getPageSize()
                int r3 = r3 * r1
                r4 = 0
                r5[r4] = r3
                r4 = 1
                r5[r4] = r3
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final void k0(androidx.recyclerview.widget.RecyclerView.u r1, androidx.recyclerview.widget.RecyclerView.z r2, p488y2.j r3) {
                r0 = this;
                super.k0(r1, r2, r3)
                androidx.viewpager2.widget.ViewPager2 r0 = r0.f33977h0
                androidx.viewpager2.widget.ViewPager2$h r0 = r0.f33961V
                r0.getClass()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final boolean y0(androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3, int r4, android.os.Bundle r5) {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r1.f33977h0
                androidx.viewpager2.widget.ViewPager2$h r0 = r0.f33961V
                r0.getClass()
                boolean r1 = super.y0(r2, r3, r4, r5)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g {
        public g() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a(int r1) {
                r0 = this;
                return
        }

        public void b(float r1, int r2, int r3) {
                r0 = this;
                return
        }

        public void c(int r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends androidx.viewpager2.widget.ViewPager2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.viewpager2.widget.ViewPager2.h.a f33978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.viewpager2.widget.ViewPager2.h.b f33979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.viewpager2.widget.e f33980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33981d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements p488y2.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.viewpager2.widget.ViewPager2.h f33982a;

            public a(androidx.viewpager2.widget.ViewPager2.h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f33982a = r1
                    return
            }

            @Override // p488y2.l
            public final boolean a(android.view.View r3) {
                    r2 = this;
                    androidx.viewpager2.widget.ViewPager2 r3 = (androidx.viewpager2.widget.ViewPager2) r3
                    int r3 = r3.getCurrentItem()
                    r0 = 1
                    int r3 = r3 + r0
                    androidx.viewpager2.widget.ViewPager2$h r2 = r2.f33982a
                    androidx.viewpager2.widget.ViewPager2 r2 = r2.f33981d
                    boolean r1 = r2.f33959T
                    if (r1 == 0) goto L13
                    r2.e(r3, r0)
                L13:
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements p488y2.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.viewpager2.widget.ViewPager2.h f33983a;

            public b(androidx.viewpager2.widget.ViewPager2.h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f33983a = r1
                    return
            }

            @Override // p488y2.l
            public final boolean a(android.view.View r3) {
                    r2 = this;
                    androidx.viewpager2.widget.ViewPager2 r3 = (androidx.viewpager2.widget.ViewPager2) r3
                    int r3 = r3.getCurrentItem()
                    r0 = 1
                    int r3 = r3 - r0
                    androidx.viewpager2.widget.ViewPager2$h r2 = r2.f33983a
                    androidx.viewpager2.widget.ViewPager2 r2 = r2.f33981d
                    boolean r1 = r2.f33959T
                    if (r1 == 0) goto L13
                    r2.e(r3, r0)
                L13:
                    return r0
            }
        }

        public h(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.<init>()
                r0.f33981d = r1
                androidx.viewpager2.widget.ViewPager2$h$a r1 = new androidx.viewpager2.widget.ViewPager2$h$a
                r1.<init>(r0)
                r0.f33978a = r1
                androidx.viewpager2.widget.ViewPager2$h$b r1 = new androidx.viewpager2.widget.ViewPager2$h$b
                r1.<init>(r0)
                r0.f33979b = r1
                return
        }

        public final void a() {
                r11 = this;
                r0 = 16908360(0x1020048, float:2.387743E-38)
                androidx.viewpager2.widget.ViewPager2 r1 = r11.f33981d
                p468x2.E.i(r1, r0)
                r2 = 0
                p468x2.E.f(r1, r2)
                r3 = 16908361(0x1020049, float:2.3877434E-38)
                p468x2.E.i(r1, r3)
                p468x2.E.f(r1, r2)
                r4 = 16908358(0x1020046, float:2.3877425E-38)
                p468x2.E.i(r1, r4)
                p468x2.E.f(r1, r2)
                r5 = 16908359(0x1020047, float:2.3877428E-38)
                p468x2.E.i(r1, r5)
                p468x2.E.f(r1, r2)
                androidx.recyclerview.widget.RecyclerView$f r6 = r1.getAdapter()
                if (r6 != 0) goto L2e
                goto L8e
            L2e:
                androidx.recyclerview.widget.RecyclerView$f r6 = r1.getAdapter()
                int r6 = r6.d()
                if (r6 != 0) goto L39
                goto L8e
            L39:
                boolean r7 = r1.f33959T
                if (r7 != 0) goto L3e
                goto L8e
            L3e:
                int r7 = r1.getOrientation()
                androidx.viewpager2.widget.ViewPager2$h$b r8 = r11.f33979b
                androidx.viewpager2.widget.ViewPager2$h$a r11 = r11.f33978a
                r9 = 1
                r10 = 0
                if (r7 != 0) goto L75
                androidx.viewpager2.widget.ViewPager2$f r4 = r1.f33968g
                int r4 = r4.U()
                if (r4 != r9) goto L53
                r2 = r9
            L53:
                if (r2 == 0) goto L57
                r4 = r0
                goto L58
            L57:
                r4 = r3
            L58:
                if (r2 == 0) goto L5b
                r0 = r3
            L5b:
                int r2 = r1.f33965d
                int r6 = r6 - r9
                if (r2 >= r6) goto L68
                y2.j$a r2 = new y2.j$a
                r2.<init>(r4, r10)
                p468x2.E.j(r1, r2, r11)
            L68:
                int r11 = r1.f33965d
                if (r11 <= 0) goto L8e
                y2.j$a r11 = new y2.j$a
                r11.<init>(r0, r10)
                p468x2.E.j(r1, r11, r8)
                return
            L75:
                int r0 = r1.f33965d
                int r6 = r6 - r9
                if (r0 >= r6) goto L82
                y2.j$a r0 = new y2.j$a
                r0.<init>(r5, r10)
                p468x2.E.j(r1, r0, r11)
            L82:
                int r11 = r1.f33965d
                if (r11 <= 0) goto L8e
                y2.j$a r11 = new y2.j$a
                r11.<init>(r4, r10)
                p468x2.E.j(r1, r11, r8)
            L8e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        void a(android.view.View r1, float r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j extends androidx.recyclerview.widget.A {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33984f;

        public j(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.f33984f = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.A, androidx.recyclerview.widget.G
        public final android.view.View f(androidx.recyclerview.widget.RecyclerView.n r2) {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r1.f33984f
                B5.c r0 = r0.f33955H
                java.lang.Object r0 = r0.f898b
                android.view.View r1 = super.f(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k extends androidx.recyclerview.widget.RecyclerView {

        /* JADX INFO: renamed from: l1, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f33985l1;

        public k(androidx.viewpager2.widget.ViewPager2 r1, android.content.Context r2) {
                r0 = this;
                r0.f33985l1 = r1
                r0.<init>(r2)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public final java.lang.CharSequence getAccessibilityClassName() {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r1.f33985l1
                androidx.viewpager2.widget.ViewPager2$h r0 = r0.f33961V
                r0.getClass()
                java.lang.CharSequence r1 = super.getAccessibilityClassName()
                return r1
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
                r1 = this;
                super.onInitializeAccessibilityEvent(r2)
                androidx.viewpager2.widget.ViewPager2 r1 = r1.f33985l1
                int r0 = r1.f33965d
                r2.setFromIndex(r0)
                int r0 = r1.f33965d
                r2.setToIndex(r0)
                androidx.viewpager2.widget.ViewPager2$h r1 = r1.f33961V
                androidx.viewpager2.widget.ViewPager2 r1 = r1.f33981d
                r2.setSource(r1)
                java.lang.String r1 = "androidx.viewpager.widget.ViewPager"
                r2.setClassName(r1)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(android.view.MotionEvent r2) {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r1.f33985l1
                boolean r0 = r0.f33959T
                if (r0 == 0) goto Le
                boolean r1 = super.onInterceptTouchEvent(r2)
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @android.annotation.SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(android.view.MotionEvent r2) {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2 r0 = r1.f33985l1
                boolean r0 = r0.f33959T
                if (r0 == 0) goto Le
                boolean r1 = super.onTouchEvent(r2)
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends android.view.View.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.viewpager2.widget.ViewPager2.l> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.os.Parcelable f33988c;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements android.os.Parcelable.ClassLoaderCreator<androidx.viewpager2.widget.ViewPager2.l> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r3) {
                    r2 = this;
                    androidx.viewpager2.widget.ViewPager2$l r2 = new androidx.viewpager2.widget.ViewPager2$l
                    r0 = 0
                    r2.<init>(r3, r0)
                    int r1 = r3.readInt()
                    r2.f33986a = r1
                    int r1 = r3.readInt()
                    r2.f33987b = r1
                    android.os.Parcelable r3 = r3.readParcelable(r0)
                    r2.f33988c = r3
                    return r2
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final androidx.viewpager2.widget.ViewPager2.l createFromParcel(android.os.Parcel r2, java.lang.ClassLoader r3) {
                    r1 = this;
                    androidx.viewpager2.widget.ViewPager2$l r1 = new androidx.viewpager2.widget.ViewPager2$l
                    r1.<init>(r2, r3)
                    int r0 = r2.readInt()
                    r1.f33986a = r0
                    int r0 = r2.readInt()
                    r1.f33987b = r0
                    android.os.Parcelable r2 = r2.readParcelable(r3)
                    r1.f33988c = r2
                    return r1
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    androidx.viewpager2.widget.ViewPager2$l[] r0 = new androidx.viewpager2.widget.ViewPager2.l[r1]
                    return r0
            }
        }

        static {
                androidx.viewpager2.widget.ViewPager2$l$a r0 = new androidx.viewpager2.widget.ViewPager2$l$a
                r0.<init>()
                androidx.viewpager2.widget.ViewPager2.l.CREATOR = r0
                return
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                super.writeToParcel(r2, r3)
                int r0 = r1.f33986a
                r2.writeInt(r0)
                int r0 = r1.f33987b
                r2.writeInt(r0)
                android.os.Parcelable r1 = r1.f33988c
                r2.writeParcelable(r1, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.viewpager2.widget.ViewPager2.k f33990b;

        public m(int r1, androidx.viewpager2.widget.ViewPager2.k r2) {
                r0 = this;
                r0.<init>()
                r0.f33989a = r1
                r0.f33990b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                androidx.viewpager2.widget.ViewPager2$k r0 = r1.f33990b
                int r1 = r1.f33989a
                r0.u0(r1)
                return
        }
    }

    public ViewPager2(android.content.Context r4) {
            r3 = this;
            r3.<init>(r4)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f33962a = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f33963b = r0
            androidx.viewpager2.widget.a r0 = new androidx.viewpager2.widget.a
            r0.<init>()
            r3.f33964c = r0
            r0 = 0
            r3.f33966e = r0
            androidx.viewpager2.widget.ViewPager2$a r1 = new androidx.viewpager2.widget.ViewPager2$a
            r1.<init>(r3)
            r3.f33967f = r1
            r1 = -1
            r3.f33969h = r1
            r2 = 0
            r3.f33957M = r2
            r3.f33958Q = r0
            r0 = 1
            r3.f33959T = r0
            r3.f33960U = r1
            r3.a(r4, r2)
            return
    }

    public ViewPager2(android.content.Context r4, android.util.AttributeSet r5) {
            r3 = this;
            r3.<init>(r4, r5)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f33962a = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f33963b = r0
            androidx.viewpager2.widget.a r0 = new androidx.viewpager2.widget.a
            r0.<init>()
            r3.f33964c = r0
            r0 = 0
            r3.f33966e = r0
            androidx.viewpager2.widget.ViewPager2$a r1 = new androidx.viewpager2.widget.ViewPager2$a
            r1.<init>(r3)
            r3.f33967f = r1
            r1 = -1
            r3.f33969h = r1
            r2 = 0
            r3.f33957M = r2
            r3.f33958Q = r0
            r0 = 1
            r3.f33959T = r0
            r3.f33960U = r1
            r3.a(r4, r5)
            return
    }

    public ViewPager2(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r2.f33962a = r5
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r2.f33963b = r5
            androidx.viewpager2.widget.a r5 = new androidx.viewpager2.widget.a
            r5.<init>()
            r2.f33964c = r5
            r5 = 0
            r2.f33966e = r5
            androidx.viewpager2.widget.ViewPager2$a r0 = new androidx.viewpager2.widget.ViewPager2$a
            r0.<init>(r2)
            r2.f33967f = r0
            r0 = -1
            r2.f33969h = r0
            r1 = 0
            r2.f33957M = r1
            r2.f33958Q = r5
            r5 = 1
            r2.f33959T = r5
            r2.f33960U = r0
            r2.a(r3, r4)
            return
    }

    public final void a(android.content.Context r11, android.util.AttributeSet r12) {
            r10 = this;
            r0 = 0
            androidx.viewpager2.widget.ViewPager2$h r1 = new androidx.viewpager2.widget.ViewPager2$h
            r1.<init>(r10)
            r10.f33961V = r1
            androidx.viewpager2.widget.ViewPager2$k r1 = new androidx.viewpager2.widget.ViewPager2$k
            r1.<init>(r10, r11)
            r10.f33971k = r1
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r2 = android.view.View.generateViewId()
            r1.setId(r2)
            androidx.viewpager2.widget.ViewPager2$k r1 = r10.f33971k
            r2 = 131072(0x20000, float:1.83671E-40)
            r1.setDescendantFocusability(r2)
            androidx.viewpager2.widget.ViewPager2$f r1 = new androidx.viewpager2.widget.ViewPager2$f
            r1.<init>(r10)
            r10.f33968g = r1
            androidx.viewpager2.widget.ViewPager2$k r2 = r10.f33971k
            r2.setLayoutManager(r1)
            androidx.viewpager2.widget.ViewPager2$k r1 = r10.f33971k
            r2 = 1
            r1.setScrollingTouchSlop(r2)
            int[] r5 = p511z5.a.f87242a
            android.content.res.TypedArray r7 = r11.obtainStyledAttributes(r12, r5)
            r8 = 0
            r9 = 0
            r3 = r10
            r4 = r11
            r6 = r12
            r3.saveAttributeDataForStyleable(r4, r5, r6, r7, r8, r9)
            int r10 = r7.getInt(r0, r0)     // Catch: java.lang.Throwable -> Le2
            r3.setOrientation(r10)     // Catch: java.lang.Throwable -> Le2
            r7.recycle()
            androidx.viewpager2.widget.ViewPager2$k r10 = r3.f33971k
            android.view.ViewGroup$LayoutParams r11 = new android.view.ViewGroup$LayoutParams
            r12 = -1
            r11.<init>(r12, r12)
            r10.setLayoutParams(r11)
            androidx.viewpager2.widget.ViewPager2$k r10 = r3.f33971k
            B5.d r11 = new B5.d
            r11.<init>()
            r10.h(r11)
            androidx.viewpager2.widget.d r10 = new androidx.viewpager2.widget.d
            r10.<init>(r3)
            r3.f33972x = r10
            B5.c r11 = new B5.c
            r11.<init>(r10, r0)
            r3.f33955H = r11
            androidx.viewpager2.widget.ViewPager2$j r10 = new androidx.viewpager2.widget.ViewPager2$j
            r10.<init>(r3)
            r3.l = r10
            androidx.viewpager2.widget.ViewPager2$k r11 = r3.f33971k
            r10.b(r11)
            androidx.viewpager2.widget.ViewPager2$k r10 = r3.f33971k
            androidx.viewpager2.widget.d r11 = r3.f33972x
            r10.j(r11)
            androidx.viewpager2.widget.a r10 = new androidx.viewpager2.widget.a
            r10.<init>()
            r3.f33973y = r10
            androidx.viewpager2.widget.d r11 = r3.f33972x
            r11.f33995a = r10
            androidx.viewpager2.widget.ViewPager2$b r10 = new androidx.viewpager2.widget.ViewPager2$b
            r10.<init>(r3)
            androidx.viewpager2.widget.ViewPager2$c r11 = new androidx.viewpager2.widget.ViewPager2$c
            r11.<init>(r3)
            androidx.viewpager2.widget.a r12 = r3.f33973y
            java.util.ArrayList r12 = r12.f33991a
            r12.add(r10)
            androidx.viewpager2.widget.a r10 = r3.f33973y
            java.util.ArrayList r10 = r10.f33991a
            r10.add(r11)
            androidx.viewpager2.widget.ViewPager2$h r10 = r3.f33961V
            androidx.viewpager2.widget.ViewPager2$k r11 = r3.f33971k
            r10.getClass()
            r12 = 2
            r11.setImportantForAccessibility(r12)
            androidx.viewpager2.widget.e r11 = new androidx.viewpager2.widget.e
            r11.<init>(r10)
            r10.f33980c = r11
            androidx.viewpager2.widget.ViewPager2 r10 = r10.f33981d
            int r11 = r10.getImportantForAccessibility()
            if (r11 != 0) goto Lbf
            r10.setImportantForAccessibility(r2)
        Lbf:
            androidx.viewpager2.widget.a r10 = r3.f33973y
            androidx.viewpager2.widget.a r11 = r3.f33964c
            java.util.ArrayList r10 = r10.f33991a
            r10.add(r11)
            androidx.viewpager2.widget.c r10 = new androidx.viewpager2.widget.c
            androidx.viewpager2.widget.ViewPager2$f r11 = r3.f33968g
            r10.<init>(r11)
            r3.f33956L = r10
            androidx.viewpager2.widget.a r11 = r3.f33973y
            java.util.ArrayList r11 = r11.f33991a
            r11.add(r10)
            androidx.viewpager2.widget.ViewPager2$k r10 = r3.f33971k
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            r3.attachViewToParent(r10, r0, r11)
            return
        Le2:
            r0 = move-exception
            r10 = r0
            r7.recycle()
            throw r10
    }

    public final void b(androidx.viewpager2.widget.ViewPager2.g r1) {
            r0 = this;
            androidx.viewpager2.widget.a r0 = r0.f33964c
            java.util.ArrayList r0 = r0.f33991a
            r0.add(r1)
            return
    }

    public final void c() {
            r4 = this;
            int r0 = r4.f33969h
            r1 = -1
            if (r0 != r1) goto L6
            goto Lc
        L6:
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.getAdapter()
            if (r0 != 0) goto Ld
        Lc:
            return
        Ld:
            android.os.Parcelable r2 = r4.f33970j
            if (r2 == 0) goto L1e
            boolean r3 = r0 instanceof A5.j
            if (r3 == 0) goto L1b
            r3 = r0
            A5.j r3 = (A5.j) r3
            r3.b(r2)
        L1b:
            r2 = 0
            r4.f33970j = r2
        L1e:
            int r2 = r4.f33969h
            int r0 = r0.d()
            int r0 = r0 + (-1)
            int r0 = java.lang.Math.min(r2, r0)
            r2 = 0
            int r0 = java.lang.Math.max(r2, r0)
            r4.f33965d = r0
            r4.f33969h = r1
            androidx.viewpager2.widget.ViewPager2$k r1 = r4.f33971k
            r1.q0(r0)
            androidx.viewpager2.widget.ViewPager2$h r4 = r4.f33961V
            r4.a()
            return
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r1) {
            r0 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r0.f33971k
            boolean r0 = r0.canScrollHorizontally(r1)
            return r0
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int r1) {
            r0 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r0.f33971k
            boolean r0 = r0.canScrollVertically(r1)
            return r0
    }

    public final void d(int r2, boolean r3) {
            r1 = this;
            B5.c r0 = r1.f33955H
            java.lang.Object r0 = r0.f898b
            r1.e(r2, r3)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(android.util.SparseArray<android.os.Parcelable> r4) {
            r3 = this;
            int r0 = r3.getId()
            java.lang.Object r0 = r4.get(r0)
            android.os.Parcelable r0 = (android.os.Parcelable) r0
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2.l
            if (r1 == 0) goto L22
            androidx.viewpager2.widget.ViewPager2$l r0 = (androidx.viewpager2.widget.ViewPager2.l) r0
            int r0 = r0.f33986a
            androidx.viewpager2.widget.ViewPager2$k r1 = r3.f33971k
            int r1 = r1.getId()
            java.lang.Object r2 = r4.get(r0)
            r4.put(r1, r2)
            r4.remove(r0)
        L22:
            super.dispatchRestoreInstanceState(r4)
            r3.c()
            return
    }

    public final void e(int r10, boolean r11) {
            r9 = this;
            androidx.recyclerview.widget.RecyclerView$f r0 = r9.getAdapter()
            r1 = 0
            if (r0 != 0) goto L13
            int r11 = r9.f33969h
            r0 = -1
            if (r11 == r0) goto L37
            int r10 = java.lang.Math.max(r10, r1)
            r9.f33969h = r10
            return
        L13:
            int r2 = r0.d()
            if (r2 > 0) goto L1a
            goto L37
        L1a:
            int r10 = java.lang.Math.max(r10, r1)
            int r0 = r0.d()
            r2 = 1
            int r0 = r0 - r2
            int r10 = java.lang.Math.min(r10, r0)
            int r0 = r9.f33965d
            if (r10 != r0) goto L33
            androidx.viewpager2.widget.d r3 = r9.f33972x
            int r3 = r3.f34000f
            if (r3 != 0) goto L33
            return
        L33:
            if (r10 != r0) goto L38
            if (r11 == 0) goto L38
        L37:
            return
        L38:
            double r3 = (double) r0
            r9.f33965d = r10
            androidx.viewpager2.widget.ViewPager2$h r0 = r9.f33961V
            r0.a()
            androidx.viewpager2.widget.d r0 = r9.f33972x
            int r5 = r0.f34000f
            if (r5 != 0) goto L47
            goto L53
        L47:
            r0.g()
            androidx.viewpager2.widget.d$a r0 = r0.f34001g
            int r3 = r0.f34006a
            double r3 = (double) r3
            float r0 = r0.f34007b
            double r5 = (double) r0
            double r3 = r3 + r5
        L53:
            androidx.viewpager2.widget.d r0 = r9.f33972x
            r0.getClass()
            r5 = 2
            if (r11 == 0) goto L5d
            r6 = r5
            goto L5e
        L5d:
            r6 = 3
        L5e:
            r0.f33999e = r6
            int r6 = r0.f34003i
            if (r6 == r10) goto L65
            r1 = r2
        L65:
            r0.f34003i = r10
            r0.e(r5)
            if (r1 == 0) goto L73
            androidx.viewpager2.widget.a r0 = r0.f33995a
            if (r0 == 0) goto L73
            r0.c(r10)
        L73:
            if (r11 != 0) goto L7b
            androidx.viewpager2.widget.ViewPager2$k r9 = r9.f33971k
            r9.q0(r10)
            return
        L7b:
            double r0 = (double) r10
            double r5 = r0 - r3
            double r5 = java.lang.Math.abs(r5)
            r7 = 4613937818241073152(0x4008000000000000, double:3.0)
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 <= 0) goto La1
            androidx.viewpager2.widget.ViewPager2$k r11 = r9.f33971k
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L91
            int r0 = r10 + (-3)
            goto L93
        L91:
            int r0 = r10 + 3
        L93:
            r11.q0(r0)
            androidx.viewpager2.widget.ViewPager2$k r9 = r9.f33971k
            androidx.viewpager2.widget.ViewPager2$m r11 = new androidx.viewpager2.widget.ViewPager2$m
            r11.<init>(r10, r9)
            r9.post(r11)
            return
        La1:
            androidx.viewpager2.widget.ViewPager2$k r9 = r9.f33971k
            r9.u0(r10)
            return
    }

    public final void f() {
            r2 = this;
            androidx.viewpager2.widget.ViewPager2$j r0 = r2.l
            if (r0 == 0) goto L29
            androidx.viewpager2.widget.ViewPager2$f r1 = r2.f33968g
            android.view.View r0 = r0.f(r1)
            if (r0 != 0) goto Ld
            return
        Ld:
            androidx.viewpager2.widget.ViewPager2$f r1 = r2.f33968g
            r1.getClass()
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r0)
            int r1 = r2.f33965d
            if (r0 == r1) goto L25
            int r1 = r2.getScrollState()
            if (r1 != 0) goto L25
            androidx.viewpager2.widget.a r1 = r2.f33973y
            r1.c(r0)
        L25:
            r0 = 0
            r2.f33966e = r0
            return
        L29:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Design assumption violated."
            r2.<init>(r0)
            throw r2
    }

    @Override // android.view.ViewGroup, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
            r1 = this;
            androidx.viewpager2.widget.ViewPager2$h r0 = r1.f33961V
            r0.getClass()
            androidx.viewpager2.widget.ViewPager2$h r1 = r1.f33961V
            r1.getClass()
            java.lang.String r1 = "androidx.viewpager.widget.ViewPager"
            return r1
    }

    public androidx.recyclerview.widget.RecyclerView.f getAdapter() {
            r0 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r0.f33971k
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            return r0
    }

    public int getCurrentItem() {
            r0 = this;
            int r0 = r0.f33965d
            return r0
    }

    public int getItemDecorationCount() {
            r0 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r0.f33971k
            int r0 = r0.getItemDecorationCount()
            return r0
    }

    public int getOffscreenPageLimit() {
            r0 = this;
            int r0 = r0.f33960U
            return r0
    }

    public int getOrientation() {
            r0 = this;
            androidx.viewpager2.widget.ViewPager2$f r0 = r0.f33968g
            int r0 = r0.f33085M
            return r0
    }

    public int getPageSize() {
            r2 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r2.f33971k
            int r2 = r2.getOrientation()
            if (r2 != 0) goto L17
            int r2 = r0.getWidth()
            int r1 = r0.getPaddingLeft()
            int r2 = r2 - r1
            int r0 = r0.getPaddingRight()
        L15:
            int r2 = r2 - r0
            return r2
        L17:
            int r2 = r0.getHeight()
            int r1 = r0.getPaddingTop()
            int r2 = r2 - r1
            int r0 = r0.getPaddingBottom()
            goto L15
    }

    public int getScrollState() {
            r0 = this;
            androidx.viewpager2.widget.d r0 = r0.f33972x
            int r0 = r0.f34000f
            return r0
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r5) {
            r4 = this;
            super.onInitializeAccessibilityNodeInfo(r5)
            androidx.viewpager2.widget.ViewPager2$h r4 = r4.f33961V
            androidx.viewpager2.widget.ViewPager2 r4 = r4.f33981d
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.getAdapter()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2a
            int r0 = r4.getOrientation()
            if (r0 != r1) goto L1f
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.getAdapter()
            int r0 = r0.d()
            r3 = r2
            goto L2c
        L1f:
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.getAdapter()
            int r0 = r0.d()
            r3 = r0
            r0 = r2
            goto L2c
        L2a:
            r0 = r2
            r3 = r0
        L2c:
            y2.j$d r0 = y2.j.d.a(r0, r3, r2)
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r0 = r0.f84818a
            r5.setCollectionInfo(r0)
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.getAdapter()
            if (r0 != 0) goto L3c
            goto L5d
        L3c:
            int r0 = r0.d()
            if (r0 == 0) goto L5d
            boolean r2 = r4.f33959T
            if (r2 != 0) goto L47
            goto L5d
        L47:
            int r2 = r4.f33965d
            if (r2 <= 0) goto L50
            r2 = 8192(0x2000, float:1.148E-41)
            r5.addAction(r2)
        L50:
            int r4 = r4.f33965d
            int r0 = r0 - r1
            if (r4 >= r0) goto L5a
            r4 = 4096(0x1000, float:5.74E-42)
            r5.addAction(r4)
        L5a:
            r5.setScrollable(r1)
        L5d:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
            r3 = this;
            androidx.viewpager2.widget.ViewPager2$k r4 = r3.f33971k
            int r4 = r4.getMeasuredWidth()
            androidx.viewpager2.widget.ViewPager2$k r0 = r3.f33971k
            int r0 = r0.getMeasuredHeight()
            int r1 = r3.getPaddingLeft()
            android.graphics.Rect r2 = r3.f33962a
            r2.left = r1
            int r7 = r7 - r5
            int r5 = r3.getPaddingRight()
            int r7 = r7 - r5
            r2.right = r7
            int r5 = r3.getPaddingTop()
            r2.top = r5
            int r8 = r8 - r6
            int r5 = r3.getPaddingBottom()
            int r8 = r8 - r5
            r2.bottom = r8
            r5 = 8388659(0x800033, float:1.1755015E-38)
            android.graphics.Rect r6 = r3.f33963b
            android.view.Gravity.apply(r5, r4, r0, r2, r6)
            androidx.viewpager2.widget.ViewPager2$k r4 = r3.f33971k
            int r5 = r6.left
            int r7 = r6.top
            int r8 = r6.right
            int r6 = r6.bottom
            r4.layout(r5, r7, r8, r6)
            boolean r4 = r3.f33966e
            if (r4 == 0) goto L46
            r3.f()
        L46:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r6, int r7) {
            r5 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r5.f33971k
            r5.measureChild(r0, r6, r7)
            androidx.viewpager2.widget.ViewPager2$k r0 = r5.f33971k
            int r0 = r0.getMeasuredWidth()
            androidx.viewpager2.widget.ViewPager2$k r1 = r5.f33971k
            int r1 = r1.getMeasuredHeight()
            androidx.viewpager2.widget.ViewPager2$k r2 = r5.f33971k
            int r2 = r2.getMeasuredState()
            int r3 = r5.getPaddingLeft()
            int r4 = r5.getPaddingRight()
            int r4 = r4 + r3
            int r4 = r4 + r0
            int r0 = r5.getPaddingTop()
            int r3 = r5.getPaddingBottom()
            int r3 = r3 + r0
            int r3 = r3 + r1
            int r0 = r5.getSuggestedMinimumWidth()
            int r0 = java.lang.Math.max(r4, r0)
            int r1 = r5.getSuggestedMinimumHeight()
            int r1 = java.lang.Math.max(r3, r1)
            int r6 = android.view.View.resolveSizeAndState(r0, r6, r2)
            int r0 = r2 << 16
            int r7 = android.view.View.resolveSizeAndState(r1, r7, r0)
            r5.setMeasuredDimension(r6, r7)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.viewpager2.widget.ViewPager2.l
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            androidx.viewpager2.widget.ViewPager2$l r2 = (androidx.viewpager2.widget.ViewPager2.l) r2
            android.os.Parcelable r0 = r2.getSuperState()
            super.onRestoreInstanceState(r0)
            int r0 = r2.f33987b
            r1.f33969h = r0
            android.os.Parcelable r2 = r2.f33988c
            r1.f33970j = r2
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r3 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            androidx.viewpager2.widget.ViewPager2$l r1 = new androidx.viewpager2.widget.ViewPager2$l
            r1.<init>(r0)
            androidx.viewpager2.widget.ViewPager2$k r0 = r3.f33971k
            int r0 = r0.getId()
            r1.f33986a = r0
            int r0 = r3.f33969h
            r2 = -1
            if (r0 != r2) goto L18
            int r0 = r3.f33965d
        L18:
            r1.f33987b = r0
            android.os.Parcelable r0 = r3.f33970j
            if (r0 == 0) goto L21
            r1.f33988c = r0
            return r1
        L21:
            androidx.viewpager2.widget.ViewPager2$k r3 = r3.f33971k
            androidx.recyclerview.widget.RecyclerView$f r3 = r3.getAdapter()
            boolean r0 = r3 instanceof A5.j
            if (r0 == 0) goto L33
            A5.j r3 = (A5.j) r3
            android.os.Bundle r3 = r3.a()
            r1.f33988c = r3
        L33:
            return r1
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(android.view.View r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "ViewPager2 does not support direct child views"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int r3, android.os.Bundle r4) {
            r2 = this;
            androidx.viewpager2.widget.ViewPager2$h r0 = r2.f33961V
            r0.getClass()
            r0 = 4096(0x1000, float:5.74E-42)
            r1 = 8192(0x2000, float:1.148E-41)
            if (r3 == r1) goto L13
            if (r3 != r0) goto Le
            goto L13
        Le:
            boolean r2 = super.performAccessibilityAction(r3, r4)
            return r2
        L13:
            androidx.viewpager2.widget.ViewPager2$h r2 = r2.f33961V
            r2.getClass()
            if (r3 == r1) goto L23
            if (r3 != r0) goto L1d
            goto L23
        L1d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L23:
            r4 = 1
            androidx.viewpager2.widget.ViewPager2 r2 = r2.f33981d
            if (r3 != r1) goto L2e
            int r3 = r2.getCurrentItem()
            int r3 = r3 - r4
            goto L33
        L2e:
            int r3 = r2.getCurrentItem()
            int r3 = r3 + r4
        L33:
            boolean r0 = r2.f33959T
            if (r0 == 0) goto L3a
            r2.e(r3, r4)
        L3a:
            return r4
    }

    public void setAdapter(androidx.recyclerview.widget.RecyclerView.f r3) {
            r2 = this;
            androidx.viewpager2.widget.ViewPager2$k r0 = r2.f33971k
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            androidx.viewpager2.widget.ViewPager2$h r1 = r2.f33961V
            if (r0 == 0) goto L10
            androidx.viewpager2.widget.e r1 = r1.f33980c
            r0.v(r1)
            goto L13
        L10:
            r1.getClass()
        L13:
            androidx.viewpager2.widget.ViewPager2$a r1 = r2.f33967f
            if (r0 == 0) goto L1a
            r0.v(r1)
        L1a:
            androidx.viewpager2.widget.ViewPager2$k r0 = r2.f33971k
            r0.setAdapter(r3)
            r0 = 0
            r2.f33965d = r0
            r2.c()
            androidx.viewpager2.widget.ViewPager2$h r2 = r2.f33961V
            r2.a()
            if (r3 == 0) goto L31
            androidx.viewpager2.widget.e r2 = r2.f33980c
            r3.t(r2)
        L31:
            if (r3 == 0) goto L36
            r3.t(r1)
        L36:
            return
    }

    public void setCurrentItem(int r2) {
            r1 = this;
            r0 = 1
            r1.d(r2, r0)
            return
    }

    @Override // android.view.View
    public void setLayoutDirection(int r1) {
            r0 = this;
            super.setLayoutDirection(r1)
            androidx.viewpager2.widget.ViewPager2$h r0 = r0.f33961V
            r0.a()
            return
    }

    public void setOffscreenPageLimit(int r2) {
            r1 = this;
            r0 = 1
            if (r2 >= r0) goto Lf
            r0 = -1
            if (r2 != r0) goto L7
            goto Lf
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0"
            r1.<init>(r2)
            throw r1
        Lf:
            r1.f33960U = r2
            androidx.viewpager2.widget.ViewPager2$k r1 = r1.f33971k
            r1.requestLayout()
            return
    }

    public void setOrientation(int r2) {
            r1 = this;
            androidx.viewpager2.widget.ViewPager2$f r0 = r1.f33968g
            r0.v1(r2)
            androidx.viewpager2.widget.ViewPager2$h r1 = r1.f33961V
            r1.a()
            return
    }

    public void setPageTransformer(androidx.viewpager2.widget.ViewPager2.i r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L18
            boolean r1 = r4.f33958Q
            if (r1 != 0) goto L12
            androidx.viewpager2.widget.ViewPager2$k r1 = r4.f33971k
            androidx.recyclerview.widget.RecyclerView$k r1 = r1.getItemAnimator()
            r4.f33957M = r1
            r1 = 1
            r4.f33958Q = r1
        L12:
            androidx.viewpager2.widget.ViewPager2$k r1 = r4.f33971k
            r1.setItemAnimator(r0)
            goto L28
        L18:
            boolean r1 = r4.f33958Q
            if (r1 == 0) goto L28
            androidx.viewpager2.widget.ViewPager2$k r1 = r4.f33971k
            androidx.recyclerview.widget.RecyclerView$k r2 = r4.f33957M
            r1.setItemAnimator(r2)
            r4.f33957M = r0
            r0 = 0
            r4.f33958Q = r0
        L28:
            androidx.viewpager2.widget.c r0 = r4.f33956L
            androidx.viewpager2.widget.ViewPager2$i r1 = r0.f33994b
            if (r5 != r1) goto L2f
            goto L33
        L2f:
            r0.f33994b = r5
            if (r5 != 0) goto L34
        L33:
            return
        L34:
            androidx.viewpager2.widget.d r5 = r4.f33972x
            r5.g()
            androidx.viewpager2.widget.d$a r5 = r5.f34001g
            int r0 = r5.f34006a
            double r0 = (double) r0
            float r5 = r5.f34007b
            double r2 = (double) r5
            double r0 = r0 + r2
            int r5 = (int) r0
            double r2 = (double) r5
            double r0 = r0 - r2
            float r0 = (float) r0
            int r1 = r4.getPageSize()
            float r1 = (float) r1
            float r1 = r1 * r0
            int r1 = java.lang.Math.round(r1)
            androidx.viewpager2.widget.c r4 = r4.f33956L
            r4.b(r0, r5, r1)
            return
    }

    public void setUserInputEnabled(boolean r1) {
            r0 = this;
            r0.f33959T = r1
            androidx.viewpager2.widget.ViewPager2$h r0 = r0.f33961V
            r0.a()
            return
    }
}
