package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;
import p006A6.C0085k;

/* JADX INFO: renamed from: com.apple.android.music.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12566l extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f44830H;

    /* JADX INFO: renamed from: L */
    public String f44831L;

    /* JADX INFO: renamed from: M */
    public String f44832M;

    /* JADX INFO: renamed from: Q */
    public float f44833Q;

    /* JADX INFO: renamed from: T */
    public Boolean f44834T;

    /* JADX INFO: renamed from: U */
    public ViewOnClickListenerC10448q0 f44835U;

    /* JADX INFO: renamed from: k */
    public C0085k f44836k;

    /* JADX INFO: renamed from: l */
    public String f44837l;

    /* JADX INFO: renamed from: x */
    public String f44838x;

    /* JADX INFO: renamed from: y */
    public String f44839y;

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
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        C0085k c0085k = this.f44836k;
        if (c0085k != null) {
            c0085k.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f44837l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f44838x)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hideEllipse, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute hideEllipse was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hometown, this.f44839y)) {
            throw new IllegalStateException("The attribute hometown was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isGroup, this.f44830H)) {
            throw new IllegalStateException("The attribute isGroup was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(47, this.f44831L)) {
            throw new IllegalStateException("The attribute bornDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.genre, this.f44832M)) {
            throw new IllegalStateException("The attribute genre was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.widthPercent, Float.valueOf(this.f44833Q))) {
            throw new IllegalStateException("The attribute widthPercent was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExpanded, this.f44834T)) {
            throw new IllegalStateException("The attribute isExpanded was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(134, this.f44835U)) {
            throw new IllegalStateException("The attribute expandCollapseListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12566l)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12566l c12566l = (C12566l) abstractC10469w;
        String str = this.f44837l;
        if (str == null ? c12566l.f44837l != null : !str.equals(c12566l.f44837l)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f44837l);
        }
        String str2 = this.f44838x;
        if (str2 == null ? c12566l.f44838x != null : !str2.equals(c12566l.f44838x)) {
            viewDataBinding.mo11688j0(108, this.f44838x);
        }
        String str3 = this.f44839y;
        if (str3 == null ? c12566l.f44839y != null : !str3.equals(c12566l.f44839y)) {
            viewDataBinding.mo11688j0(C13449BR.hometown, this.f44839y);
        }
        Boolean bool = this.f44830H;
        if (bool == null ? c12566l.f44830H != null : !bool.equals(c12566l.f44830H)) {
            viewDataBinding.mo11688j0(C13449BR.isGroup, this.f44830H);
        }
        String str4 = this.f44831L;
        if (str4 == null ? c12566l.f44831L != null : !str4.equals(c12566l.f44831L)) {
            viewDataBinding.mo11688j0(47, this.f44831L);
        }
        String str5 = this.f44832M;
        if (str5 == null ? c12566l.f44832M != null : !str5.equals(c12566l.f44832M)) {
            viewDataBinding.mo11688j0(C13449BR.genre, this.f44832M);
        }
        if (Float.compare(c12566l.f44833Q, this.f44833Q) != 0) {
            viewDataBinding.mo11688j0(C13449BR.widthPercent, Float.valueOf(this.f44833Q));
        }
        Boolean bool2 = this.f44834T;
        if (bool2 == null ? c12566l.f44834T != null : !bool2.equals(c12566l.f44834T)) {
            viewDataBinding.mo11688j0(C13449BR.isExpanded, this.f44834T);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f44835U;
        if ((viewOnClickListenerC10448q0 == null) != (c12566l.f44835U == null)) {
            viewDataBinding.mo11688j0(134, viewOnClickListenerC10448q0);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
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
        String str;
        String str2;
        String str3;
        Boolean bool;
        String str4;
        String str5;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof C12566l) && super.equals(obj)) {
                C12566l c12566l = (C12566l) obj;
                c12566l.getClass();
                if ((this.f44836k == null) == (c12566l.f44836k == null) && ((str = this.f44837l) == null ? c12566l.f44837l == null : str.equals(c12566l.f44837l)) && ((str2 = this.f44838x) == null ? c12566l.f44838x == null : str2.equals(c12566l.f44838x)) && ((str3 = this.f44839y) == null ? c12566l.f44839y == null : str3.equals(c12566l.f44839y)) && ((bool = this.f44830H) == null ? c12566l.f44830H == null : bool.equals(c12566l.f44830H)) && ((str4 = this.f44831L) == null ? c12566l.f44831L == null : str4.equals(c12566l.f44831L)) && ((str5 = this.f44832M) == null ? c12566l.f44832M == null : str5.equals(c12566l.f44832M)) && Float.compare(c12566l.f44833Q, this.f44833Q) == 0 && ((bool2 = this.f44834T) == null ? c12566l.f44834T == null : bool2.equals(c12566l.f44834T))) {
                    if ((this.f44835U == null) != (c12566l.f44835U == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 29791) + (this.f44836k != null ? 1 : 0)) * 961;
        String str = this.f44837l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44838x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.f44839y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f44830H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str4 = this.f44831L;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f44832M;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        float f10 = this.f44833Q;
        int iFloatToIntBits = (iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Boolean bool2 = this.f44834T;
        return ((iFloatToIntBits + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f44835U == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.about_paragraph_horizontal;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "AboutParagraphHorizontalBindingModel_{title=" + this.f44837l + ", description=" + this.f44838x + ", hideEllipse=false, hometown=" + this.f44839y + ", isGroup=" + this.f44830H + ", bornDate=" + this.f44831L + ", genre=" + this.f44832M + ", widthPercent=" + this.f44833Q + ", isExpanded=" + this.f44834T + ", expandCollapseListener=" + this.f44835U + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C0085k c0085k = this.f44836k;
        if (c0085k != null) {
            c0085k.mo218g(this, aVar, i10);
        }
    }
}
