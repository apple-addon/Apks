package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;
import p733ka.C19874b;

/* JADX INFO: renamed from: com.apple.android.music.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10563G0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public ViewOnClickListenerC10448q0 f38602H;

    /* JADX INFO: renamed from: L */
    public String f38603L;

    /* JADX INFO: renamed from: M */
    public int f38604M;

    /* JADX INFO: renamed from: k */
    public C19874b f38605k;

    /* JADX INFO: renamed from: l */
    public SpannableString f38606l;

    /* JADX INFO: renamed from: x */
    public String f38607x;

    /* JADX INFO: renamed from: y */
    public boolean f38608y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38606l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38607x)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(207, Boolean.valueOf(this.f38608y))) {
            throw new IllegalStateException("The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, null)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.onHeaderClickListener, this.f38602H)) {
            throw new IllegalStateException("The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(101, this.f38603L)) {
            throw new IllegalStateException("The attribute currentLocationCity was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(60, Integer.valueOf(this.f38604M))) {
            throw new IllegalStateException("The attribute buttonHeaderGraphicResId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10563G0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10563G0 c10563g0 = (C10563G0) abstractC10469w;
        SpannableString spannableString = this.f38606l;
        if (spannableString == null ? c10563g0.f38606l != null : !spannableString.equals(c10563g0.f38606l)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38606l);
        }
        String str = this.f38607x;
        if (str == null ? c10563g0.f38607x != null : !str.equals(c10563g0.f38607x)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38607x);
        }
        boolean z10 = this.f38608y;
        if (z10 != c10563g0.f38608y) {
            viewDataBinding.mo11688j0(207, Boolean.valueOf(z10));
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f38602H;
        if ((viewOnClickListenerC10448q0 == null) != (c10563g0.f38602H == null)) {
            viewDataBinding.mo11688j0(C13449BR.onHeaderClickListener, viewOnClickListenerC10448q0);
        }
        String str2 = this.f38603L;
        if (str2 == null ? c10563g0.f38603L != null : !str2.equals(c10563g0.f38603L)) {
            viewDataBinding.mo11688j0(101, this.f38603L);
        }
        int i10 = this.f38604M;
        if (i10 != c10563g0.f38604M) {
            viewDataBinding.mo11688j0(60, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C19874b c19874b = this.f38605k;
        if (c19874b != null) {
            c19874b.onModelBound(this, aVar, i10);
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
        String str2;
        if (obj != this) {
            if ((obj instanceof C10563G0) && super.equals(obj)) {
                C10563G0 c10563g0 = (C10563G0) obj;
                if ((this.f38605k == null) == (c10563g0.f38605k == null) && ((spannableString = this.f38606l) == null ? c10563g0.f38606l == null : spannableString.equals(c10563g0.f38606l)) && ((str = this.f38607x) == null ? c10563g0.f38607x == null : str.equals(c10563g0.f38607x)) && this.f38608y == c10563g0.f38608y) {
                    if ((this.f38602H == null) == (c10563g0.f38602H == null) && ((str2 = this.f38603L) == null ? c10563g0.f38603L == null : str2.equals(c10563g0.f38603L)) && this.f38604M == c10563g0.f38604M) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38605k != null ? 1 : 0)) * 923521;
        SpannableString spannableString = this.f38606l;
        int iHashCode2 = (iHashCode + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str = this.f38607x;
        int iHashCode3 = (((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f38608y ? 1 : 0)) * 961) + (this.f38602H == null ? 0 : 1)) * 31;
        String str2 = this.f38603L;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f38604M;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.new_row_linked_header_concert;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "NewRowLinkedHeaderConcertBindingModel_{title=" + ((Object) this.f38606l) + ", subtitle=" + this.f38607x + ", isBottomMarginBare=" + this.f38608y + ", horizontalMarginOverride=null, onHeaderClickListener=" + this.f38602H + ", currentLocationCity=" + this.f38603L + ", buttonHeaderGraphicResId=" + this.f38604M + "}" + super.toString();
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
