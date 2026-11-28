package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f51557H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f51558L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f51559M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f51560Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public EnumC3607i0 f51561T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f51562U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f51563V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Integer f51564W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f51565X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f51566Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f51567Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f51568a0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<w1, AbstractC3235l.a> f51569k;
    public ListenNowEpoxyController.R l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<w1, AbstractC3235l.a> f51570x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public MutableLiveData f51571y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<w1, AbstractC3235l.a> i0Var = this.f51570x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrls, this.f51571y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(80, this.f51557H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(this.f51558L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f51559M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f51560Q)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f51561T)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f51562U)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f51563V)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f51564W)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51565X))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f51566Y))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f51567Z))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f51568a0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof w1)) {
            K(viewDataBinding);
            return;
        }
        w1 w1Var = (w1) abstractC3245w;
        MutableLiveData mutableLiveData = this.f51571y;
        if (mutableLiveData == null ? w1Var.f51571y != null : !mutableLiveData.equals(w1Var.f51571y)) {
            viewDataBinding.j0(BR.imageUrls, this.f51571y);
        }
        String str = this.f51557H;
        if (str == null ? w1Var.f51557H != null : !str.equals(w1Var.f51557H)) {
            viewDataBinding.j0(80, this.f51557H);
        }
        boolean z10 = this.f51558L;
        if (z10 != w1Var.f51558L) {
            viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str2 = this.f51559M;
        if (str2 == null ? w1Var.f51559M != null : !str2.equals(w1Var.f51559M)) {
            viewDataBinding.j0(26, this.f51559M);
        }
        Integer num = this.f51560Q;
        if (num == null ? w1Var.f51560Q != null : !num.equals(w1Var.f51560Q)) {
            viewDataBinding.j0(323, this.f51560Q);
        }
        EnumC3607i0 enumC3607i0 = this.f51561T;
        if (enumC3607i0 == null ? w1Var.f51561T != null : !enumC3607i0.equals(w1Var.f51561T)) {
            viewDataBinding.j0(28, this.f51561T);
        }
        String str3 = this.f51562U;
        if (str3 == null ? w1Var.f51562U != null : !str3.equals(w1Var.f51562U)) {
            viewDataBinding.j0(BR.title, this.f51562U);
        }
        String str4 = this.f51563V;
        if (str4 == null ? w1Var.f51563V != null : !str4.equals(w1Var.f51563V)) {
            viewDataBinding.j0(BR.subtitle, this.f51563V);
        }
        Integer num2 = this.f51564W;
        if (num2 == null ? w1Var.f51564W != null : !num2.equals(w1Var.f51564W)) {
            viewDataBinding.j0(131, this.f51564W);
        }
        if (Float.compare(w1Var.f51565X, this.f51565X) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51565X));
        }
        boolean z11 = this.f51566Y;
        if (z11 != w1Var.f51566Y) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        boolean z12 = this.f51567Z;
        if (z12 != w1Var.f51567Z) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z12));
        }
        List<p020ai.u<String, String, String>> list = this.f51568a0;
        List<p020ai.u<String, String, String>> list2 = w1Var.f51568a0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.j0(41, this.f51568a0);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        ListenNowEpoxyController.R r10 = this.l;
        if (r10 != null) {
            r10.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<w1, AbstractC3235l.a> b0Var = this.f51569k;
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
        String str4;
        Integer num2;
        List<p020ai.u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof w1) && super.equals(obj)) {
                w1 w1Var = (w1) obj;
                if ((this.f51569k == null) == (w1Var.f51569k == null)) {
                    if ((this.l == null) == (w1Var.l == null)) {
                        if ((this.f51570x == null) == (w1Var.f51570x == null) && ((mutableLiveData = this.f51571y) == null ? w1Var.f51571y == null : mutableLiveData.equals(w1Var.f51571y)) && ((str = this.f51557H) == null ? w1Var.f51557H == null : str.equals(w1Var.f51557H)) && this.f51558L == w1Var.f51558L && ((str2 = this.f51559M) == null ? w1Var.f51559M == null : str2.equals(w1Var.f51559M)) && ((num = this.f51560Q) == null ? w1Var.f51560Q == null : num.equals(w1Var.f51560Q)) && ((enumC3607i0 = this.f51561T) == null ? w1Var.f51561T == null : enumC3607i0.equals(w1Var.f51561T)) && ((str3 = this.f51562U) == null ? w1Var.f51562U == null : str3.equals(w1Var.f51562U)) && ((str4 = this.f51563V) == null ? w1Var.f51563V == null : str4.equals(w1Var.f51563V)) && ((num2 = this.f51564W) == null ? w1Var.f51564W == null : num2.equals(w1Var.f51564W)) && Float.compare(w1Var.f51565X, this.f51565X) == 0 && this.f51566Y == w1Var.f51566Y && this.f51567Z == w1Var.f51567Z && ((list = this.f51568a0) == null ? w1Var.f51568a0 == null : list.equals(w1Var.f51568a0))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f51569k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f51570x == null ? 0 : 1)) * 961;
        MutableLiveData mutableLiveData = this.f51571y;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f51557H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f51558L ? 1 : 0)) * 31;
        String str2 = this.f51559M;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f51560Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f51561T;
        int iHashCode6 = (iHashCode5 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f51562U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51563V;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num2 = this.f51564W;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f51565X;
        int iFloatToIntBits = (((((iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f51566Y ? 1 : 0)) * 31) + (this.f51567Z ? 1 : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f51568a0;
        return iFloatToIntBits + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_a_standard;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridAStandardBindingModel_{imageUrls=" + this.f51571y + ", cloudLibraryId=" + this.f51557H + ", isCloudIdUniversal=" + this.f51558L + ", artworkBGColor=" + this.f51559M + ", placeholderId=" + this.f51560Q + ", artworkShapeType=" + this.f51561T + ", title=" + this.f51562U + ", subtitle=" + this.f51563V + ", entityType=" + this.f51564W + ", imageAspectRatio=" + this.f51565X + ", isFavorite=" + this.f51566Y + ", isExplicit=" + this.f51567Z + ", badgeProfileAttributesList=" + this.f51568a0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<w1, AbstractC3235l.a> i0Var = this.f51570x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
