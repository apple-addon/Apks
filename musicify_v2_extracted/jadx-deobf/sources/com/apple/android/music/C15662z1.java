package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15662z1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Integer f53114H;

    /* JADX INFO: renamed from: L */
    public EnumC12444i0 f53115L;

    /* JADX INFO: renamed from: M */
    public String f53116M;

    /* JADX INFO: renamed from: Q */
    public String f53117Q;

    /* JADX INFO: renamed from: T */
    public Integer f53118T;

    /* JADX INFO: renamed from: U */
    public float f53119U;

    /* JADX INFO: renamed from: V */
    public boolean f53120V;

    /* JADX INFO: renamed from: W */
    public boolean f53121W;

    /* JADX INFO: renamed from: k */
    public EditorialGroupingEpoxyController.C12415q f53122k;

    /* JADX INFO: renamed from: l */
    public EditorialGroupingEpoxyController.C12416r f53123l;

    /* JADX INFO: renamed from: x */
    public String f53124x;

    /* JADX INFO: renamed from: y */
    public String f53125y;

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
        EditorialGroupingEpoxyController.C12416r c12416r = this.f53123l;
        if (c12416r != null) {
            c12416r.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f53124x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f53125y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f53114H)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f53115L)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f53116M)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, this.f53117Q)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f53118T)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f53119U))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f53120V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f53121W))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15662z1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15662z1 c15662z1 = (C15662z1) abstractC10469w;
        String str = this.f53124x;
        if (str == null ? c15662z1.f53124x != null : !str.equals(c15662z1.f53124x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f53124x);
        }
        String str2 = this.f53125y;
        if (str2 == null ? c15662z1.f53125y != null : !str2.equals(c15662z1.f53125y)) {
            viewDataBinding.mo11688j0(26, this.f53125y);
        }
        Integer num = this.f53114H;
        if (num == null ? c15662z1.f53114H != null : !num.equals(c15662z1.f53114H)) {
            viewDataBinding.mo11688j0(323, this.f53114H);
        }
        EnumC12444i0 enumC12444i0 = this.f53115L;
        if (enumC12444i0 == null ? c15662z1.f53115L != null : !enumC12444i0.equals(c15662z1.f53115L)) {
            viewDataBinding.mo11688j0(28, this.f53115L);
        }
        String str3 = this.f53116M;
        if (str3 == null ? c15662z1.f53116M != null : !str3.equals(c15662z1.f53116M)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f53116M);
        }
        String str4 = this.f53117Q;
        if (str4 == null ? c15662z1.f53117Q != null : !str4.equals(c15662z1.f53117Q)) {
            viewDataBinding.mo11688j0(68, this.f53117Q);
        }
        Integer num2 = this.f53118T;
        if (num2 == null ? c15662z1.f53118T != null : !num2.equals(c15662z1.f53118T)) {
            viewDataBinding.mo11688j0(131, this.f53118T);
        }
        if (Float.compare(c15662z1.f53119U, this.f53119U) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f53119U));
        }
        boolean z10 = this.f53120V;
        if (z10 != c15662z1.f53120V) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f53121W;
        if (z11 != c15662z1.f53121W) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        EditorialGroupingEpoxyController.C12415q c12415q = this.f53122k;
        if (c12415q != null) {
            c12415q.onModelBound(this, aVar, i10);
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
        Integer num;
        EnumC12444i0 enumC12444i0;
        String str3;
        String str4;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof C15662z1) && super.equals(obj)) {
                C15662z1 c15662z1 = (C15662z1) obj;
                if ((this.f53122k == null) == (c15662z1.f53122k == null)) {
                    if ((this.f53123l == null) == (c15662z1.f53123l == null) && ((str = this.f53124x) == null ? c15662z1.f53124x == null : str.equals(c15662z1.f53124x)) && ((str2 = this.f53125y) == null ? c15662z1.f53125y == null : str2.equals(c15662z1.f53125y)) && ((num = this.f53114H) == null ? c15662z1.f53114H == null : num.equals(c15662z1.f53114H)) && ((enumC12444i0 = this.f53115L) == null ? c15662z1.f53115L == null : enumC12444i0.equals(c15662z1.f53115L)) && ((str3 = this.f53116M) == null ? c15662z1.f53116M == null : str3.equals(c15662z1.f53116M)) && ((str4 = this.f53117Q) == null ? c15662z1.f53117Q == null : str4.equals(c15662z1.f53117Q)) && ((num2 = this.f53118T) == null ? c15662z1.f53118T == null : num2.equals(c15662z1.f53118T)) && Float.compare(c15662z1.f53119U, this.f53119U) == 0 && this.f53120V == c15662z1.f53120V && this.f53121W == c15662z1.f53121W) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f53122k != null ? 1 : 0)) * 961) + (this.f53123l == null ? 0 : 1)) * 961;
        String str = this.f53124x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f53125y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f53114H;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f53115L;
        int iHashCode5 = (iHashCode4 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f53116M;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f53117Q;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num2 = this.f53118T;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f53119U;
        return ((((iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f53120V ? 1 : 0)) * 31) + (this.f53121W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_d;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridDBindingModel_{imageUrl=" + this.f53124x + ", artworkBGColor=" + this.f53125y + ", placeholderId=" + this.f53114H + ", artworkShapeType=" + this.f53115L + ", title=" + this.f53116M + ", caption=" + this.f53117Q + ", entityType=" + this.f53118T + ", imageAspectRatio=" + this.f53119U + ", isExplicit=" + this.f53120V + ", isFavorite=" + this.f53121W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        EditorialGroupingEpoxyController.C12416r c12416r = this.f53123l;
        if (c12416r != null) {
            c12416r.mo218g(this, aVar, i10);
        }
    }
}
