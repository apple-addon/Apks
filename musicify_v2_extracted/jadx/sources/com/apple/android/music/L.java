package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class L extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public androidx.lifecycle.H<String[]> f38055H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public MutableLiveData f38056L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38057M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f38058Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f38059T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f38060U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f38061V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f38062W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Integer f38063X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Boolean f38064Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f38065Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f38066a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f38067b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Integer f38068c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Integer f38069d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f38070e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Integer f38071f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C3348b f38072g0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<L, AbstractC3235l.a> f38073k;
    public com.airbnb.epoxy.g0<L, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<L, AbstractC3235l.a> f38074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.airbnb.epoxy.h0<L, AbstractC3235l.a> f38075y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.h0<L, AbstractC3235l.a> h0Var = this.f38075y;
        if (h0Var != null) {
            h0Var.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<L, AbstractC3235l.a> i0Var = this.f38074x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrls, this.f38055H)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.statusBarHeight, this.f38056L)) {
            throw new IllegalStateException("The attribute statusBarHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f38057M)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38058Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38059T)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38060U)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38061V)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.notes, this.f38062W)) {
            throw new IllegalStateException("The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(32, this.f38063X)) {
            throw new IllegalStateException("The attribute audioTraits was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isAddMusicMode, this.f38064Y)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelectAllChecked, Boolean.valueOf(this.f38065Z))) {
            throw new IllegalStateException("The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, Boolean.valueOf(this.f38066a0))) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.titleExistsInImage, Boolean.valueOf(this.f38067b0))) {
            throw new IllegalStateException("The attribute titleExistsInImage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(140, null)) {
            throw new IllegalStateException("The attribute extendGradientHeightPercent was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38068c0)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.extendGradientColor, this.f38069d0)) {
            throw new IllegalStateException("The attribute extendGradientColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f38070e0))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38071f0)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(7, this.f38072g0)) {
            throw new IllegalStateException("The attribute actionButtonState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof L)) {
            K(viewDataBinding);
            return;
        }
        L l = (L) abstractC3245w;
        androidx.lifecycle.H<String[]> h3 = this.f38055H;
        if (h3 == null ? l.f38055H != null : !h3.equals(l.f38055H)) {
            viewDataBinding.j0(BR.imageUrls, this.f38055H);
        }
        MutableLiveData mutableLiveData = this.f38056L;
        if (mutableLiveData == null ? l.f38056L != null : !mutableLiveData.equals(l.f38056L)) {
            viewDataBinding.j0(BR.statusBarHeight, this.f38056L);
        }
        String str = this.f38057M;
        if (str == null ? l.f38057M != null : !str.equals(l.f38057M)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f38057M);
        }
        Integer num = this.f38058Q;
        if (num == null ? l.f38058Q != null : !num.equals(l.f38058Q)) {
            viewDataBinding.j0(131, this.f38058Q);
        }
        String str2 = this.f38059T;
        if (str2 == null ? l.f38059T != null : !str2.equals(l.f38059T)) {
            viewDataBinding.j0(BR.title, this.f38059T);
        }
        String str3 = this.f38060U;
        if (str3 == null ? l.f38060U != null : !str3.equals(l.f38060U)) {
            viewDataBinding.j0(BR.subtitle, this.f38060U);
        }
        String str4 = this.f38061V;
        if (str4 == null ? l.f38061V != null : !str4.equals(l.f38061V)) {
            viewDataBinding.j0(108, this.f38061V);
        }
        String str5 = this.f38062W;
        if (str5 == null ? l.f38062W != null : !str5.equals(l.f38062W)) {
            viewDataBinding.j0(BR.notes, this.f38062W);
        }
        Integer num2 = this.f38063X;
        if (num2 == null ? l.f38063X != null : !num2.equals(l.f38063X)) {
            viewDataBinding.j0(32, this.f38063X);
        }
        Boolean bool = this.f38064Y;
        if (bool == null ? l.f38064Y != null : !bool.equals(l.f38064Y)) {
            viewDataBinding.j0(BR.isAddMusicMode, this.f38064Y);
        }
        boolean z10 = this.f38065Z;
        if (z10 != l.f38065Z) {
            viewDataBinding.j0(BR.isSelectAllChecked, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38066a0;
        if (z11 != l.f38066a0) {
            viewDataBinding.j0(BR.isDarkArtwork, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38067b0;
        if (z12 != l.f38067b0) {
            viewDataBinding.j0(BR.titleExistsInImage, Boolean.valueOf(z12));
        }
        Integer num3 = this.f38068c0;
        if (num3 == null ? l.f38068c0 != null : !num3.equals(l.f38068c0)) {
            viewDataBinding.j0(26, this.f38068c0);
        }
        Integer num4 = this.f38069d0;
        if (num4 == null ? l.f38069d0 != null : !num4.equals(l.f38069d0)) {
            viewDataBinding.j0(BR.extendGradientColor, this.f38069d0);
        }
        boolean z13 = this.f38070e0;
        if (z13 != l.f38070e0) {
            viewDataBinding.j0(224, Boolean.valueOf(z13));
        }
        Integer num5 = this.f38071f0;
        if (num5 == null ? l.f38071f0 != null : !num5.equals(l.f38071f0)) {
            viewDataBinding.j0(323, this.f38071f0);
        }
        C3348b c3348b = this.f38072g0;
        C3348b c3348b2 = l.f38072g0;
        if (c3348b != null) {
            if (c3348b.equals(c3348b2)) {
                return;
            }
        } else if (c3348b2 == null) {
            return;
        }
        viewDataBinding.j0(7, this.f38072g0);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        com.airbnb.epoxy.g0<L, AbstractC3235l.a> g0Var = this.l;
        if (g0Var != null) {
            g0Var.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<L, AbstractC3235l.a> b0Var = this.f38073k;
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
        androidx.lifecycle.H<String[]> h3;
        MutableLiveData mutableLiveData;
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num2;
        Boolean bool;
        Integer num3;
        Integer num4;
        Integer num5;
        C3348b c3348b;
        if (obj != this) {
            if ((obj instanceof L) && super.equals(obj)) {
                L l = (L) obj;
                if ((this.f38073k == null) == (l.f38073k == null)) {
                    if ((this.l == null) == (l.l == null)) {
                        if ((this.f38074x == null) == (l.f38074x == null)) {
                            if ((this.f38075y == null) == (l.f38075y == null) && ((h3 = this.f38055H) == null ? l.f38055H == null : h3.equals(l.f38055H)) && ((mutableLiveData = this.f38056L) == null ? l.f38056L == null : mutableLiveData.equals(l.f38056L)) && ((str = this.f38057M) == null ? l.f38057M == null : str.equals(l.f38057M)) && ((num = this.f38058Q) == null ? l.f38058Q == null : num.equals(l.f38058Q)) && ((str2 = this.f38059T) == null ? l.f38059T == null : str2.equals(l.f38059T)) && ((str3 = this.f38060U) == null ? l.f38060U == null : str3.equals(l.f38060U)) && ((str4 = this.f38061V) == null ? l.f38061V == null : str4.equals(l.f38061V)) && ((str5 = this.f38062W) == null ? l.f38062W == null : str5.equals(l.f38062W)) && ((num2 = this.f38063X) == null ? l.f38063X == null : num2.equals(l.f38063X)) && ((bool = this.f38064Y) == null ? l.f38064Y == null : bool.equals(l.f38064Y)) && this.f38065Z == l.f38065Z && this.f38066a0 == l.f38066a0 && this.f38067b0 == l.f38067b0 && ((num3 = this.f38068c0) == null ? l.f38068c0 == null : num3.equals(l.f38068c0)) && ((num4 = this.f38069d0) == null ? l.f38069d0 == null : num4.equals(l.f38069d0)) && this.f38070e0 == l.f38070e0 && ((num5 = this.f38071f0) == null ? l.f38071f0 == null : num5.equals(l.f38071f0)) && ((c3348b = this.f38072g0) == null ? l.f38072g0 == null : c3348b.equals(l.f38072g0))) {
                            }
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
        int iHashCode = ((((((((super.hashCode() * 31) + (this.f38073k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f38074x != null ? 1 : 0)) * 31) + (this.f38075y == null ? 0 : 1)) * 31;
        androidx.lifecycle.H<String[]> h3 = this.f38055H;
        int iHashCode2 = (iHashCode + (h3 != null ? h3.hashCode() : 0)) * 31;
        MutableLiveData mutableLiveData = this.f38056L;
        int iHashCode3 = (iHashCode2 + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f38057M;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f38058Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f38059T;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38060U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38061V;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38062W;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f38063X;
        int iHashCode10 = (iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Boolean bool = this.f38064Y;
        int iHashCode11 = (((((((iHashCode10 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f38065Z ? 1 : 0)) * 31) + (this.f38066a0 ? 1 : 0)) * 31) + (this.f38067b0 ? 1 : 0)) * 961;
        Integer num3 = this.f38068c0;
        int iHashCode12 = (iHashCode11 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.f38069d0;
        int iHashCode13 = (((iHashCode12 + (num4 != null ? num4.hashCode() : 0)) * 31) + (this.f38070e0 ? 1 : 0)) * 31;
        Integer num5 = this.f38071f0;
        int iHashCode14 = (iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 31;
        C3348b c3348b = this.f38072g0;
        return iHashCode14 + (c3348b != null ? c3348b.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.epoxy_layout_collection_page_uber_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "CollectionPageUberHeaderBindingModel_{imageUrls=" + this.f38055H + ", statusBarHeight=" + this.f38056L + ", videoAssetUrl=" + this.f38057M + ", entityType=" + this.f38058Q + ", title=" + this.f38059T + ", subtitle=" + this.f38060U + ", description=" + this.f38061V + ", notes=" + this.f38062W + ", audioTraits=" + this.f38063X + ", isAddMusicMode=" + this.f38064Y + ", isSelectAllChecked=" + this.f38065Z + ", isDarkArtwork=" + this.f38066a0 + ", titleExistsInImage=" + this.f38067b0 + ", extendGradientHeightPercent=null, artworkBGColor=" + this.f38068c0 + ", extendGradientColor=" + this.f38069d0 + ", isFavorite=" + this.f38070e0 + ", placeholderId=" + this.f38071f0 + ", actionButtonState=" + this.f38072g0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.h0<L, AbstractC3235l.a> h0Var = this.f38075y;
        if (h0Var != null) {
            h0Var.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<L, AbstractC3235l.a> i0Var = this.f38074x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
