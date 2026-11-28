package p005A5;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.WeakHashMap;
import p047C3.C0496J;
import p108F.C1201b;
import p108F.C1226u;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: A5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0066b extends RecyclerView.AbstractC9405f<C0073i> implements InterfaceC0074j {

    /* JADX INFO: renamed from: d */
    public final AbstractC9187u f265d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8989G f266e;

    /* JADX INFO: renamed from: f */
    public final C1226u<ComponentCallbacksC9028o> f267f;

    /* JADX INFO: renamed from: g */
    public final C1226u<ComponentCallbacksC9028o.n> f268g;

    /* JADX INFO: renamed from: h */
    public final C1226u<Integer> f269h;

    /* JADX INFO: renamed from: i */
    public c f270i;

    /* JADX INFO: renamed from: j */
    public boolean f271j;

    /* JADX INFO: renamed from: k */
    public boolean f272k;

    /* JADX INFO: renamed from: A5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC9129A {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0073i f273a;

        public a(C0073i c0073i) {
            this.f273a = c0073i;
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            AbstractC0066b abstractC0066b = AbstractC0066b.this;
            if (abstractC0066b.f266e.m12166Q()) {
                return;
            }
            interfaceC9131C.getLifecycle().mo12772d(this);
            C0073i c0073i = this.f273a;
            FrameLayout frameLayout = (FrameLayout) c0073i.f33718a;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (frameLayout.isAttachedToWindow()) {
                abstractC0066b.m190B(c0073i);
            }
        }
    }

    /* JADX INFO: renamed from: A5.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends RecyclerView.AbstractC9407h {
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public abstract void mo206a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: b */
        public final void mo207b(int i10, int i11) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: c */
        public final void mo208c(int i10, int i11, Object obj) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: e */
        public final void mo210e(int i10, int i11) {
            mo206a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            mo206a();
        }
    }

    /* JADX INFO: renamed from: A5.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a */
        public C0070f f275a;

        /* JADX INFO: renamed from: b */
        public C0071g f276b;

        /* JADX INFO: renamed from: c */
        public C0072h f277c;

        /* JADX INFO: renamed from: d */
        public ViewPager2 f278d;

        /* JADX INFO: renamed from: e */
        public long f279e = -1;

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public static ViewPager2 m212a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        /* JADX INFO: renamed from: b */
        public final void m213b(boolean z10) {
            int currentItem;
            ComponentCallbacksC9028o componentCallbacksC9028oM2125b;
            AbstractC0066b abstractC0066b = AbstractC0066b.this;
            if (!abstractC0066b.f266e.m12166Q() && this.f278d.getScrollState() == 0) {
                C1226u<ComponentCallbacksC9028o> c1226u = abstractC0066b.f267f;
                if (c1226u.m2127f() || abstractC0066b.mo8627d() == 0 || (currentItem = this.f278d.getCurrentItem()) >= abstractC0066b.mo8627d()) {
                    return;
                }
                long jMo194e = abstractC0066b.mo194e(currentItem);
                if ((jMo194e != this.f279e || z10) && (componentCallbacksC9028oM2125b = c1226u.m2125b(jMo194e)) != null && componentCallbacksC9028oM2125b.isAdded()) {
                    this.f279e = jMo194e;
                    AbstractC8989G abstractC8989G = abstractC0066b.f266e;
                    abstractC8989G.getClass();
                    C9008a c9008a = new C9008a(abstractC8989G);
                    ComponentCallbacksC9028o componentCallbacksC9028o = null;
                    for (int i10 = 0; i10 < c1226u.m2131k(); i10++) {
                        long jM2128h = c1226u.m2128h(i10);
                        ComponentCallbacksC9028o componentCallbacksC9028oM2132l = c1226u.m2132l(i10);
                        if (componentCallbacksC9028oM2132l.isAdded()) {
                            if (jM2128h != this.f279e) {
                                c9008a.m12303n(componentCallbacksC9028oM2132l, AbstractC9187u.b.STARTED);
                            } else {
                                componentCallbacksC9028o = componentCallbacksC9028oM2132l;
                            }
                            componentCallbacksC9028oM2132l.setMenuVisibility(jM2128h == this.f279e);
                        }
                    }
                    if (componentCallbacksC9028o != null) {
                        c9008a.m12303n(componentCallbacksC9028o, AbstractC9187u.b.RESUMED);
                    }
                    if (c9008a.f31439a.isEmpty()) {
                        return;
                    }
                    c9008a.m12298i();
                }
            }
        }
    }

    public AbstractC0066b(ComponentCallbacksC9028o componentCallbacksC9028o) {
        this(componentCallbacksC9028o.getChildFragmentManager(), componentCallbacksC9028o.getLifecycle());
    }

    /* JADX INFO: renamed from: w */
    public static void m188w(View view, FrameLayout frameLayout) {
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

    /* JADX INFO: renamed from: A */
    public final Long m189A(int i10) {
        Long lValueOf = null;
        int i11 = 0;
        while (true) {
            C1226u<Integer> c1226u = this.f269h;
            if (i11 >= c1226u.m2131k()) {
                return lValueOf;
            }
            if (c1226u.m2132l(i11).intValue() == i10) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(c1226u.m2128h(i11));
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m190B(C0073i c0073i) {
        ComponentCallbacksC9028o componentCallbacksC9028oM2125b = this.f267f.m2125b(c0073i.f33722e);
        if (componentCallbacksC9028oM2125b == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) c0073i.f33718a;
        View view = componentCallbacksC9028oM2125b.getView();
        if (!componentCallbacksC9028oM2125b.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        boolean zIsAdded = componentCallbacksC9028oM2125b.isAdded();
        AbstractC8989G abstractC8989G = this.f266e;
        if (zIsAdded && view == null) {
            abstractC8989G.m12174Y(new C0067c(this, componentCallbacksC9028oM2125b, frameLayout), false);
            return;
        }
        if (componentCallbacksC9028oM2125b.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                m188w(view, frameLayout);
                return;
            }
            return;
        }
        if (componentCallbacksC9028oM2125b.isAdded()) {
            m188w(view, frameLayout);
            return;
        }
        if (abstractC8989G.m12166Q()) {
            if (abstractC8989G.f31331I) {
                return;
            }
            this.f265d.mo12769a(new a(c0073i));
            return;
        }
        abstractC8989G.m12174Y(new C0067c(this, componentCallbacksC9028oM2125b, frameLayout), false);
        C9008a c9008a = new C9008a(abstractC8989G);
        c9008a.mo12268d(0, componentCallbacksC9028oM2125b, "f" + c0073i.f33722e, 1);
        c9008a.m12303n(componentCallbacksC9028oM2125b, AbstractC9187u.b.STARTED);
        c9008a.m12298i();
        this.f270i.m213b(false);
    }

    /* JADX INFO: renamed from: C */
    public final void m191C(long j10) {
        ViewParent parent;
        C1226u<ComponentCallbacksC9028o> c1226u = this.f267f;
        ComponentCallbacksC9028o componentCallbacksC9028oM2125b = c1226u.m2125b(j10);
        if (componentCallbacksC9028oM2125b == null) {
            return;
        }
        if (componentCallbacksC9028oM2125b.getView() != null && (parent = componentCallbacksC9028oM2125b.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zMo202x = mo202x(j10);
        C1226u<ComponentCallbacksC9028o.n> c1226u2 = this.f268g;
        if (!zMo202x) {
            c1226u2.m2130j(j10);
        }
        if (!componentCallbacksC9028oM2125b.isAdded()) {
            c1226u.m2130j(j10);
            return;
        }
        AbstractC8989G abstractC8989G = this.f266e;
        if (abstractC8989G.m12166Q()) {
            this.f272k = true;
            return;
        }
        if (componentCallbacksC9028oM2125b.isAdded() && mo202x(j10)) {
            c1226u2.m2129i(j10, abstractC8989G.m12183d0(componentCallbacksC9028oM2125b));
        }
        C9008a c9008a = new C9008a(abstractC8989G);
        c9008a.m12302m(componentCallbacksC9028oM2125b);
        c9008a.m12298i();
        c1226u.m2130j(j10);
    }

    @Override // p005A5.InterfaceC0074j
    /* JADX INFO: renamed from: a */
    public final Bundle mo192a() {
        C1226u<ComponentCallbacksC9028o> c1226u = this.f267f;
        int iM2131k = c1226u.m2131k();
        C1226u<ComponentCallbacksC9028o.n> c1226u2 = this.f268g;
        Bundle bundle = new Bundle(c1226u2.m2131k() + iM2131k);
        for (int i10 = 0; i10 < c1226u.m2131k(); i10++) {
            long jM2128h = c1226u.m2128h(i10);
            ComponentCallbacksC9028o componentCallbacksC9028oM2125b = c1226u.m2125b(jM2128h);
            if (componentCallbacksC9028oM2125b != null && componentCallbacksC9028oM2125b.isAdded()) {
                this.f266e.m12173X(bundle, componentCallbacksC9028oM2125b, C0496J.m865b(jM2128h, "f#"));
            }
        }
        for (int i11 = 0; i11 < c1226u2.m2131k(); i11++) {
            long jM2128h2 = c1226u2.m2128h(i11);
            if (mo202x(jM2128h2)) {
                bundle.putParcelable(C0496J.m865b(jM2128h2, "s#"), c1226u2.m2125b(jM2128h2));
            }
        }
        return bundle;
    }

    @Override // p005A5.InterfaceC0074j
    /* JADX INFO: renamed from: b */
    public final void mo193b(Parcelable parcelable) {
        C1226u<ComponentCallbacksC9028o.n> c1226u = this.f268g;
        if (c1226u.m2127f()) {
            C1226u<ComponentCallbacksC9028o> c1226u2 = this.f267f;
            if (c1226u2.m2127f()) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (c1226u2.m2127f()) {
                            return;
                        }
                        this.f272k = true;
                        this.f271j = true;
                        m204z();
                        Handler handler = new Handler(Looper.getMainLooper());
                        RunnableC0068d runnableC0068d = new RunnableC0068d(this);
                        this.f265d.mo12769a(new C0069e(handler, runnableC0068d));
                        handler.postDelayed(runnableC0068d, 10000L);
                        return;
                    }
                    String next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        c1226u2.m2129i(Long.parseLong(next.substring(2)), this.f266e.m12161I(next, bundle));
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
                        }
                        long j10 = Long.parseLong(next.substring(2));
                        ComponentCallbacksC9028o.n nVar = (ComponentCallbacksC9028o.n) bundle.getParcelable(next);
                        if (mo202x(j10)) {
                            c1226u.m2129i(j10, nVar);
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public long mo194e(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: k */
    public final void mo195k(RecyclerView recyclerView) {
        if (this.f270i != null) {
            throw new IllegalArgumentException();
        }
        c cVar = new c();
        this.f270i = cVar;
        cVar.f278d = c.m212a(recyclerView);
        C0070f c0070f = new C0070f(cVar);
        cVar.f275a = c0070f;
        cVar.f278d.m13904b(c0070f);
        C0071g c0071g = new C0071g(cVar);
        cVar.f276b = c0071g;
        m13538t(c0071g);
        C0072h c0072h = new C0072h(cVar);
        cVar.f277c = c0072h;
        this.f265d.mo12769a(c0072h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        C0073i c0073i = (C0073i) abstractC9399D;
        long j10 = c0073i.f33722e;
        FrameLayout frameLayout = (FrameLayout) c0073i.f33718a;
        int id2 = frameLayout.getId();
        Long lM189A = m189A(id2);
        C1226u<Integer> c1226u = this.f269h;
        if (lM189A != null && lM189A.longValue() != j10) {
            m191C(lM189A.longValue());
            c1226u.m2130j(lM189A.longValue());
        }
        c1226u.m2129i(j10, Integer.valueOf(id2));
        long jMo194e = mo194e(i10);
        C1226u<ComponentCallbacksC9028o> c1226u2 = this.f267f;
        if (c1226u2.m2126c(jMo194e) < 0) {
            ComponentCallbacksC9028o componentCallbacksC9028oMo203y = mo203y(i10);
            componentCallbacksC9028oMo203y.setInitialSavedState(this.f268g.m2125b(jMo194e));
            c1226u2.m2129i(jMo194e, componentCallbacksC9028oMo203y);
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (frameLayout.isAttachedToWindow()) {
            if (frameLayout.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0065a(this, frameLayout, c0073i));
        }
        m204z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        int i11 = C0073i.f290u;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new C0073i(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public final void mo198o(RecyclerView recyclerView) {
        c cVar = this.f270i;
        cVar.getClass();
        ViewPager2 viewPager2M212a = c.m212a(recyclerView);
        viewPager2M212a.f34482c.f34510a.remove(cVar.f275a);
        C0071g c0071g = cVar.f276b;
        AbstractC0066b abstractC0066b = AbstractC0066b.this;
        abstractC0066b.m13540v(c0071g);
        abstractC0066b.f265d.mo12772d(cVar.f277c);
        cVar.f278d = null;
        this.f270i = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ boolean mo199p(RecyclerView.AbstractC9399D abstractC9399D) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: q */
    public final void mo200q(RecyclerView.AbstractC9399D abstractC9399D) {
        m190B((C0073i) abstractC9399D);
        m204z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: s */
    public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
        Long lM189A = m189A(((FrameLayout) ((C0073i) abstractC9399D).f33718a).getId());
        if (lM189A != null) {
            m191C(lM189A.longValue());
            this.f269h.m2130j(lM189A.longValue());
        }
    }

    /* JADX INFO: renamed from: x */
    public boolean mo202x(long j10) {
        return j10 >= 0 && j10 < ((long) mo8627d());
    }

    /* JADX INFO: renamed from: y */
    public abstract ComponentCallbacksC9028o mo203y(int i10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final void m204z() {
        C1226u<ComponentCallbacksC9028o> c1226u;
        C1226u<Integer> c1226u2;
        ComponentCallbacksC9028o componentCallbacksC9028oM2125b;
        View view;
        if (!this.f272k || this.f266e.m12166Q()) {
            return;
        }
        C1201b c1201b = new C1201b(null);
        int i10 = 0;
        while (true) {
            c1226u = this.f267f;
            int iM2131k = c1226u.m2131k();
            c1226u2 = this.f269h;
            if (i10 >= iM2131k) {
                break;
            }
            long jM2128h = c1226u.m2128h(i10);
            if (!mo202x(jM2128h)) {
                c1201b.add(Long.valueOf(jM2128h));
                c1226u2.m2130j(jM2128h);
            }
            i10++;
        }
        if (!this.f271j) {
            this.f272k = false;
            for (int i11 = 0; i11 < c1226u.m2131k(); i11++) {
                long jM2128h2 = c1226u.m2128h(i11);
                if (c1226u2.m2126c(jM2128h2) < 0 && ((componentCallbacksC9028oM2125b = c1226u.m2125b(jM2128h2)) == null || (view = componentCallbacksC9028oM2125b.getView()) == null || view.getParent() == null)) {
                    c1201b.add(Long.valueOf(jM2128h2));
                }
            }
        }
        C1201b.a aVar = new C1201b.a();
        while (aVar.hasNext()) {
            m191C(((Long) aVar.next()).longValue());
        }
    }

    public AbstractC0066b(AbstractC8989G abstractC8989G, AbstractC9187u abstractC9187u) {
        this.f267f = new C1226u<>();
        this.f268g = new C1226u<>();
        this.f269h = new C1226u<>();
        this.f271j = false;
        this.f272k = false;
        this.f266e = abstractC8989G;
        this.f265d = abstractC9187u;
        m13539u(true);
    }
}
