package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15343t1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Integer f51969H;

    /* JADX INFO: renamed from: L */
    public EnumC12444i0 f51970L;

    /* JADX INFO: renamed from: M */
    public String f51971M;

    /* JADX INFO: renamed from: Q */
    public String f51972Q;

    /* JADX INFO: renamed from: T */
    public String f51973T;

    /* JADX INFO: renamed from: U */
    public Integer f51974U;

    /* JADX INFO: renamed from: V */
    public float f51975V;

    /* JADX INFO: renamed from: W */
    public List<C8544u<String, String, String>> f51976W;

    /* JADX INFO: renamed from: X */
    public boolean f51977X;

    /* JADX INFO: renamed from: Y */
    public boolean f51978Y;

    /* JADX INFO: renamed from: Z */
    public Float f51979Z;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C15343t1, AbstractC10432l.a> f51980k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10427i0<C15343t1, AbstractC10432l.a> f51981l;

    /* JADX INFO: renamed from: x */
    public String f51982x;

    /* JADX INFO: renamed from: y */
    public String f51983y;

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
        InterfaceC10427i0<C15343t1, AbstractC10432l.a> interfaceC10427i0 = this.f51981l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f51982x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f51983y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f51969H)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f51970L)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f51971M)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f51972Q)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle2, this.f51973T)) {
            throw new IllegalStateException("The attribute subtitle2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f51974U)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f51975V))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f51976W)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f51977X))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f51978Y))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, this.f51979Z)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15343t1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15343t1 c15343t1 = (C15343t1) abstractC10469w;
        String str = this.f51982x;
        if (str == null ? c15343t1.f51982x != null : !str.equals(c15343t1.f51982x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f51982x);
        }
        String str2 = this.f51983y;
        if (str2 == null ? c15343t1.f51983y != null : !str2.equals(c15343t1.f51983y)) {
            viewDataBinding.mo11688j0(26, this.f51983y);
        }
        Integer num = this.f51969H;
        if (num == null ? c15343t1.f51969H != null : !num.equals(c15343t1.f51969H)) {
            viewDataBinding.mo11688j0(323, this.f51969H);
        }
        EnumC12444i0 enumC12444i0 = this.f51970L;
        if (enumC12444i0 == null ? c15343t1.f51970L != null : !enumC12444i0.equals(c15343t1.f51970L)) {
            viewDataBinding.mo11688j0(28, this.f51970L);
        }
        String str3 = this.f51971M;
        if (str3 == null ? c15343t1.f51971M != null : !str3.equals(c15343t1.f51971M)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f51971M);
        }
        String str4 = this.f51972Q;
        if (str4 == null ? c15343t1.f51972Q != null : !str4.equals(c15343t1.f51972Q)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f51972Q);
        }
        String str5 = this.f51973T;
        if (str5 == null ? c15343t1.f51973T != null : !str5.equals(c15343t1.f51973T)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle2, this.f51973T);
        }
        Integer num2 = this.f51974U;
        if (num2 == null ? c15343t1.f51974U != null : !num2.equals(c15343t1.f51974U)) {
            viewDataBinding.mo11688j0(131, this.f51974U);
        }
        if (Float.compare(c15343t1.f51975V, this.f51975V) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f51975V));
        }
        List<C8544u<String, String, String>> list = this.f51976W;
        if (list == null ? c15343t1.f51976W != null : !list.equals(c15343t1.f51976W)) {
            viewDataBinding.mo11688j0(41, this.f51976W);
        }
        boolean z10 = this.f51977X;
        if (z10 != c15343t1.f51977X) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f51978Y;
        if (z11 != c15343t1.f51978Y) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        Float f10 = this.f51979Z;
        Float f11 = c15343t1.f51979Z;
        if (f10 != null) {
            if (f10.equals(f11)) {
                return;
            }
        } else if (f11 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.horizontalMarginOverride, this.f51979Z);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C15343t1, AbstractC10432l.a> interfaceC10411b0 = this.f51980k;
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
        if (!(obj instanceof C15343t1) || !super.equals(obj)) {
            return false;
        }
        C15343t1 c15343t1 = (C15343t1) obj;
        if ((this.f51980k == null) != (c15343t1.f51980k == null)) {
            return false;
        }
        if ((this.f51981l == null) != (c15343t1.f51981l == null)) {
            return false;
        }
        String str = this.f51982x;
        if (str == null ? c15343t1.f51982x != null : !str.equals(c15343t1.f51982x)) {
            return false;
        }
        String str2 = this.f51983y;
        if (str2 == null ? c15343t1.f51983y != null : !str2.equals(c15343t1.f51983y)) {
            return false;
        }
        Integer num = this.f51969H;
        if (num == null ? c15343t1.f51969H != null : !num.equals(c15343t1.f51969H)) {
            return false;
        }
        EnumC12444i0 enumC12444i0 = this.f51970L;
        if (enumC12444i0 == null ? c15343t1.f51970L != null : !enumC12444i0.equals(c15343t1.f51970L)) {
            return false;
        }
        String str3 = this.f51971M;
        if (str3 == null ? c15343t1.f51971M != null : !str3.equals(c15343t1.f51971M)) {
            return false;
        }
        String str4 = this.f51972Q;
        if (str4 == null ? c15343t1.f51972Q != null : !str4.equals(c15343t1.f51972Q)) {
            return false;
        }
        String str5 = this.f51973T;
        if (str5 == null ? c15343t1.f51973T != null : !str5.equals(c15343t1.f51973T)) {
            return false;
        }
        Integer num2 = this.f51974U;
        if (num2 == null ? c15343t1.f51974U != null : !num2.equals(c15343t1.f51974U)) {
            return false;
        }
        if (Float.compare(c15343t1.f51975V, this.f51975V) != 0) {
            return false;
        }
        List<C8544u<String, String, String>> list = this.f51976W;
        if (list == null ? c15343t1.f51976W != null : !list.equals(c15343t1.f51976W)) {
            return false;
        }
        if (this.f51977X != c15343t1.f51977X || this.f51978Y != c15343t1.f51978Y) {
            return false;
        }
        Float f10 = this.f51979Z;
        return f10 == null ? c15343t1.f51979Z == null : f10.equals(c15343t1.f51979Z);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f51980k != null ? 1 : 0)) * 961) + (this.f51981l == null ? 0 : 1)) * 961;
        String str = this.f51982x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51983y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f51969H;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f51970L;
        int iHashCode5 = (iHashCode4 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f51971M;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51972Q;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f51973T;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f51974U;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f51975V;
        int iFloatToIntBits = (iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f51976W;
        int iHashCode10 = (((((iFloatToIntBits + (list != null ? list.hashCode() : 0)) * 31) + (this.f51977X ? 1 : 0)) * 31) + (this.f51978Y ? 1 : 0)) * 31;
        Float f11 = this.f51979Z;
        return iHashCode10 + (f11 != null ? f11.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_feature_b_catalog;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingFeatureBCatalogBindingModel_{imageUrl=" + this.f51982x + ", artworkBGColor=" + this.f51983y + ", placeholderId=" + this.f51969H + ", artworkShapeType=" + this.f51970L + ", title=" + this.f51971M + ", subtitle=" + this.f51972Q + ", subtitle2=" + this.f51973T + ", entityType=" + this.f51974U + ", imageAspectRatio=" + this.f51975V + ", badgeProfileAttributesList=" + this.f51976W + ", isExplicit=" + this.f51977X + ", isFavorite=" + this.f51978Y + ", horizontalMarginOverride=" + this.f51979Z + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C15343t1, AbstractC10432l.a> interfaceC10427i0 = this.f51981l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
