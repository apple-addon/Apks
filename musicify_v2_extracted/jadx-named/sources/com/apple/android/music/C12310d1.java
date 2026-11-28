package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12310d1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f44186H;

    /* JADX INFO: renamed from: L */
    public String f44187L;

    /* JADX INFO: renamed from: M */
    public String f44188M;

    /* JADX INFO: renamed from: Q */
    public Integer f44189Q;

    /* JADX INFO: renamed from: T */
    public float f44190T;

    /* JADX INFO: renamed from: U */
    public boolean f44191U;

    /* JADX INFO: renamed from: V */
    public String f44192V;

    /* JADX INFO: renamed from: W */
    public String f44193W;

    /* JADX INFO: renamed from: k */
    public EditorialGroupingEpoxyController.C12408j f44194k;

    /* JADX INFO: renamed from: l */
    public EditorialGroupingEpoxyController.C12409k f44195l;

    /* JADX INFO: renamed from: x */
    public String f44196x;

    /* JADX INFO: renamed from: y */
    public String f44197y;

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
        EditorialGroupingEpoxyController.C12409k c12409k = this.f44195l;
        if (c12409k != null) {
            c12409k.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f44196x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f44197y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f44186H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.tagline, null)) {
            throw new IllegalStateException("The attribute tagline was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f44187L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, this.f44188M)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f44189Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f44190T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showcaseFootnoteVisibility, Boolean.valueOf(this.f44191U))) {
            throw new IllegalStateException("The attribute showcaseFootnoteVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.secondarySubTitle, null)) {
            throw new IllegalStateException("The attribute secondarySubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showcaseFootnote, this.f44192V)) {
            throw new IllegalStateException("The attribute showcaseFootnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(368, this.f44193W)) {
            throw new IllegalStateException("The attribute secondaryImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12310d1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12310d1 c12310d1 = (C12310d1) abstractC10469w;
        String str = this.f44196x;
        if (str == null ? c12310d1.f44196x != null : !str.equals(c12310d1.f44196x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f44196x);
        }
        String str2 = this.f44197y;
        if (str2 == null ? c12310d1.f44197y != null : !str2.equals(c12310d1.f44197y)) {
            viewDataBinding.mo11688j0(26, this.f44197y);
        }
        String str3 = this.f44186H;
        if (str3 == null ? c12310d1.f44186H != null : !str3.equals(c12310d1.f44186H)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f44186H);
        }
        String str4 = this.f44187L;
        if (str4 == null ? c12310d1.f44187L != null : !str4.equals(c12310d1.f44187L)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f44187L);
        }
        String str5 = this.f44188M;
        if (str5 == null ? c12310d1.f44188M != null : !str5.equals(c12310d1.f44188M)) {
            viewDataBinding.mo11688j0(68, this.f44188M);
        }
        Integer num = this.f44189Q;
        if (num == null ? c12310d1.f44189Q != null : !num.equals(c12310d1.f44189Q)) {
            viewDataBinding.mo11688j0(131, this.f44189Q);
        }
        if (Float.compare(c12310d1.f44190T, this.f44190T) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f44190T));
        }
        boolean z10 = this.f44191U;
        if (z10 != c12310d1.f44191U) {
            viewDataBinding.mo11688j0(C13449BR.showcaseFootnoteVisibility, Boolean.valueOf(z10));
        }
        String str6 = this.f44192V;
        if (str6 == null ? c12310d1.f44192V != null : !str6.equals(c12310d1.f44192V)) {
            viewDataBinding.mo11688j0(C13449BR.showcaseFootnote, this.f44192V);
        }
        String str7 = this.f44193W;
        String str8 = c12310d1.f44193W;
        if (str7 != null) {
            if (str7.equals(str8)) {
                return;
            }
        } else if (str8 == null) {
            return;
        }
        viewDataBinding.mo11688j0(368, this.f44193W);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        EditorialGroupingEpoxyController.C12408j c12408j = this.f44194k;
        if (c12408j != null) {
            c12408j.onModelBound(this, aVar, i10);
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
        Integer num;
        String str6;
        String str7;
        if (obj != this) {
            if ((obj instanceof C12310d1) && super.equals(obj)) {
                C12310d1 c12310d1 = (C12310d1) obj;
                if ((this.f44194k == null) == (c12310d1.f44194k == null)) {
                    if ((this.f44195l == null) == (c12310d1.f44195l == null) && ((str = this.f44196x) == null ? c12310d1.f44196x == null : str.equals(c12310d1.f44196x)) && ((str2 = this.f44197y) == null ? c12310d1.f44197y == null : str2.equals(c12310d1.f44197y)) && ((str3 = this.f44186H) == null ? c12310d1.f44186H == null : str3.equals(c12310d1.f44186H)) && ((str4 = this.f44187L) == null ? c12310d1.f44187L == null : str4.equals(c12310d1.f44187L)) && ((str5 = this.f44188M) == null ? c12310d1.f44188M == null : str5.equals(c12310d1.f44188M)) && ((num = this.f44189Q) == null ? c12310d1.f44189Q == null : num.equals(c12310d1.f44189Q)) && Float.compare(c12310d1.f44190T, this.f44190T) == 0 && this.f44191U == c12310d1.f44191U && ((str6 = this.f44192V) == null ? c12310d1.f44192V == null : str6.equals(c12310d1.f44192V)) && ((str7 = this.f44193W) == null ? c12310d1.f44193W == null : str7.equals(c12310d1.f44193W))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f44194k != null ? 1 : 0)) * 961) + (this.f44195l == null ? 0 : 1)) * 961;
        String str = this.f44196x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44197y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.f44186H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 961;
        String str4 = this.f44187L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f44188M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num = this.f44189Q;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        float f10 = this.f44190T;
        int iFloatToIntBits = (((iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f44191U ? 1 : 0)) * 961;
        String str6 = this.f44192V;
        int iHashCode8 = (iFloatToIntBits + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f44193W;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.showcase_hero_list_view;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ShowcaseHeroListViewBindingModel_{imageUrl=" + this.f44196x + ", artworkBGColor=" + this.f44197y + ", placeholderId=null, title=" + this.f44186H + ", tagline=null, subtitle=" + this.f44187L + ", caption=" + this.f44188M + ", entityType=" + this.f44189Q + ", imageAspectRatio=" + this.f44190T + ", showcaseFootnoteVisibility=" + this.f44191U + ", secondarySubTitle=null, showcaseFootnote=" + this.f44192V + ", secondaryImageUrl=" + this.f44193W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        EditorialGroupingEpoxyController.C12409k c12409k = this.f44195l;
        if (c12409k != null) {
            c12409k.mo218g(this, aVar, i10);
        }
    }
}
