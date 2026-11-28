package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38190H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f38191L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38192M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f38193Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public EnumC3607i0 f38194T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f38195U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f38196V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f38197W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f38198X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Integer f38199Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f38200Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Integer f38201a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Integer f38202b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f38203c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f38204d0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ya.n f38205k;
    public ya.o l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f38206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public MutableLiveData f38207y;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        ya.o oVar = this.l;
        if (oVar != null) {
            oVar.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(336, Integer.valueOf(this.f38206x))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrls, this.f38207y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(80, this.f38190H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(this.f38191L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38192M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38193Q)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f38194T)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, this.f38195U)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(71, this.f38196V)) {
            throw new IllegalStateException("The attribute captionVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38197W)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38198X)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitleVisibility, this.f38199Y)) {
            throw new IllegalStateException("The attribute subtitleVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(391, this.f38200Z)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showProviderVisibility, this.f38201a0)) {
            throw new IllegalStateException("The attribute showProviderVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38202b0)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38203c0))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f38204d0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof S0)) {
            K(viewDataBinding);
            return;
        }
        S0 s10 = (S0) abstractC3245w;
        int i10 = this.f38206x;
        if (i10 != s10.f38206x) {
            viewDataBinding.j0(336, Integer.valueOf(i10));
        }
        MutableLiveData mutableLiveData = this.f38207y;
        if (mutableLiveData == null ? s10.f38207y != null : !mutableLiveData.equals(s10.f38207y)) {
            viewDataBinding.j0(BR.imageUrls, this.f38207y);
        }
        String str = this.f38190H;
        if (str == null ? s10.f38190H != null : !str.equals(s10.f38190H)) {
            viewDataBinding.j0(80, this.f38190H);
        }
        boolean z10 = this.f38191L;
        if (z10 != s10.f38191L) {
            viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str2 = this.f38192M;
        if (str2 == null ? s10.f38192M != null : !str2.equals(s10.f38192M)) {
            viewDataBinding.j0(26, this.f38192M);
        }
        Integer num = this.f38193Q;
        if (num == null ? s10.f38193Q != null : !num.equals(s10.f38193Q)) {
            viewDataBinding.j0(323, this.f38193Q);
        }
        EnumC3607i0 enumC3607i0 = this.f38194T;
        if (enumC3607i0 == null ? s10.f38194T != null : !enumC3607i0.equals(s10.f38194T)) {
            viewDataBinding.j0(28, this.f38194T);
        }
        String str3 = this.f38195U;
        if (str3 == null ? s10.f38195U != null : !str3.equals(s10.f38195U)) {
            viewDataBinding.j0(68, this.f38195U);
        }
        Integer num2 = this.f38196V;
        if (num2 == null ? s10.f38196V != null : !num2.equals(s10.f38196V)) {
            viewDataBinding.j0(71, this.f38196V);
        }
        String str4 = this.f38197W;
        if (str4 == null ? s10.f38197W != null : !str4.equals(s10.f38197W)) {
            viewDataBinding.j0(BR.title, this.f38197W);
        }
        String str5 = this.f38198X;
        if (str5 == null ? s10.f38198X != null : !str5.equals(s10.f38198X)) {
            viewDataBinding.j0(BR.subtitle, this.f38198X);
        }
        Integer num3 = this.f38199Y;
        if (num3 == null ? s10.f38199Y != null : !num3.equals(s10.f38199Y)) {
            viewDataBinding.j0(BR.subtitleVisibility, this.f38199Y);
        }
        String str6 = this.f38200Z;
        if (str6 == null ? s10.f38200Z != null : !str6.equals(s10.f38200Z)) {
            viewDataBinding.j0(391, this.f38200Z);
        }
        Integer num4 = this.f38201a0;
        if (num4 == null ? s10.f38201a0 != null : !num4.equals(s10.f38201a0)) {
            viewDataBinding.j0(BR.showProviderVisibility, this.f38201a0);
        }
        Integer num5 = this.f38202b0;
        if (num5 == null ? s10.f38202b0 != null : !num5.equals(s10.f38202b0)) {
            viewDataBinding.j0(131, this.f38202b0);
        }
        boolean z11 = this.f38203c0;
        if (z11 != s10.f38203c0) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z11));
        }
        List<p020ai.u<String, String, String>> list = this.f38204d0;
        List<p020ai.u<String, String, String>> list2 = s10.f38204d0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.j0(41, this.f38204d0);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ya.n nVar = this.f38205k;
        if (nVar != null) {
            nVar.onModelBound(this, aVar, i10);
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
        MutableLiveData mutableLiveData;
        String str;
        String str2;
        Integer num;
        EnumC3607i0 enumC3607i0;
        String str3;
        Integer num2;
        String str4;
        String str5;
        Integer num3;
        String str6;
        Integer num4;
        Integer num5;
        List<p020ai.u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof S0) && super.equals(obj)) {
                S0 s10 = (S0) obj;
                if ((this.f38205k == null) == (s10.f38205k == null)) {
                    if ((this.l == null) == (s10.l == null) && this.f38206x == s10.f38206x && ((mutableLiveData = this.f38207y) == null ? s10.f38207y == null : mutableLiveData.equals(s10.f38207y)) && ((str = this.f38190H) == null ? s10.f38190H == null : str.equals(s10.f38190H)) && this.f38191L == s10.f38191L && ((str2 = this.f38192M) == null ? s10.f38192M == null : str2.equals(s10.f38192M)) && ((num = this.f38193Q) == null ? s10.f38193Q == null : num.equals(s10.f38193Q)) && ((enumC3607i0 = this.f38194T) == null ? s10.f38194T == null : enumC3607i0.equals(s10.f38194T)) && ((str3 = this.f38195U) == null ? s10.f38195U == null : str3.equals(s10.f38195U)) && ((num2 = this.f38196V) == null ? s10.f38196V == null : num2.equals(s10.f38196V)) && ((str4 = this.f38197W) == null ? s10.f38197W == null : str4.equals(s10.f38197W)) && ((str5 = this.f38198X) == null ? s10.f38198X == null : str5.equals(s10.f38198X)) && ((num3 = this.f38199Y) == null ? s10.f38199Y == null : num3.equals(s10.f38199Y)) && ((str6 = this.f38200Z) == null ? s10.f38200Z == null : str6.equals(s10.f38200Z)) && ((num4 = this.f38201a0) == null ? s10.f38201a0 == null : num4.equals(s10.f38201a0)) && ((num5 = this.f38202b0) == null ? s10.f38202b0 == null : num5.equals(s10.f38202b0)) && this.f38203c0 == s10.f38203c0 && ((list = this.f38204d0) == null ? s10.f38204d0 == null : list.equals(s10.f38204d0))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38205k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961) + this.f38206x) * 31;
        MutableLiveData mutableLiveData = this.f38207y;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f38190H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f38191L ? 1 : 0)) * 31;
        String str2 = this.f38192M;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f38193Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f38194T;
        int iHashCode6 = (iHashCode5 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f38195U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f38196V;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str4 = this.f38197W;
        int iHashCode9 = (iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38198X;
        int iHashCode10 = (iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num3 = this.f38199Y;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str6 = this.f38200Z;
        int iHashCode12 = (iHashCode11 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Integer num4 = this.f38201a0;
        int iHashCode13 = (iHashCode12 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.f38202b0;
        int iHashCode14 = (((iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 31) + (this.f38203c0 ? 1 : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f38204d0;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.room_large_list_d2_station_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "RoomLargeListD2StationParamBasicTypesBindingModel_{position=" + this.f38206x + ", imageUrls=" + this.f38207y + ", cloudLibraryId=" + this.f38190H + ", isCloudIdUniversal=" + this.f38191L + ", artworkBGColor=" + this.f38192M + ", placeholderId=" + this.f38193Q + ", artworkShapeType=" + this.f38194T + ", caption=" + this.f38195U + ", captionVisibility=" + this.f38196V + ", title=" + this.f38197W + ", subtitle=" + this.f38198X + ", subtitleVisibility=" + this.f38199Y + ", showProviderName=" + this.f38200Z + ", showProviderVisibility=" + this.f38201a0 + ", entityType=" + this.f38202b0 + ", isExplicit=" + this.f38203c0 + ", badgeProfileAttributesList=" + this.f38204d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ya.o oVar = this.l;
        if (oVar != null) {
            oVar.g(this, aVar, i10);
        }
    }
}
