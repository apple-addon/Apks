package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3616l0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f43617H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f43618L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f43619M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f43620Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public EnumC3607i0 f43621T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f43622U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f43623V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f43624W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f43625X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Integer f43626Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f43627Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Integer f43628a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Integer f43629b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f43630c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f43631d0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C3616l0, AbstractC3235l.a> f43632k;
    public RadioEpoxyController.C4044g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f43633x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public MutableLiveData f43634y;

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
        RadioEpoxyController.C4044g c4044g = this.l;
        if (c4044g != null) {
            c4044g.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(336, Integer.valueOf(this.f43633x))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrls, this.f43634y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(80, this.f43617H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(this.f43618L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f43619M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f43620Q)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f43621T)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, this.f43622U)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(71, this.f43623V)) {
            throw new IllegalStateException("The attribute captionVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f43624W)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f43625X)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitleVisibility, this.f43626Y)) {
            throw new IllegalStateException("The attribute subtitleVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(391, this.f43627Z)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showProviderVisibility, this.f43628a0)) {
            throw new IllegalStateException("The attribute showProviderVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f43629b0)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f43630c0))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f43631d0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3616l0)) {
            K(viewDataBinding);
            return;
        }
        C3616l0 c3616l0 = (C3616l0) abstractC3245w;
        int i10 = this.f43633x;
        if (i10 != c3616l0.f43633x) {
            viewDataBinding.j0(336, Integer.valueOf(i10));
        }
        MutableLiveData mutableLiveData = this.f43634y;
        if (mutableLiveData == null ? c3616l0.f43634y != null : !mutableLiveData.equals(c3616l0.f43634y)) {
            viewDataBinding.j0(BR.imageUrls, this.f43634y);
        }
        String str = this.f43617H;
        if (str == null ? c3616l0.f43617H != null : !str.equals(c3616l0.f43617H)) {
            viewDataBinding.j0(80, this.f43617H);
        }
        boolean z10 = this.f43618L;
        if (z10 != c3616l0.f43618L) {
            viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str2 = this.f43619M;
        if (str2 == null ? c3616l0.f43619M != null : !str2.equals(c3616l0.f43619M)) {
            viewDataBinding.j0(26, this.f43619M);
        }
        Integer num = this.f43620Q;
        if (num == null ? c3616l0.f43620Q != null : !num.equals(c3616l0.f43620Q)) {
            viewDataBinding.j0(323, this.f43620Q);
        }
        EnumC3607i0 enumC3607i0 = this.f43621T;
        if (enumC3607i0 == null ? c3616l0.f43621T != null : !enumC3607i0.equals(c3616l0.f43621T)) {
            viewDataBinding.j0(28, this.f43621T);
        }
        String str3 = this.f43622U;
        if (str3 == null ? c3616l0.f43622U != null : !str3.equals(c3616l0.f43622U)) {
            viewDataBinding.j0(68, this.f43622U);
        }
        Integer num2 = this.f43623V;
        if (num2 == null ? c3616l0.f43623V != null : !num2.equals(c3616l0.f43623V)) {
            viewDataBinding.j0(71, this.f43623V);
        }
        String str4 = this.f43624W;
        if (str4 == null ? c3616l0.f43624W != null : !str4.equals(c3616l0.f43624W)) {
            viewDataBinding.j0(BR.title, this.f43624W);
        }
        String str5 = this.f43625X;
        if (str5 == null ? c3616l0.f43625X != null : !str5.equals(c3616l0.f43625X)) {
            viewDataBinding.j0(BR.subtitle, this.f43625X);
        }
        Integer num3 = this.f43626Y;
        if (num3 == null ? c3616l0.f43626Y != null : !num3.equals(c3616l0.f43626Y)) {
            viewDataBinding.j0(BR.subtitleVisibility, this.f43626Y);
        }
        String str6 = this.f43627Z;
        if (str6 == null ? c3616l0.f43627Z != null : !str6.equals(c3616l0.f43627Z)) {
            viewDataBinding.j0(391, this.f43627Z);
        }
        Integer num4 = this.f43628a0;
        if (num4 == null ? c3616l0.f43628a0 != null : !num4.equals(c3616l0.f43628a0)) {
            viewDataBinding.j0(BR.showProviderVisibility, this.f43628a0);
        }
        Integer num5 = this.f43629b0;
        if (num5 == null ? c3616l0.f43629b0 != null : !num5.equals(c3616l0.f43629b0)) {
            viewDataBinding.j0(131, this.f43629b0);
        }
        boolean z11 = this.f43630c0;
        if (z11 != c3616l0.f43630c0) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z11));
        }
        List<p020ai.u<String, String, String>> list = this.f43631d0;
        List<p020ai.u<String, String, String>> list2 = c3616l0.f43631d0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.j0(41, this.f43631d0);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C3616l0, AbstractC3235l.a> b0Var = this.f43632k;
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
            if ((obj instanceof C3616l0) && super.equals(obj)) {
                C3616l0 c3616l0 = (C3616l0) obj;
                if ((this.f43632k == null) == (c3616l0.f43632k == null)) {
                    if ((this.l == null) == (c3616l0.l == null) && this.f43633x == c3616l0.f43633x && ((mutableLiveData = this.f43634y) == null ? c3616l0.f43634y == null : mutableLiveData.equals(c3616l0.f43634y)) && ((str = this.f43617H) == null ? c3616l0.f43617H == null : str.equals(c3616l0.f43617H)) && this.f43618L == c3616l0.f43618L && ((str2 = this.f43619M) == null ? c3616l0.f43619M == null : str2.equals(c3616l0.f43619M)) && ((num = this.f43620Q) == null ? c3616l0.f43620Q == null : num.equals(c3616l0.f43620Q)) && ((enumC3607i0 = this.f43621T) == null ? c3616l0.f43621T == null : enumC3607i0.equals(c3616l0.f43621T)) && ((str3 = this.f43622U) == null ? c3616l0.f43622U == null : str3.equals(c3616l0.f43622U)) && ((num2 = this.f43623V) == null ? c3616l0.f43623V == null : num2.equals(c3616l0.f43623V)) && ((str4 = this.f43624W) == null ? c3616l0.f43624W == null : str4.equals(c3616l0.f43624W)) && ((str5 = this.f43625X) == null ? c3616l0.f43625X == null : str5.equals(c3616l0.f43625X)) && ((num3 = this.f43626Y) == null ? c3616l0.f43626Y == null : num3.equals(c3616l0.f43626Y)) && ((str6 = this.f43627Z) == null ? c3616l0.f43627Z == null : str6.equals(c3616l0.f43627Z)) && ((num4 = this.f43628a0) == null ? c3616l0.f43628a0 == null : num4.equals(c3616l0.f43628a0)) && ((num5 = this.f43629b0) == null ? c3616l0.f43629b0 == null : num5.equals(c3616l0.f43629b0)) && this.f43630c0 == c3616l0.f43630c0 && ((list = this.f43631d0) == null ? c3616l0.f43631d0 == null : list.equals(c3616l0.f43631d0))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f43632k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961) + this.f43633x) * 31;
        MutableLiveData mutableLiveData = this.f43634y;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f43617H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f43618L ? 1 : 0)) * 31;
        String str2 = this.f43619M;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f43620Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f43621T;
        int iHashCode6 = (iHashCode5 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f43622U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f43623V;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str4 = this.f43624W;
        int iHashCode9 = (iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f43625X;
        int iHashCode10 = (iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num3 = this.f43626Y;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str6 = this.f43627Z;
        int iHashCode12 = (iHashCode11 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Integer num4 = this.f43628a0;
        int iHashCode13 = (iHashCode12 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.f43629b0;
        int iHashCode14 = (((iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 31) + (this.f43630c0 ? 1 : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f43631d0;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.large_list_d2_station_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "LargeListD2StationParamBasicTypesBindingModel_{position=" + this.f43633x + ", imageUrls=" + this.f43634y + ", cloudLibraryId=" + this.f43617H + ", isCloudIdUniversal=" + this.f43618L + ", artworkBGColor=" + this.f43619M + ", placeholderId=" + this.f43620Q + ", artworkShapeType=" + this.f43621T + ", caption=" + this.f43622U + ", captionVisibility=" + this.f43623V + ", title=" + this.f43624W + ", subtitle=" + this.f43625X + ", subtitleVisibility=" + this.f43626Y + ", showProviderName=" + this.f43627Z + ", showProviderVisibility=" + this.f43628a0 + ", entityType=" + this.f43629b0 + ", isExplicit=" + this.f43630c0 + ", badgeProfileAttributesList=" + this.f43631d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        RadioEpoxyController.C4044g c4044g = this.l;
        if (c4044g != null) {
            c4044g.g(this, aVar, i10);
        }
    }
}
