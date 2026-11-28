package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f51508H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Integer f51509L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public EnumC3607i0 f51510M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f51511Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f51512T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f51513U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f51514V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f51515W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f51516X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f51517Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f51518Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f51519a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f51520b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Boolean f51521c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Integer f51522d0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<v1, AbstractC3235l.a> f51523k;
    public com.airbnb.epoxy.g0<v1, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<v1, AbstractC3235l.a> f51524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f51525y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<v1, AbstractC3235l.a> i0Var = this.f51524x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f51525y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f51508H)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f51509L)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f51510M)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f51511Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f51512T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle2, this.f51513U)) {
            throw new IllegalStateException("The attribute subtitle2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f51514V)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51515W))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f51516X)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f51517Y))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f51518Z))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.month, this.f51519a0)) {
            throw new IllegalStateException("The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(103, this.f51520b0)) {
            throw new IllegalStateException("The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f51521c0)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(84, this.f51522d0)) {
            throw new IllegalStateException("The attribute collectionArtworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof v1)) {
            K(viewDataBinding);
            return;
        }
        v1 v1Var = (v1) abstractC3245w;
        String str = this.f51525y;
        if (str == null ? v1Var.f51525y != null : !str.equals(v1Var.f51525y)) {
            viewDataBinding.j0(BR.imageUrl, this.f51525y);
        }
        String str2 = this.f51508H;
        if (str2 == null ? v1Var.f51508H != null : !str2.equals(v1Var.f51508H)) {
            viewDataBinding.j0(26, this.f51508H);
        }
        Integer num = this.f51509L;
        if (num == null ? v1Var.f51509L != null : !num.equals(v1Var.f51509L)) {
            viewDataBinding.j0(323, this.f51509L);
        }
        EnumC3607i0 enumC3607i0 = this.f51510M;
        if (enumC3607i0 == null ? v1Var.f51510M != null : !enumC3607i0.equals(v1Var.f51510M)) {
            viewDataBinding.j0(28, this.f51510M);
        }
        String str3 = this.f51511Q;
        if (str3 == null ? v1Var.f51511Q != null : !str3.equals(v1Var.f51511Q)) {
            viewDataBinding.j0(BR.title, this.f51511Q);
        }
        String str4 = this.f51512T;
        if (str4 == null ? v1Var.f51512T != null : !str4.equals(v1Var.f51512T)) {
            viewDataBinding.j0(BR.subtitle, this.f51512T);
        }
        String str5 = this.f51513U;
        if (str5 == null ? v1Var.f51513U != null : !str5.equals(v1Var.f51513U)) {
            viewDataBinding.j0(BR.subtitle2, this.f51513U);
        }
        Integer num2 = this.f51514V;
        if (num2 == null ? v1Var.f51514V != null : !num2.equals(v1Var.f51514V)) {
            viewDataBinding.j0(131, this.f51514V);
        }
        if (Float.compare(v1Var.f51515W, this.f51515W) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51515W));
        }
        List<p020ai.u<String, String, String>> list = this.f51516X;
        if (list == null ? v1Var.f51516X != null : !list.equals(v1Var.f51516X)) {
            viewDataBinding.j0(41, this.f51516X);
        }
        boolean z10 = this.f51517Y;
        if (z10 != v1Var.f51517Y) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f51518Z;
        if (z11 != v1Var.f51518Z) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        String str6 = this.f51519a0;
        if (str6 == null ? v1Var.f51519a0 != null : !str6.equals(v1Var.f51519a0)) {
            viewDataBinding.j0(BR.month, this.f51519a0);
        }
        String str7 = this.f51520b0;
        if (str7 == null ? v1Var.f51520b0 != null : !str7.equals(v1Var.f51520b0)) {
            viewDataBinding.j0(103, this.f51520b0);
        }
        Boolean bool = this.f51521c0;
        if (bool == null ? v1Var.f51521c0 != null : !bool.equals(v1Var.f51521c0)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.f51521c0);
        }
        Integer num3 = this.f51522d0;
        Integer num4 = v1Var.f51522d0;
        if (num3 != null) {
            if (num3.equals(num4)) {
                return;
            }
        } else if (num4 == null) {
            return;
        }
        viewDataBinding.j0(84, this.f51522d0);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        com.airbnb.epoxy.g0<v1, AbstractC3235l.a> g0Var = this.l;
        if (g0Var != null) {
            g0Var.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<v1, AbstractC3235l.a> b0Var = this.f51523k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v1) || !super.equals(obj)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        if ((this.f51523k == null) != (v1Var.f51523k == null)) {
            return false;
        }
        if ((this.l == null) != (v1Var.l == null)) {
            return false;
        }
        if ((this.f51524x == null) != (v1Var.f51524x == null)) {
            return false;
        }
        String str = this.f51525y;
        if (str == null ? v1Var.f51525y != null : !str.equals(v1Var.f51525y)) {
            return false;
        }
        String str2 = this.f51508H;
        if (str2 == null ? v1Var.f51508H != null : !str2.equals(v1Var.f51508H)) {
            return false;
        }
        Integer num = this.f51509L;
        if (num == null ? v1Var.f51509L != null : !num.equals(v1Var.f51509L)) {
            return false;
        }
        EnumC3607i0 enumC3607i0 = this.f51510M;
        if (enumC3607i0 == null ? v1Var.f51510M != null : !enumC3607i0.equals(v1Var.f51510M)) {
            return false;
        }
        String str3 = this.f51511Q;
        if (str3 == null ? v1Var.f51511Q != null : !str3.equals(v1Var.f51511Q)) {
            return false;
        }
        String str4 = this.f51512T;
        if (str4 == null ? v1Var.f51512T != null : !str4.equals(v1Var.f51512T)) {
            return false;
        }
        String str5 = this.f51513U;
        if (str5 == null ? v1Var.f51513U != null : !str5.equals(v1Var.f51513U)) {
            return false;
        }
        Integer num2 = this.f51514V;
        if (num2 == null ? v1Var.f51514V != null : !num2.equals(v1Var.f51514V)) {
            return false;
        }
        if (Float.compare(v1Var.f51515W, this.f51515W) != 0) {
            return false;
        }
        List<p020ai.u<String, String, String>> list = this.f51516X;
        if (list == null ? v1Var.f51516X != null : !list.equals(v1Var.f51516X)) {
            return false;
        }
        if (this.f51517Y != v1Var.f51517Y || this.f51518Z != v1Var.f51518Z) {
            return false;
        }
        String str6 = this.f51519a0;
        if (str6 == null ? v1Var.f51519a0 != null : !str6.equals(v1Var.f51519a0)) {
            return false;
        }
        String str7 = this.f51520b0;
        if (str7 == null ? v1Var.f51520b0 != null : !str7.equals(v1Var.f51520b0)) {
            return false;
        }
        Boolean bool = this.f51521c0;
        if (bool == null ? v1Var.f51521c0 != null : !bool.equals(v1Var.f51521c0)) {
            return false;
        }
        Integer num3 = this.f51522d0;
        return num3 == null ? v1Var.f51522d0 == null : num3.equals(v1Var.f51522d0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f51523k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f51524x == null ? 0 : 1)) * 961;
        String str = this.f51525y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51508H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f51509L;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f51510M;
        int iHashCode5 = (iHashCode4 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f51511Q;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51512T;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f51513U;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f51514V;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f51515W;
        int iFloatToIntBits = (iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f51516X;
        int iHashCode10 = (((((iFloatToIntBits + (list != null ? list.hashCode() : 0)) * 31) + (this.f51517Y ? 1 : 0)) * 31) + (this.f51518Z ? 1 : 0)) * 31;
        String str6 = this.f51519a0;
        int iHashCode11 = (iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f51520b0;
        int iHashCode12 = (iHashCode11 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Boolean bool = this.f51521c0;
        int iHashCode13 = (iHashCode12 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num3 = this.f51522d0;
        return iHashCode13 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_a_catalog_only;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridACatalogOnlyBindingModel_{imageUrl=" + this.f51525y + ", artworkBGColor=" + this.f51508H + ", placeholderId=" + this.f51509L + ", artworkShapeType=" + this.f51510M + ", title=" + this.f51511Q + ", subtitle=" + this.f51512T + ", subtitle2=" + this.f51513U + ", entityType=" + this.f51514V + ", imageAspectRatio=" + this.f51515W + ", badgeProfileAttributesList=" + this.f51516X + ", isExplicit=" + this.f51517Y + ", isFavorite=" + this.f51518Z + ", month=" + this.f51519a0 + ", day=" + this.f51520b0 + ", isDarkArtwork=" + this.f51521c0 + ", collectionArtworkBGColor=" + this.f51522d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<v1, AbstractC3235l.a> i0Var = this.f51524x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
