package A5;

import C3.J;
import F.C1094b;
import F.C1112u;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends RecyclerView.f<i> implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2922u f302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1112u<ComponentCallbacksC2867o> f304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1112u<ComponentCallbacksC2867o.n> f305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1112u<Integer> f306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f309k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f310a;

        public a(i iVar) {
            this.f310a = iVar;
        }

        @Override // androidx.lifecycle.A
        public final void i(C c10, AbstractC2922u.a aVar) {
            b bVar = b.this;
            if (bVar.f303e.Q()) {
                return;
            }
            c10.getLifecycle().d(this);
            i iVar = this.f310a;
            FrameLayout frameLayout = (FrameLayout) iVar.f33215a;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (frameLayout.isAttachedToWindow()) {
                bVar.B(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: A5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0003b extends RecyclerView.h {
        @Override // androidx.recyclerview.widget.RecyclerView.h
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ViewPager2 f315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f316e = -1;

        public c() {
        }

        public static ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public final void b(boolean z10) {
            int currentItem;
            ComponentCallbacksC2867o componentCallbacksC2867oB;
            b bVar = b.this;
            if (!bVar.f303e.Q() && this.f315d.getScrollState() == 0) {
                C1112u<ComponentCallbacksC2867o> c1112u = bVar.f304f;
                if (c1112u.f() || bVar.d() == 0 || (currentItem = this.f315d.getCurrentItem()) >= bVar.d()) {
                    return;
                }
                long jE = bVar.e(currentItem);
                if ((jE != this.f316e || z10) && (componentCallbacksC2867oB = c1112u.b(jE)) != null && componentCallbacksC2867oB.isAdded()) {
                    this.f316e = jE;
                    G g10 = bVar.f303e;
                    g10.getClass();
                    C2853a c2853a = new C2853a(g10);
                    ComponentCallbacksC2867o componentCallbacksC2867o = null;
                    for (int i10 = 0; i10 < c1112u.k(); i10++) {
                        long jH = c1112u.h(i10);
                        ComponentCallbacksC2867o componentCallbacksC2867oL = c1112u.l(i10);
                        if (componentCallbacksC2867oL.isAdded()) {
                            if (jH != this.f316e) {
                                c2853a.n(componentCallbacksC2867oL, AbstractC2922u.b.STARTED);
                            } else {
                                componentCallbacksC2867o = componentCallbacksC2867oL;
                            }
                            componentCallbacksC2867oL.setMenuVisibility(jH == this.f316e);
                        }
                    }
                    if (componentCallbacksC2867o != null) {
                        c2853a.n(componentCallbacksC2867o, AbstractC2922u.b.RESUMED);
                    }
                    if (c2853a.f30979a.isEmpty()) {
                        return;
                    }
                    c2853a.i();
                }
            }
        }
    }

    public b(ComponentCallbacksC2867o componentCallbacksC2867o) {
        this(componentCallbacksC2867o.getChildFragmentManager(), componentCallbacksC2867o.getLifecycle());
    }

    public static void w(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final Long A(int i10) {
        Long lValueOf = null;
        int i11 = 0;
        while (true) {
            C1112u<Integer> c1112u = this.f306h;
            if (i11 >= c1112u.k()) {
                return lValueOf;
            }
            if (c1112u.l(i11).intValue() == i10) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(c1112u.h(i11));
            }
            i11++;
        }
    }

    public final void B(i iVar) {
        ComponentCallbacksC2867o componentCallbacksC2867oB = this.f304f.b(iVar.f33219e);
        if (componentCallbacksC2867oB == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) iVar.f33215a;
        View view = componentCallbacksC2867oB.getView();
        if (!componentCallbacksC2867oB.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        boolean zIsAdded = componentCallbacksC2867oB.isAdded();
        G g10 = this.f303e;
        if (zIsAdded && view == null) {
            g10.Y(new A5.c(this, componentCallbacksC2867oB, frameLayout), false);
            return;
        }
        if (componentCallbacksC2867oB.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                w(view, frameLayout);
                return;
            }
            return;
        }
        if (componentCallbacksC2867oB.isAdded()) {
            w(view, frameLayout);
            return;
        }
        if (g10.Q()) {
            if (g10.f30874I) {
                return;
            }
            this.f302d.a(new a(iVar));
            return;
        }
        g10.Y(new A5.c(this, componentCallbacksC2867oB, frameLayout), false);
        C2853a c2853a = new C2853a(g10);
        c2853a.d(0, componentCallbacksC2867oB, "f" + iVar.f33219e, 1);
        c2853a.n(componentCallbacksC2867oB, AbstractC2922u.b.STARTED);
        c2853a.i();
        this.f307i.b(false);
    }

    public final void C(long j10) {
        ViewParent parent;
        C1112u<ComponentCallbacksC2867o> c1112u = this.f304f;
        ComponentCallbacksC2867o componentCallbacksC2867oB = c1112u.b(j10);
        if (componentCallbacksC2867oB == null) {
            return;
        }
        if (componentCallbacksC2867oB.getView() != null && (parent = componentCallbacksC2867oB.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zX = x(j10);
        C1112u<ComponentCallbacksC2867o.n> c1112u2 = this.f305g;
        if (!zX) {
            c1112u2.j(j10);
        }
        if (!componentCallbacksC2867oB.isAdded()) {
            c1112u.j(j10);
            return;
        }
        G g10 = this.f303e;
        if (g10.Q()) {
            this.f309k = true;
            return;
        }
        if (componentCallbacksC2867oB.isAdded() && x(j10)) {
            c1112u2.i(j10, g10.d0(componentCallbacksC2867oB));
        }
        C2853a c2853a = new C2853a(g10);
        c2853a.m(componentCallbacksC2867oB);
        c2853a.i();
        c1112u.j(j10);
    }

    @Override // A5.j
    public final Bundle a() {
        C1112u<ComponentCallbacksC2867o> c1112u = this.f304f;
        int iK = c1112u.k();
        C1112u<ComponentCallbacksC2867o.n> c1112u2 = this.f305g;
        Bundle bundle = new Bundle(c1112u2.k() + iK);
        for (int i10 = 0; i10 < c1112u.k(); i10++) {
            long jH = c1112u.h(i10);
            ComponentCallbacksC2867o componentCallbacksC2867oB = c1112u.b(jH);
            if (componentCallbacksC2867oB != null && componentCallbacksC2867oB.isAdded()) {
                this.f303e.X(bundle, componentCallbacksC2867oB, J.b(jH, "f#"));
            }
        }
        for (int i11 = 0; i11 < c1112u2.k(); i11++) {
            long jH2 = c1112u2.h(i11);
            if (x(jH2)) {
                bundle.putParcelable(J.b(jH2, "s#"), c1112u2.b(jH2));
            }
        }
        return bundle;
    }

    @Override // A5.j
    public final void b(Parcelable parcelable) {
        C1112u<ComponentCallbacksC2867o.n> c1112u = this.f305g;
        if (c1112u.f()) {
            C1112u<ComponentCallbacksC2867o> c1112u2 = this.f304f;
            if (c1112u2.f()) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (c1112u2.f()) {
                            return;
                        }
                        this.f309k = true;
                        this.f308j = true;
                        z();
                        Handler handler = new Handler(Looper.getMainLooper());
                        d dVar = new d(this);
                        this.f302d.a(new e(handler, dVar));
                        handler.postDelayed(dVar, 10000L);
                        return;
                    }
                    String next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        c1112u2.i(Long.parseLong(next.substring(2)), this.f303e.I(next, bundle));
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
                        }
                        long j10 = Long.parseLong(next.substring(2));
                        ComponentCallbacksC2867o.n nVar = (ComponentCallbacksC2867o.n) bundle.getParcelable(next);
                        if (x(j10)) {
                            c1112u.i(j10, nVar);
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public long e(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void k(RecyclerView recyclerView) {
        if (this.f307i != null) {
            throw new IllegalArgumentException();
        }
        c cVar = new c();
        this.f307i = cVar;
        cVar.f315d = c.a(recyclerView);
        f fVar = new f(cVar);
        cVar.f312a = fVar;
        cVar.f315d.b(fVar);
        g gVar = new g(cVar);
        cVar.f313b = gVar;
        t(gVar);
        h hVar = new h(cVar);
        cVar.f314c = hVar;
        this.f302d.a(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        i iVar = (i) d10;
        long j10 = iVar.f33219e;
        FrameLayout frameLayout = (FrameLayout) iVar.f33215a;
        int id2 = frameLayout.getId();
        Long lA = A(id2);
        C1112u<Integer> c1112u = this.f306h;
        if (lA != null && lA.longValue() != j10) {
            C(lA.longValue());
            c1112u.j(lA.longValue());
        }
        c1112u.i(j10, Integer.valueOf(id2));
        long jE = e(i10);
        C1112u<ComponentCallbacksC2867o> c1112u2 = this.f304f;
        if (c1112u2.c(jE) < 0) {
            ComponentCallbacksC2867o componentCallbacksC2867oY = y(i10);
            componentCallbacksC2867oY.setInitialSavedState(this.f305g.b(jE));
            c1112u2.i(jE, componentCallbacksC2867oY);
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (frameLayout.isAttachedToWindow()) {
            if (frameLayout.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayout.addOnLayoutChangeListener(new A5.a(this, frameLayout, iVar));
        }
        z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        int i11 = i.f327u;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new i(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(RecyclerView recyclerView) {
        c cVar = this.f307i;
        cVar.getClass();
        ViewPager2 viewPager2A = c.a(recyclerView);
        viewPager2A.f33964c.f33991a.remove(cVar.f312a);
        g gVar = cVar.f313b;
        b bVar = b.this;
        bVar.v(gVar);
        bVar.f302d.d(cVar.f314c);
        cVar.f315d = null;
        this.f307i = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ boolean p(RecyclerView.D d10) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void q(RecyclerView.D d10) {
        B((i) d10);
        z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(RecyclerView.D d10) {
        Long lA = A(((FrameLayout) ((i) d10).f33215a).getId());
        if (lA != null) {
            C(lA.longValue());
            this.f306h.j(lA.longValue());
        }
    }

    public boolean x(long j10) {
        return j10 >= 0 && j10 < ((long) d());
    }

    public abstract ComponentCallbacksC2867o y(int i10);

    /* JADX WARN: Multi-variable type inference failed */
    public final void z() {
        C1112u<ComponentCallbacksC2867o> c1112u;
        C1112u<Integer> c1112u2;
        ComponentCallbacksC2867o componentCallbacksC2867oB;
        View view;
        if (!this.f309k || this.f303e.Q()) {
            return;
        }
        C1094b c1094b = new C1094b(null);
        int i10 = 0;
        while (true) {
            c1112u = this.f304f;
            int iK = c1112u.k();
            c1112u2 = this.f306h;
            if (i10 >= iK) {
                break;
            }
            long jH = c1112u.h(i10);
            if (!x(jH)) {
                c1094b.add(Long.valueOf(jH));
                c1112u2.j(jH);
            }
            i10++;
        }
        if (!this.f308j) {
            this.f309k = false;
            for (int i11 = 0; i11 < c1112u.k(); i11++) {
                long jH2 = c1112u.h(i11);
                if (c1112u2.c(jH2) < 0 && ((componentCallbacksC2867oB = c1112u.b(jH2)) == null || (view = componentCallbacksC2867oB.getView()) == null || view.getParent() == null)) {
                    c1094b.add(Long.valueOf(jH2));
                }
            }
        }
        C1094b.a aVar = new C1094b.a();
        while (aVar.hasNext()) {
            C(((Long) aVar.next()).longValue());
        }
    }

    public b(G g10, AbstractC2922u abstractC2922u) {
        this.f304f = new C1112u<>();
        this.f305g = new C1112u<>();
        this.f306h = new C1112u<>();
        this.f308j = false;
        this.f309k = false;
        this.f303e = g10;
        this.f302d = abstractC2922u;
        u(true);
    }
}
