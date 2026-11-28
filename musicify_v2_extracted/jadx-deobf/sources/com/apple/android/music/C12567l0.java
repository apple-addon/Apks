package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12567l0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f44840H;

    /* JADX INFO: renamed from: L */
    public boolean f44841L;

    /* JADX INFO: renamed from: M */
    public String f44842M;

    /* JADX INFO: renamed from: Q */
    public Integer f44843Q;

    /* JADX INFO: renamed from: T */
    public EnumC12444i0 f44844T;

    /* JADX INFO: renamed from: U */
    public String f44845U;

    /* JADX INFO: renamed from: V */
    public Integer f44846V;

    /* JADX INFO: renamed from: W */
    public String f44847W;

    /* JADX INFO: renamed from: X */
    public String f44848X;

    /* JADX INFO: renamed from: Y */
    public Integer f44849Y;

    /* JADX INFO: renamed from: Z */
    public String f44850Z;

    /* JADX INFO: renamed from: a0 */
    public Integer f44851a0;

    /* JADX INFO: renamed from: b0 */
    public Integer f44852b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f44853c0;

    /* JADX INFO: renamed from: d0 */
    public List<C8544u<String, String, String>> f44854d0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C12567l0, AbstractC10432l.a> f44855k;

    /* JADX INFO: renamed from: l */
    public RadioEpoxyController.C14210g f44856l;

    /* JADX INFO: renamed from: x */
    public int f44857x;

    /* JADX INFO: renamed from: y */
    public MutableLiveData f44858y;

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
        RadioEpoxyController.C14210g c14210g = this.f44856l;
        if (c14210g != null) {
            c14210g.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(336, Integer.valueOf(this.f44857x))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f44858y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(80, this.f44840H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(this.f44841L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f44842M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f44843Q)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f44844T)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, this.f44845U)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(71, this.f44846V)) {
            throw new IllegalStateException("The attribute captionVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f44847W)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f44848X)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitleVisibility, this.f44849Y)) {
            throw new IllegalStateException("The attribute subtitleVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(391, this.f44850Z)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showProviderVisibility, this.f44851a0)) {
            throw new IllegalStateException("The attribute showProviderVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f44852b0)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f44853c0))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f44854d0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12567l0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12567l0 c12567l0 = (C12567l0) abstractC10469w;
        int i10 = this.f44857x;
        if (i10 != c12567l0.f44857x) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(i10));
        }
        MutableLiveData mutableLiveData = this.f44858y;
        if (mutableLiveData == null ? c12567l0.f44858y != null : !mutableLiveData.equals(c12567l0.f44858y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f44858y);
        }
        String str = this.f44840H;
        if (str == null ? c12567l0.f44840H != null : !str.equals(c12567l0.f44840H)) {
            viewDataBinding.mo11688j0(80, this.f44840H);
        }
        boolean z10 = this.f44841L;
        if (z10 != c12567l0.f44841L) {
            viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str2 = this.f44842M;
        if (str2 == null ? c12567l0.f44842M != null : !str2.equals(c12567l0.f44842M)) {
            viewDataBinding.mo11688j0(26, this.f44842M);
        }
        Integer num = this.f44843Q;
        if (num == null ? c12567l0.f44843Q != null : !num.equals(c12567l0.f44843Q)) {
            viewDataBinding.mo11688j0(323, this.f44843Q);
        }
        EnumC12444i0 enumC12444i0 = this.f44844T;
        if (enumC12444i0 == null ? c12567l0.f44844T != null : !enumC12444i0.equals(c12567l0.f44844T)) {
            viewDataBinding.mo11688j0(28, this.f44844T);
        }
        String str3 = this.f44845U;
        if (str3 == null ? c12567l0.f44845U != null : !str3.equals(c12567l0.f44845U)) {
            viewDataBinding.mo11688j0(68, this.f44845U);
        }
        Integer num2 = this.f44846V;
        if (num2 == null ? c12567l0.f44846V != null : !num2.equals(c12567l0.f44846V)) {
            viewDataBinding.mo11688j0(71, this.f44846V);
        }
        String str4 = this.f44847W;
        if (str4 == null ? c12567l0.f44847W != null : !str4.equals(c12567l0.f44847W)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f44847W);
        }
        String str5 = this.f44848X;
        if (str5 == null ? c12567l0.f44848X != null : !str5.equals(c12567l0.f44848X)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f44848X);
        }
        Integer num3 = this.f44849Y;
        if (num3 == null ? c12567l0.f44849Y != null : !num3.equals(c12567l0.f44849Y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitleVisibility, this.f44849Y);
        }
        String str6 = this.f44850Z;
        if (str6 == null ? c12567l0.f44850Z != null : !str6.equals(c12567l0.f44850Z)) {
            viewDataBinding.mo11688j0(391, this.f44850Z);
        }
        Integer num4 = this.f44851a0;
        if (num4 == null ? c12567l0.f44851a0 != null : !num4.equals(c12567l0.f44851a0)) {
            viewDataBinding.mo11688j0(C13449BR.showProviderVisibility, this.f44851a0);
        }
        Integer num5 = this.f44852b0;
        if (num5 == null ? c12567l0.f44852b0 != null : !num5.equals(c12567l0.f44852b0)) {
            viewDataBinding.mo11688j0(131, this.f44852b0);
        }
        boolean z11 = this.f44853c0;
        if (z11 != c12567l0.f44853c0) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z11));
        }
        List<C8544u<String, String, String>> list = this.f44854d0;
        List<C8544u<String, String, String>> list2 = c12567l0.f44854d0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(41, this.f44854d0);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C12567l0, AbstractC10432l.a> interfaceC10411b0 = this.f44855k;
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
        MutableLiveData mutableLiveData;
        String str;
        String str2;
        Integer num;
        EnumC12444i0 enumC12444i0;
        String str3;
        Integer num2;
        String str4;
        String str5;
        Integer num3;
        String str6;
        Integer num4;
        Integer num5;
        List<C8544u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C12567l0) && super.equals(obj)) {
                C12567l0 c12567l0 = (C12567l0) obj;
                if ((this.f44855k == null) == (c12567l0.f44855k == null)) {
                    if ((this.f44856l == null) == (c12567l0.f44856l == null) && this.f44857x == c12567l0.f44857x && ((mutableLiveData = this.f44858y) == null ? c12567l0.f44858y == null : mutableLiveData.equals(c12567l0.f44858y)) && ((str = this.f44840H) == null ? c12567l0.f44840H == null : str.equals(c12567l0.f44840H)) && this.f44841L == c12567l0.f44841L && ((str2 = this.f44842M) == null ? c12567l0.f44842M == null : str2.equals(c12567l0.f44842M)) && ((num = this.f44843Q) == null ? c12567l0.f44843Q == null : num.equals(c12567l0.f44843Q)) && ((enumC12444i0 = this.f44844T) == null ? c12567l0.f44844T == null : enumC12444i0.equals(c12567l0.f44844T)) && ((str3 = this.f44845U) == null ? c12567l0.f44845U == null : str3.equals(c12567l0.f44845U)) && ((num2 = this.f44846V) == null ? c12567l0.f44846V == null : num2.equals(c12567l0.f44846V)) && ((str4 = this.f44847W) == null ? c12567l0.f44847W == null : str4.equals(c12567l0.f44847W)) && ((str5 = this.f44848X) == null ? c12567l0.f44848X == null : str5.equals(c12567l0.f44848X)) && ((num3 = this.f44849Y) == null ? c12567l0.f44849Y == null : num3.equals(c12567l0.f44849Y)) && ((str6 = this.f44850Z) == null ? c12567l0.f44850Z == null : str6.equals(c12567l0.f44850Z)) && ((num4 = this.f44851a0) == null ? c12567l0.f44851a0 == null : num4.equals(c12567l0.f44851a0)) && ((num5 = this.f44852b0) == null ? c12567l0.f44852b0 == null : num5.equals(c12567l0.f44852b0)) && this.f44853c0 == c12567l0.f44853c0 && ((list = this.f44854d0) == null ? c12567l0.f44854d0 == null : list.equals(c12567l0.f44854d0))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f44855k != null ? 1 : 0)) * 961) + (this.f44856l == null ? 0 : 1)) * 961) + this.f44857x) * 31;
        MutableLiveData mutableLiveData = this.f44858y;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f44840H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f44841L ? 1 : 0)) * 31;
        String str2 = this.f44842M;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f44843Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f44844T;
        int iHashCode6 = (iHashCode5 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f44845U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f44846V;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str4 = this.f44847W;
        int iHashCode9 = (iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f44848X;
        int iHashCode10 = (iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num3 = this.f44849Y;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str6 = this.f44850Z;
        int iHashCode12 = (iHashCode11 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Integer num4 = this.f44851a0;
        int iHashCode13 = (iHashCode12 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.f44852b0;
        int iHashCode14 = (((iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 31) + (this.f44853c0 ? 1 : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f44854d0;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.large_list_d2_station_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "LargeListD2StationParamBasicTypesBindingModel_{position=" + this.f44857x + ", imageUrls=" + this.f44858y + ", cloudLibraryId=" + this.f44840H + ", isCloudIdUniversal=" + this.f44841L + ", artworkBGColor=" + this.f44842M + ", placeholderId=" + this.f44843Q + ", artworkShapeType=" + this.f44844T + ", caption=" + this.f44845U + ", captionVisibility=" + this.f44846V + ", title=" + this.f44847W + ", subtitle=" + this.f44848X + ", subtitleVisibility=" + this.f44849Y + ", showProviderName=" + this.f44850Z + ", showProviderVisibility=" + this.f44851a0 + ", entityType=" + this.f44852b0 + ", isExplicit=" + this.f44853c0 + ", badgeProfileAttributesList=" + this.f44854d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        RadioEpoxyController.C14210g c14210g = this.f44856l;
        if (c14210g != null) {
            c14210g.mo218g(this, aVar, i10);
        }
    }
}
