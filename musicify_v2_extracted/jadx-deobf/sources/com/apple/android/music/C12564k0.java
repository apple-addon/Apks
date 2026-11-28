package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10441p0;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12564k0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public boolean f44815H;

    /* JADX INFO: renamed from: L */
    public Float f44816L;

    /* JADX INFO: renamed from: M */
    public ViewOnClickListenerC10448q0 f44817M;

    /* JADX INFO: renamed from: Q */
    public C10441p0 f44818Q;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C12564k0, AbstractC10432l.a> f44819k;

    /* JADX INFO: renamed from: l */
    public LibrarySections f44820l;

    /* JADX INFO: renamed from: x */
    public boolean f44821x;

    /* JADX INFO: renamed from: y */
    public boolean f44822y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.section, this.f44820l)) {
            throw new IllegalStateException("The attribute section was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showBottomMargin, Boolean.valueOf(this.f44821x))) {
            throw new IllegalStateException("The attribute showBottomMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(219, Boolean.valueOf(this.f44822y))) {
            throw new IllegalStateException("The attribute isEditMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelected, Boolean.valueOf(this.f44815H))) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, this.f44816L)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(79, this.f44817M)) {
            throw new IllegalStateException("The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(78, this.f44818Q)) {
            throw new IllegalStateException("The attribute checkedChangeListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12564k0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12564k0 c12564k0 = (C12564k0) abstractC10469w;
        LibrarySections librarySections = this.f44820l;
        if (librarySections == null ? c12564k0.f44820l != null : !librarySections.equals(c12564k0.f44820l)) {
            viewDataBinding.mo11688j0(C13449BR.section, this.f44820l);
        }
        boolean z10 = this.f44821x;
        if (z10 != c12564k0.f44821x) {
            viewDataBinding.mo11688j0(C13449BR.showBottomMargin, Boolean.valueOf(z10));
        }
        boolean z11 = this.f44822y;
        if (z11 != c12564k0.f44822y) {
            viewDataBinding.mo11688j0(219, Boolean.valueOf(z11));
        }
        boolean z12 = this.f44815H;
        if (z12 != c12564k0.f44815H) {
            viewDataBinding.mo11688j0(C13449BR.isSelected, Boolean.valueOf(z12));
        }
        Float f10 = this.f44816L;
        if (f10 == null ? c12564k0.f44816L != null : !f10.equals(c12564k0.f44816L)) {
            viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, this.f44816L);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f44817M;
        if ((viewOnClickListenerC10448q0 == null) != (c12564k0.f44817M == null)) {
            viewDataBinding.mo11688j0(79, viewOnClickListenerC10448q0);
        }
        C10441p0 c10441p0 = this.f44818Q;
        if ((c10441p0 == null) != (c12564k0.f44818Q == null)) {
            viewDataBinding.mo11688j0(78, c10441p0);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C12564k0, AbstractC10432l.a> interfaceC10411b0 = this.f44819k;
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
        LibrarySections librarySections;
        Float f10;
        if (obj != this) {
            if ((obj instanceof C12564k0) && super.equals(obj)) {
                C12564k0 c12564k0 = (C12564k0) obj;
                if ((this.f44819k == null) == (c12564k0.f44819k == null) && ((librarySections = this.f44820l) == null ? c12564k0.f44820l == null : librarySections.equals(c12564k0.f44820l)) && this.f44821x == c12564k0.f44821x && this.f44822y == c12564k0.f44822y && this.f44815H == c12564k0.f44815H && ((f10 = this.f44816L) == null ? c12564k0.f44816L == null : f10.equals(c12564k0.f44816L))) {
                    if ((this.f44817M == null) == (c12564k0.f44817M == null)) {
                        if ((this.f44818Q == null) != (c12564k0.f44818Q == null)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f44819k != null ? 1 : 0)) * 923521;
        LibrarySections librarySections = this.f44820l;
        int iHashCode2 = (((((((iHashCode + (librarySections != null ? librarySections.hashCode() : 0)) * 31) + (this.f44821x ? 1 : 0)) * 31) + (this.f44822y ? 1 : 0)) * 31) + (this.f44815H ? 1 : 0)) * 31;
        Float f10 = this.f44816L;
        return ((((iHashCode2 + (f10 != null ? f10.hashCode() : 0)) * 31) + (this.f44817M != null ? 1 : 0)) * 31) + (this.f44818Q == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.large_link_list;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "LargeLinkListBindingModel_{section=" + this.f44820l + ", showBottomMargin=" + this.f44821x + ", isEditMode=" + this.f44822y + ", isSelected=" + this.f44815H + ", horizontalMarginOverride=" + this.f44816L + ", clickListener=" + this.f44817M + ", checkedChangeListener=" + this.f44818Q + "}" + super.toString();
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
