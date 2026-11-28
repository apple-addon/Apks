package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p485X8.C7709Z;
import p485X8.C7711a0;

/* JADX INFO: renamed from: com.apple.android.music.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15656x1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public EnumC12444i0 f53077H;

    /* JADX INFO: renamed from: L */
    public String f53078L;

    /* JADX INFO: renamed from: M */
    public String f53079M;

    /* JADX INFO: renamed from: Q */
    public String f53080Q;

    /* JADX INFO: renamed from: T */
    public Integer f53081T;

    /* JADX INFO: renamed from: U */
    public float f53082U;

    /* JADX INFO: renamed from: V */
    public boolean f53083V;

    /* JADX INFO: renamed from: W */
    public boolean f53084W;

    /* JADX INFO: renamed from: k */
    public C7709Z f53085k;

    /* JADX INFO: renamed from: l */
    public C7711a0 f53086l;

    /* JADX INFO: renamed from: x */
    public String f53087x;

    /* JADX INFO: renamed from: y */
    public String f53088y;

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
        C7711a0 c7711a0 = this.f53086l;
        if (c7711a0 != null) {
            c7711a0.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f53087x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f53088y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f53077H)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f53078L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f53079M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f53080Q)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f53081T)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f53082U))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f53083V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f53084W))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15656x1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15656x1 c15656x1 = (C15656x1) abstractC10469w;
        String str = this.f53087x;
        if (str == null ? c15656x1.f53087x != null : !str.equals(c15656x1.f53087x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f53087x);
        }
        String str2 = this.f53088y;
        if (str2 == null ? c15656x1.f53088y != null : !str2.equals(c15656x1.f53088y)) {
            viewDataBinding.mo11688j0(26, this.f53088y);
        }
        EnumC12444i0 enumC12444i0 = this.f53077H;
        if (enumC12444i0 == null ? c15656x1.f53077H != null : !enumC12444i0.equals(c15656x1.f53077H)) {
            viewDataBinding.mo11688j0(28, this.f53077H);
        }
        String str3 = this.f53078L;
        if (str3 == null ? c15656x1.f53078L != null : !str3.equals(c15656x1.f53078L)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f53078L);
        }
        String str4 = this.f53079M;
        if (str4 == null ? c15656x1.f53079M != null : !str4.equals(c15656x1.f53079M)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f53079M);
        }
        String str5 = this.f53080Q;
        if (str5 == null ? c15656x1.f53080Q != null : !str5.equals(c15656x1.f53080Q)) {
            viewDataBinding.mo11688j0(108, this.f53080Q);
        }
        Integer num = this.f53081T;
        if (num == null ? c15656x1.f53081T != null : !num.equals(c15656x1.f53081T)) {
            viewDataBinding.mo11688j0(131, this.f53081T);
        }
        if (Float.compare(c15656x1.f53082U, this.f53082U) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f53082U));
        }
        boolean z10 = this.f53083V;
        if (z10 != c15656x1.f53083V) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f53084W;
        if (z11 != c15656x1.f53084W) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7709Z c7709z = this.f53085k;
        if (c7709z != null) {
            c7709z.onModelBound(this, aVar, i10);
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
        EnumC12444i0 enumC12444i0;
        String str3;
        String str4;
        String str5;
        Integer num;
        if (obj != this) {
            if ((obj instanceof C15656x1) && super.equals(obj)) {
                C15656x1 c15656x1 = (C15656x1) obj;
                if ((this.f53085k == null) == (c15656x1.f53085k == null)) {
                    if ((this.f53086l == null) == (c15656x1.f53086l == null) && ((str = this.f53087x) == null ? c15656x1.f53087x == null : str.equals(c15656x1.f53087x)) && ((str2 = this.f53088y) == null ? c15656x1.f53088y == null : str2.equals(c15656x1.f53088y)) && ((enumC12444i0 = this.f53077H) == null ? c15656x1.f53077H == null : enumC12444i0.equals(c15656x1.f53077H)) && ((str3 = this.f53078L) == null ? c15656x1.f53078L == null : str3.equals(c15656x1.f53078L)) && ((str4 = this.f53079M) == null ? c15656x1.f53079M == null : str4.equals(c15656x1.f53079M)) && ((str5 = this.f53080Q) == null ? c15656x1.f53080Q == null : str5.equals(c15656x1.f53080Q)) && ((num = this.f53081T) == null ? c15656x1.f53081T == null : num.equals(c15656x1.f53081T)) && Float.compare(c15656x1.f53082U, this.f53082U) == 0 && this.f53083V == c15656x1.f53083V && this.f53084W == c15656x1.f53084W) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f53085k != null ? 1 : 0)) * 961) + (this.f53086l == null ? 0 : 1)) * 961;
        String str = this.f53087x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f53088y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        EnumC12444i0 enumC12444i0 = this.f53077H;
        int iHashCode4 = (iHashCode3 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f53078L;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f53079M;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f53080Q;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num = this.f53081T;
        int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
        float f10 = this.f53082U;
        return ((((iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f53083V ? 1 : 0)) * 31) + (this.f53084W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_b_multiroom;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridBMultiroomBindingModel_{imageUrl=" + this.f53087x + ", artworkBGColor=" + this.f53088y + ", placeholderId=null, artworkShapeType=" + this.f53077H + ", title=" + this.f53078L + ", subtitle=" + this.f53079M + ", description=" + this.f53080Q + ", entityType=" + this.f53081T + ", imageAspectRatio=" + this.f53082U + ", isExplicit=" + this.f53083V + ", isFavorite=" + this.f53084W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7711a0 c7711a0 = this.f53086l;
        if (c7711a0 != null) {
            c7711a0.mo218g(this, aVar, i10);
        }
    }
}
