package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;
import p196J4.C2604N;

/* JADX INFO: renamed from: com.apple.android.music.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10560F0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38579H;

    /* JADX INFO: renamed from: L */
    public boolean f38580L;

    /* JADX INFO: renamed from: M */
    public Float f38581M;

    /* JADX INFO: renamed from: Q */
    public Float f38582Q;

    /* JADX INFO: renamed from: T */
    public Boolean f38583T;

    /* JADX INFO: renamed from: U */
    public Integer f38584U;

    /* JADX INFO: renamed from: V */
    public Integer f38585V;

    /* JADX INFO: renamed from: W */
    public ViewOnClickListenerC10448q0 f38586W;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10560F0, AbstractC10432l.a> f38587k;

    /* JADX INFO: renamed from: l */
    public C2604N f38588l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10427i0<C10560F0, AbstractC10432l.a> f38589x;

    /* JADX INFO: renamed from: y */
    public SpannableString f38590y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C10560F0, AbstractC10432l.a> interfaceC10427i0 = this.f38589x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38590y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38579H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(207, Boolean.valueOf(this.f38580L))) {
            throw new IllegalStateException("The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, this.f38581M)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.topPadding, this.f38582Q)) {
            throw new IllegalStateException("The attribute topPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38583T)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38584U)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(38, this.f38585V)) {
            throw new IllegalStateException("The attribute backgroundColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.onHeaderClickListener, this.f38586W)) {
            throw new IllegalStateException("The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10560F0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10560F0 c10560f0 = (C10560F0) abstractC10469w;
        SpannableString spannableString = this.f38590y;
        if (spannableString == null ? c10560f0.f38590y != null : !spannableString.equals(c10560f0.f38590y)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38590y);
        }
        String str = this.f38579H;
        if (str == null ? c10560f0.f38579H != null : !str.equals(c10560f0.f38579H)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38579H);
        }
        boolean z10 = this.f38580L;
        if (z10 != c10560f0.f38580L) {
            viewDataBinding.mo11688j0(207, Boolean.valueOf(z10));
        }
        Float f10 = this.f38581M;
        if (f10 == null ? c10560f0.f38581M != null : !f10.equals(c10560f0.f38581M)) {
            viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, this.f38581M);
        }
        Float f11 = this.f38582Q;
        if (f11 == null ? c10560f0.f38582Q != null : !f11.equals(c10560f0.f38582Q)) {
            viewDataBinding.mo11688j0(C13449BR.topPadding, this.f38582Q);
        }
        Boolean bool = this.f38583T;
        if (bool == null ? c10560f0.f38583T != null : !bool.equals(c10560f0.f38583T)) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38583T);
        }
        Integer num = this.f38584U;
        if (num == null ? c10560f0.f38584U != null : !num.equals(c10560f0.f38584U)) {
            viewDataBinding.mo11688j0(26, this.f38584U);
        }
        Integer num2 = this.f38585V;
        if (num2 == null ? c10560f0.f38585V != null : !num2.equals(c10560f0.f38585V)) {
            viewDataBinding.mo11688j0(38, this.f38585V);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f38586W;
        if ((viewOnClickListenerC10448q0 == null) != (c10560f0.f38586W == null)) {
            viewDataBinding.mo11688j0(C13449BR.onHeaderClickListener, viewOnClickListenerC10448q0);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        C2604N c2604n = this.f38588l;
        if (c2604n != null) {
            c2604n.mo220d(this, aVar);
        }
    }

    /* JADX INFO: renamed from: N */
    public final C10560F0 m15211N(boolean z10) {
        m14991t();
        this.f38580L = z10;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final C10560F0 m15212O(SpannableString spannableString) {
        m14991t();
        this.f38590y = spannableString;
        return this;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10560F0, AbstractC10432l.a> interfaceC10411b0 = this.f38587k;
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
        SpannableString spannableString;
        String str;
        Float f10;
        Float f11;
        Boolean bool;
        Integer num;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof C10560F0) && super.equals(obj)) {
                C10560F0 c10560f0 = (C10560F0) obj;
                if ((this.f38587k == null) == (c10560f0.f38587k == null)) {
                    if ((this.f38588l == null) == (c10560f0.f38588l == null)) {
                        if ((this.f38589x == null) == (c10560f0.f38589x == null) && ((spannableString = this.f38590y) == null ? c10560f0.f38590y == null : spannableString.equals(c10560f0.f38590y)) && ((str = this.f38579H) == null ? c10560f0.f38579H == null : str.equals(c10560f0.f38579H)) && this.f38580L == c10560f0.f38580L && ((f10 = this.f38581M) == null ? c10560f0.f38581M == null : f10.equals(c10560f0.f38581M)) && ((f11 = this.f38582Q) == null ? c10560f0.f38582Q == null : f11.equals(c10560f0.f38582Q)) && ((bool = this.f38583T) == null ? c10560f0.f38583T == null : bool.equals(c10560f0.f38583T)) && ((num = this.f38584U) == null ? c10560f0.f38584U == null : num.equals(c10560f0.f38584U)) && ((num2 = this.f38585V) == null ? c10560f0.f38585V == null : num2.equals(c10560f0.f38585V))) {
                            if ((this.f38586W == null) != (c10560f0.f38586W == null)) {
                            }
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38587k != null ? 1 : 0)) * 31) + (this.f38588l != null ? 1 : 0)) * 31) + (this.f38589x != null ? 1 : 0)) * 961;
        SpannableString spannableString = this.f38590y;
        int iHashCode2 = (iHashCode + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str = this.f38579H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f38580L ? 1 : 0)) * 31;
        Float f10 = this.f38581M;
        int iHashCode4 = (iHashCode3 + (f10 != null ? f10.hashCode() : 0)) * 31;
        Float f11 = this.f38582Q;
        int iHashCode5 = (iHashCode4 + (f11 != null ? f11.hashCode() : 0)) * 31;
        Boolean bool = this.f38583T;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.f38584U;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f38585V;
        return ((iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f38586W == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.new_row_linked_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "NewRowLinkedHeaderBindingModel_{title=" + ((Object) this.f38590y) + ", subtitle=" + this.f38579H + ", isBottomMarginBare=" + this.f38580L + ", horizontalMarginOverride=" + this.f38581M + ", topPadding=" + this.f38582Q + ", isDarkArtwork=" + this.f38583T + ", artworkBGColor=" + this.f38584U + ", backgroundColor=" + this.f38585V + ", onHeaderClickListener=" + this.f38586W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C10560F0, AbstractC10432l.a> interfaceC10427i0 = this.f38589x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
