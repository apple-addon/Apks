package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class N0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38108H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38109L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38110M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f38111Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f38112T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f38113U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f38114V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Integer f38115W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Integer f38116X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f38117Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f38118Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f38119a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f38120b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Integer f38121c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f38122d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f38123e0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListenNowEpoxyController.C f38124k;
    public ListenNowEpoxyController.E l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListenNowEpoxyController.D f38125x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38126y;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        ListenNowEpoxyController.D d10 = this.f38125x;
        if (d10 != null) {
            d10.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        ListenNowEpoxyController.E e10 = this.l;
        if (e10 != null) {
            e10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.explanation, this.f38126y)) {
            throw new IllegalStateException("The attribute explanation was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f38108H)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38109L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f38110M)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.spotlightTitle, null)) {
            throw new IllegalStateException("The attribute spotlightTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.spotlightSubtitle, null)) {
            throw new IllegalStateException("The attribute spotlightSubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38111Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38112T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38113U)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38114V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.textColorOverride, this.f38115W)) {
            throw new IllegalStateException("The attribute textColorOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38116X)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplanationVisible, Boolean.valueOf(this.f38117Y))) {
            throw new IllegalStateException("The attribute isExplanationVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(113, Boolean.valueOf(this.f38118Z))) {
            throw new IllegalStateException("The attribute displayLegibilityGradient was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.gradientColorOverride, this.f38119a0)) {
            throw new IllegalStateException("The attribute gradientColorOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isLive, this.f38120b0)) {
            throw new IllegalStateException("The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38121c0)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.upcomingTime, this.f38122d0)) {
            throw new IllegalStateException("The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f38123e0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof N0)) {
            K(viewDataBinding);
            return;
        }
        N0 n10 = (N0) abstractC3245w;
        String str = this.f38126y;
        if (str == null ? n10.f38126y != null : !str.equals(n10.f38126y)) {
            viewDataBinding.j0(BR.explanation, this.f38126y);
        }
        String str2 = this.f38108H;
        if (str2 == null ? n10.f38108H != null : !str2.equals(n10.f38108H)) {
            viewDataBinding.j0(BR.imageUrl, this.f38108H);
        }
        String str3 = this.f38109L;
        if (str3 == null ? n10.f38109L != null : !str3.equals(n10.f38109L)) {
            viewDataBinding.j0(26, this.f38109L);
        }
        String str4 = this.f38110M;
        if (str4 == null ? n10.f38110M != null : !str4.equals(n10.f38110M)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f38110M);
        }
        String str5 = this.f38111Q;
        if (str5 == null ? n10.f38111Q != null : !str5.equals(n10.f38111Q)) {
            viewDataBinding.j0(BR.title, this.f38111Q);
        }
        String str6 = this.f38112T;
        if (str6 == null ? n10.f38112T != null : !str6.equals(n10.f38112T)) {
            viewDataBinding.j0(BR.subtitle, this.f38112T);
        }
        String str7 = this.f38113U;
        if (str7 == null ? n10.f38113U != null : !str7.equals(n10.f38113U)) {
            viewDataBinding.j0(108, this.f38113U);
        }
        boolean z10 = this.f38114V;
        if (z10 != n10.f38114V) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        Integer num = this.f38115W;
        if (num == null ? n10.f38115W != null : !num.equals(n10.f38115W)) {
            viewDataBinding.j0(BR.textColorOverride, this.f38115W);
        }
        Integer num2 = this.f38116X;
        if (num2 == null ? n10.f38116X != null : !num2.equals(n10.f38116X)) {
            viewDataBinding.j0(131, this.f38116X);
        }
        boolean z11 = this.f38117Y;
        if (z11 != n10.f38117Y) {
            viewDataBinding.j0(BR.isExplanationVisible, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38118Z;
        if (z12 != n10.f38118Z) {
            viewDataBinding.j0(113, Boolean.valueOf(z12));
        }
        String str8 = this.f38119a0;
        if (str8 == null ? n10.f38119a0 != null : !str8.equals(n10.f38119a0)) {
            viewDataBinding.j0(BR.gradientColorOverride, this.f38119a0);
        }
        Boolean bool = this.f38120b0;
        if (bool == null ? n10.f38120b0 != null : !bool.equals(n10.f38120b0)) {
            viewDataBinding.j0(BR.isLive, this.f38120b0);
        }
        Integer num3 = this.f38121c0;
        if (num3 == null ? n10.f38121c0 != null : !num3.equals(n10.f38121c0)) {
            viewDataBinding.j0(323, this.f38121c0);
        }
        String str9 = this.f38122d0;
        if (str9 == null ? n10.f38122d0 != null : !str9.equals(n10.f38122d0)) {
            viewDataBinding.j0(BR.upcomingTime, this.f38122d0);
        }
        List<p020ai.u<String, String, String>> list = this.f38123e0;
        List<p020ai.u<String, String, String>> list2 = n10.f38123e0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.j0(41, this.f38123e0);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.C c10 = this.f38124k;
        if (c10 != null) {
            c10.onModelBound(this, aVar, i10);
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
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        Integer num2;
        String str8;
        Boolean bool;
        Integer num3;
        String str9;
        List<p020ai.u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof N0) && super.equals(obj)) {
                N0 n10 = (N0) obj;
                if ((this.f38124k == null) == (n10.f38124k == null)) {
                    if ((this.l == null) == (n10.l == null)) {
                        if ((this.f38125x == null) == (n10.f38125x == null) && ((str = this.f38126y) == null ? n10.f38126y == null : str.equals(n10.f38126y)) && ((str2 = this.f38108H) == null ? n10.f38108H == null : str2.equals(n10.f38108H)) && ((str3 = this.f38109L) == null ? n10.f38109L == null : str3.equals(n10.f38109L)) && ((str4 = this.f38110M) == null ? n10.f38110M == null : str4.equals(n10.f38110M)) && ((str5 = this.f38111Q) == null ? n10.f38111Q == null : str5.equals(n10.f38111Q)) && ((str6 = this.f38112T) == null ? n10.f38112T == null : str6.equals(n10.f38112T)) && ((str7 = this.f38113U) == null ? n10.f38113U == null : str7.equals(n10.f38113U)) && this.f38114V == n10.f38114V && ((num = this.f38115W) == null ? n10.f38115W == null : num.equals(n10.f38115W)) && ((num2 = this.f38116X) == null ? n10.f38116X == null : num2.equals(n10.f38116X)) && this.f38117Y == n10.f38117Y && this.f38118Z == n10.f38118Z && ((str8 = this.f38119a0) == null ? n10.f38119a0 == null : str8.equals(n10.f38119a0)) && ((bool = this.f38120b0) == null ? n10.f38120b0 == null : bool.equals(n10.f38120b0)) && ((num3 = this.f38121c0) == null ? n10.f38121c0 == null : num3.equals(n10.f38121c0)) && ((str9 = this.f38122d0) == null ? n10.f38122d0 == null : str9.equals(n10.f38122d0)) && ((list = this.f38123e0) == null ? n10.f38123e0 == null : list.equals(n10.f38123e0))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38124k != null ? 1 : 0)) * 961) + (this.l != null ? 1 : 0)) * 31) + (this.f38125x == null ? 0 : 1)) * 31;
        String str = this.f38126y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38108H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38109L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38110M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 29791;
        String str5 = this.f38111Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f38112T;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f38113U;
        int iHashCode8 = (((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.f38114V ? 1 : 0)) * 31;
        Integer num = this.f38115W;
        int iHashCode9 = (iHashCode8 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f38116X;
        int iHashCode10 = (((((iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f38117Y ? 1 : 0)) * 31) + (this.f38118Z ? 1 : 0)) * 31;
        String str8 = this.f38119a0;
        int iHashCode11 = (iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Boolean bool = this.f38120b0;
        int iHashCode12 = (iHashCode11 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num3 = this.f38121c0;
        int iHashCode13 = (iHashCode12 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str9 = this.f38122d0;
        int iHashCode14 = (iHashCode13 + (str9 != null ? str9.hashCode() : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f38123e0;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.power_swoosh_container_b;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "PowerSwooshContainerBBindingModel_{explanation=" + this.f38126y + ", imageUrl=" + this.f38108H + ", artworkBGColor=" + this.f38109L + ", videoAssetUrl=" + this.f38110M + ", spotlightTitle=null, spotlightSubtitle=null, title=" + this.f38111Q + ", subtitle=" + this.f38112T + ", description=" + this.f38113U + ", isExplicit=" + this.f38114V + ", textColorOverride=" + this.f38115W + ", entityType=" + this.f38116X + ", isExplanationVisible=" + this.f38117Y + ", displayLegibilityGradient=" + this.f38118Z + ", gradientColorOverride=" + this.f38119a0 + ", isLive=" + this.f38120b0 + ", placeholderId=" + this.f38121c0 + ", upcomingTime=" + this.f38122d0 + ", badgeProfileAttributesList=" + this.f38123e0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.D d10 = this.f38125x;
        if (d10 != null) {
            d10.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.E e10 = this.l;
        if (e10 != null) {
            e10.g(this, aVar, i10);
        }
    }
}
