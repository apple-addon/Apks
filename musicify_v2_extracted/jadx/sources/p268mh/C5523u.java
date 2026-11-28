package p268mh;

import Ba.a0;
import Nj.C1699g;
import O0.i;
import O1.m;
import U0.f;
import V0.I;
import Y0.e;
import Y0.g;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p133g1.c;
import p291o1.A;
import p291o1.AbstractC5558d0;
import p291o1.C5567i;
import p291o1.H;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5584t;
import p291o1.L0;
import p291o1.r;
import p312p1.C5675o0;
import p347qi.a;

/* JADX INFO: renamed from: mh.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5523u extends i.c implements InterfaceC5565h, InterfaceC5584t, A, r, L0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C5510g f65602L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f65603M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public C5525w f65604Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public E f65605T;

    public C5523u(C5525w state, float f10) {
        l.g(state, "state");
        C5510g c5510g = new C5510g();
        this.f65602L = c5510g;
        c5510g.f65556c.o(f10);
        this.f65603M = f10;
        this.f65604Q = state;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:3:0x0004, B:7:0x000d, B:9:0x001d, B:11:0x002b, B:18:0x003d, B:17:0x0034, B:21:0x004b), top: B:26:0x0004 }] */
    @Override // p291o1.r
    public final void i(H h3) {
        C5510g c5510g = this.f65602L;
        try {
            c5510g.f65560g = true;
            if (this.f14366H) {
                if (a.b(f.c(h3.f66522a.c())) >= 1) {
                    I i10 = (I) C5567i.a(this, C5675o0.f67965g);
                    e eVarA = c5510g.a();
                    if (eVarA == null) {
                        eVarA = i10.c();
                        c5510g.f65559f.setValue(eVarA);
                    } else {
                        if (eVarA.f26559s) {
                            eVarA = null;
                        }
                        if (eVarA == null) {
                            eVarA = i10.c();
                            c5510g.f65559f.setValue(eVarA);
                        }
                    }
                    h3.h1(m.b(h3.c()), eVarA, new a0(h3, eVarA));
                    g.a(h3, eVarA);
                } else {
                    c.h(h3);
                }
            }
        } finally {
            c5510g.f65560g = false;
        }
    }

    @Override // p291o1.A
    public final void j(p252m1.A coordinates) {
        C5510g c5510g = this.f65602L;
        l.g(coordinates, "coordinates");
        M0.g gVarA = M0.g.a.a();
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            if ((c5510g.b() & 9223372034707292159L) == 9205357640488583168L && this.f14366H) {
                long jY = coordinates.y(0L);
                c5510g.getClass();
                c5510g.f65554a.setValue(new U0.c(jY));
                c5510g.f65555b.setValue(new f(m.c(coordinates.a())));
                c5510g.f65557d = ((View) C5567i.a(this, AndroidCompositionLocals_androidKt.f29976f)).getWindowId();
            }
            Unit unit = Unit.f62964a;
        } finally {
            M0.g.a.d(gVarA, gVarB, lVarE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.ViewTreeObserver$OnPreDrawListener, mh.D] */
    @Override // O0.i.c
    public final void j2() {
        p089e.i iVar;
        C5525w c5525w = this.f65604Q;
        c5525w.getClass();
        C5510g area = this.f65602L;
        l.g(area, "area");
        c5525w.f65610a.add(area);
        Context baseContext = (Context) C5567i.a(this, AndroidCompositionLocals_androidKt.f29972b);
        while (true) {
            if (!(baseContext instanceof p089e.i)) {
                if (!(baseContext instanceof ContextWrapper)) {
                    iVar = null;
                    break;
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    l.f(baseContext, "getBaseContext(...)");
                }
            } else {
                iVar = (p089e.i) baseContext;
                break;
            }
        }
        if (iVar != null) {
            C1699g.c(f2(), null, null, new C5524v(iVar, this, null), 3);
        }
        final C5522t c5522t = new C5522t(this);
        View view = (View) C5567i.a(this, AndroidCompositionLocals_androidKt.f29976f);
        ?? r10 = new ViewTreeObserver.OnPreDrawListener() { // from class: mh.D
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                c5522t.invoke();
                return true;
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(r10);
        this.f65605T = new E(viewTreeObserver, view, r10);
    }

    @Override // O0.i.c
    public final void k2() {
        E e10 = this.f65605T;
        if (e10 != null) {
            e10.dispose();
        }
        C5510g c5510g = this.f65602L;
        c5510g.getClass();
        c5510g.f65554a.setValue(new U0.c(9205357640488583168L));
        c5510g.f65555b.setValue(new f(9205357640488583168L));
        c5510g.f65560g = false;
        e eVarA = c5510g.a();
        if (eVarA != null) {
            ((I) C5567i.a(this, C5675o0.f67965g)).a(eVarA);
        }
        c5510g.f65559f.setValue(null);
        C5525w c5525w = this.f65604Q;
        c5525w.getClass();
        c5525w.f65610a.remove(c5510g);
    }

    @Override // O0.i.c
    public final void l2() {
        C5510g c5510g = this.f65602L;
        c5510g.getClass();
        c5510g.f65554a.setValue(new U0.c(9205357640488583168L));
        c5510g.f65555b.setValue(new f(9205357640488583168L));
        c5510g.f65560g = false;
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        if (this.f14366H) {
            long jY = abstractC5558d0.y(0L);
            C5510g c5510g = this.f65602L;
            c5510g.getClass();
            c5510g.f65554a.setValue(new U0.c(jY));
            c5510g.f65555b.setValue(new f(m.c(abstractC5558d0.a())));
            c5510g.f65557d = ((View) C5567i.a(this, AndroidCompositionLocals_androidKt.f29976f)).getWindowId();
        }
    }

    @Override // p291o1.L0
    public final Object x() {
        return A.Source;
    }
}
