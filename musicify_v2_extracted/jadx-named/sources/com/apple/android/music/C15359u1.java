package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p485X8.C7703T;
import p485X8.C7704U;

/* JADX INFO: renamed from: com.apple.android.music.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15359u1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f52004H;

    /* JADX INFO: renamed from: L */
    public boolean f52005L;

    /* JADX INFO: renamed from: M */
    public boolean f52006M;

    /* JADX INFO: renamed from: Q */
    public String f52007Q;

    /* JADX INFO: renamed from: T */
    public float f52008T;

    /* JADX INFO: renamed from: U */
    public String f52009U;

    /* JADX INFO: renamed from: V */
    public int f52010V;

    /* JADX INFO: renamed from: W */
    public EnumC12444i0 f52011W;

    /* JADX INFO: renamed from: k */
    public C7703T f52012k;

    /* JADX INFO: renamed from: l */
    public C7704U f52013l;

    /* JADX INFO: renamed from: x */
    public String f52014x;

    /* JADX INFO: renamed from: y */
    public String f52015y;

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
        C7704U c7704u = this.f52013l;
        if (c7704u != null) {
            c7704u.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f52014x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52015y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f52004H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(69, null)) {
            throw new IllegalStateException("The attribute caption1 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(70, null)) {
            throw new IllegalStateException("The attribute caption2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f52005L))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f52006M))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(93, 0)) {
            throw new IllegalStateException("The attribute contentType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f52007Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f52008T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f52009U)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, Integer.valueOf(this.f52010V))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f52011W)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15359u1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15359u1 c15359u1 = (C15359u1) abstractC10469w;
        String str = this.f52014x;
        if (str == null ? c15359u1.f52014x != null : !str.equals(c15359u1.f52014x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f52014x);
        }
        String str2 = this.f52015y;
        if (str2 == null ? c15359u1.f52015y != null : !str2.equals(c15359u1.f52015y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52015y);
        }
        String str3 = this.f52004H;
        if (str3 == null ? c15359u1.f52004H != null : !str3.equals(c15359u1.f52004H)) {
            viewDataBinding.mo11688j0(108, this.f52004H);
        }
        boolean z10 = this.f52005L;
        if (z10 != c15359u1.f52005L) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f52006M;
        if (z11 != c15359u1.f52006M) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        String str4 = this.f52007Q;
        if (str4 == null ? c15359u1.f52007Q != null : !str4.equals(c15359u1.f52007Q)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f52007Q);
        }
        if (Float.compare(c15359u1.f52008T, this.f52008T) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f52008T));
        }
        String str5 = this.f52009U;
        if (str5 == null ? c15359u1.f52009U != null : !str5.equals(c15359u1.f52009U)) {
            viewDataBinding.mo11688j0(26, this.f52009U);
        }
        int i10 = this.f52010V;
        if (i10 != c15359u1.f52010V) {
            viewDataBinding.mo11688j0(131, Integer.valueOf(i10));
        }
        EnumC12444i0 enumC12444i0 = this.f52011W;
        EnumC12444i0 enumC12444i1 = c15359u1.f52011W;
        if (enumC12444i0 != null) {
            if (enumC12444i0.equals(enumC12444i1)) {
                return;
            }
        } else if (enumC12444i1 == null) {
            return;
        }
        viewDataBinding.mo11688j0(28, this.f52011W);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7703T c7703t = this.f52012k;
        if (c7703t != null) {
            c7703t.onModelBound(this, aVar, i10);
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
        EnumC12444i0 enumC12444i0;
        if (obj != this) {
            if ((obj instanceof C15359u1) && super.equals(obj)) {
                C15359u1 c15359u1 = (C15359u1) obj;
                if ((this.f52012k == null) == (c15359u1.f52012k == null)) {
                    if ((this.f52013l == null) == (c15359u1.f52013l == null) && ((str = this.f52014x) == null ? c15359u1.f52014x == null : str.equals(c15359u1.f52014x)) && ((str2 = this.f52015y) == null ? c15359u1.f52015y == null : str2.equals(c15359u1.f52015y)) && ((str3 = this.f52004H) == null ? c15359u1.f52004H == null : str3.equals(c15359u1.f52004H)) && this.f52005L == c15359u1.f52005L && this.f52006M == c15359u1.f52006M && ((str4 = this.f52007Q) == null ? c15359u1.f52007Q == null : str4.equals(c15359u1.f52007Q)) && Float.compare(c15359u1.f52008T, this.f52008T) == 0 && ((str5 = this.f52009U) == null ? c15359u1.f52009U == null : str5.equals(c15359u1.f52009U)) && this.f52010V == c15359u1.f52010V && ((enumC12444i0 = this.f52011W) == null ? c15359u1.f52011W == null : enumC12444i0.equals(c15359u1.f52011W))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f52012k != null ? 1 : 0)) * 961) + (this.f52013l == null ? 0 : 1)) * 961;
        String str = this.f52014x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f52015y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f52004H;
        int iHashCode4 = (((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 29791) + (this.f52005L ? 1 : 0)) * 31) + (this.f52006M ? 1 : 0)) * 961;
        String str4 = this.f52007Q;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        float f10 = this.f52008T;
        int iFloatToIntBits = (iHashCode5 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str5 = this.f52009U;
        int iHashCode6 = (((iFloatToIntBits + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f52010V) * 31;
        EnumC12444i0 enumC12444i0 = this.f52011W;
        return iHashCode6 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_a_c;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridACBindingModel_{title=" + this.f52014x + ", subtitle=" + this.f52015y + ", description=" + this.f52004H + ", caption1=null, caption2=null, isExplicit=" + this.f52005L + ", isFavorite=" + this.f52006M + ", contentType=0, imageUrl=" + this.f52007Q + ", imageAspectRatio=" + this.f52008T + ", artworkBGColor=" + this.f52009U + ", entityType=" + this.f52010V + ", artworkShapeType=" + this.f52011W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7704U c7704u = this.f52013l;
        if (c7704u != null) {
            c7704u.mo218g(this, aVar, i10);
        }
    }
}
