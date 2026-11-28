package com.airbnb.epoxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10432l extends AbstractC10382D<a> {

    /* JADX INFO: renamed from: com.airbnb.epoxy.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public ViewDataBinding f38088a;

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View view) {
            this.f38088a = (ViewDataBinding) view.getTag();
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: C */
    public final void mo2334i(AbstractC10467u abstractC10467u) {
        a aVar = (a) abstractC10467u;
        mo14956K(aVar.f38088a);
        aVar.f38088a.m11694n();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new a();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J */
    public void mo14691h(a aVar, AbstractC10469w<?> abstractC10469w) {
        mo14957L(abstractC10469w, aVar.f38088a);
        aVar.f38088a.m11694n();
    }

    /* JADX INFO: renamed from: K */
    public abstract void mo14956K(ViewDataBinding viewDataBinding);

    /* JADX INFO: renamed from: L */
    public void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        mo14956K(viewDataBinding);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void mo2337A(a aVar) {
        aVar.f38088a.m11690k0();
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: g */
    public final void mo2375g(AbstractC10467u abstractC10467u, List list) {
        a aVar = (a) abstractC10467u;
        mo14956K(aVar.f38088a);
        aVar.f38088a.m11694n();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: i */
    public final void mo2334i(Object obj) {
        a aVar = (a) obj;
        mo14956K(aVar.f38088a);
        aVar.f38088a.m11694n();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: j */
    public final void mo2376j(List list, Object obj) {
        a aVar = (a) obj;
        mo14956K(aVar.f38088a);
        aVar.f38088a.m11694n();
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: k */
    public final View mo14692k(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int iMo2345l = this.f38182b;
        if (iMo2345l == 0) {
            iMo2345l = mo2345l();
        }
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflaterFrom, iMo2345l, viewGroup, false, C8878g.f31039b);
        View view = viewDataBindingM11715d.f31017d;
        view.setTag(viewDataBindingM11715d);
        return view;
    }
}
