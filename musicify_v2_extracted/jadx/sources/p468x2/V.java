package p468x2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V f82817b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f82818a;

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        public b() {
        }

        public void h(int i10, p272n2.b bVar) {
            this.f82819b.setInsets(m.a(i10), bVar.c());
        }

        public b(V v9) {
            super(v9);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {
        public c() {
        }

        @Override // x2.V.b
        public void h(int i10, p272n2.b bVar) {
            this.f82819b.setInsets(n.a(i10), bVar.c());
        }

        public c(V v9) {
            super(v9);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V f82820a;

        public d() {
            this(new V((V) null));
        }

        public V b() {
            throw null;
        }

        public void c(p272n2.b bVar) {
            throw null;
        }

        public void d(p272n2.b bVar) {
            throw null;
        }

        public void e(p272n2.b bVar) {
            throw null;
        }

        public void f(p272n2.b bVar) {
            throw null;
        }

        public void g(p272n2.b bVar) {
            throw null;
        }

        public d(V v9) {
            this.f82820a = v9;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends f {
        public g(V v9, WindowInsets windowInsets) {
            super(v9, windowInsets);
        }

        @Override // x2.V.k
        public V a() {
            return V.h(null, this.f82821c.consumeDisplayCutout());
        }

        @Override // x2.V.e, x2.V.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f82821c, gVar.f82821c) && Objects.equals(this.f82825g, gVar.f82825g) && e.A(this.f82826h, gVar.f82826h);
        }

        @Override // x2.V.k
        public C6761e f() {
            DisplayCutout displayCutout = this.f82821c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new C6761e(displayCutout);
        }

        @Override // x2.V.k
        public int hashCode() {
            return this.f82821c.hashCode();
        }

        public g(V v9, g gVar) {
            super(v9, gVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends h {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final V f82830m = V.h(null, WindowInsets.CONSUMED);

        public i(V v9, WindowInsets windowInsets) {
            super(v9, windowInsets);
        }

        @Override // x2.V.e, x2.V.k
        public p272n2.b g(int i10) {
            return p272n2.b.b(this.f82821c.getInsets(m.a(i10)));
        }

        @Override // x2.V.e, x2.V.k
        public p272n2.b h(int i10) {
            return p272n2.b.b(this.f82821c.getInsetsIgnoringVisibility(m.a(i10)));
        }

        @Override // x2.V.e, x2.V.k
        public boolean q(int i10) {
            return this.f82821c.isVisible(m.a(i10));
        }

        public i(V v9, i iVar) {
            super(v9, iVar);
        }

        @Override // x2.V.e, x2.V.k
        public final void d(View view) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends i {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final V f82831n = V.h(null, WindowInsets.CONSUMED);

        public j(V v9, WindowInsets windowInsets) {
            super(v9, windowInsets);
        }

        @Override // x2.V.i, x2.V.e, x2.V.k
        public p272n2.b g(int i10) {
            return p272n2.b.b(this.f82821c.getInsets(n.a(i10)));
        }

        @Override // x2.V.i, x2.V.e, x2.V.k
        public p272n2.b h(int i10) {
            return p272n2.b.b(this.f82821c.getInsetsIgnoringVisibility(n.a(i10)));
        }

        @Override // x2.V.i, x2.V.e, x2.V.k
        public boolean q(int i10) {
            return this.f82821c.isVisible(n.a(i10));
        }

        public j(V v9, j jVar) {
            super(v9, jVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m {
        public static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n {
        public static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i12 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 34) {
            f82817b = j.f82831n;
        } else {
            f82817b = i.f82830m;
        }
    }

    public V(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 34) {
            this.f82818a = new j(this, windowInsets);
        } else {
            this.f82818a = new i(this, windowInsets);
        }
    }

    public static p272n2.b e(p272n2.b bVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, bVar.f65670a - i10);
        int iMax2 = Math.max(0, bVar.f65671b - i11);
        int iMax3 = Math.max(0, bVar.f65672c - i12);
        int iMax4 = Math.max(0, bVar.f65673d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? bVar : p272n2.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static V h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        V v9 = new V(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            V vA = E.e.a(view);
            k kVar = v9.f82818a;
            kVar.t(vA);
            kVar.d(view.getRootView());
            kVar.u(view.getWindowSystemUiVisibility());
        }
        return v9;
    }

    @Deprecated
    public final int a() {
        return this.f82818a.l().f65673d;
    }

    @Deprecated
    public final int b() {
        return this.f82818a.l().f65670a;
    }

    @Deprecated
    public final int c() {
        return this.f82818a.l().f65672c;
    }

    @Deprecated
    public final int d() {
        return this.f82818a.l().f65671b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        return Objects.equals(this.f82818a, ((V) obj).f82818a);
    }

    @Deprecated
    public final V f(int i10, int i11, int i12, int i13) {
        d cVar = Build.VERSION.SDK_INT >= 34 ? new c(this) : new b(this);
        cVar.f(p272n2.b.a(i10, i11, i12, i13));
        return cVar.b();
    }

    public final WindowInsets g() {
        k kVar = this.f82818a;
        if (kVar instanceof e) {
            return ((e) kVar).f82821c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f82818a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f82819b;

        public a() {
            this.f82819b = new WindowInsets.Builder();
        }

        @Override // x2.V.d
        public V b() {
            a();
            V vH = V.h(null, this.f82819b.build());
            vH.f82818a.r(null);
            return vH;
        }

        @Override // x2.V.d
        public void c(p272n2.b bVar) {
            this.f82819b.setMandatorySystemGestureInsets(bVar.c());
        }

        @Override // x2.V.d
        public void d(p272n2.b bVar) {
            this.f82819b.setStableInsets(bVar.c());
        }

        @Override // x2.V.d
        public void e(p272n2.b bVar) {
            this.f82819b.setSystemGestureInsets(bVar.c());
        }

        @Override // x2.V.d
        public void f(p272n2.b bVar) {
            this.f82819b.setSystemWindowInsets(bVar.c());
        }

        @Override // x2.V.d
        public void g(p272n2.b bVar) {
            this.f82819b.setTappableElementInsets(bVar.c());
        }

        public a(V v9) {
            WindowInsets.Builder builder;
            super(v9);
            WindowInsets windowInsetsG = v9.g();
            if (windowInsetsG != null) {
                builder = new WindowInsets.Builder(windowInsetsG);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f82819b = builder;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public p272n2.b f82827i;

        public f(V v9, WindowInsets windowInsets) {
            super(v9, windowInsets);
            this.f82827i = null;
        }

        @Override // x2.V.k
        public V b() {
            return V.h(null, this.f82821c.consumeStableInsets());
        }

        @Override // x2.V.k
        public V c() {
            return V.h(null, this.f82821c.consumeSystemWindowInsets());
        }

        @Override // x2.V.k
        public final p272n2.b j() {
            if (this.f82827i == null) {
                WindowInsets windowInsets = this.f82821c;
                this.f82827i = p272n2.b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f82827i;
        }

        @Override // x2.V.k
        public boolean o() {
            return this.f82821c.isConsumed();
        }

        public f(V v9, f fVar) {
            super(v9, fVar);
            this.f82827i = null;
            this.f82827i = fVar.f82827i;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets f82821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p272n2.b[] f82822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p272n2.b f82823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public V f82824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p272n2.b f82825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f82826h;

        public e(V v9, WindowInsets windowInsets) {
            super(v9);
            this.f82823e = null;
            this.f82821c = windowInsets;
        }

        public static boolean A(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        @SuppressLint({"WrongConstant"})
        private p272n2.b v(int i10, boolean z10) {
            p272n2.b bVarA = p272n2.b.f65669e;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    p272n2.b bVarW = w(i11, z10);
                    bVarA = p272n2.b.a(Math.max(bVarA.f65670a, bVarW.f65670a), Math.max(bVarA.f65671b, bVarW.f65671b), Math.max(bVarA.f65672c, bVarW.f65672c), Math.max(bVarA.f65673d, bVarW.f65673d));
                }
            }
            return bVarA;
        }

        private p272n2.b x() {
            V v9 = this.f82824f;
            return v9 != null ? v9.f82818a.j() : p272n2.b.f65669e;
        }

        private p272n2.b y(View view) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @Override // x2.V.k
        public void d(View view) {
            p272n2.b bVarY = y(view);
            if (bVarY == null) {
                bVarY = p272n2.b.f65669e;
            }
            s(bVarY);
        }

        @Override // x2.V.k
        public void e(V v9) {
            v9.f82818a.t(this.f82824f);
            p272n2.b bVar = this.f82825g;
            k kVar = v9.f82818a;
            kVar.s(bVar);
            kVar.u(this.f82826h);
        }

        @Override // x2.V.k
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            e eVar = (e) obj;
            return Objects.equals(this.f82825g, eVar.f82825g) && A(this.f82826h, eVar.f82826h);
        }

        @Override // x2.V.k
        public p272n2.b g(int i10) {
            return v(i10, false);
        }

        @Override // x2.V.k
        public p272n2.b h(int i10) {
            return v(i10, true);
        }

        @Override // x2.V.k
        public final p272n2.b l() {
            if (this.f82823e == null) {
                WindowInsets windowInsets = this.f82821c;
                this.f82823e = p272n2.b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.f82823e;
        }

        @Override // x2.V.k
        public V n(int i10, int i11, int i12, int i13) {
            V vH = V.h(null, this.f82821c);
            d cVar = Build.VERSION.SDK_INT >= 34 ? new c(vH) : new b(vH);
            cVar.f(V.e(l(), i10, i11, i12, i13));
            cVar.d(V.e(j(), i10, i11, i12, i13));
            return cVar.b();
        }

        @Override // x2.V.k
        public boolean p() {
            return this.f82821c.isRound();
        }

        @Override // x2.V.k
        @SuppressLint({"WrongConstant"})
        public boolean q(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !z(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // x2.V.k
        public void r(p272n2.b[] bVarArr) {
            this.f82822d = bVarArr;
        }

        @Override // x2.V.k
        public void s(p272n2.b bVar) {
            this.f82825g = bVar;
        }

        @Override // x2.V.k
        public void t(V v9) {
            this.f82824f = v9;
        }

        @Override // x2.V.k
        public void u(int i10) {
            this.f82826h = i10;
        }

        public p272n2.b w(int i10, boolean z10) {
            p272n2.b bVarJ;
            int i11;
            p272n2.b bVar = p272n2.b.f65669e;
            if (i10 == 1) {
                if (z10) {
                    return p272n2.b.a(0, Math.max(x().f65671b, l().f65671b), 0, 0);
                }
                return (this.f82826h & 4) != 0 ? bVar : p272n2.b.a(0, l().f65671b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    p272n2.b bVarX = x();
                    p272n2.b bVarJ2 = j();
                    return p272n2.b.a(Math.max(bVarX.f65670a, bVarJ2.f65670a), 0, Math.max(bVarX.f65672c, bVarJ2.f65672c), Math.max(bVarX.f65673d, bVarJ2.f65673d));
                }
                if ((this.f82826h & 2) != 0) {
                    return bVar;
                }
                p272n2.b bVarL = l();
                V v9 = this.f82824f;
                bVarJ = v9 != null ? v9.f82818a.j() : null;
                int iMin = bVarL.f65673d;
                if (bVarJ != null) {
                    iMin = Math.min(iMin, bVarJ.f65673d);
                }
                return p272n2.b.a(bVarL.f65670a, 0, bVarL.f65672c, iMin);
            }
            if (i10 == 8) {
                p272n2.b[] bVarArr = this.f82822d;
                bVarJ = bVarArr != null ? bVarArr[3] : null;
                if (bVarJ != null) {
                    return bVarJ;
                }
                p272n2.b bVarL2 = l();
                p272n2.b bVarX2 = x();
                int i12 = bVarL2.f65673d;
                if (i12 > bVarX2.f65673d) {
                    return p272n2.b.a(0, 0, 0, i12);
                }
                p272n2.b bVar2 = this.f82825g;
                return (bVar2 == null || bVar2.equals(bVar) || (i11 = this.f82825g.f65673d) <= bVarX2.f65673d) ? bVar : p272n2.b.a(0, 0, 0, i11);
            }
            if (i10 == 16) {
                return k();
            }
            if (i10 == 32) {
                return i();
            }
            if (i10 == 64) {
                return m();
            }
            if (i10 != 128) {
                return bVar;
            }
            V v10 = this.f82824f;
            C6761e c6761eF = v10 != null ? v10.f82818a.f() : f();
            if (c6761eF == null) {
                return bVar;
            }
            DisplayCutout displayCutout = c6761eF.f82863a;
            return p272n2.b.a(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
        }

        public boolean z(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !w(i10, false).equals(p272n2.b.f65669e);
        }

        public e(V v9, e eVar) {
            this(v9, new WindowInsets(eVar.f82821c));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public p272n2.b f82828j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public p272n2.b f82829k;
        public p272n2.b l;

        public h(V v9, WindowInsets windowInsets) {
            super(v9, windowInsets);
            this.f82828j = null;
            this.f82829k = null;
            this.l = null;
        }

        @Override // x2.V.k
        public p272n2.b i() {
            if (this.f82829k == null) {
                this.f82829k = p272n2.b.b(this.f82821c.getMandatorySystemGestureInsets());
            }
            return this.f82829k;
        }

        @Override // x2.V.k
        public p272n2.b k() {
            if (this.f82828j == null) {
                this.f82828j = p272n2.b.b(this.f82821c.getSystemGestureInsets());
            }
            return this.f82828j;
        }

        @Override // x2.V.k
        public p272n2.b m() {
            if (this.l == null) {
                this.l = p272n2.b.b(this.f82821c.getTappableElementInsets());
            }
            return this.l;
        }

        @Override // x2.V.e, x2.V.k
        public V n(int i10, int i11, int i12, int i13) {
            return V.h(null, this.f82821c.inset(i10, i11, i12, i13));
        }

        public h(V v9, h hVar) {
            super(v9, hVar);
            this.f82828j = null;
            this.f82829k = null;
            this.l = null;
        }
    }

    public V(V v9) {
        if (v9 != null) {
            k kVar = v9.f82818a;
            if (Build.VERSION.SDK_INT >= 34 && (kVar instanceof j)) {
                this.f82818a = new j(this, (j) kVar);
            } else if (kVar instanceof i) {
                this.f82818a = new i(this, (i) kVar);
            } else if (kVar instanceof h) {
                this.f82818a = new h(this, (h) kVar);
            } else if (kVar instanceof g) {
                this.f82818a = new g(this, (g) kVar);
            } else if (kVar instanceof f) {
                this.f82818a = new f(this, (f) kVar);
            } else if (kVar instanceof e) {
                this.f82818a = new e(this, (e) kVar);
            } else {
                this.f82818a = new k(this);
            }
            kVar.e(this);
            return;
        }
        this.f82818a = new k(this);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final V f82832b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V f82833a;

        static {
            f82832b = (Build.VERSION.SDK_INT >= 34 ? new c() : new b()).b().f82818a.a().f82818a.b().f82818a.c();
        }

        public k(V v9) {
            this.f82833a = v9;
        }

        public V a() {
            return this.f82833a;
        }

        public V b() {
            return this.f82833a;
        }

        public V c() {
            return this.f82833a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return p() == kVar.p() && o() == kVar.o() && Objects.equals(l(), kVar.l()) && Objects.equals(j(), kVar.j()) && Objects.equals(f(), kVar.f());
        }

        public C6761e f() {
            return null;
        }

        public p272n2.b g(int i10) {
            return p272n2.b.f65669e;
        }

        public p272n2.b h(int i10) {
            if ((i10 & 8) == 0) {
                return p272n2.b.f65669e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        public p272n2.b i() {
            return l();
        }

        public p272n2.b j() {
            return p272n2.b.f65669e;
        }

        public p272n2.b k() {
            return l();
        }

        public p272n2.b l() {
            return p272n2.b.f65669e;
        }

        public p272n2.b m() {
            return l();
        }

        public V n(int i10, int i11, int i12, int i13) {
            return f82832b;
        }

        public boolean o() {
            return false;
        }

        public boolean p() {
            return false;
        }

        public boolean q(int i10) {
            return true;
        }

        public void d(View view) {
        }

        public void e(V v9) {
        }

        public void r(p272n2.b[] bVarArr) {
        }

        public void s(p272n2.b bVar) {
        }

        public void t(V v9) {
        }

        public void u(int i10) {
        }
    }
}
