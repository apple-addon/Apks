package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10584O extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38750H;

    /* JADX INFO: renamed from: L */
    public String f38751L;

    /* JADX INFO: renamed from: M */
    public boolean f38752M;

    /* JADX INFO: renamed from: Q */
    public int f38753Q;

    /* JADX INFO: renamed from: k */
    public ListenNowEpoxyController.C13110o f38754k;

    /* JADX INFO: renamed from: l */
    public float f38755l;

    /* JADX INFO: renamed from: x */
    public Integer f38756x;

    /* JADX INFO: renamed from: y */
    public String f38757y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f38755l))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(188, null)) {
            throw new IllegalStateException("The attribute imageSrc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(189, this.f38756x)) {
            throw new IllegalStateException("The attribute imageTint was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38757y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38750H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(12, this.f38751L)) {
            throw new IllegalStateException("The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(8, null)) {
            throw new IllegalStateException("The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(383, Boolean.valueOf(this.f38752M))) {
            throw new IllegalStateException("The attribute showCloseButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.symbolImageRes, Integer.valueOf(this.f38753Q))) {
            throw new IllegalStateException("The attribute symbolImageRes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10584O)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10584O c10584o = (C10584O) abstractC10469w;
        if (Float.compare(c10584o.f38755l, this.f38755l) != 0) {
            viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f38755l));
        }
        Integer num = this.f38756x;
        if (num == null ? c10584o.f38756x != null : !num.equals(c10584o.f38756x)) {
            viewDataBinding.mo11688j0(189, this.f38756x);
        }
        String str = this.f38757y;
        if (str == null ? c10584o.f38757y != null : !str.equals(c10584o.f38757y)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38757y);
        }
        String str2 = this.f38750H;
        if (str2 == null ? c10584o.f38750H != null : !str2.equals(c10584o.f38750H)) {
            viewDataBinding.mo11688j0(108, this.f38750H);
        }
        String str3 = this.f38751L;
        if (str3 == null ? c10584o.f38751L != null : !str3.equals(c10584o.f38751L)) {
            viewDataBinding.mo11688j0(12, this.f38751L);
        }
        boolean z10 = this.f38752M;
        if (z10 != c10584o.f38752M) {
            viewDataBinding.mo11688j0(383, Boolean.valueOf(z10));
        }
        int i10 = this.f38753Q;
        if (i10 != c10584o.f38753Q) {
            viewDataBinding.mo11688j0(C13449BR.symbolImageRes, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13110o c13110o = this.f38754k;
        if (c13110o != null) {
            c13110o.onModelBound(this, aVar, i10);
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
        Integer num;
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if ((obj instanceof C10584O) && super.equals(obj)) {
                C10584O c10584o = (C10584O) obj;
                if ((this.f38754k == null) == (c10584o.f38754k == null) && Float.compare(c10584o.f38755l, this.f38755l) == 0 && ((num = this.f38756x) == null ? c10584o.f38756x == null : num.equals(c10584o.f38756x)) && ((str = this.f38757y) == null ? c10584o.f38757y == null : str.equals(c10584o.f38757y)) && ((str2 = this.f38750H) == null ? c10584o.f38750H == null : str2.equals(c10584o.f38750H)) && ((str3 = this.f38751L) == null ? c10584o.f38751L == null : str3.equals(c10584o.f38751L)) && this.f38752M == c10584o.f38752M && this.f38753Q == c10584o.f38753Q) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38754k != null ? 1 : 0)) * 923521;
        float f10 = this.f38755l;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 961;
        Integer num = this.f38756x;
        int iHashCode2 = (iFloatToIntBits + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f38757y;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38750H;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38751L;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 961) + (this.f38752M ? 1 : 0)) * 31) + this.f38753Q;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.concerts_tooltip_layout;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ConcertsTooltipLayoutBindingModel_{horizontalMargin=" + this.f38755l + ", imageSrc=null, imageTint=" + this.f38756x + ", title=" + this.f38757y + ", description=" + this.f38750H + ", actionText=" + this.f38751L + ", actionClickListener=null, showCloseButton=" + this.f38752M + ", symbolImageRes=" + this.f38753Q + "}" + super.toString();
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
