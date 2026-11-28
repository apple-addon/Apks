package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14112t;
import com.apple.android.music.profiles.C14113u;

/* JADX INFO: renamed from: com.apple.android.music.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13214m1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f46578H;

    /* JADX INFO: renamed from: L */
    public String f46579L;

    /* JADX INFO: renamed from: M */
    public String f46580M;

    /* JADX INFO: renamed from: Q */
    public boolean f46581Q;

    /* JADX INFO: renamed from: T */
    public boolean f46582T;

    /* JADX INFO: renamed from: k */
    public C14112t f46583k;

    /* JADX INFO: renamed from: l */
    public C14113u f46584l;

    /* JADX INFO: renamed from: x */
    public float f46585x;

    /* JADX INFO: renamed from: y */
    public String f46586y;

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
        C14113u c14113u = this.f46584l;
        if (c14113u != null) {
            c14113u.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f46585x))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f46586y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f46578H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f46579L)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f46580M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f46581Q))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f46582T))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C13214m1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C13214m1 c13214m1 = (C13214m1) abstractC10469w;
        if (Float.compare(c13214m1.f46585x, this.f46585x) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f46585x));
        }
        String str = this.f46586y;
        if (str == null ? c13214m1.f46586y != null : !str.equals(c13214m1.f46586y)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f46586y);
        }
        String str2 = this.f46578H;
        if (str2 == null ? c13214m1.f46578H != null : !str2.equals(c13214m1.f46578H)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f46578H);
        }
        String str3 = this.f46579L;
        if (str3 == null ? c13214m1.f46579L != null : !str3.equals(c13214m1.f46579L)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f46579L);
        }
        String str4 = this.f46580M;
        if (str4 == null ? c13214m1.f46580M != null : !str4.equals(c13214m1.f46580M)) {
            viewDataBinding.mo11688j0(26, this.f46580M);
        }
        boolean z10 = this.f46581Q;
        if (z10 != c13214m1.f46581Q) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f46582T;
        if (z11 != c13214m1.f46582T) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14112t c14112t = this.f46583k;
        if (c14112t != null) {
            c14112t.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C13214m1) && super.equals(obj)) {
                C13214m1 c13214m1 = (C13214m1) obj;
                if ((this.f46583k == null) == (c13214m1.f46583k == null)) {
                    if ((this.f46584l == null) == (c13214m1.f46584l == null) && Float.compare(c13214m1.f46585x, this.f46585x) == 0 && ((str = this.f46586y) == null ? c13214m1.f46586y == null : str.equals(c13214m1.f46586y)) && ((str2 = this.f46578H) == null ? c13214m1.f46578H == null : str2.equals(c13214m1.f46578H)) && ((str3 = this.f46579L) == null ? c13214m1.f46579L == null : str3.equals(c13214m1.f46579L)) && ((str4 = this.f46580M) == null ? c13214m1.f46580M == null : str4.equals(c13214m1.f46580M)) && this.f46581Q == c13214m1.f46581Q && this.f46582T == c13214m1.f46582T) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f46583k != null ? 1 : 0)) * 961) + (this.f46584l == null ? 0 : 1)) * 961;
        float f10 = this.f46585x;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.f46586y;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f46578H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f46579L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f46580M;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f46581Q ? 1 : 0)) * 31) + (this.f46582T ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.stacked_grid_f_video;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "StackedGridFVideoBindingModel_{imageAspectRatio=" + this.f46585x + ", title=" + this.f46586y + ", subtitle=" + this.f46578H + ", imageUrl=" + this.f46579L + ", artworkBGColor=" + this.f46580M + ", isExplicit=" + this.f46581Q + ", isFavorite=" + this.f46582T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14113u c14113u = this.f46584l;
        if (c14113u != null) {
            c14113u.mo218g(this, aVar, i10);
        }
    }
}
