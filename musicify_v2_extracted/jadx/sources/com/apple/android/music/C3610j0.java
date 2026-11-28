package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3610j0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C3610j0, AbstractC3235l.a> f43592k;
    public BaseCollectionItemView l;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(95, null)) {
            throw new IllegalStateException("The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(92, this.l)) {
            throw new IllegalStateException("The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3610j0)) {
            K(viewDataBinding);
            return;
        }
        BaseCollectionItemView baseCollectionItemView = this.l;
        BaseCollectionItemView baseCollectionItemView2 = ((C3610j0) abstractC3245w).l;
        if (baseCollectionItemView != null) {
            if (baseCollectionItemView.equals(baseCollectionItemView2)) {
                return;
            }
        } else if (baseCollectionItemView2 == null) {
            return;
        }
        viewDataBinding.j0(92, this.l);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C3610j0, AbstractC3235l.a> b0Var = this.f43592k;
        if (b0Var != null) {
            b0Var.onModelBound(this, aVar, i10);
        }
        B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int i10, Object obj) {
        B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void d(com.airbnb.epoxy.r rVar) {
        rVar.addInternal(this);
        e(rVar);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3610j0) || !super.equals(obj)) {
            return false;
        }
        C3610j0 c3610j0 = (C3610j0) obj;
        if ((this.f43592k == null) != (c3610j0.f43592k == null)) {
            return false;
        }
        BaseCollectionItemView baseCollectionItemView = this.l;
        return baseCollectionItemView == null ? c3610j0.l == null : baseCollectionItemView.equals(c3610j0.l);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f43592k != null ? 1 : 0)) * 28629151;
        BaseCollectionItemView baseCollectionItemView = this.l;
        return iHashCode + (baseCollectionItemView != null ? baseCollectionItemView.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.inapp_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "InappBannerBindingModel_{controller=null, contentItem=" + this.l + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
