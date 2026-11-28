package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14096j;
import com.apple.android.music.profiles.C14098k;

/* JADX INFO: renamed from: com.apple.android.music.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13213m0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f46567H;

    /* JADX INFO: renamed from: L */
    public String f46568L;

    /* JADX INFO: renamed from: M */
    public String f46569M;

    /* JADX INFO: renamed from: Q */
    public Integer f46570Q;

    /* JADX INFO: renamed from: T */
    public float f46571T;

    /* JADX INFO: renamed from: U */
    public boolean f46572U;

    /* JADX INFO: renamed from: V */
    public boolean f46573V;

    /* JADX INFO: renamed from: k */
    public C14096j f46574k;

    /* JADX INFO: renamed from: l */
    public C14098k f46575l;

    /* JADX INFO: renamed from: x */
    public String f46576x;

    /* JADX INFO: renamed from: y */
    public String f46577y;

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
        C14098k c14098k = this.f46575l;
        if (c14098k != null) {
            c14098k.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f46576x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f46577y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, this.f46567H)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f46568L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, null)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f46569M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.footnote, null)) {
            throw new IllegalStateException("The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f46570Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f46571T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f46572U))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f46573V))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C13213m0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C13213m0 c13213m0 = (C13213m0) abstractC10469w;
        String str = this.f46576x;
        if (str == null ? c13213m0.f46576x != null : !str.equals(c13213m0.f46576x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f46576x);
        }
        String str2 = this.f46577y;
        if (str2 == null ? c13213m0.f46577y != null : !str2.equals(c13213m0.f46577y)) {
            viewDataBinding.mo11688j0(26, this.f46577y);
        }
        String str3 = this.f46567H;
        if (str3 == null ? c13213m0.f46567H != null : !str3.equals(c13213m0.f46567H)) {
            viewDataBinding.mo11688j0(68, this.f46567H);
        }
        String str4 = this.f46568L;
        if (str4 == null ? c13213m0.f46568L != null : !str4.equals(c13213m0.f46568L)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f46568L);
        }
        String str5 = this.f46569M;
        if (str5 == null ? c13213m0.f46569M != null : !str5.equals(c13213m0.f46569M)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f46569M);
        }
        Integer num = this.f46570Q;
        if (num == null ? c13213m0.f46570Q != null : !num.equals(c13213m0.f46570Q)) {
            viewDataBinding.mo11688j0(131, this.f46570Q);
        }
        if (Float.compare(c13213m0.f46571T, this.f46571T) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f46571T));
        }
        boolean z10 = this.f46572U;
        if (z10 != c13213m0.f46572U) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f46573V;
        if (z11 != c13213m0.f46573V) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14096j c14096j = this.f46574k;
        if (c14096j != null) {
            c14096j.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C13213m0) && super.equals(obj)) {
                C13213m0 c13213m0 = (C13213m0) obj;
                if ((this.f46574k == null) == (c13213m0.f46574k == null)) {
                    if ((this.f46575l == null) == (c13213m0.f46575l == null) && ((str = this.f46576x) == null ? c13213m0.f46576x == null : str.equals(c13213m0.f46576x)) && ((str2 = this.f46577y) == null ? c13213m0.f46577y == null : str2.equals(c13213m0.f46577y)) && ((str3 = this.f46567H) == null ? c13213m0.f46567H == null : str3.equals(c13213m0.f46567H)) && ((str4 = this.f46568L) == null ? c13213m0.f46568L == null : str4.equals(c13213m0.f46568L)) && ((str5 = this.f46569M) == null ? c13213m0.f46569M == null : str5.equals(c13213m0.f46569M)) && ((num = this.f46570Q) == null ? c13213m0.f46570Q == null : num.equals(c13213m0.f46570Q)) && Float.compare(c13213m0.f46571T, this.f46571T) == 0 && this.f46572U == c13213m0.f46572U && this.f46573V == c13213m0.f46573V) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f46574k != null ? 1 : 0)) * 961) + (this.f46575l == null ? 0 : 1)) * 961;
        String str = this.f46576x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f46577y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 29791;
        String str3 = this.f46567H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f46568L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 961;
        String str5 = this.f46569M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 961;
        Integer num = this.f46570Q;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        float f10 = this.f46571T;
        return ((((iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f46572U ? 1 : 0)) * 31) + (this.f46573V ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.large_list_d3;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "LargeListD3BindingModel_{imageUrl=" + this.f46576x + ", artworkBGColor=" + this.f46577y + ", placeholderId=null, artworkShapeType=null, caption=" + this.f46567H + ", title=" + this.f46568L + ", position=null, subtitle=" + this.f46569M + ", footnote=null, entityType=" + this.f46570Q + ", imageAspectRatio=" + this.f46571T + ", isExplicit=" + this.f46572U + ", isFavorite=" + this.f46573V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14098k c14098k = this.f46575l;
        if (c14098k != null) {
            c14098k.mo218g(this, aVar, i10);
        }
    }
}
