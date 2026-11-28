package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10568I extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public int f38627H;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10568I, AbstractC10432l.a> f38628k;

    /* JADX INFO: renamed from: l */
    public String f38629l;

    /* JADX INFO: renamed from: x */
    public int f38630x;

    /* JADX INFO: renamed from: y */
    public int f38631y;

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
        if (!viewDataBinding.mo11688j0(92, null)) {
            throw new IllegalStateException("The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(95, null)) {
            throw new IllegalStateException("The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, 0)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38629l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.sidePadding, Integer.valueOf(this.f38630x))) {
            throw new IllegalStateException("The attribute sidePadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(52, Integer.valueOf(this.f38631y))) {
            throw new IllegalStateException("The attribute bottomPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.topPadding, Integer.valueOf(this.f38627H))) {
            throw new IllegalStateException("The attribute topPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10568I)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10568I c10568i = (C10568I) abstractC10469w;
        String str = this.f38629l;
        if (str == null ? c10568i.f38629l != null : !str.equals(c10568i.f38629l)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38629l);
        }
        int i10 = this.f38630x;
        if (i10 != c10568i.f38630x) {
            viewDataBinding.mo11688j0(C13449BR.sidePadding, Integer.valueOf(i10));
        }
        int i11 = this.f38631y;
        if (i11 != c10568i.f38631y) {
            viewDataBinding.mo11688j0(52, Integer.valueOf(i11));
        }
        int i12 = this.f38627H;
        if (i12 != c10568i.f38627H) {
            viewDataBinding.mo11688j0(C13449BR.topPadding, Integer.valueOf(i12));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10568I, AbstractC10432l.a> interfaceC10411b0 = this.f38628k;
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
        if (!(obj instanceof C10568I) || !super.equals(obj)) {
            return false;
        }
        C10568I c10568i = (C10568I) obj;
        if ((this.f38628k == null) != (c10568i.f38628k == null)) {
            return false;
        }
        String str = this.f38629l;
        if (str == null ? c10568i.f38629l == null : str.equals(c10568i.f38629l)) {
            return this.f38630x == c10568i.f38630x && this.f38631y == c10568i.f38631y && this.f38627H == c10568i.f38627H;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38628k != null ? 1 : 0)) * 1742810335;
        String str = this.f38629l;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f38630x) * 31) + this.f38631y) * 31) + this.f38627H;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.button_a_inverse;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ButtonAInverseBindingModel_{contentItem=null, controller=null, position=0, title=" + this.f38629l + ", sidePadding=" + this.f38630x + ", bottomPadding=" + this.f38631y + ", topPadding=" + this.f38627H + "}" + super.toString();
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
