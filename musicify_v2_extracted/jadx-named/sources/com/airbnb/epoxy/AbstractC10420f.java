package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.airbnb.epoxy.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10420f extends RecyclerView.AbstractC9405f<C10392J> {

    /* JADX INFO: renamed from: d */
    public int f38073d = 1;

    /* JADX INFO: renamed from: e */
    public final C10439o0 f38074e = new C10439o0();

    /* JADX INFO: renamed from: f */
    public final C10424h f38075f = new C10424h();

    /* JADX INFO: renamed from: g */
    public C10435m0 f38076g = new C10435m0();

    /* JADX INFO: renamed from: h */
    public final a f38077h;

    /* JADX INFO: renamed from: com.airbnb.epoxy.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends GridLayoutManager.AbstractC9388c {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
        /* JADX INFO: renamed from: f */
        public final int mo13363f(int i10) {
            AbstractC10420f abstractC10420f = AbstractC10420f.this;
            try {
                return abstractC10420f.mo14952y(i10).m14992z(abstractC10420f.f38073d, i10, abstractC10420f.mo8627d());
            } catch (IndexOutOfBoundsException e10) {
                abstractC10420f.mo14944B(e10);
                return 1;
            }
        }
    }

    public AbstractC10420f() {
        a aVar = new a();
        this.f38077h = aVar;
        m13539u(true);
        aVar.f33570c = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void mo10765m(C10392J c10392j, int i10, List<Object> list) {
        AbstractC10469w<?> abstractC10469wMo14952y = mo14952y(i10);
        boolean z10 = this instanceof C10451s;
        AbstractC10469w<?> abstractC10469w = null;
        if (z10) {
            long jMo194e = mo194e(i10);
            if (!list.isEmpty()) {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    C10436n c10436n = (C10436n) it.next();
                    AbstractC10469w<?> abstractC10469w2 = c10436n.f38092a;
                    if (abstractC10469w2 == null) {
                        AbstractC10469w<?> abstractC10469wM2125b = c10436n.f38093b.m2125b(jMo194e);
                        if (abstractC10469wM2125b != null) {
                            abstractC10469w = abstractC10469wM2125b;
                            break;
                        }
                    } else if (abstractC10469w2.f38181a == jMo194e) {
                        abstractC10469w = abstractC10469w2;
                        break;
                    }
                }
            }
        }
        c10392j.m14896t(abstractC10469wMo14952y, abstractC10469w, list, i10);
        if (list.isEmpty()) {
            C10435m0 c10435m0 = this.f38076g;
            c10435m0.getClass();
            c10392j.m14895s();
            if (c10392j.f37987u.mo14695y()) {
                C10435m0.b bVarM2125b = c10435m0.m2125b(c10392j.f33722e);
                View view = c10392j.f33718a;
                if (bVarM2125b != null) {
                    int id2 = view.getId();
                    if (view.getId() == -1) {
                        view.setId(R.id.view_model_state_saving_id);
                    }
                    view.restoreHierarchyState(bVarM2125b);
                    view.setId(id2);
                } else {
                    C10435m0.b bVar = c10392j.f37990x;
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
        this.f38075f.f38079a.m2129i(c10392j.f33722e, c10392j);
        if (z10) {
            ((C10451s) this).f38123k.onModelBound(c10392j, abstractC10469wMo14952y, i10, abstractC10469w);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: D */
    public void mo200q(C10392J c10392j) {
        c10392j.m14895s();
        c10392j.f37987u.mo2366u(c10392j.m14897u());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: E */
    public void mo13537r(C10392J c10392j) {
        c10392j.m14895s();
        c10392j.f37987u.mo10216v(c10392j.m14897u());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public int mo8627d() {
        return mo14951x().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        return mo14951x().get(i10).f38181a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        AbstractC10469w<?> abstractC10469wMo14952y = mo14952y(i10);
        this.f38074e.f38101a = abstractC10469wMo14952y;
        return C10439o0.m14963a(abstractC10469wMo14952y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        mo10765m((C10392J) abstractC9399D, i10, Collections.EMPTY_LIST);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        AbstractC10469w<?> c10399q;
        C10439o0 c10439o0 = this.f38074e;
        AbstractC10469w<?> abstractC10469w = c10439o0.f38101a;
        if (abstractC10469w == null || C10439o0.m14963a(abstractC10469w) != i10) {
            mo14944B(new IllegalStateException("Last model did not match expected view type"));
            for (AbstractC10469w<?> abstractC10469w2 : mo14951x()) {
                if (C10439o0.m14963a(abstractC10469w2) == i10) {
                    c10399q = abstractC10469w2;
                }
            }
            c10399q = new C10399Q();
            int i11 = c10399q.f38182b;
            if (i11 == 0) {
                i11 = R.layout.view_holder_empty_view;
            }
            if (i10 != i11) {
                throw new IllegalStateException(C1357c.m2282a(i10, "Could not find model for view type: "));
            }
        } else {
            c10399q = c10439o0.f38101a;
        }
        return new C10392J(viewGroup, c10399q.mo14692k(viewGroup), c10399q.mo14695y());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public void mo198o(RecyclerView recyclerView) {
        this.f38074e.f38101a = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: p */
    public final boolean mo199p(RecyclerView.AbstractC9399D abstractC9399D) {
        C10392J c10392j = (C10392J) abstractC9399D;
        c10392j.m14895s();
        c10392j.f37987u.mo14884s(c10392j.m14897u());
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: s */
    public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
        C10392J c10392j = (C10392J) abstractC9399D;
        this.f38076g.m14959m(c10392j);
        this.f38075f.f38079a.m2130j(c10392j.f33722e);
        c10392j.m14895s();
        AbstractC10469w<?> abstractC10469w = c10392j.f37987u;
        c10392j.m14895s();
        c10392j.f37987u.mo2337A(c10392j.m14897u());
        c10392j.f37987u = null;
        mo14945C(c10392j, abstractC10469w);
    }

    /* JADX INFO: renamed from: w */
    public C10424h mo14950w() {
        return this.f38075f;
    }

    /* JADX INFO: renamed from: x */
    public abstract List<? extends AbstractC10469w<?>> mo14951x();

    /* JADX INFO: renamed from: y */
    public AbstractC10469w<?> mo14952y(int i10) {
        return mo14951x().get(i10);
    }

    /* JADX INFO: renamed from: z */
    public boolean mo14953z(int i10) {
        return false;
    }

    /* JADX INFO: renamed from: B */
    public void mo14944B(RuntimeException runtimeException) {
    }

    /* JADX INFO: renamed from: F */
    public void mo14948F(View view) {
    }

    /* JADX INFO: renamed from: G */
    public void mo14949G(View view) {
    }

    /* JADX INFO: renamed from: C */
    public void mo14945C(C10392J c10392j, AbstractC10469w<?> abstractC10469w) {
    }
}
