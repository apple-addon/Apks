package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10583N0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38730H;

    /* JADX INFO: renamed from: L */
    public String f38731L;

    /* JADX INFO: renamed from: M */
    public String f38732M;

    /* JADX INFO: renamed from: Q */
    public String f38733Q;

    /* JADX INFO: renamed from: T */
    public String f38734T;

    /* JADX INFO: renamed from: U */
    public String f38735U;

    /* JADX INFO: renamed from: V */
    public boolean f38736V;

    /* JADX INFO: renamed from: W */
    public Integer f38737W;

    /* JADX INFO: renamed from: X */
    public Integer f38738X;

    /* JADX INFO: renamed from: Y */
    public boolean f38739Y;

    /* JADX INFO: renamed from: Z */
    public boolean f38740Z;

    /* JADX INFO: renamed from: a0 */
    public String f38741a0;

    /* JADX INFO: renamed from: b0 */
    public Boolean f38742b0;

    /* JADX INFO: renamed from: c0 */
    public Integer f38743c0;

    /* JADX INFO: renamed from: d0 */
    public String f38744d0;

    /* JADX INFO: renamed from: e0 */
    public List<C8544u<String, String, String>> f38745e0;

    /* JADX INFO: renamed from: k */
    public ListenNowEpoxyController.C13062C f38746k;

    /* JADX INFO: renamed from: l */
    public ListenNowEpoxyController.C13064E f38747l;

    /* JADX INFO: renamed from: x */
    public ListenNowEpoxyController.C13063D f38748x;

    /* JADX INFO: renamed from: y */
    public String f38749y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        ListenNowEpoxyController.C13063D c13063d = this.f38748x;
        if (c13063d != null) {
            c13063d.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        ListenNowEpoxyController.C13064E c13064e = this.f38747l;
        if (c13064e != null) {
            c13064e.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.explanation, this.f38749y)) {
            throw new IllegalStateException("The attribute explanation was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38730H)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38731L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38732M)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.spotlightTitle, null)) {
            throw new IllegalStateException("The attribute spotlightTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.spotlightSubtitle, null)) {
            throw new IllegalStateException("The attribute spotlightSubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38733Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38734T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38735U)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f38736V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.textColorOverride, this.f38737W)) {
            throw new IllegalStateException("The attribute textColorOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38738X)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplanationVisible, Boolean.valueOf(this.f38739Y))) {
            throw new IllegalStateException("The attribute isExplanationVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(113, Boolean.valueOf(this.f38740Z))) {
            throw new IllegalStateException("The attribute displayLegibilityGradient was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.gradientColorOverride, this.f38741a0)) {
            throw new IllegalStateException("The attribute gradientColorOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isLive, this.f38742b0)) {
            throw new IllegalStateException("The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f38743c0)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.upcomingTime, this.f38744d0)) {
            throw new IllegalStateException("The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f38745e0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10583N0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10583N0 c10583n0 = (C10583N0) abstractC10469w;
        String str = this.f38749y;
        if (str == null ? c10583n0.f38749y != null : !str.equals(c10583n0.f38749y)) {
            viewDataBinding.mo11688j0(C13449BR.explanation, this.f38749y);
        }
        String str2 = this.f38730H;
        if (str2 == null ? c10583n0.f38730H != null : !str2.equals(c10583n0.f38730H)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38730H);
        }
        String str3 = this.f38731L;
        if (str3 == null ? c10583n0.f38731L != null : !str3.equals(c10583n0.f38731L)) {
            viewDataBinding.mo11688j0(26, this.f38731L);
        }
        String str4 = this.f38732M;
        if (str4 == null ? c10583n0.f38732M != null : !str4.equals(c10583n0.f38732M)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38732M);
        }
        String str5 = this.f38733Q;
        if (str5 == null ? c10583n0.f38733Q != null : !str5.equals(c10583n0.f38733Q)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38733Q);
        }
        String str6 = this.f38734T;
        if (str6 == null ? c10583n0.f38734T != null : !str6.equals(c10583n0.f38734T)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38734T);
        }
        String str7 = this.f38735U;
        if (str7 == null ? c10583n0.f38735U != null : !str7.equals(c10583n0.f38735U)) {
            viewDataBinding.mo11688j0(108, this.f38735U);
        }
        boolean z10 = this.f38736V;
        if (z10 != c10583n0.f38736V) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        Integer num = this.f38737W;
        if (num == null ? c10583n0.f38737W != null : !num.equals(c10583n0.f38737W)) {
            viewDataBinding.mo11688j0(C13449BR.textColorOverride, this.f38737W);
        }
        Integer num2 = this.f38738X;
        if (num2 == null ? c10583n0.f38738X != null : !num2.equals(c10583n0.f38738X)) {
            viewDataBinding.mo11688j0(131, this.f38738X);
        }
        boolean z11 = this.f38739Y;
        if (z11 != c10583n0.f38739Y) {
            viewDataBinding.mo11688j0(C13449BR.isExplanationVisible, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38740Z;
        if (z12 != c10583n0.f38740Z) {
            viewDataBinding.mo11688j0(113, Boolean.valueOf(z12));
        }
        String str8 = this.f38741a0;
        if (str8 == null ? c10583n0.f38741a0 != null : !str8.equals(c10583n0.f38741a0)) {
            viewDataBinding.mo11688j0(C13449BR.gradientColorOverride, this.f38741a0);
        }
        Boolean bool = this.f38742b0;
        if (bool == null ? c10583n0.f38742b0 != null : !bool.equals(c10583n0.f38742b0)) {
            viewDataBinding.mo11688j0(C13449BR.isLive, this.f38742b0);
        }
        Integer num3 = this.f38743c0;
        if (num3 == null ? c10583n0.f38743c0 != null : !num3.equals(c10583n0.f38743c0)) {
            viewDataBinding.mo11688j0(323, this.f38743c0);
        }
        String str9 = this.f38744d0;
        if (str9 == null ? c10583n0.f38744d0 != null : !str9.equals(c10583n0.f38744d0)) {
            viewDataBinding.mo11688j0(C13449BR.upcomingTime, this.f38744d0);
        }
        List<C8544u<String, String, String>> list = this.f38745e0;
        List<C8544u<String, String, String>> list2 = c10583n0.f38745e0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(41, this.f38745e0);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13062C c13062c = this.f38746k;
        if (c13062c != null) {
            c13062c.onModelBound(this, aVar, i10);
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
        List<C8544u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C10583N0) && super.equals(obj)) {
                C10583N0 c10583n0 = (C10583N0) obj;
                if ((this.f38746k == null) == (c10583n0.f38746k == null)) {
                    if ((this.f38747l == null) == (c10583n0.f38747l == null)) {
                        if ((this.f38748x == null) == (c10583n0.f38748x == null) && ((str = this.f38749y) == null ? c10583n0.f38749y == null : str.equals(c10583n0.f38749y)) && ((str2 = this.f38730H) == null ? c10583n0.f38730H == null : str2.equals(c10583n0.f38730H)) && ((str3 = this.f38731L) == null ? c10583n0.f38731L == null : str3.equals(c10583n0.f38731L)) && ((str4 = this.f38732M) == null ? c10583n0.f38732M == null : str4.equals(c10583n0.f38732M)) && ((str5 = this.f38733Q) == null ? c10583n0.f38733Q == null : str5.equals(c10583n0.f38733Q)) && ((str6 = this.f38734T) == null ? c10583n0.f38734T == null : str6.equals(c10583n0.f38734T)) && ((str7 = this.f38735U) == null ? c10583n0.f38735U == null : str7.equals(c10583n0.f38735U)) && this.f38736V == c10583n0.f38736V && ((num = this.f38737W) == null ? c10583n0.f38737W == null : num.equals(c10583n0.f38737W)) && ((num2 = this.f38738X) == null ? c10583n0.f38738X == null : num2.equals(c10583n0.f38738X)) && this.f38739Y == c10583n0.f38739Y && this.f38740Z == c10583n0.f38740Z && ((str8 = this.f38741a0) == null ? c10583n0.f38741a0 == null : str8.equals(c10583n0.f38741a0)) && ((bool = this.f38742b0) == null ? c10583n0.f38742b0 == null : bool.equals(c10583n0.f38742b0)) && ((num3 = this.f38743c0) == null ? c10583n0.f38743c0 == null : num3.equals(c10583n0.f38743c0)) && ((str9 = this.f38744d0) == null ? c10583n0.f38744d0 == null : str9.equals(c10583n0.f38744d0)) && ((list = this.f38745e0) == null ? c10583n0.f38745e0 == null : list.equals(c10583n0.f38745e0))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38746k != null ? 1 : 0)) * 961) + (this.f38747l != null ? 1 : 0)) * 31) + (this.f38748x == null ? 0 : 1)) * 31;
        String str = this.f38749y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38730H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38731L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38732M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 29791;
        String str5 = this.f38733Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f38734T;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f38735U;
        int iHashCode8 = (((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.f38736V ? 1 : 0)) * 31;
        Integer num = this.f38737W;
        int iHashCode9 = (iHashCode8 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f38738X;
        int iHashCode10 = (((((iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f38739Y ? 1 : 0)) * 31) + (this.f38740Z ? 1 : 0)) * 31;
        String str8 = this.f38741a0;
        int iHashCode11 = (iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Boolean bool = this.f38742b0;
        int iHashCode12 = (iHashCode11 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num3 = this.f38743c0;
        int iHashCode13 = (iHashCode12 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str9 = this.f38744d0;
        int iHashCode14 = (iHashCode13 + (str9 != null ? str9.hashCode() : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f38745e0;
        return iHashCode14 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.power_swoosh_container_b;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "PowerSwooshContainerBBindingModel_{explanation=" + this.f38749y + ", imageUrl=" + this.f38730H + ", artworkBGColor=" + this.f38731L + ", videoAssetUrl=" + this.f38732M + ", spotlightTitle=null, spotlightSubtitle=null, title=" + this.f38733Q + ", subtitle=" + this.f38734T + ", description=" + this.f38735U + ", isExplicit=" + this.f38736V + ", textColorOverride=" + this.f38737W + ", entityType=" + this.f38738X + ", isExplanationVisible=" + this.f38739Y + ", displayLegibilityGradient=" + this.f38740Z + ", gradientColorOverride=" + this.f38741a0 + ", isLive=" + this.f38742b0 + ", placeholderId=" + this.f38743c0 + ", upcomingTime=" + this.f38744d0 + ", badgeProfileAttributesList=" + this.f38745e0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13063D c13063d = this.f38748x;
        if (c13063d != null) {
            c13063d.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13064E c13064e = this.f38747l;
        if (c13064e != null) {
            c13064e.mo218g(this, aVar, i10);
        }
    }
}
