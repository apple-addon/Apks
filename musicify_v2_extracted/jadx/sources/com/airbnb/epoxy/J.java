package com.airbnb.epoxy;

import H.C1151a;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends RecyclerView.D {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AbstractC3245w f37401u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List<Object> f37402v;
    public AbstractC3243u w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final m0.b f37403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewGroup f37404y;

    public J(ViewGroup viewGroup, View view, boolean z10) {
        super(view);
        this.f37404y = viewGroup;
        if (z10) {
            m0.b bVar = new m0.b();
            this.f37403x = bVar;
            int id2 = view.getId();
            if (view.getId() == -1) {
                view.setId(R.id.view_model_state_saving_id);
            }
            view.saveHierarchyState(bVar);
            view.setId(id2);
        }
    }

    public final void s() {
        if (this.f37401u == null) {
            throw new IllegalStateException("This holder is not currently bound.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(AbstractC3245w abstractC3245w, AbstractC3245w<?> abstractC3245w2, List<Object> list, int i10) {
        this.f37402v = list;
        if (this.w == null && (abstractC3245w instanceof D)) {
            AbstractC3243u abstractC3243uD = ((D) abstractC3245w).D(this.f37404y);
            this.w = abstractC3243uD;
            abstractC3243uD.a(this.f33215a);
        }
        this.f37404y = null;
        if (abstractC3245w instanceof N) {
            ((N) abstractC3245w).c(i10, u());
        }
        abstractC3245w.getClass();
        if (abstractC3245w2 != null) {
            abstractC3245w.h(abstractC3245w2, u());
        } else if (list.isEmpty()) {
            abstractC3245w.i(u());
        } else {
            abstractC3245w.j(list, u());
        }
        if (abstractC3245w instanceof N) {
            ((N) abstractC3245w).b(i10, u());
        }
        this.f37401u = abstractC3245w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.D
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EpoxyViewHolder{epoxyModel=");
        sb2.append(this.f37401u);
        sb2.append(", view=");
        sb2.append(this.f33215a);
        sb2.append(", super=");
        return C1151a.f(sb2, super.toString(), '}');
    }

    public final Object u() {
        AbstractC3243u abstractC3243u = this.w;
        return abstractC3243u != null ? abstractC3243u : this.f33215a;
    }

    public final void v(int i10) {
        s();
        this.f37401u.x(i10, u());
    }
}
