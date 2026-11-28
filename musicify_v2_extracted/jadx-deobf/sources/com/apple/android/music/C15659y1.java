package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15659y1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f53092H;

    /* JADX INFO: renamed from: L */
    public Integer f53093L;

    /* JADX INFO: renamed from: M */
    public EnumC12444i0 f53094M;

    /* JADX INFO: renamed from: Q */
    public String f53095Q;

    /* JADX INFO: renamed from: T */
    public String f53096T;

    /* JADX INFO: renamed from: U */
    public String f53097U;

    /* JADX INFO: renamed from: V */
    public Integer f53098V;

    /* JADX INFO: renamed from: W */
    public float f53099W;

    /* JADX INFO: renamed from: X */
    public boolean f53100X;

    /* JADX INFO: renamed from: Y */
    public boolean f53101Y;

    /* JADX INFO: renamed from: Z */
    public String f53102Z;

    /* JADX INFO: renamed from: a0 */
    public String f53103a0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C15659y1, AbstractC10432l.a> f53104k;

    /* JADX INFO: renamed from: l */
    public ListenNowEpoxyController.C13074O f53105l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10427i0<C15659y1, AbstractC10432l.a> f53106x;

    /* JADX INFO: renamed from: y */
    public String f53107y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C15659y1, AbstractC10432l.a> interfaceC10427i0 = this.f53106x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f53107y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f53092H)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f53093L)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f53094M)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f53095Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f53096T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f53097U)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f53098V)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f53099W))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f53100X))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f53101Y))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.month, this.f53102Z)) {
            throw new IllegalStateException("The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(103, this.f53103a0)) {
            throw new IllegalStateException("The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15659y1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15659y1 c15659y1 = (C15659y1) abstractC10469w;
        String str = this.f53107y;
        if (str == null ? c15659y1.f53107y != null : !str.equals(c15659y1.f53107y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f53107y);
        }
        String str2 = this.f53092H;
        if (str2 == null ? c15659y1.f53092H != null : !str2.equals(c15659y1.f53092H)) {
            viewDataBinding.mo11688j0(26, this.f53092H);
        }
        Integer num = this.f53093L;
        if (num == null ? c15659y1.f53093L != null : !num.equals(c15659y1.f53093L)) {
            viewDataBinding.mo11688j0(323, this.f53093L);
        }
        EnumC12444i0 enumC12444i0 = this.f53094M;
        if (enumC12444i0 == null ? c15659y1.f53094M != null : !enumC12444i0.equals(c15659y1.f53094M)) {
            viewDataBinding.mo11688j0(28, this.f53094M);
        }
        String str3 = this.f53095Q;
        if (str3 == null ? c15659y1.f53095Q != null : !str3.equals(c15659y1.f53095Q)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f53095Q);
        }
        String str4 = this.f53096T;
        if (str4 == null ? c15659y1.f53096T != null : !str4.equals(c15659y1.f53096T)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f53096T);
        }
        String str5 = this.f53097U;
        if (str5 == null ? c15659y1.f53097U != null : !str5.equals(c15659y1.f53097U)) {
            viewDataBinding.mo11688j0(108, this.f53097U);
        }
        Integer num2 = this.f53098V;
        if (num2 == null ? c15659y1.f53098V != null : !num2.equals(c15659y1.f53098V)) {
            viewDataBinding.mo11688j0(131, this.f53098V);
        }
        if (Float.compare(c15659y1.f53099W, this.f53099W) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f53099W));
        }
        boolean z10 = this.f53100X;
        if (z10 != c15659y1.f53100X) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f53101Y;
        if (z11 != c15659y1.f53101Y) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        String str6 = this.f53102Z;
        if (str6 == null ? c15659y1.f53102Z != null : !str6.equals(c15659y1.f53102Z)) {
            viewDataBinding.mo11688j0(C13449BR.month, this.f53102Z);
        }
        String str7 = this.f53103a0;
        String str8 = c15659y1.f53103a0;
        if (str7 != null) {
            if (str7.equals(str8)) {
                return;
            }
        } else if (str8 == null) {
            return;
        }
        viewDataBinding.mo11688j0(103, this.f53103a0);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        ListenNowEpoxyController.C13074O c13074o = this.f53105l;
        if (c13074o != null) {
            c13074o.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C15659y1, AbstractC10432l.a> interfaceC10411b0 = this.f53104k;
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
        Integer num;
        EnumC12444i0 enumC12444i0;
        String str3;
        String str4;
        String str5;
        Integer num2;
        String str6;
        String str7;
        if (obj != this) {
            if ((obj instanceof C15659y1) && super.equals(obj)) {
                C15659y1 c15659y1 = (C15659y1) obj;
                if ((this.f53104k == null) == (c15659y1.f53104k == null)) {
                    if ((this.f53105l == null) == (c15659y1.f53105l == null)) {
                        if ((this.f53106x == null) == (c15659y1.f53106x == null) && ((str = this.f53107y) == null ? c15659y1.f53107y == null : str.equals(c15659y1.f53107y)) && ((str2 = this.f53092H) == null ? c15659y1.f53092H == null : str2.equals(c15659y1.f53092H)) && ((num = this.f53093L) == null ? c15659y1.f53093L == null : num.equals(c15659y1.f53093L)) && ((enumC12444i0 = this.f53094M) == null ? c15659y1.f53094M == null : enumC12444i0.equals(c15659y1.f53094M)) && ((str3 = this.f53095Q) == null ? c15659y1.f53095Q == null : str3.equals(c15659y1.f53095Q)) && ((str4 = this.f53096T) == null ? c15659y1.f53096T == null : str4.equals(c15659y1.f53096T)) && ((str5 = this.f53097U) == null ? c15659y1.f53097U == null : str5.equals(c15659y1.f53097U)) && ((num2 = this.f53098V) == null ? c15659y1.f53098V == null : num2.equals(c15659y1.f53098V)) && Float.compare(c15659y1.f53099W, this.f53099W) == 0 && this.f53100X == c15659y1.f53100X && this.f53101Y == c15659y1.f53101Y && ((str6 = this.f53102Z) == null ? c15659y1.f53102Z == null : str6.equals(c15659y1.f53102Z)) && ((str7 = this.f53103a0) == null ? c15659y1.f53103a0 == null : str7.equals(c15659y1.f53103a0))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f53104k != null ? 1 : 0)) * 31) + (this.f53105l != null ? 1 : 0)) * 31) + (this.f53106x == null ? 0 : 1)) * 961;
        String str = this.f53107y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f53092H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f53093L;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f53094M;
        int iHashCode5 = (iHashCode4 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f53095Q;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f53096T;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f53097U;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f53098V;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f53099W;
        int iFloatToIntBits = (((((iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f53100X ? 1 : 0)) * 31) + (this.f53101Y ? 1 : 0)) * 31;
        String str6 = this.f53102Z;
        int iHashCode10 = (iFloatToIntBits + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f53103a0;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_b_standard;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridBStandardBindingModel_{imageUrl=" + this.f53107y + ", artworkBGColor=" + this.f53092H + ", placeholderId=" + this.f53093L + ", artworkShapeType=" + this.f53094M + ", title=" + this.f53095Q + ", subtitle=" + this.f53096T + ", description=" + this.f53097U + ", entityType=" + this.f53098V + ", imageAspectRatio=" + this.f53099W + ", isExplicit=" + this.f53100X + ", isFavorite=" + this.f53101Y + ", month=" + this.f53102Z + ", day=" + this.f53103a0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C15659y1, AbstractC10432l.a> interfaceC10427i0 = this.f53106x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
