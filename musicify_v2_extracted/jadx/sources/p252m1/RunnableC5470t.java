package p252m1;

import C4.f;
import F.B;
import F.H;
import F.K;
import F.L;
import M0.n;
import M0.q;
import M0.w;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.l;
import p272n2.b;
import p468x2.C6761e;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.U;
import p468x2.V;
import p506z0.A0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: m1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5470t extends U.b implements Runnable, InterfaceC6773q, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f65002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f65004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f65005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A0 f65006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H<InterfaceC7000t0<Rect>> f65007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q<A0> f65008h;

    public RunnableC5470t() {
        super(1);
        K k10 = new K(9);
        U0.f64917a.getClass();
        k10.m(U0.a.f64919b, new X0("caption bar"));
        k10.m(U0.a.f64920c, new X0("display cutout"));
        k10.m(U0.a.f64921d, new X0("ime"));
        k10.m(U0.a.f64922e, new X0("mandatory system gestures"));
        k10.m(U0.a.f64923f, new X0("navigation bars"));
        k10.m(U0.a.f64924g, new X0("status bars"));
        k10.m(U0.a.f64925h, new X0("system gestures"));
        k10.m(U0.a.f64926i, new X0("tappable element"));
        k10.m(U0.a.f64927j, new X0("waterfall"));
        this.f65005e = k10;
        this.f65006f = new A0(0);
        this.f65007g = new H<>(4);
        this.f65008h = new q<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x2.U.b
    public final void a(U u9) {
        boolean z10 = false;
        this.f65002b = false;
        int typeMask = u9.f82808a.f82812a.getTypeMask();
        this.f65003c &= ~typeMask;
        this.f65004d = null;
        U0 u10 = (U0) W0.f64935a.b(typeMask);
        if (u10 != null) {
            V vD = this.f65005e.d(u10);
            l.d(vD);
            X0 x10 = (X0) vD;
            x10.f64940c.o(0.0f);
            x10.f64942e.o(1.0f);
            x10.f64941d.r(0L);
            x10.f64940c.o(0.0f);
            x10.f64939b.setValue(Boolean.FALSE);
            x10.f64947j = -1L;
            x10.f64948k = -1L;
            A0 a10 = this.f65006f;
            a10.f(a10.p() + 1);
            synchronized (n.f11908c) {
                L<w> l = n.f11915j.f11869h;
                if (l != null && l.c()) {
                    z10 = true;
                }
            }
            if (z10) {
                n.a();
            }
        }
    }

    @Override // x2.U.b
    public final void b() {
        this.f65002b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x2.U.b
    public final V c(V v9, List<U> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            U u9 = list.get(i10);
            U0 u10 = (U0) W0.f64935a.b(u9.f82808a.f82812a.getTypeMask());
            if (u10 != null) {
                V vD = this.f65005e.d(u10);
                l.d(vD);
                X0 x10 = (X0) vD;
                if (((Boolean) x10.f64939b.getValue()).booleanValue()) {
                    x10.f64940c.o(u9.f82808a.f82812a.getInterpolatedFraction());
                    U.c cVar = u9.f82808a;
                    x10.f64942e.o(cVar.f82812a.getAlpha());
                    x10.f64941d.r(cVar.f82812a.getDurationMillis());
                }
            }
        }
        e(v9);
        return v9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x2.U.b
    public final U.a d(U u9, U.a aVar) {
        V v9 = this.f65004d;
        boolean z10 = false;
        this.f65002b = false;
        this.f65004d = null;
        if (u9.f82808a.f82812a.getDurationMillis() > 0 && v9 != null) {
            int typeMask = u9.f82808a.f82812a.getTypeMask();
            this.f65003c |= typeMask;
            U0 u10 = (U0) W0.f64935a.b(typeMask);
            if (u10 != null) {
                V vD = this.f65005e.d(u10);
                l.d(vD);
                X0 x10 = (X0) vD;
                b bVarG = v9.f82818a.g(typeMask);
                long j10 = (((long) bVarG.f65670a) << 48) | (((long) bVarG.f65671b) << 32) | (((long) bVarG.f65672c) << 16) | ((long) bVarG.f65673d);
                long j11 = x10.f64945h;
                if (!P0.a(j10, j11)) {
                    x10.f64947j = j11;
                    x10.f64948k = j10;
                    x10.f64939b.setValue(Boolean.TRUE);
                    x10.f64940c.o(u9.f82808a.f82812a.getInterpolatedFraction());
                    U.c cVar = u9.f82808a;
                    x10.f64942e.o(cVar.f82812a.getAlpha());
                    x10.f64941d.r(cVar.f82812a.getDurationMillis());
                    A0 a10 = this.f65006f;
                    a10.f(a10.p() + 1);
                    synchronized (n.f11908c) {
                        L<w> l = n.f11915j.f11869h;
                        if (l != null && l.c()) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        n.a();
                        return aVar;
                    }
                }
            }
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(V v9) {
        char c10;
        char c11;
        char c12;
        boolean z10;
        boolean z11;
        boolean z12;
        long j10;
        boolean z13;
        boolean z14;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i10;
        B b10 = W0.f64935a;
        int[] iArr2 = b10.f3640b;
        Object[] objArr3 = b10.f3641c;
        long[] jArr2 = b10.f3639a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            z11 = false;
            z12 = false;
            c10 = 16;
            c11 = ' ';
            while (true) {
                long j11 = jArr2[i11];
                int i12 = i11;
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    c12 = '0';
                    while (i15 < i14) {
                        if ((j11 & 255) < 128) {
                            int i16 = (i12 << 3) + i15;
                            int i17 = iArr2[i16];
                            U0 u9 = (U0) objArr3[i16];
                            b bVarG = v9.f82818a.g(i17);
                            long j12 = (((long) bVarG.f65670a) << 48) | (((long) bVarG.f65671b) << 32) | (((long) bVarG.f65672c) << 16) | ((long) bVarG.f65673d);
                            V vD = this.f65005e.d(u9);
                            l.d(vD);
                            X0 x10 = (X0) vD;
                            if (!P0.a(j12, x10.f64945h)) {
                                x10.f64945h = j12;
                                z11 = true;
                                if (!P0.a(j12, 0L)) {
                                    z12 = true;
                                }
                            }
                            if (i17 != 8) {
                                b bVarH = v9.f82818a.h(i17);
                                objArr2 = objArr3;
                                long j13 = (((long) bVarH.f65671b) << 32) | (((long) bVarH.f65670a) << 48) | (((long) bVarH.f65672c) << 16) | ((long) bVarH.f65673d);
                                if (!P0.a(x10.f64946i, j13)) {
                                    x10.f64946i = j13;
                                    z11 = true;
                                    if (!P0.a(j13, 0L)) {
                                        z12 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            x10.f64938a.setValue(Boolean.valueOf(v9.f82818a.q(i17)));
                            i10 = 8;
                        } else {
                            objArr2 = objArr3;
                            i10 = i13;
                        }
                        j11 >>= i10;
                        i15++;
                        i13 = i10;
                        objArr3 = objArr2;
                        iArr2 = iArr2;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    z10 = true;
                    if (i14 != i13) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c12 = '0';
                    z10 = true;
                }
                if (i12 == length) {
                    break;
                }
                i11 = i12 + 1;
                objArr3 = objArr;
                iArr2 = iArr;
                jArr2 = jArr;
            }
        } else {
            c10 = 16;
            c11 = ' ';
            c12 = '0';
            z10 = true;
            z11 = false;
            z12 = false;
        }
        C6761e c6761eF = v9.f82818a.f();
        if (c6761eF == null) {
            j10 = 0;
        } else {
            b bVarB = b.b(c6761eF.f82863a.getWaterfallInsets());
            j10 = (((long) bVarB.f65670a) << c12) | (((long) bVarB.f65671b) << c11) | (((long) bVarB.f65672c) << c10) | ((long) bVarB.f65673d);
        }
        K k10 = this.f65005e;
        U0.f64917a.getClass();
        V vD2 = k10.d(U0.a.f64927j);
        l.d(vD2);
        X0 x11 = (X0) vD2;
        x11.f64938a.setValue(Boolean.valueOf(!P0.a(j10, 0L)));
        if (!P0.a(x11.f64945h, j10)) {
            x11.f64945h = j10;
            x11.f64946i = j10;
            z11 = z10;
            if (!P0.a(j10, 0L)) {
                z12 = z11;
            }
        }
        if (c6761eF == null) {
            H<InterfaceC7000t0<Rect>> h3 = this.f65007g;
            if (h3.f3527b > 0) {
                h3.j();
                this.f65008h.clear();
                z11 = z10;
            }
        } else {
            List<Rect> boundingRects = c6761eF.f82863a.getBoundingRects();
            int size = boundingRects.size();
            H<InterfaceC7000t0<Rect>> h10 = this.f65007g;
            if (size < h10.f3527b) {
                h10.m(boundingRects.size(), this.f65007g.f3527b);
                this.f65008h.f(boundingRects.size(), this.f65008h.size());
                z11 = z10;
            } else {
                int size2 = boundingRects.size() - this.f65007g.f3527b;
                int i18 = 0;
                while (i18 < size2) {
                    H<InterfaceC7000t0<Rect>> h11 = this.f65007g;
                    h11.g(f.h(boundingRects.get(h11.f3527b)));
                    this.f65008h.add(new B0("display cutout rect " + this.f65007g.f3527b));
                    i18++;
                    z11 = z10;
                }
            }
            List<Rect> list = boundingRects;
            int size3 = list.size();
            for (int i19 = 0; i19 < size3; i19++) {
                Rect rect = boundingRects.get(i19);
                InterfaceC7000t0<Rect> interfaceC7000t0B = this.f65007g.b(i19);
                if (!l.c(interfaceC7000t0B.getValue(), rect)) {
                    interfaceC7000t0B.setValue(rect);
                    z11 = z10;
                }
            }
            if (!list.isEmpty()) {
                z12 = z10;
            }
        }
        if ((z12 || this.f65006f.p() != 0) && z11) {
            A0 a10 = this.f65006f;
            a10.f(a10.p() + 1);
            synchronized (n.f11908c) {
                L<w> l = n.f11915j.f11869h;
                z13 = (l == null || l.c() != (z14 = z10)) ? false : z14;
            }
            if (z13) {
                n.a();
            }
        }
    }

    @Override // p468x2.InterfaceC6773q
    public final V f(View view, V v9) {
        if (this.f65002b) {
            this.f65004d = v9;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return v9;
            }
        } else if (this.f65003c == 0) {
            e(v9);
        }
        return v9;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(view, this);
        E.m(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(view, null);
        view.setWindowInsetsAnimationCallback(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65002b) {
            this.f65003c = 0;
            this.f65002b = false;
            V v9 = this.f65004d;
            if (v9 != null) {
                e(v9);
                this.f65004d = null;
            }
        }
    }
}
