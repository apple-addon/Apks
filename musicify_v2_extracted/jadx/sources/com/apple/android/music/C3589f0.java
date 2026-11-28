package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library2.C3652j;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3589f0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a>, InterfaceC3586e0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3652j f43095k;
    public CommonHeaderCollectionItem l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f43096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f43097y;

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
        if (!viewDataBinding.j0(17, this.f43096x)) {
            throw new IllegalStateException("The attribute alternateTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(16, this.f43097y)) {
            throw new IllegalStateException("The attribute alternateSubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showMoreOptionsButton, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute showMoreOptionsButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3589f0)) {
            K(viewDataBinding);
            return;
        }
        C3589f0 c3589f0 = (C3589f0) abstractC3245w;
        CommonHeaderCollectionItem commonHeaderCollectionItem = this.l;
        if ((commonHeaderCollectionItem == null) != (c3589f0.l == null)) {
            viewDataBinding.j0(92, commonHeaderCollectionItem);
        }
        String str = this.f43096x;
        if (str == null ? c3589f0.f43096x != null : !str.equals(c3589f0.f43096x)) {
            viewDataBinding.j0(17, this.f43096x);
        }
        String str2 = this.f43097y;
        String str3 = c3589f0.f43097y;
        if (str2 != null) {
            if (str2.equals(str3)) {
                return;
            }
        } else if (str3 == null) {
            return;
        }
        viewDataBinding.j0(16, this.f43097y);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C3652j c3652j = this.f43095k;
        if (c3652j != null) {
            c3652j.onModelBound(this, aVar, i10);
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
        String str;
        String str2;
        if (obj != this) {
            if ((obj instanceof C3589f0) && super.equals(obj)) {
                C3589f0 c3589f0 = (C3589f0) obj;
                if ((this.f43095k == null) == (c3589f0.f43095k == null)) {
                    if ((this.l == null) == (c3589f0.l == null) && ((str = this.f43096x) == null ? c3589f0.f43096x == null : str.equals(c3589f0.f43096x)) && ((str2 = this.f43097y) == null ? c3589f0.f43097y == null : str2.equals(c3589f0.f43097y))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f43095k != null ? 1 : 0)) * 923521) + (this.l == null ? 0 : 1)) * 31;
        String str = this.f43096x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43097y;
        return (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.header_page_c_a;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "HeaderPageCABindingModel_{contentItem=" + this.l + ", alternateTitle=" + this.f43096x + ", alternateSubtitle=" + this.f43097y + ", showMoreOptionsButton=false}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
