package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<o1, AbstractC3235l.a> f45680k;
    public BaseCollectionItemView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f45681x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Boolean f45682y;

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
        if (!viewDataBinding.j0(92, this.l)) {
            throw new IllegalStateException("The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.upsellTitle, this.f45681x)) {
            throw new IllegalStateException("The attribute upsellTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f45682y)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof o1)) {
            K(viewDataBinding);
            return;
        }
        o1 o1Var = (o1) abstractC3245w;
        BaseCollectionItemView baseCollectionItemView = this.l;
        if (baseCollectionItemView == null ? o1Var.l != null : !baseCollectionItemView.equals(o1Var.l)) {
            viewDataBinding.j0(92, this.l);
        }
        String str = this.f45681x;
        if (str == null ? o1Var.f45681x != null : !str.equals(o1Var.f45681x)) {
            viewDataBinding.j0(BR.upsellTitle, this.f45681x);
        }
        Boolean bool = this.f45682y;
        Boolean bool2 = o1Var.f45682y;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.j0(BR.isDarkArtwork, this.f45682y);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<o1, AbstractC3235l.a> b0Var = this.f45680k;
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
        if (!(obj instanceof o1) || !super.equals(obj)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        if ((this.f45680k == null) != (o1Var.f45680k == null)) {
            return false;
        }
        BaseCollectionItemView baseCollectionItemView = this.l;
        if (baseCollectionItemView == null ? o1Var.l != null : !baseCollectionItemView.equals(o1Var.l)) {
            return false;
        }
        String str = this.f45681x;
        if (str == null ? o1Var.f45681x != null : !str.equals(o1Var.f45681x)) {
            return false;
        }
        Boolean bool = this.f45682y;
        return bool == null ? o1Var.f45682y == null : bool.equals(o1Var.f45682y);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f45680k != null ? 1 : 0)) * 923521;
        BaseCollectionItemView baseCollectionItemView = this.l;
        int iHashCode2 = (iHashCode + (baseCollectionItemView != null ? baseCollectionItemView.hashCode() : 0)) * 31;
        String str = this.f45681x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.f45682y;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.subscription_upsell_button;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SubscriptionUpsellButtonBindingModel_{contentItem=" + this.l + ", upsellTitle=" + this.f45681x + ", isDarkArtwork=" + this.f45682y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
