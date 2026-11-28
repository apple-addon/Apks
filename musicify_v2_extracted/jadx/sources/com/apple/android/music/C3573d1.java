package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3573d1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f42977H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f42978L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f42979M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f42980Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f42981T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f42982U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f42983V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f42984W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EditorialGroupingEpoxyController.j f42985k;
    public EditorialGroupingEpoxyController.k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f42986x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f42987y;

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
        EditorialGroupingEpoxyController.k kVar = this.l;
        if (kVar != null) {
            kVar.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f42986x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f42987y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f42977H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.tagline, null)) {
            throw new IllegalStateException("The attribute tagline was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f42978L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, this.f42979M)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f42980Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f42981T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showcaseFootnoteVisibility, Boolean.valueOf(this.f42982U))) {
            throw new IllegalStateException("The attribute showcaseFootnoteVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.secondarySubTitle, null)) {
            throw new IllegalStateException("The attribute secondarySubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showcaseFootnote, this.f42983V)) {
            throw new IllegalStateException("The attribute showcaseFootnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(368, this.f42984W)) {
            throw new IllegalStateException("The attribute secondaryImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3573d1)) {
            K(viewDataBinding);
            return;
        }
        C3573d1 c3573d1 = (C3573d1) abstractC3245w;
        String str = this.f42986x;
        if (str == null ? c3573d1.f42986x != null : !str.equals(c3573d1.f42986x)) {
            viewDataBinding.j0(BR.imageUrl, this.f42986x);
        }
        String str2 = this.f42987y;
        if (str2 == null ? c3573d1.f42987y != null : !str2.equals(c3573d1.f42987y)) {
            viewDataBinding.j0(26, this.f42987y);
        }
        String str3 = this.f42977H;
        if (str3 == null ? c3573d1.f42977H != null : !str3.equals(c3573d1.f42977H)) {
            viewDataBinding.j0(BR.title, this.f42977H);
        }
        String str4 = this.f42978L;
        if (str4 == null ? c3573d1.f42978L != null : !str4.equals(c3573d1.f42978L)) {
            viewDataBinding.j0(BR.subtitle, this.f42978L);
        }
        String str5 = this.f42979M;
        if (str5 == null ? c3573d1.f42979M != null : !str5.equals(c3573d1.f42979M)) {
            viewDataBinding.j0(68, this.f42979M);
        }
        Integer num = this.f42980Q;
        if (num == null ? c3573d1.f42980Q != null : !num.equals(c3573d1.f42980Q)) {
            viewDataBinding.j0(131, this.f42980Q);
        }
        if (Float.compare(c3573d1.f42981T, this.f42981T) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f42981T));
        }
        boolean z10 = this.f42982U;
        if (z10 != c3573d1.f42982U) {
            viewDataBinding.j0(BR.showcaseFootnoteVisibility, Boolean.valueOf(z10));
        }
        String str6 = this.f42983V;
        if (str6 == null ? c3573d1.f42983V != null : !str6.equals(c3573d1.f42983V)) {
            viewDataBinding.j0(BR.showcaseFootnote, this.f42983V);
        }
        String str7 = this.f42984W;
        String str8 = c3573d1.f42984W;
        if (str7 != null) {
            if (str7.equals(str8)) {
                return;
            }
        } else if (str8 == null) {
            return;
        }
        viewDataBinding.j0(368, this.f42984W);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        EditorialGroupingEpoxyController.j jVar = this.f42985k;
        if (jVar != null) {
            jVar.onModelBound(this, aVar, i10);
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
        Integer num;
        String str6;
        String str7;
        if (obj != this) {
            if ((obj instanceof C3573d1) && super.equals(obj)) {
                C3573d1 c3573d1 = (C3573d1) obj;
                if ((this.f42985k == null) == (c3573d1.f42985k == null)) {
                    if ((this.l == null) == (c3573d1.l == null) && ((str = this.f42986x) == null ? c3573d1.f42986x == null : str.equals(c3573d1.f42986x)) && ((str2 = this.f42987y) == null ? c3573d1.f42987y == null : str2.equals(c3573d1.f42987y)) && ((str3 = this.f42977H) == null ? c3573d1.f42977H == null : str3.equals(c3573d1.f42977H)) && ((str4 = this.f42978L) == null ? c3573d1.f42978L == null : str4.equals(c3573d1.f42978L)) && ((str5 = this.f42979M) == null ? c3573d1.f42979M == null : str5.equals(c3573d1.f42979M)) && ((num = this.f42980Q) == null ? c3573d1.f42980Q == null : num.equals(c3573d1.f42980Q)) && Float.compare(c3573d1.f42981T, this.f42981T) == 0 && this.f42982U == c3573d1.f42982U && ((str6 = this.f42983V) == null ? c3573d1.f42983V == null : str6.equals(c3573d1.f42983V)) && ((str7 = this.f42984W) == null ? c3573d1.f42984W == null : str7.equals(c3573d1.f42984W))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f42985k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f42986x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f42987y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.f42977H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 961;
        String str4 = this.f42978L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f42979M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num = this.f42980Q;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        float f10 = this.f42981T;
        int iFloatToIntBits = (((iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f42982U ? 1 : 0)) * 961;
        String str6 = this.f42983V;
        int iHashCode8 = (iFloatToIntBits + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f42984W;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.showcase_hero_list_view;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ShowcaseHeroListViewBindingModel_{imageUrl=" + this.f42986x + ", artworkBGColor=" + this.f42987y + ", placeholderId=null, title=" + this.f42977H + ", tagline=null, subtitle=" + this.f42978L + ", caption=" + this.f42979M + ", entityType=" + this.f42980Q + ", imageAspectRatio=" + this.f42981T + ", showcaseFootnoteVisibility=" + this.f42982U + ", secondarySubTitle=null, showcaseFootnote=" + this.f42983V + ", secondaryImageUrl=" + this.f42984W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        EditorialGroupingEpoxyController.k kVar = this.l;
        if (kVar != null) {
            kVar.g(this, aVar, i10);
        }
    }
}
