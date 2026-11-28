package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.radio2.RadioEpoxyController;

/* JADX INFO: renamed from: com.apple.android.music.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12372e1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f44275H;

    /* JADX INFO: renamed from: L */
    public String f44276L;

    /* JADX INFO: renamed from: M */
    public String f44277M;

    /* JADX INFO: renamed from: Q */
    public String f44278Q;

    /* JADX INFO: renamed from: T */
    public String f44279T;

    /* JADX INFO: renamed from: U */
    public String f44280U;

    /* JADX INFO: renamed from: V */
    public String f44281V;

    /* JADX INFO: renamed from: W */
    public String f44282W;

    /* JADX INFO: renamed from: X */
    public String f44283X;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C12372e1, AbstractC10432l.a> f44284k;

    /* JADX INFO: renamed from: l */
    public RadioEpoxyController.C14184C f44285l;

    /* JADX INFO: renamed from: x */
    public RadioEpoxyController.C14183B f44286x;

    /* JADX INFO: renamed from: y */
    public String f44287y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        RadioEpoxyController.C14183B c14183b = this.f44286x;
        if (c14183b != null) {
            c14183b.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        RadioEpoxyController.C14184C c14184c = this.f44285l;
        if (c14184c != null) {
            c14184c.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(68, this.f44287y)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f44275H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f44276L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.heroImageUrl, this.f44277M)) {
            throw new IllegalStateException("The attribute heroImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.heroBGColor, this.f44278Q)) {
            throw new IllegalStateException("The attribute heroBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f44279T)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.heroOverlayTitle, this.f44280U)) {
            throw new IllegalStateException("The attribute heroOverlayTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.heroOverlayDesc, this.f44281V)) {
            throw new IllegalStateException("The attribute heroOverlayDesc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.thumbnailImageUrl, this.f44282W)) {
            throw new IllegalStateException("The attribute thumbnailImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.thumbnailBGColor, this.f44283X)) {
            throw new IllegalStateException("The attribute thumbnailBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12372e1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12372e1 c12372e1 = (C12372e1) abstractC10469w;
        String str = this.f44287y;
        if (str == null ? c12372e1.f44287y != null : !str.equals(c12372e1.f44287y)) {
            viewDataBinding.mo11688j0(68, this.f44287y);
        }
        String str2 = this.f44275H;
        if (str2 == null ? c12372e1.f44275H != null : !str2.equals(c12372e1.f44275H)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f44275H);
        }
        String str3 = this.f44276L;
        if (str3 == null ? c12372e1.f44276L != null : !str3.equals(c12372e1.f44276L)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f44276L);
        }
        String str4 = this.f44277M;
        if (str4 == null ? c12372e1.f44277M != null : !str4.equals(c12372e1.f44277M)) {
            viewDataBinding.mo11688j0(C13449BR.heroImageUrl, this.f44277M);
        }
        String str5 = this.f44278Q;
        if (str5 == null ? c12372e1.f44278Q != null : !str5.equals(c12372e1.f44278Q)) {
            viewDataBinding.mo11688j0(C13449BR.heroBGColor, this.f44278Q);
        }
        String str6 = this.f44279T;
        if (str6 == null ? c12372e1.f44279T != null : !str6.equals(c12372e1.f44279T)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f44279T);
        }
        String str7 = this.f44280U;
        if (str7 == null ? c12372e1.f44280U != null : !str7.equals(c12372e1.f44280U)) {
            viewDataBinding.mo11688j0(C13449BR.heroOverlayTitle, this.f44280U);
        }
        String str8 = this.f44281V;
        if (str8 == null ? c12372e1.f44281V != null : !str8.equals(c12372e1.f44281V)) {
            viewDataBinding.mo11688j0(C13449BR.heroOverlayDesc, this.f44281V);
        }
        String str9 = this.f44282W;
        if (str9 == null ? c12372e1.f44282W != null : !str9.equals(c12372e1.f44282W)) {
            viewDataBinding.mo11688j0(C13449BR.thumbnailImageUrl, this.f44282W);
        }
        String str10 = this.f44283X;
        String str11 = c12372e1.f44283X;
        if (str10 != null) {
            if (str10.equals(str11)) {
                return;
            }
        } else if (str11 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.thumbnailBGColor, this.f44283X);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C12372e1, AbstractC10432l.a> interfaceC10411b0 = this.f44284k;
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
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj != this) {
            if ((obj instanceof C12372e1) && super.equals(obj)) {
                C12372e1 c12372e1 = (C12372e1) obj;
                if ((this.f44284k == null) == (c12372e1.f44284k == null)) {
                    if ((this.f44285l == null) == (c12372e1.f44285l == null)) {
                        if ((this.f44286x == null) == (c12372e1.f44286x == null) && ((str = this.f44287y) == null ? c12372e1.f44287y == null : str.equals(c12372e1.f44287y)) && ((str2 = this.f44275H) == null ? c12372e1.f44275H == null : str2.equals(c12372e1.f44275H)) && ((str3 = this.f44276L) == null ? c12372e1.f44276L == null : str3.equals(c12372e1.f44276L)) && ((str4 = this.f44277M) == null ? c12372e1.f44277M == null : str4.equals(c12372e1.f44277M)) && ((str5 = this.f44278Q) == null ? c12372e1.f44278Q == null : str5.equals(c12372e1.f44278Q)) && ((str6 = this.f44279T) == null ? c12372e1.f44279T == null : str6.equals(c12372e1.f44279T)) && ((str7 = this.f44280U) == null ? c12372e1.f44280U == null : str7.equals(c12372e1.f44280U)) && ((str8 = this.f44281V) == null ? c12372e1.f44281V == null : str8.equals(c12372e1.f44281V)) && ((str9 = this.f44282W) == null ? c12372e1.f44282W == null : str9.equals(c12372e1.f44282W)) && ((str10 = this.f44283X) == null ? c12372e1.f44283X == null : str10.equals(c12372e1.f44283X))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f44284k != null ? 1 : 0)) * 961) + (this.f44285l != null ? 1 : 0)) * 31) + (this.f44286x == null ? 0 : 1)) * 31;
        String str = this.f44287y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44275H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44276L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f44277M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f44278Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f44279T;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f44280U;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f44281V;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f44282W;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.f44283X;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.showcase_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ShowcaseParamBasicTypesBindingModel_{caption=" + this.f44287y + ", title=" + this.f44275H + ", subtitle=" + this.f44276L + ", heroImageUrl=" + this.f44277M + ", heroBGColor=" + this.f44278Q + ", videoAssetUrl=" + this.f44279T + ", heroOverlayTitle=" + this.f44280U + ", heroOverlayDesc=" + this.f44281V + ", thumbnailImageUrl=" + this.f44282W + ", thumbnailBGColor=" + this.f44283X + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        RadioEpoxyController.C14183B c14183b = this.f44286x;
        if (c14183b != null) {
            c14183b.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        RadioEpoxyController.C14184C c14184c = this.f44285l;
        if (c14184c != null) {
            c14184c.mo218g(this, aVar, i10);
        }
    }
}
