package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15603v1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f52893H;

    /* JADX INFO: renamed from: L */
    public Integer f52894L;

    /* JADX INFO: renamed from: M */
    public EnumC12444i0 f52895M;

    /* JADX INFO: renamed from: Q */
    public String f52896Q;

    /* JADX INFO: renamed from: T */
    public String f52897T;

    /* JADX INFO: renamed from: U */
    public String f52898U;

    /* JADX INFO: renamed from: V */
    public Integer f52899V;

    /* JADX INFO: renamed from: W */
    public float f52900W;

    /* JADX INFO: renamed from: X */
    public List<C8544u<String, String, String>> f52901X;

    /* JADX INFO: renamed from: Y */
    public boolean f52902Y;

    /* JADX INFO: renamed from: Z */
    public boolean f52903Z;

    /* JADX INFO: renamed from: a0 */
    public String f52904a0;

    /* JADX INFO: renamed from: b0 */
    public String f52905b0;

    /* JADX INFO: renamed from: c0 */
    public Boolean f52906c0;

    /* JADX INFO: renamed from: d0 */
    public Integer f52907d0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C15603v1, AbstractC10432l.a> f52908k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10423g0<C15603v1, AbstractC10432l.a> f52909l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10427i0<C15603v1, AbstractC10432l.a> f52910x;

    /* JADX INFO: renamed from: y */
    public String f52911y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C15603v1, AbstractC10432l.a> interfaceC10427i0 = this.f52910x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f52911y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f52893H)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f52894L)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f52895M)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f52896Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52897T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle2, this.f52898U)) {
            throw new IllegalStateException("The attribute subtitle2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f52899V)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f52900W))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f52901X)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f52902Y))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f52903Z))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.month, this.f52904a0)) {
            throw new IllegalStateException("The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(103, this.f52905b0)) {
            throw new IllegalStateException("The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f52906c0)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(84, this.f52907d0)) {
            throw new IllegalStateException("The attribute collectionArtworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15603v1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15603v1 c15603v1 = (C15603v1) abstractC10469w;
        String str = this.f52911y;
        if (str == null ? c15603v1.f52911y != null : !str.equals(c15603v1.f52911y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f52911y);
        }
        String str2 = this.f52893H;
        if (str2 == null ? c15603v1.f52893H != null : !str2.equals(c15603v1.f52893H)) {
            viewDataBinding.mo11688j0(26, this.f52893H);
        }
        Integer num = this.f52894L;
        if (num == null ? c15603v1.f52894L != null : !num.equals(c15603v1.f52894L)) {
            viewDataBinding.mo11688j0(323, this.f52894L);
        }
        EnumC12444i0 enumC12444i0 = this.f52895M;
        if (enumC12444i0 == null ? c15603v1.f52895M != null : !enumC12444i0.equals(c15603v1.f52895M)) {
            viewDataBinding.mo11688j0(28, this.f52895M);
        }
        String str3 = this.f52896Q;
        if (str3 == null ? c15603v1.f52896Q != null : !str3.equals(c15603v1.f52896Q)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f52896Q);
        }
        String str4 = this.f52897T;
        if (str4 == null ? c15603v1.f52897T != null : !str4.equals(c15603v1.f52897T)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52897T);
        }
        String str5 = this.f52898U;
        if (str5 == null ? c15603v1.f52898U != null : !str5.equals(c15603v1.f52898U)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle2, this.f52898U);
        }
        Integer num2 = this.f52899V;
        if (num2 == null ? c15603v1.f52899V != null : !num2.equals(c15603v1.f52899V)) {
            viewDataBinding.mo11688j0(131, this.f52899V);
        }
        if (Float.compare(c15603v1.f52900W, this.f52900W) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f52900W));
        }
        List<C8544u<String, String, String>> list = this.f52901X;
        if (list == null ? c15603v1.f52901X != null : !list.equals(c15603v1.f52901X)) {
            viewDataBinding.mo11688j0(41, this.f52901X);
        }
        boolean z10 = this.f52902Y;
        if (z10 != c15603v1.f52902Y) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f52903Z;
        if (z11 != c15603v1.f52903Z) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        String str6 = this.f52904a0;
        if (str6 == null ? c15603v1.f52904a0 != null : !str6.equals(c15603v1.f52904a0)) {
            viewDataBinding.mo11688j0(C13449BR.month, this.f52904a0);
        }
        String str7 = this.f52905b0;
        if (str7 == null ? c15603v1.f52905b0 != null : !str7.equals(c15603v1.f52905b0)) {
            viewDataBinding.mo11688j0(103, this.f52905b0);
        }
        Boolean bool = this.f52906c0;
        if (bool == null ? c15603v1.f52906c0 != null : !bool.equals(c15603v1.f52906c0)) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f52906c0);
        }
        Integer num3 = this.f52907d0;
        Integer num4 = c15603v1.f52907d0;
        if (num3 != null) {
            if (num3.equals(num4)) {
                return;
            }
        } else if (num4 == null) {
            return;
        }
        viewDataBinding.mo11688j0(84, this.f52907d0);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        InterfaceC10423g0<C15603v1, AbstractC10432l.a> interfaceC10423g0 = this.f52909l;
        if (interfaceC10423g0 != null) {
            interfaceC10423g0.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C15603v1, AbstractC10432l.a> interfaceC10411b0 = this.f52908k;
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
        if (!(obj instanceof C15603v1) || !super.equals(obj)) {
            return false;
        }
        C15603v1 c15603v1 = (C15603v1) obj;
        if ((this.f52908k == null) != (c15603v1.f52908k == null)) {
            return false;
        }
        if ((this.f52909l == null) != (c15603v1.f52909l == null)) {
            return false;
        }
        if ((this.f52910x == null) != (c15603v1.f52910x == null)) {
            return false;
        }
        String str = this.f52911y;
        if (str == null ? c15603v1.f52911y != null : !str.equals(c15603v1.f52911y)) {
            return false;
        }
        String str2 = this.f52893H;
        if (str2 == null ? c15603v1.f52893H != null : !str2.equals(c15603v1.f52893H)) {
            return false;
        }
        Integer num = this.f52894L;
        if (num == null ? c15603v1.f52894L != null : !num.equals(c15603v1.f52894L)) {
            return false;
        }
        EnumC12444i0 enumC12444i0 = this.f52895M;
        if (enumC12444i0 == null ? c15603v1.f52895M != null : !enumC12444i0.equals(c15603v1.f52895M)) {
            return false;
        }
        String str3 = this.f52896Q;
        if (str3 == null ? c15603v1.f52896Q != null : !str3.equals(c15603v1.f52896Q)) {
            return false;
        }
        String str4 = this.f52897T;
        if (str4 == null ? c15603v1.f52897T != null : !str4.equals(c15603v1.f52897T)) {
            return false;
        }
        String str5 = this.f52898U;
        if (str5 == null ? c15603v1.f52898U != null : !str5.equals(c15603v1.f52898U)) {
            return false;
        }
        Integer num2 = this.f52899V;
        if (num2 == null ? c15603v1.f52899V != null : !num2.equals(c15603v1.f52899V)) {
            return false;
        }
        if (Float.compare(c15603v1.f52900W, this.f52900W) != 0) {
            return false;
        }
        List<C8544u<String, String, String>> list = this.f52901X;
        if (list == null ? c15603v1.f52901X != null : !list.equals(c15603v1.f52901X)) {
            return false;
        }
        if (this.f52902Y != c15603v1.f52902Y || this.f52903Z != c15603v1.f52903Z) {
            return false;
        }
        String str6 = this.f52904a0;
        if (str6 == null ? c15603v1.f52904a0 != null : !str6.equals(c15603v1.f52904a0)) {
            return false;
        }
        String str7 = this.f52905b0;
        if (str7 == null ? c15603v1.f52905b0 != null : !str7.equals(c15603v1.f52905b0)) {
            return false;
        }
        Boolean bool = this.f52906c0;
        if (bool == null ? c15603v1.f52906c0 != null : !bool.equals(c15603v1.f52906c0)) {
            return false;
        }
        Integer num3 = this.f52907d0;
        return num3 == null ? c15603v1.f52907d0 == null : num3.equals(c15603v1.f52907d0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f52908k != null ? 1 : 0)) * 31) + (this.f52909l != null ? 1 : 0)) * 31) + (this.f52910x == null ? 0 : 1)) * 961;
        String str = this.f52911y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f52893H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f52894L;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f52895M;
        int iHashCode5 = (iHashCode4 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f52896Q;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f52897T;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f52898U;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f52899V;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f52900W;
        int iFloatToIntBits = (iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f52901X;
        int iHashCode10 = (((((iFloatToIntBits + (list != null ? list.hashCode() : 0)) * 31) + (this.f52902Y ? 1 : 0)) * 31) + (this.f52903Z ? 1 : 0)) * 31;
        String str6 = this.f52904a0;
        int iHashCode11 = (iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f52905b0;
        int iHashCode12 = (iHashCode11 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Boolean bool = this.f52906c0;
        int iHashCode13 = (iHashCode12 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num3 = this.f52907d0;
        return iHashCode13 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_a_catalog_only;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridACatalogOnlyBindingModel_{imageUrl=" + this.f52911y + ", artworkBGColor=" + this.f52893H + ", placeholderId=" + this.f52894L + ", artworkShapeType=" + this.f52895M + ", title=" + this.f52896Q + ", subtitle=" + this.f52897T + ", subtitle2=" + this.f52898U + ", entityType=" + this.f52899V + ", imageAspectRatio=" + this.f52900W + ", badgeProfileAttributesList=" + this.f52901X + ", isExplicit=" + this.f52902Y + ", isFavorite=" + this.f52903Z + ", month=" + this.f52904a0 + ", day=" + this.f52905b0 + ", isDarkArtwork=" + this.f52906c0 + ", collectionArtworkBGColor=" + this.f52907d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C15603v1, AbstractC10432l.a> interfaceC10427i0 = this.f52910x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
