package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p973ya.C25362n;
import p973ya.C25363o;

/* JADX INFO: renamed from: com.apple.android.music.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10592S0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f39343H;

    /* JADX INFO: renamed from: L */
    public boolean f39344L;

    /* JADX INFO: renamed from: M */
    public String f39345M;

    /* JADX INFO: renamed from: Q */
    public Integer f39346Q;

    /* JADX INFO: renamed from: T */
    public EnumC12444i0 f39347T;

    /* JADX INFO: renamed from: U */
    public String f39348U;

    /* JADX INFO: renamed from: V */
    public Integer f39349V;

    /* JADX INFO: renamed from: W */
    public String f39350W;

    /* JADX INFO: renamed from: X */
    public String f39351X;

    /* JADX INFO: renamed from: Y */
    public Integer f39352Y;

    /* JADX INFO: renamed from: Z */
    public String f39353Z;

    /* JADX INFO: renamed from: a0 */
    public Integer f39354a0;

    /* JADX INFO: renamed from: b0 */
    public Integer f39355b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f39356c0;

    /* JADX INFO: renamed from: d0 */
    public List<C8544u<String, String, String>> f39357d0;

    /* JADX INFO: renamed from: k */
    public C25362n f39358k;

    /* JADX INFO: renamed from: l */
    public C25363o f39359l;

    /* JADX INFO: renamed from: x */
    public int f39360x;

    /* JADX INFO: renamed from: y */
    public MutableLiveData f39361y;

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
        C25363o c25363o = this.f39359l;
        if (c25363o != null) {
            c25363o.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(336, Integer.valueOf(this.f39360x))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f39361y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(80, this.f39343H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(this.f39344L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f39345M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f39346Q)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f39347T)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, this.f39348U)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(71, this.f39349V)) {
            throw new IllegalStateException("The attribute captionVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39350W)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39351X)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitleVisibility, this.f39352Y)) {
            throw new IllegalStateException("The attribute subtitleVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(391, this.f39353Z)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showProviderVisibility, this.f39354a0)) {
            throw new IllegalStateException("The attribute showProviderVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f39355b0)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f39356c0))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f39357d0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10592S0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10592S0 c10592s0 = (C10592S0) abstractC10469w;
        int i10 = this.f39360x;
        if (i10 != c10592s0.f39360x) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(i10));
        }
        MutableLiveData mutableLiveData = this.f39361y;
        if (mutableLiveData == null ? c10592s0.f39361y != null : !mutableLiveData.equals(c10592s0.f39361y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f39361y);
        }
        String str = this.f39343H;
        if (str == null ? c10592s0.f39343H != null : !str.equals(c10592s0.f39343H)) {
            viewDataBinding.mo11688j0(80, this.f39343H);
        }
        boolean z10 = this.f39344L;
        if (z10 != c10592s0.f39344L) {
            viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str2 = this.f39345M;
        if (str2 == null ? c10592s0.f39345M != null : !str2.equals(c10592s0.f39345M)) {
            viewDataBinding.mo11688j0(26, this.f39345M);
        }
        Integer num = this.f39346Q;
        if (num == null ? c10592s0.f39346Q != null : !num.equals(c10592s0.f39346Q)) {
            viewDataBinding.mo11688j0(323, this.f39346Q);
        }
        EnumC12444i0 enumC12444i0 = this.f39347T;
        if (enumC12444i0 == null ? c10592s0.f39347T != null : !enumC12444i0.equals(c10592s0.f39347T)) {
            viewDataBinding.mo11688j0(28, this.f39347T);
        }
        String str3 = this.f39348U;
        if (str3 == null ? c10592s0.f39348U != null : !str3.equals(c10592s0.f39348U)) {
            viewDataBinding.mo11688j0(68, this.f39348U);
        }
        Integer num2 = this.f39349V;
        if (num2 == null ? c10592s0.f39349V != null : !num2.equals(c10592s0.f39349V)) {
            viewDataBinding.mo11688j0(71, this.f39349V);
        }
        String str4 = this.f39350W;
        if (str4 == null ? c10592s0.f39350W != null : !str4.equals(c10592s0.f39350W)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39350W);
        }
        String str5 = this.f39351X;
        if (str5 == null ? c10592s0.f39351X != null : !str5.equals(c10592s0.f39351X)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39351X);
        }
        Integer num3 = this.f39352Y;
        if (num3 == null ? c10592s0.f39352Y != null : !num3.equals(c10592s0.f39352Y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitleVisibility, this.f39352Y);
        }
        String str6 = this.f39353Z;
        if (str6 == null ? c10592s0.f39353Z != null : !str6.equals(c10592s0.f39353Z)) {
            viewDataBinding.mo11688j0(391, this.f39353Z);
        }
        Integer num4 = this.f39354a0;
        if (num4 == null ? c10592s0.f39354a0 != null : !num4.equals(c10592s0.f39354a0)) {
            viewDataBinding.mo11688j0(C13449BR.showProviderVisibility, this.f39354a0);
        }
        Integer num5 = this.f39355b0;
        if (num5 == null ? c10592s0.f39355b0 != null : !num5.equals(c10592s0.f39355b0)) {
            viewDataBinding.mo11688j0(131, this.f39355b0);
        }
        boolean z11 = this.f39356c0;
        if (z11 != c10592s0.f39356c0) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z11));
        }
        List<C8544u<String, String, String>> list = this.f39357d0;
        List<C8544u<String, String, String>> list2 = c10592s0.f39357d0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(41, this.f39357d0);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C25362n c25362n = this.f39358k;
        if (c25362n != null) {
            c25362n.onModelBound(this, aVar, i10);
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
            if ((obj instanceof C10592S0) && super.equals(obj)) {
                C10592S0 c10592s0 = (C10592S0) obj;
                if ((this.f39358k == null) == (c10592s0.f39358k == null)) {
                    if ((this.f39359l == null) == (c10592s0.f39359l == null) && this.f39360x == c10592s0.f39360x && ((mutableLiveData = this.f39361y) == null ? c10592s0.f39361y == null : mutableLiveData.equals(c10592s0.f39361y)) && ((str = this.f39343H) == null ? c10592s0.f39343H == null : str.equals(c10592s0.f39343H)) && this.f39344L == c10592s0.f39344L && ((str2 = this.f39345M) == null ? c10592s0.f39345M == null : str2.equals(c10592s0.f39345M)) && ((num = this.f39346Q) == null ? c10592s0.f39346Q == null : num.equals(c10592s0.f39346Q)) && ((enumC12444i0 = this.f39347T) == null ? c10592s0.f39347T == null : enumC12444i0.equals(c10592s0.f39347T)) && ((str3 = this.f39348U) == null ? c10592s0.f39348U == null : str3.equals(c10592s0.f39348U)) && ((num2 = this.f39349V) == null ? c10592s0.f39349V == null : num2.equals(c10592s0.f39349V)) && ((str4 = this.f39350W) == null ? c10592s0.f39350W == null : str4.equals(c10592s0.f39350W)) && ((str5 = this.f39351X) == null ? c10592s0.f39351X == null : str5.equals(c10592s0.f39351X)) && ((num3 = this.f39352Y) == null ? c10592s0.f39352Y == null : num3.equals(c10592s0.f39352Y)) && ((str6 = this.f39353Z) == null ? c10592s0.f39353Z == null : str6.equals(c10592s0.f39353Z)) && ((num4 = this.f39354a0) == null ? c10592s0.f39354a0 == null : num4.equals(c10592s0.f39354a0)) && ((num5 = this.f39355b0) == null ? c10592s0.f39355b0 == null : num5.equals(c10592s0.f39355b0)) && this.f39356c0 == c10592s0.f39356c0 && ((list = this.f39357d0) == null ? c10592s0.f39357d0 == null : list.equals(c10592s0.f39357d0))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f39358k != null ? 1 : 0)) * 961) + (this.f39359l == null ? 0 : 1)) * 961) + this.f39360x) * 31;
        MutableLiveData mutableLiveData = this.f39361y;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f39343H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f39344L ? 1 : 0)) * 31;
        String str2 = this.f39345M;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f39346Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f39347T;
        int iHashCode6 = (iHashCode5 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f39348U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f39349V;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str4 = this.f39350W;
        int iHashCode9 = (iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f39351X;
        int iHashCode10 = (iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num3 = this.f39352Y;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str6 = this.f39353Z;
        int iHashCode12 = (iHashCode11 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Integer num4 = this.f39354a0;
        int iHashCode13 = (iHashCode12 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.f39355b0;
        int iHashCode14 = (((iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 31) + (this.f39356c0 ? 1 : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f39357d0;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.room_large_list_d2_station_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "RoomLargeListD2StationParamBasicTypesBindingModel_{position=" + this.f39360x + ", imageUrls=" + this.f39361y + ", cloudLibraryId=" + this.f39343H + ", isCloudIdUniversal=" + this.f39344L + ", artworkBGColor=" + this.f39345M + ", placeholderId=" + this.f39346Q + ", artworkShapeType=" + this.f39347T + ", caption=" + this.f39348U + ", captionVisibility=" + this.f39349V + ", title=" + this.f39350W + ", subtitle=" + this.f39351X + ", subtitleVisibility=" + this.f39352Y + ", showProviderName=" + this.f39353Z + ", showProviderVisibility=" + this.f39354a0 + ", entityType=" + this.f39355b0 + ", isExplicit=" + this.f39356c0 + ", badgeProfileAttributesList=" + this.f39357d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C25363o c25363o = this.f39359l;
        if (c25363o != null) {
            c25363o.mo218g(this, aVar, i10);
        }
    }
}
