package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p157H6.C1901b;

/* JADX INFO: renamed from: com.apple.android.music.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10581M0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38703H;

    /* JADX INFO: renamed from: L */
    public MutableLiveData f38704L;

    /* JADX INFO: renamed from: M */
    public String f38705M;

    /* JADX INFO: renamed from: Q */
    public boolean f38706Q;

    /* JADX INFO: renamed from: T */
    public String f38707T;

    /* JADX INFO: renamed from: U */
    public String f38708U;

    /* JADX INFO: renamed from: V */
    public String f38709V;

    /* JADX INFO: renamed from: W */
    public String f38710W;

    /* JADX INFO: renamed from: X */
    public String f38711X;

    /* JADX INFO: renamed from: Y */
    public String f38712Y;

    /* JADX INFO: renamed from: Z */
    public boolean f38713Z;

    /* JADX INFO: renamed from: a0 */
    public Integer f38714a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f38715b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f38716c0;

    /* JADX INFO: renamed from: d0 */
    public String f38717d0;

    /* JADX INFO: renamed from: e0 */
    public List<C8544u<String, String, String>> f38718e0;

    /* JADX INFO: renamed from: k */
    public ListenNowEpoxyController.C13120y f38719k;

    /* JADX INFO: renamed from: l */
    public C1901b f38720l;

    /* JADX INFO: renamed from: x */
    public ListenNowEpoxyController.C13060A f38721x;

    /* JADX INFO: renamed from: y */
    public ListenNowEpoxyController.C13121z f38722y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        ListenNowEpoxyController.C13121z c13121z = this.f38722y;
        if (c13121z != null) {
            c13121z.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        ListenNowEpoxyController.C13060A c13060a = this.f38721x;
        if (c13060a != null) {
            c13060a.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.explanation, this.f38703H)) {
            throw new IllegalStateException("The attribute explanation was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38704L)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(80, this.f38705M)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(this.f38706Q))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(72, this.f38707T)) {
            throw new IllegalStateException("The attribute cardBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38708U)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38709V)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38710W)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38711X)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38712Y)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f38713Z))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38714a0)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplanationVisible, Boolean.valueOf(this.f38715b0))) {
            throw new IllegalStateException("The attribute isExplanationVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isLive, Boolean.valueOf(this.f38716c0))) {
            throw new IllegalStateException("The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.upcomingTime, this.f38717d0)) {
            throw new IllegalStateException("The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f38718e0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10581M0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10581M0 c10581m0 = (C10581M0) abstractC10469w;
        String str = this.f38703H;
        if (str == null ? c10581m0.f38703H != null : !str.equals(c10581m0.f38703H)) {
            viewDataBinding.mo11688j0(C13449BR.explanation, this.f38703H);
        }
        MutableLiveData mutableLiveData = this.f38704L;
        if (mutableLiveData == null ? c10581m0.f38704L != null : !mutableLiveData.equals(c10581m0.f38704L)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38704L);
        }
        String str2 = this.f38705M;
        if (str2 == null ? c10581m0.f38705M != null : !str2.equals(c10581m0.f38705M)) {
            viewDataBinding.mo11688j0(80, this.f38705M);
        }
        boolean z10 = this.f38706Q;
        if (z10 != c10581m0.f38706Q) {
            viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str3 = this.f38707T;
        if (str3 == null ? c10581m0.f38707T != null : !str3.equals(c10581m0.f38707T)) {
            viewDataBinding.mo11688j0(72, this.f38707T);
        }
        String str4 = this.f38708U;
        if (str4 == null ? c10581m0.f38708U != null : !str4.equals(c10581m0.f38708U)) {
            viewDataBinding.mo11688j0(26, this.f38708U);
        }
        String str5 = this.f38709V;
        if (str5 == null ? c10581m0.f38709V != null : !str5.equals(c10581m0.f38709V)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38709V);
        }
        String str6 = this.f38710W;
        if (str6 == null ? c10581m0.f38710W != null : !str6.equals(c10581m0.f38710W)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38710W);
        }
        String str7 = this.f38711X;
        if (str7 == null ? c10581m0.f38711X != null : !str7.equals(c10581m0.f38711X)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38711X);
        }
        String str8 = this.f38712Y;
        if (str8 == null ? c10581m0.f38712Y != null : !str8.equals(c10581m0.f38712Y)) {
            viewDataBinding.mo11688j0(108, this.f38712Y);
        }
        boolean z11 = this.f38713Z;
        if (z11 != c10581m0.f38713Z) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z11));
        }
        Integer num = this.f38714a0;
        if (num == null ? c10581m0.f38714a0 != null : !num.equals(c10581m0.f38714a0)) {
            viewDataBinding.mo11688j0(131, this.f38714a0);
        }
        boolean z12 = this.f38715b0;
        if (z12 != c10581m0.f38715b0) {
            viewDataBinding.mo11688j0(C13449BR.isExplanationVisible, Boolean.valueOf(z12));
        }
        boolean z13 = this.f38716c0;
        if (z13 != c10581m0.f38716c0) {
            viewDataBinding.mo11688j0(C13449BR.isLive, Boolean.valueOf(z13));
        }
        String str9 = this.f38717d0;
        if (str9 == null ? c10581m0.f38717d0 != null : !str9.equals(c10581m0.f38717d0)) {
            viewDataBinding.mo11688j0(C13449BR.upcomingTime, this.f38717d0);
        }
        List<C8544u<String, String, String>> list = this.f38718e0;
        List<C8544u<String, String, String>> list2 = c10581m0.f38718e0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(41, this.f38718e0);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        C1901b c1901b = this.f38720l;
        if (c1901b != null) {
            c1901b.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13120y c13120y = this.f38719k;
        if (c13120y != null) {
            c13120y.onModelBound(this, aVar, i10);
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
        MutableLiveData mutableLiveData;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num;
        String str9;
        List<C8544u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C10581M0) && super.equals(obj)) {
                C10581M0 c10581m0 = (C10581M0) obj;
                if ((this.f38719k == null) == (c10581m0.f38719k == null)) {
                    if ((this.f38720l == null) == (c10581m0.f38720l == null)) {
                        if ((this.f38721x == null) == (c10581m0.f38721x == null)) {
                            if ((this.f38722y == null) == (c10581m0.f38722y == null) && ((str = this.f38703H) == null ? c10581m0.f38703H == null : str.equals(c10581m0.f38703H)) && ((mutableLiveData = this.f38704L) == null ? c10581m0.f38704L == null : mutableLiveData.equals(c10581m0.f38704L)) && ((str2 = this.f38705M) == null ? c10581m0.f38705M == null : str2.equals(c10581m0.f38705M)) && this.f38706Q == c10581m0.f38706Q && ((str3 = this.f38707T) == null ? c10581m0.f38707T == null : str3.equals(c10581m0.f38707T)) && ((str4 = this.f38708U) == null ? c10581m0.f38708U == null : str4.equals(c10581m0.f38708U)) && ((str5 = this.f38709V) == null ? c10581m0.f38709V == null : str5.equals(c10581m0.f38709V)) && ((str6 = this.f38710W) == null ? c10581m0.f38710W == null : str6.equals(c10581m0.f38710W)) && ((str7 = this.f38711X) == null ? c10581m0.f38711X == null : str7.equals(c10581m0.f38711X)) && ((str8 = this.f38712Y) == null ? c10581m0.f38712Y == null : str8.equals(c10581m0.f38712Y)) && this.f38713Z == c10581m0.f38713Z && ((num = this.f38714a0) == null ? c10581m0.f38714a0 == null : num.equals(c10581m0.f38714a0)) && this.f38715b0 == c10581m0.f38715b0 && this.f38716c0 == c10581m0.f38716c0 && ((str9 = this.f38717d0) == null ? c10581m0.f38717d0 == null : str9.equals(c10581m0.f38717d0)) && ((list = this.f38718e0) == null ? c10581m0.f38718e0 == null : list.equals(c10581m0.f38718e0))) {
                            }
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
        int iHashCode = ((((((((super.hashCode() * 31) + (this.f38719k != null ? 1 : 0)) * 31) + (this.f38720l != null ? 1 : 0)) * 31) + (this.f38721x != null ? 1 : 0)) * 31) + (this.f38722y == null ? 0 : 1)) * 31;
        String str = this.f38703H;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        MutableLiveData mutableLiveData = this.f38704L;
        int iHashCode3 = (iHashCode2 + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str2 = this.f38705M;
        int iHashCode4 = (((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f38706Q ? 1 : 0)) * 31;
        String str3 = this.f38707T;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38708U;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38709V;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f38710W;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f38711X;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f38712Y;
        int iHashCode10 = (((iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.f38713Z ? 1 : 0)) * 31;
        Integer num = this.f38714a0;
        int iHashCode11 = (((((iHashCode10 + (num != null ? num.hashCode() : 0)) * 31) + (this.f38715b0 ? 1 : 0)) * 31) + (this.f38716c0 ? 1 : 0)) * 31;
        String str9 = this.f38717d0;
        int iHashCode12 = (iHashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f38718e0;
        return iHashCode12 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.power_swoosh_container_a;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "PowerSwooshContainerABindingModel_{explanation=" + this.f38703H + ", imageUrls=" + this.f38704L + ", cloudLibraryId=" + this.f38705M + ", isCloudIdUniversal=" + this.f38706Q + ", cardBGColor=" + this.f38707T + ", artworkBGColor=" + this.f38708U + ", videoAssetUrl=" + this.f38709V + ", title=" + this.f38710W + ", subtitle=" + this.f38711X + ", description=" + this.f38712Y + ", isExplicit=" + this.f38713Z + ", entityType=" + this.f38714a0 + ", isExplanationVisible=" + this.f38715b0 + ", isLive=" + this.f38716c0 + ", upcomingTime=" + this.f38717d0 + ", badgeProfileAttributesList=" + this.f38718e0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13121z c13121z = this.f38722y;
        if (c13121z != null) {
            c13121z.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13060A c13060a = this.f38721x;
        if (c13060a != null) {
            c13060a.mo218g(this, aVar, i10);
        }
    }
}
