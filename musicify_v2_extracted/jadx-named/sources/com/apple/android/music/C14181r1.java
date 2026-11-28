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

/* JADX INFO: renamed from: com.apple.android.music.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C14181r1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f49284H;

    /* JADX INFO: renamed from: L */
    public String f49285L;

    /* JADX INFO: renamed from: M */
    public Integer f49286M;

    /* JADX INFO: renamed from: Q */
    public boolean f49287Q;

    /* JADX INFO: renamed from: T */
    public Boolean f49288T;

    /* JADX INFO: renamed from: U */
    public String f49289U;

    /* JADX INFO: renamed from: V */
    public List<C8544u<String, String, String>> f49290V;

    /* JADX INFO: renamed from: k */
    public ListenNowEpoxyController.C13083X f49291k;

    /* JADX INFO: renamed from: l */
    public ListenNowEpoxyController.C13084Y f49292l;

    /* JADX INFO: renamed from: x */
    public String f49293x;

    /* JADX INFO: renamed from: y */
    public String f49294y;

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
        ListenNowEpoxyController.C13084Y c13084y = this.f49292l;
        if (c13084y != null) {
            c13084y.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f49293x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f49294y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f49284H)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.notes, this.f49285L)) {
            throw new IllegalStateException("The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f49286M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(113, Boolean.valueOf(this.f49287Q))) {
            throw new IllegalStateException("The attribute displayLegibilityGradient was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isLive, this.f49288T)) {
            throw new IllegalStateException("The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.upcomingTime, this.f49289U)) {
            throw new IllegalStateException("The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f49290V)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C14181r1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C14181r1 c14181r1 = (C14181r1) abstractC10469w;
        String str = this.f49293x;
        if (str == null ? c14181r1.f49293x != null : !str.equals(c14181r1.f49293x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f49293x);
        }
        String str2 = this.f49294y;
        if (str2 == null ? c14181r1.f49294y != null : !str2.equals(c14181r1.f49294y)) {
            viewDataBinding.mo11688j0(26, this.f49294y);
        }
        String str3 = this.f49284H;
        if (str3 == null ? c14181r1.f49284H != null : !str3.equals(c14181r1.f49284H)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f49284H);
        }
        String str4 = this.f49285L;
        if (str4 == null ? c14181r1.f49285L != null : !str4.equals(c14181r1.f49285L)) {
            viewDataBinding.mo11688j0(C13449BR.notes, this.f49285L);
        }
        Integer num = this.f49286M;
        if (num == null ? c14181r1.f49286M != null : !num.equals(c14181r1.f49286M)) {
            viewDataBinding.mo11688j0(131, this.f49286M);
        }
        boolean z10 = this.f49287Q;
        if (z10 != c14181r1.f49287Q) {
            viewDataBinding.mo11688j0(113, Boolean.valueOf(z10));
        }
        Boolean bool = this.f49288T;
        if (bool == null ? c14181r1.f49288T != null : !bool.equals(c14181r1.f49288T)) {
            viewDataBinding.mo11688j0(C13449BR.isLive, this.f49288T);
        }
        String str5 = this.f49289U;
        if (str5 == null ? c14181r1.f49289U != null : !str5.equals(c14181r1.f49289U)) {
            viewDataBinding.mo11688j0(C13449BR.upcomingTime, this.f49289U);
        }
        List<C8544u<String, String, String>> list = this.f49290V;
        List<C8544u<String, String, String>> list2 = c14181r1.f49290V;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(41, this.f49290V);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13083X c13083x = this.f49291k;
        if (c13083x != null) {
            c13083x.onModelBound(this, aVar, i10);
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
        Integer num;
        Boolean bool;
        String str5;
        List<C8544u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C14181r1) && super.equals(obj)) {
                C14181r1 c14181r1 = (C14181r1) obj;
                if ((this.f49291k == null) == (c14181r1.f49291k == null)) {
                    if ((this.f49292l == null) == (c14181r1.f49292l == null) && ((str = this.f49293x) == null ? c14181r1.f49293x == null : str.equals(c14181r1.f49293x)) && ((str2 = this.f49294y) == null ? c14181r1.f49294y == null : str2.equals(c14181r1.f49294y)) && ((str3 = this.f49284H) == null ? c14181r1.f49284H == null : str3.equals(c14181r1.f49284H)) && ((str4 = this.f49285L) == null ? c14181r1.f49285L == null : str4.equals(c14181r1.f49285L)) && ((num = this.f49286M) == null ? c14181r1.f49286M == null : num.equals(c14181r1.f49286M)) && this.f49287Q == c14181r1.f49287Q && ((bool = this.f49288T) == null ? c14181r1.f49288T == null : bool.equals(c14181r1.f49288T)) && ((str5 = this.f49289U) == null ? c14181r1.f49289U == null : str5.equals(c14181r1.f49289U)) && ((list = this.f49290V) == null ? c14181r1.f49290V == null : list.equals(c14181r1.f49290V))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f49291k != null ? 1 : 0)) * 961) + (this.f49292l == null ? 0 : 1)) * 961;
        String str = this.f49293x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f49294y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f49284H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f49285L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f49286M;
        int iHashCode6 = (((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + (this.f49287Q ? 1 : 0)) * 31;
        Boolean bool = this.f49288T;
        int iHashCode7 = (iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str5 = this.f49289U;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f49290V;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.super_hero_container_a;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SuperHeroContainerABindingModel_{imageUrl=" + this.f49293x + ", artworkBGColor=" + this.f49294y + ", videoAssetUrl=" + this.f49284H + ", notes=" + this.f49285L + ", entityType=" + this.f49286M + ", displayLegibilityGradient=" + this.f49287Q + ", isLive=" + this.f49288T + ", upcomingTime=" + this.f49289U + ", badgeProfileAttributesList=" + this.f49290V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13084Y c13084y = this.f49292l;
        if (c13084y != null) {
            c13084y.mo218g(this, aVar, i10);
        }
    }
}
