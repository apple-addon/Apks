package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OffersEpoxyController$buildModels$1$1$1 f38009k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SpannableString f38010x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38011y;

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
        if (!viewDataBinding.j0(127, Boolean.valueOf(this.l))) {
            throw new IllegalStateException("The attribute enabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38010x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38011y)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof H0)) {
            K(viewDataBinding);
            return;
        }
        H0 h3 = (H0) abstractC3245w;
        boolean z10 = this.l;
        if (z10 != h3.l) {
            viewDataBinding.j0(127, Boolean.valueOf(z10));
        }
        SpannableString spannableString = this.f38010x;
        if (spannableString == null ? h3.f38010x != null : !spannableString.equals(h3.f38010x)) {
            viewDataBinding.j0(BR.title, this.f38010x);
        }
        String str = this.f38011y;
        String str2 = h3.f38011y;
        if (str != null) {
            if (str.equals(str2)) {
                return;
            }
        } else if (str2 == null) {
            return;
        }
        viewDataBinding.j0(108, this.f38011y);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        OffersEpoxyController$buildModels$1$1$1 offersEpoxyController$buildModels$1$1$1 = this.f38009k;
        if (offersEpoxyController$buildModels$1$1$1 != null) {
            offersEpoxyController$buildModels$1$1$1.onModelBound(this, aVar, i10);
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
        SpannableString spannableString;
        String str;
        if (obj != this) {
            if ((obj instanceof H0) && super.equals(obj)) {
                H0 h3 = (H0) obj;
                if ((this.f38009k == null) == (h3.f38009k == null) && this.l == h3.l && ((spannableString = this.f38010x) == null ? h3.f38010x == null : spannableString.equals(h3.f38010x)) && ((str = this.f38011y) == null ? h3.f38011y == null : str.equals(h3.f38011y))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38009k != null ? 1 : 0)) * 923521) + (this.l ? 1 : 0)) * 31;
        SpannableString spannableString = this.f38010x;
        int iHashCode2 = (iHashCode + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str = this.f38011y;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.offer_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "OfferItemBindingModel_{enabled=" + this.l + ", title=" + ((Object) this.f38010x) + ", description=" + this.f38011y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
