package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13439o1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C13439o1, AbstractC10432l.a> f46929k;

    /* JADX INFO: renamed from: l */
    public BaseCollectionItemView f46930l;

    /* JADX INFO: renamed from: x */
    public String f46931x;

    /* JADX INFO: renamed from: y */
    public Boolean f46932y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(92, this.f46930l)) {
            throw new IllegalStateException("The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.upsellTitle, this.f46931x)) {
            throw new IllegalStateException("The attribute upsellTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f46932y)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C13439o1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C13439o1 c13439o1 = (C13439o1) abstractC10469w;
        BaseCollectionItemView baseCollectionItemView = this.f46930l;
        if (baseCollectionItemView == null ? c13439o1.f46930l != null : !baseCollectionItemView.equals(c13439o1.f46930l)) {
            viewDataBinding.mo11688j0(92, this.f46930l);
        }
        String str = this.f46931x;
        if (str == null ? c13439o1.f46931x != null : !str.equals(c13439o1.f46931x)) {
            viewDataBinding.mo11688j0(C13449BR.upsellTitle, this.f46931x);
        }
        Boolean bool = this.f46932y;
        Boolean bool2 = c13439o1.f46932y;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f46932y);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C13439o1, AbstractC10432l.a> interfaceC10411b0 = this.f46929k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
        }
        m14986B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: c */
    public final void mo2343c(int i10, Object obj) {
        m14986B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: d */
    public final void mo2344d(AbstractC10449r abstractC10449r) {
        abstractC10449r.addInternal(this);
        m14987e(abstractC10449r);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C13439o1) || !super.equals(obj)) {
            return false;
        }
        C13439o1 c13439o1 = (C13439o1) obj;
        if ((this.f46929k == null) != (c13439o1.f46929k == null)) {
            return false;
        }
        BaseCollectionItemView baseCollectionItemView = this.f46930l;
        if (baseCollectionItemView == null ? c13439o1.f46930l != null : !baseCollectionItemView.equals(c13439o1.f46930l)) {
            return false;
        }
        String str = this.f46931x;
        if (str == null ? c13439o1.f46931x != null : !str.equals(c13439o1.f46931x)) {
            return false;
        }
        Boolean bool = this.f46932y;
        return bool == null ? c13439o1.f46932y == null : bool.equals(c13439o1.f46932y);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f46929k != null ? 1 : 0)) * 923521;
        BaseCollectionItemView baseCollectionItemView = this.f46930l;
        int iHashCode2 = (iHashCode + (baseCollectionItemView != null ? baseCollectionItemView.hashCode() : 0)) * 31;
        String str = this.f46931x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.f46932y;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.subscription_upsell_button;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SubscriptionUpsellButtonBindingModel_{contentItem=" + this.f46930l + ", upsellTitle=" + this.f46931x + ", isDarkArtwork=" + this.f46932y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
