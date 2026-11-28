package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3613k0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f43595H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Float f43596L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f43597M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.airbnb.epoxy.p0 f43598Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C3613k0, AbstractC3235l.a> f43599k;
    public LibrarySections l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f43600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f43601y;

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
        if (!viewDataBinding.j0(BR.section, this.l)) {
            throw new IllegalStateException("The attribute section was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showBottomMargin, Boolean.valueOf(this.f43600x))) {
            throw new IllegalStateException("The attribute showBottomMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(219, Boolean.valueOf(this.f43601y))) {
            throw new IllegalStateException("The attribute isEditMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelected, Boolean.valueOf(this.f43595H))) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.horizontalMarginOverride, this.f43596L)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(79, this.f43597M)) {
            throw new IllegalStateException("The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(78, this.f43598Q)) {
            throw new IllegalStateException("The attribute checkedChangeListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3613k0)) {
            K(viewDataBinding);
            return;
        }
        C3613k0 c3613k0 = (C3613k0) abstractC3245w;
        LibrarySections librarySections = this.l;
        if (librarySections == null ? c3613k0.l != null : !librarySections.equals(c3613k0.l)) {
            viewDataBinding.j0(BR.section, this.l);
        }
        boolean z10 = this.f43600x;
        if (z10 != c3613k0.f43600x) {
            viewDataBinding.j0(BR.showBottomMargin, Boolean.valueOf(z10));
        }
        boolean z11 = this.f43601y;
        if (z11 != c3613k0.f43601y) {
            viewDataBinding.j0(219, Boolean.valueOf(z11));
        }
        boolean z12 = this.f43595H;
        if (z12 != c3613k0.f43595H) {
            viewDataBinding.j0(BR.isSelected, Boolean.valueOf(z12));
        }
        Float f10 = this.f43596L;
        if (f10 == null ? c3613k0.f43596L != null : !f10.equals(c3613k0.f43596L)) {
            viewDataBinding.j0(BR.horizontalMarginOverride, this.f43596L);
        }
        com.airbnb.epoxy.q0 q0Var = this.f43597M;
        if ((q0Var == null) != (c3613k0.f43597M == null)) {
            viewDataBinding.j0(79, q0Var);
        }
        com.airbnb.epoxy.p0 p0Var = this.f43598Q;
        if ((p0Var == null) != (c3613k0.f43598Q == null)) {
            viewDataBinding.j0(78, p0Var);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C3613k0, AbstractC3235l.a> b0Var = this.f43599k;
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
        LibrarySections librarySections;
        Float f10;
        if (obj != this) {
            if ((obj instanceof C3613k0) && super.equals(obj)) {
                C3613k0 c3613k0 = (C3613k0) obj;
                if ((this.f43599k == null) == (c3613k0.f43599k == null) && ((librarySections = this.l) == null ? c3613k0.l == null : librarySections.equals(c3613k0.l)) && this.f43600x == c3613k0.f43600x && this.f43601y == c3613k0.f43601y && this.f43595H == c3613k0.f43595H && ((f10 = this.f43596L) == null ? c3613k0.f43596L == null : f10.equals(c3613k0.f43596L))) {
                    if ((this.f43597M == null) == (c3613k0.f43597M == null)) {
                        if ((this.f43598Q == null) != (c3613k0.f43598Q == null)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f43599k != null ? 1 : 0)) * 923521;
        LibrarySections librarySections = this.l;
        int iHashCode2 = (((((((iHashCode + (librarySections != null ? librarySections.hashCode() : 0)) * 31) + (this.f43600x ? 1 : 0)) * 31) + (this.f43601y ? 1 : 0)) * 31) + (this.f43595H ? 1 : 0)) * 31;
        Float f10 = this.f43596L;
        return ((((iHashCode2 + (f10 != null ? f10.hashCode() : 0)) * 31) + (this.f43597M != null ? 1 : 0)) * 31) + (this.f43598Q == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.large_link_list;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "LargeLinkListBindingModel_{section=" + this.l + ", showBottomMargin=" + this.f43600x + ", isEditMode=" + this.f43601y + ", isSelected=" + this.f43595H + ", horizontalMarginOverride=" + this.f43596L + ", clickListener=" + this.f43597M + ", checkedChangeListener=" + this.f43598Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
