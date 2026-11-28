package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.List;
import p150H.C1787a;

/* JADX INFO: renamed from: com.airbnb.epoxy.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10392J extends RecyclerView.AbstractC9399D {

    /* JADX INFO: renamed from: u */
    public AbstractC10469w f37987u;

    /* JADX INFO: renamed from: v */
    public List<Object> f37988v;

    /* JADX INFO: renamed from: w */
    public AbstractC10467u f37989w;

    /* JADX INFO: renamed from: x */
    public final C10435m0.b f37990x;

    /* JADX INFO: renamed from: y */
    public ViewGroup f37991y;

    public C10392J(ViewGroup viewGroup, View view, boolean z10) {
        super(view);
        this.f37991y = viewGroup;
        if (z10) {
            C10435m0.b bVar = new C10435m0.b();
            this.f37990x = bVar;
            int id2 = view.getId();
            if (view.getId() == -1) {
                view.setId(R.id.view_model_state_saving_id);
            }
            view.saveHierarchyState(bVar);
            view.setId(id2);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m14895s() {
        if (this.f37987u == null) {
            throw new IllegalStateException("This holder is not currently bound.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m14896t(AbstractC10469w abstractC10469w, AbstractC10469w<?> abstractC10469w2, List<Object> list, int i10) {
        this.f37988v = list;
        if (this.f37989w == null && (abstractC10469w instanceof AbstractC10382D)) {
            AbstractC10467u abstractC10467uMo2338D = ((AbstractC10382D) abstractC10469w).mo2338D(this.f37991y);
            this.f37989w = abstractC10467uMo2338D;
            abstractC10467uMo2338D.mo2335a(this.f33718a);
        }
        this.f37991y = null;
        if (abstractC10469w instanceof InterfaceC10396N) {
            ((InterfaceC10396N) abstractC10469w).mo2343c(i10, m14897u());
        }
        abstractC10469w.getClass();
        if (abstractC10469w2 != null) {
            abstractC10469w.mo14691h(abstractC10469w2, m14897u());
        } else if (list.isEmpty()) {
            abstractC10469w.mo2334i(m14897u());
        } else {
            abstractC10469w.mo2376j(list, m14897u());
        }
        if (abstractC10469w instanceof InterfaceC10396N) {
            ((InterfaceC10396N) abstractC10469w).mo2342b(i10, m14897u());
        }
        this.f37987u = abstractC10469w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9399D
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EpoxyViewHolder{epoxyModel=");
        sb2.append(this.f37987u);
        sb2.append(", view=");
        sb2.append(this.f33718a);
        sb2.append(", super=");
        return C1787a.m3020f(sb2, super.toString(), '}');
    }

    /* JADX INFO: renamed from: u */
    public final Object m14897u() {
        AbstractC10467u abstractC10467u = this.f37989w;
        return abstractC10467u != null ? abstractC10467u : this.f33718a;
    }

    /* JADX INFO: renamed from: v */
    public final void m14898v(int i10) {
        m14895s();
        this.f37987u.mo2348x(i10, m14897u());
    }
}
