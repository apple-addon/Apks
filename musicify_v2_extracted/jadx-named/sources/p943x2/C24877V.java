package p943x2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;
import p771n2.C20728b;

/* JADX INFO: renamed from: x2.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24877V {

    /* JADX INFO: renamed from: b */
    public static final C24877V f84665b;

    /* JADX INFO: renamed from: a */
    public final k f84666a;

    /* JADX INFO: renamed from: x2.V$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        public b() {
        }

        /* JADX INFO: renamed from: h */
        public void mo30991h(int i10, C20728b c20728b) {
            this.f84667b.setInsets(m.m31020a(i10), c20728b.m27296c());
        }

        public b(C24877V c24877v) {
            super(c24877v);
        }
    }

    /* JADX INFO: renamed from: x2.V$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {
        public c() {
        }

        @Override // p943x2.C24877V.b
        /* JADX INFO: renamed from: h */
        public void mo30991h(int i10, C20728b c20728b) {
            this.f84667b.setInsets(n.m31021a(i10), c20728b.m27296c());
        }

        public c(C24877V c24877v) {
            super(c24877v);
        }
    }

    /* JADX INFO: renamed from: x2.V$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final C24877V f84668a;

        public d() {
            this(new C24877V((C24877V) null));
        }

        /* JADX INFO: renamed from: b */
        public C24877V mo30985b() {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo30986c(C20728b c20728b) {
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void mo30987d(C20728b c20728b) {
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public void mo30988e(C20728b c20728b) {
            throw null;
        }

        /* JADX INFO: renamed from: f */
        public void mo30989f(C20728b c20728b) {
            throw null;
        }

        /* JADX INFO: renamed from: g */
        public void mo30990g(C20728b c20728b) {
            throw null;
        }

        public d(C24877V c24877v) {
            this.f84668a = c24877v;
        }

        /* JADX INFO: renamed from: a */
        public final void m30992a() {
        }
    }

    /* JADX INFO: renamed from: x2.V$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends f {
        public g(C24877V c24877v, WindowInsets windowInsets) {
            super(c24877v, windowInsets);
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: a */
        public C24877V mo31015a() {
            return C24877V.m30978h(null, this.f84669c.consumeDisplayCutout());
        }

        @Override // p943x2.C24877V.e, p943x2.C24877V.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f84669c, gVar.f84669c) && Objects.equals(this.f84673g, gVar.f84673g) && e.m30993A(this.f84674h, gVar.f84674h);
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: f */
        public C24883e mo31016f() {
            DisplayCutout displayCutout = this.f84669c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new C24883e(displayCutout);
        }

        @Override // p943x2.C24877V.k
        public int hashCode() {
            return this.f84669c.hashCode();
        }

        public g(C24877V c24877v, g gVar) {
            super(c24877v, gVar);
        }
    }

    /* JADX INFO: renamed from: x2.V$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends h {

        /* JADX INFO: renamed from: m */
        public static final C24877V f84679m = C24877V.m30978h(null, WindowInsets.CONSUMED);

        public i(C24877V c24877v, WindowInsets windowInsets) {
            super(c24877v, windowInsets);
        }

        @Override // p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: g */
        public C20728b mo30999g(int i10) {
            return C20728b.m27295b(this.f84669c.getInsets(m.m31020a(i10)));
        }

        @Override // p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: h */
        public C20728b mo31000h(int i10) {
            return C20728b.m27295b(this.f84669c.getInsetsIgnoringVisibility(m.m31020a(i10)));
        }

        @Override // p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: q */
        public boolean mo31004q(int i10) {
            return this.f84669c.isVisible(m.m31020a(i10));
        }

        public i(C24877V c24877v, i iVar) {
            super(c24877v, iVar);
        }

        @Override // p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: d */
        public final void mo30997d(View view) {
        }
    }

    /* JADX INFO: renamed from: x2.V$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends i {

        /* JADX INFO: renamed from: n */
        public static final C24877V f84680n = C24877V.m30978h(null, WindowInsets.CONSUMED);

        public j(C24877V c24877v, WindowInsets windowInsets) {
            super(c24877v, windowInsets);
        }

        @Override // p943x2.C24877V.i, p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: g */
        public C20728b mo30999g(int i10) {
            return C20728b.m27295b(this.f84669c.getInsets(n.m31021a(i10)));
        }

        @Override // p943x2.C24877V.i, p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: h */
        public C20728b mo31000h(int i10) {
            return C20728b.m27295b(this.f84669c.getInsetsIgnoringVisibility(n.m31021a(i10)));
        }

        @Override // p943x2.C24877V.i, p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: q */
        public boolean mo31004q(int i10) {
            return this.f84669c.isVisible(n.m31021a(i10));
        }

        public j(C24877V c24877v, j jVar) {
            super(c24877v, jVar);
        }
    }

    /* JADX INFO: renamed from: x2.V$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l {
    }

    /* JADX INFO: renamed from: x2.V$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m {
        /* JADX INFO: renamed from: a */
        public static int m31020a(int i10) {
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

    /* JADX INFO: renamed from: x2.V$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n {
        /* JADX INFO: renamed from: a */
        public static int m31021a(int i10) {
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
            f84665b = j.f84680n;
        } else {
            f84665b = i.f84679m;
        }
    }

    public C24877V(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 34) {
            this.f84666a = new j(this, windowInsets);
        } else {
            this.f84666a = new i(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: e */
    public static C20728b m30977e(C20728b c20728b, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, c20728b.f67326a - i10);
        int iMax2 = Math.max(0, c20728b.f67327b - i11);
        int iMax3 = Math.max(0, c20728b.f67328c - i12);
        int iMax4 = Math.max(0, c20728b.f67329d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? c20728b : C20728b.m27294a(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: h */
    public static C24877V m30978h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C24877V c24877v = new C24877V(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24877V c24877vM30948a = C24861E.e.m30948a(view);
            k kVar = c24877v.f84666a;
            kVar.mo31007t(c24877vM30948a);
            kVar.mo30997d(view.getRootView());
            kVar.mo31008u(view.getWindowSystemUiVisibility());
        }
        return c24877v;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public final int m30979a() {
        return this.f84666a.mo31001l().f67329d;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final int m30980b() {
        return this.f84666a.mo31001l().f67326a;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public final int m30981c() {
        return this.f84666a.mo31001l().f67328c;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public final int m30982d() {
        return this.f84666a.mo31001l().f67327b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24877V)) {
            return false;
        }
        return Objects.equals(this.f84666a, ((C24877V) obj).f84666a);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public final C24877V m30983f(int i10, int i11, int i12, int i13) {
        d cVar = Build.VERSION.SDK_INT >= 34 ? new c(this) : new b(this);
        cVar.mo30989f(C20728b.m27294a(i10, i11, i12, i13));
        return cVar.mo30985b();
    }

    /* JADX INFO: renamed from: g */
    public final WindowInsets m30984g() {
        k kVar = this.f84666a;
        if (kVar instanceof e) {
            return ((e) kVar).f84669c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f84666a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    /* JADX INFO: renamed from: x2.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: b */
        public final WindowInsets.Builder f84667b;

        public a() {
            this.f84667b = new WindowInsets.Builder();
        }

        @Override // p943x2.C24877V.d
        /* JADX INFO: renamed from: b */
        public C24877V mo30985b() {
            m30992a();
            C24877V c24877vM30978h = C24877V.m30978h(null, this.f84667b.build());
            c24877vM30978h.f84666a.mo31005r(null);
            return c24877vM30978h;
        }

        @Override // p943x2.C24877V.d
        /* JADX INFO: renamed from: c */
        public void mo30986c(C20728b c20728b) {
            this.f84667b.setMandatorySystemGestureInsets(c20728b.m27296c());
        }

        @Override // p943x2.C24877V.d
        /* JADX INFO: renamed from: d */
        public void mo30987d(C20728b c20728b) {
            this.f84667b.setStableInsets(c20728b.m27296c());
        }

        @Override // p943x2.C24877V.d
        /* JADX INFO: renamed from: e */
        public void mo30988e(C20728b c20728b) {
            this.f84667b.setSystemGestureInsets(c20728b.m27296c());
        }

        @Override // p943x2.C24877V.d
        /* JADX INFO: renamed from: f */
        public void mo30989f(C20728b c20728b) {
            this.f84667b.setSystemWindowInsets(c20728b.m27296c());
        }

        @Override // p943x2.C24877V.d
        /* JADX INFO: renamed from: g */
        public void mo30990g(C20728b c20728b) {
            this.f84667b.setTappableElementInsets(c20728b.m27296c());
        }

        public a(C24877V c24877v) {
            WindowInsets.Builder builder;
            super(c24877v);
            WindowInsets windowInsetsM30984g = c24877v.m30984g();
            if (windowInsetsM30984g != null) {
                builder = new WindowInsets.Builder(windowInsetsM30984g);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f84667b = builder;
        }
    }

    /* JADX INFO: renamed from: x2.V$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {

        /* JADX INFO: renamed from: i */
        public C20728b f84675i;

        public f(C24877V c24877v, WindowInsets windowInsets) {
            super(c24877v, windowInsets);
            this.f84675i = null;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: b */
        public C24877V mo31011b() {
            return C24877V.m30978h(null, this.f84669c.consumeStableInsets());
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: c */
        public C24877V mo31012c() {
            return C24877V.m30978h(null, this.f84669c.consumeSystemWindowInsets());
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: j */
        public final C20728b mo31013j() {
            if (this.f84675i == null) {
                WindowInsets windowInsets = this.f84669c;
                this.f84675i = C20728b.m27294a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f84675i;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: o */
        public boolean mo31014o() {
            return this.f84669c.isConsumed();
        }

        public f(C24877V c24877v, f fVar) {
            super(c24877v, fVar);
            this.f84675i = null;
            this.f84675i = fVar.f84675i;
        }
    }

    /* JADX INFO: renamed from: x2.V$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends k {

        /* JADX INFO: renamed from: c */
        public final WindowInsets f84669c;

        /* JADX INFO: renamed from: d */
        public C20728b[] f84670d;

        /* JADX INFO: renamed from: e */
        public C20728b f84671e;

        /* JADX INFO: renamed from: f */
        public C24877V f84672f;

        /* JADX INFO: renamed from: g */
        public C20728b f84673g;

        /* JADX INFO: renamed from: h */
        public int f84674h;

        public e(C24877V c24877v, WindowInsets windowInsets) {
            super(c24877v);
            this.f84671e = null;
            this.f84669c = windowInsets;
        }

        /* JADX INFO: renamed from: A */
        public static boolean m30993A(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: v */
        private C20728b m30994v(int i10, boolean z10) {
            C20728b c20728bM27294a = C20728b.f67325e;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    C20728b c20728bM31009w = m31009w(i11, z10);
                    c20728bM27294a = C20728b.m27294a(Math.max(c20728bM27294a.f67326a, c20728bM31009w.f67326a), Math.max(c20728bM27294a.f67327b, c20728bM31009w.f67327b), Math.max(c20728bM27294a.f67328c, c20728bM31009w.f67328c), Math.max(c20728bM27294a.f67329d, c20728bM31009w.f67329d));
                }
            }
            return c20728bM27294a;
        }

        /* JADX INFO: renamed from: x */
        private C20728b m30995x() {
            C24877V c24877v = this.f84672f;
            return c24877v != null ? c24877v.f84666a.mo31013j() : C20728b.f67325e;
        }

        /* JADX INFO: renamed from: y */
        private C20728b m30996y(View view) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: d */
        public void mo30997d(View view) {
            C20728b c20728bM30996y = m30996y(view);
            if (c20728bM30996y == null) {
                c20728bM30996y = C20728b.f67325e;
            }
            mo31006s(c20728bM30996y);
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: e */
        public void mo30998e(C24877V c24877v) {
            c24877v.f84666a.mo31007t(this.f84672f);
            C20728b c20728b = this.f84673g;
            k kVar = c24877v.f84666a;
            kVar.mo31006s(c20728b);
            kVar.mo31008u(this.f84674h);
        }

        @Override // p943x2.C24877V.k
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            e eVar = (e) obj;
            return Objects.equals(this.f84673g, eVar.f84673g) && m30993A(this.f84674h, eVar.f84674h);
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: g */
        public C20728b mo30999g(int i10) {
            return m30994v(i10, false);
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: h */
        public C20728b mo31000h(int i10) {
            return m30994v(i10, true);
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: l */
        public final C20728b mo31001l() {
            if (this.f84671e == null) {
                WindowInsets windowInsets = this.f84669c;
                this.f84671e = C20728b.m27294a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.f84671e;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: n */
        public C24877V mo31002n(int i10, int i11, int i12, int i13) {
            C24877V c24877vM30978h = C24877V.m30978h(null, this.f84669c);
            d cVar = Build.VERSION.SDK_INT >= 34 ? new c(c24877vM30978h) : new b(c24877vM30978h);
            cVar.mo30989f(C24877V.m30977e(mo31001l(), i10, i11, i12, i13));
            cVar.mo30987d(C24877V.m30977e(mo31013j(), i10, i11, i12, i13));
            return cVar.mo30985b();
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: p */
        public boolean mo31003p() {
            return this.f84669c.isRound();
        }

        @Override // p943x2.C24877V.k
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: q */
        public boolean mo31004q(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !m31010z(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: r */
        public void mo31005r(C20728b[] c20728bArr) {
            this.f84670d = c20728bArr;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: s */
        public void mo31006s(C20728b c20728b) {
            this.f84673g = c20728b;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: t */
        public void mo31007t(C24877V c24877v) {
            this.f84672f = c24877v;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: u */
        public void mo31008u(int i10) {
            this.f84674h = i10;
        }

        /* JADX INFO: renamed from: w */
        public C20728b m31009w(int i10, boolean z10) {
            C20728b c20728bMo31013j;
            int i11;
            C20728b c20728b = C20728b.f67325e;
            if (i10 == 1) {
                if (z10) {
                    return C20728b.m27294a(0, Math.max(m30995x().f67327b, mo31001l().f67327b), 0, 0);
                }
                return (this.f84674h & 4) != 0 ? c20728b : C20728b.m27294a(0, mo31001l().f67327b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    C20728b c20728bM30995x = m30995x();
                    C20728b c20728bMo31013j2 = mo31013j();
                    return C20728b.m27294a(Math.max(c20728bM30995x.f67326a, c20728bMo31013j2.f67326a), 0, Math.max(c20728bM30995x.f67328c, c20728bMo31013j2.f67328c), Math.max(c20728bM30995x.f67329d, c20728bMo31013j2.f67329d));
                }
                if ((this.f84674h & 2) != 0) {
                    return c20728b;
                }
                C20728b c20728bMo31001l = mo31001l();
                C24877V c24877v = this.f84672f;
                c20728bMo31013j = c24877v != null ? c24877v.f84666a.mo31013j() : null;
                int iMin = c20728bMo31001l.f67329d;
                if (c20728bMo31013j != null) {
                    iMin = Math.min(iMin, c20728bMo31013j.f67329d);
                }
                return C20728b.m27294a(c20728bMo31001l.f67326a, 0, c20728bMo31001l.f67328c, iMin);
            }
            if (i10 == 8) {
                C20728b[] c20728bArr = this.f84670d;
                c20728bMo31013j = c20728bArr != null ? c20728bArr[3] : null;
                if (c20728bMo31013j != null) {
                    return c20728bMo31013j;
                }
                C20728b c20728bMo31001l2 = mo31001l();
                C20728b c20728bM30995x2 = m30995x();
                int i12 = c20728bMo31001l2.f67329d;
                if (i12 > c20728bM30995x2.f67329d) {
                    return C20728b.m27294a(0, 0, 0, i12);
                }
                C20728b c20728b2 = this.f84673g;
                return (c20728b2 == null || c20728b2.equals(c20728b) || (i11 = this.f84673g.f67329d) <= c20728bM30995x2.f67329d) ? c20728b : C20728b.m27294a(0, 0, 0, i11);
            }
            if (i10 == 16) {
                return mo31018k();
            }
            if (i10 == 32) {
                return mo31017i();
            }
            if (i10 == 64) {
                return mo31019m();
            }
            if (i10 != 128) {
                return c20728b;
            }
            C24877V c24877v2 = this.f84672f;
            C24883e c24883eMo31016f = c24877v2 != null ? c24877v2.f84666a.mo31016f() : mo31016f();
            if (c24883eMo31016f == null) {
                return c20728b;
            }
            DisplayCutout displayCutout = c24883eMo31016f.f84712a;
            return C20728b.m27294a(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
        }

        /* JADX INFO: renamed from: z */
        public boolean m31010z(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !m31009w(i10, false).equals(C20728b.f67325e);
        }

        public e(C24877V c24877v, e eVar) {
            this(c24877v, new WindowInsets(eVar.f84669c));
        }
    }

    /* JADX INFO: renamed from: x2.V$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends g {

        /* JADX INFO: renamed from: j */
        public C20728b f84676j;

        /* JADX INFO: renamed from: k */
        public C20728b f84677k;

        /* JADX INFO: renamed from: l */
        public C20728b f84678l;

        public h(C24877V c24877v, WindowInsets windowInsets) {
            super(c24877v, windowInsets);
            this.f84676j = null;
            this.f84677k = null;
            this.f84678l = null;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: i */
        public C20728b mo31017i() {
            if (this.f84677k == null) {
                this.f84677k = C20728b.m27295b(this.f84669c.getMandatorySystemGestureInsets());
            }
            return this.f84677k;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: k */
        public C20728b mo31018k() {
            if (this.f84676j == null) {
                this.f84676j = C20728b.m27295b(this.f84669c.getSystemGestureInsets());
            }
            return this.f84676j;
        }

        @Override // p943x2.C24877V.k
        /* JADX INFO: renamed from: m */
        public C20728b mo31019m() {
            if (this.f84678l == null) {
                this.f84678l = C20728b.m27295b(this.f84669c.getTappableElementInsets());
            }
            return this.f84678l;
        }

        @Override // p943x2.C24877V.e, p943x2.C24877V.k
        /* JADX INFO: renamed from: n */
        public C24877V mo31002n(int i10, int i11, int i12, int i13) {
            return C24877V.m30978h(null, this.f84669c.inset(i10, i11, i12, i13));
        }

        public h(C24877V c24877v, h hVar) {
            super(c24877v, hVar);
            this.f84676j = null;
            this.f84677k = null;
            this.f84678l = null;
        }
    }

    public C24877V(C24877V c24877v) {
        if (c24877v != null) {
            k kVar = c24877v.f84666a;
            if (Build.VERSION.SDK_INT >= 34 && (kVar instanceof j)) {
                this.f84666a = new j(this, (j) kVar);
            } else if (kVar instanceof i) {
                this.f84666a = new i(this, (i) kVar);
            } else if (kVar instanceof h) {
                this.f84666a = new h(this, (h) kVar);
            } else if (kVar instanceof g) {
                this.f84666a = new g(this, (g) kVar);
            } else if (kVar instanceof f) {
                this.f84666a = new f(this, (f) kVar);
            } else if (kVar instanceof e) {
                this.f84666a = new e(this, (e) kVar);
            } else {
                this.f84666a = new k(this);
            }
            kVar.mo30998e(this);
            return;
        }
        this.f84666a = new k(this);
    }

    /* JADX INFO: renamed from: x2.V$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k {

        /* JADX INFO: renamed from: b */
        public static final C24877V f84681b;

        /* JADX INFO: renamed from: a */
        public final C24877V f84682a;

        static {
            f84681b = (Build.VERSION.SDK_INT >= 34 ? new c() : new b()).mo30985b().f84666a.mo31015a().f84666a.mo31011b().f84666a.mo31012c();
        }

        public k(C24877V c24877v) {
            this.f84682a = c24877v;
        }

        /* JADX INFO: renamed from: a */
        public C24877V mo31015a() {
            return this.f84682a;
        }

        /* JADX INFO: renamed from: b */
        public C24877V mo31011b() {
            return this.f84682a;
        }

        /* JADX INFO: renamed from: c */
        public C24877V mo31012c() {
            return this.f84682a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return mo31003p() == kVar.mo31003p() && mo31014o() == kVar.mo31014o() && Objects.equals(mo31001l(), kVar.mo31001l()) && Objects.equals(mo31013j(), kVar.mo31013j()) && Objects.equals(mo31016f(), kVar.mo31016f());
        }

        /* JADX INFO: renamed from: f */
        public C24883e mo31016f() {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public C20728b mo30999g(int i10) {
            return C20728b.f67325e;
        }

        /* JADX INFO: renamed from: h */
        public C20728b mo31000h(int i10) {
            if ((i10 & 8) == 0) {
                return C20728b.f67325e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(mo31003p()), Boolean.valueOf(mo31014o()), mo31001l(), mo31013j(), mo31016f());
        }

        /* JADX INFO: renamed from: i */
        public C20728b mo31017i() {
            return mo31001l();
        }

        /* JADX INFO: renamed from: j */
        public C20728b mo31013j() {
            return C20728b.f67325e;
        }

        /* JADX INFO: renamed from: k */
        public C20728b mo31018k() {
            return mo31001l();
        }

        /* JADX INFO: renamed from: l */
        public C20728b mo31001l() {
            return C20728b.f67325e;
        }

        /* JADX INFO: renamed from: m */
        public C20728b mo31019m() {
            return mo31001l();
        }

        /* JADX INFO: renamed from: n */
        public C24877V mo31002n(int i10, int i11, int i12, int i13) {
            return f84681b;
        }

        /* JADX INFO: renamed from: o */
        public boolean mo31014o() {
            return false;
        }

        /* JADX INFO: renamed from: p */
        public boolean mo31003p() {
            return false;
        }

        /* JADX INFO: renamed from: q */
        public boolean mo31004q(int i10) {
            return true;
        }

        /* JADX INFO: renamed from: d */
        public void mo30997d(View view) {
        }

        /* JADX INFO: renamed from: e */
        public void mo30998e(C24877V c24877v) {
        }

        /* JADX INFO: renamed from: r */
        public void mo31005r(C20728b[] c20728bArr) {
        }

        /* JADX INFO: renamed from: s */
        public void mo31006s(C20728b c20728b) {
        }

        /* JADX INFO: renamed from: t */
        public void mo31007t(C24877V c24877v) {
        }

        /* JADX INFO: renamed from: u */
        public void mo31008u(int i10) {
        }
    }
}
