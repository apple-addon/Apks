package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3229f extends RecyclerView.f<J> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37485d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o0 f37486e = new o0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3231h f37487f = new C3231h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m0 f37488g = new m0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f37489h;

    /* JADX INFO: renamed from: com.airbnb.epoxy.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends GridLayoutManager.c {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int f(int i10) {
            AbstractC3229f abstractC3229f = AbstractC3229f.this;
            try {
                return abstractC3229f.y(i10).z(abstractC3229f.f37485d, i10, abstractC3229f.d());
            } catch (IndexOutOfBoundsException e10) {
                abstractC3229f.B(e10);
                return 1;
            }
        }
    }

    public AbstractC3229f() {
        a aVar = new a();
        this.f37489h = aVar;
        u(true);
        aVar.f33069c = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void m(J j10, int i10, List<Object> list) {
        AbstractC3245w<?> abstractC3245wY = y(i10);
        boolean z10 = this instanceof C3241s;
        AbstractC3245w<?> abstractC3245w = null;
        if (z10) {
            long jE = e(i10);
            if (!list.isEmpty()) {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    C3237n c3237n = (C3237n) it.next();
                    AbstractC3245w<?> abstractC3245w2 = c3237n.f37504a;
                    if (abstractC3245w2 == null) {
                        AbstractC3245w<?> abstractC3245wB = c3237n.f37505b.b(jE);
                        if (abstractC3245wB != null) {
                            abstractC3245w = abstractC3245wB;
                            break;
                        }
                    } else if (abstractC3245w2.f37592a == jE) {
                        abstractC3245w = abstractC3245w2;
                        break;
                    }
                }
            }
        }
        j10.t(abstractC3245wY, abstractC3245w, list, i10);
        if (list.isEmpty()) {
            m0 m0Var = this.f37488g;
            m0Var.getClass();
            j10.s();
            if (j10.f37401u.y()) {
                m0.b bVarB = m0Var.b(j10.f33219e);
                View view = j10.f33215a;
                if (bVarB != null) {
                    int id2 = view.getId();
                    if (view.getId() == -1) {
                        view.setId(R.id.view_model_state_saving_id);
                    }
                    view.restoreHierarchyState(bVarB);
                    view.setId(id2);
                } else {
                    m0.b bVar = j10.f37403x;
                    if (bVar != null) {
                        int id3 = view.getId();
                        if (view.getId() == -1) {
                            view.setId(R.id.view_model_state_saving_id);
                        }
                        view.restoreHierarchyState(bVar);
                        view.setId(id3);
                    }
                }
            }
        }
        this.f37487f.f37491a.i(j10.f33219e, j10);
        if (z10) {
            ((C3241s) this).f37535k.onModelBound(j10, abstractC3245wY, i10, abstractC3245w);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: D */
    public void q(J j10) {
        j10.s();
        j10.f37401u.u(j10.u());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: E */
    public void r(J j10) {
        j10.s();
        j10.f37401u.v(j10.u());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public int d() {
        return x().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        return x().get(i10).f37592a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        AbstractC3245w<?> abstractC3245wY = y(i10);
        this.f37486e.f37513a = abstractC3245wY;
        return o0.a(abstractC3245wY);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        m((J) d10, i10, Collections.EMPTY_LIST);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        AbstractC3245w<?> q2;
        o0 o0Var = this.f37486e;
        AbstractC3245w<?> abstractC3245w = o0Var.f37513a;
        if (abstractC3245w == null || o0.a(abstractC3245w) != i10) {
            B(new IllegalStateException("Last model did not match expected view type"));
            for (AbstractC3245w<?> abstractC3245w2 : x()) {
                if (o0.a(abstractC3245w2) == i10) {
                    q2 = abstractC3245w2;
                }
            }
            q2 = new Q();
            int i11 = q2.f37593b;
            if (i11 == 0) {
                i11 = R.layout.view_holder_empty_view;
            }
            if (i10 != i11) {
                throw new IllegalStateException(F9.c.a(i10, "Could not find model for view type: "));
            }
        } else {
            q2 = o0Var.f37513a;
        }
        return new J(viewGroup, q2.k(viewGroup), q2.y());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public void o(RecyclerView recyclerView) {
        this.f37486e.f37513a = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final boolean p(RecyclerView.D d10) {
        J j10 = (J) d10;
        j10.s();
        j10.f37401u.s(j10.u());
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(RecyclerView.D d10) {
        J j10 = (J) d10;
        this.f37488g.m(j10);
        this.f37487f.f37491a.j(j10.f33219e);
        j10.s();
        AbstractC3245w<?> abstractC3245w = j10.f37401u;
        j10.s();
        j10.f37401u.A(j10.u());
        j10.f37401u = null;
        C(j10, abstractC3245w);
    }

    public C3231h w() {
        return this.f37487f;
    }

    public abstract List<? extends AbstractC3245w<?>> x();

    public AbstractC3245w<?> y(int i10) {
        return x().get(i10);
    }

    public boolean z(int i10) {
        return false;
    }

    public void B(RuntimeException runtimeException) {
    }

    public void F(View view) {
    }

    public void G(View view) {
    }

    public void C(J j10, AbstractC3245w<?> abstractC3245w) {
    }
}
