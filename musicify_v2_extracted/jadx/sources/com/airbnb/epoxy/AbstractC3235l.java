package com.airbnb.epoxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3235l extends D<a> {

    /* JADX INFO: renamed from: com.airbnb.epoxy.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ViewDataBinding f37500a;

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View view) {
            this.f37500a = (ViewDataBinding) view.getTag();
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: C */
    public final void i(AbstractC3243u abstractC3243u) {
        a aVar = (a) abstractC3243u;
        K(aVar.f37500a);
        aVar.f37500a.n();
    }

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new a();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J */
    public void h(a aVar, AbstractC3245w<?> abstractC3245w) {
        L(abstractC3245w, aVar.f37500a);
        aVar.f37500a.n();
    }

    public abstract void K(ViewDataBinding viewDataBinding);

    public void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        K(viewDataBinding);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void A(a aVar) {
        aVar.f37500a.k0();
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void g(AbstractC3243u abstractC3243u, List list) {
        a aVar = (a) abstractC3243u;
        K(aVar.f37500a);
        aVar.f37500a.n();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void i(Object obj) {
        a aVar = (a) obj;
        K(aVar.f37500a);
        aVar.f37500a.n();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void j(List list, Object obj) {
        a aVar = (a) obj;
        K(aVar.f37500a);
        aVar.f37500a.n();
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final View k(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int iL = this.f37593b;
        if (iL == 0) {
            iL = l();
        }
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(layoutInflaterFrom, iL, viewGroup, false, androidx.databinding.g.f30585b);
        View view = viewDataBindingD.f30564d;
        view.setTag(viewDataBindingD);
        return view;
    }
}
