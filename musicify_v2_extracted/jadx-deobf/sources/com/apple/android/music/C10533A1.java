package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;
import p195J3.C2456G;

/* JADX INFO: renamed from: com.apple.android.music.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10533A1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38443H;

    /* JADX INFO: renamed from: L */
    public String f38444L;

    /* JADX INFO: renamed from: M */
    public String f38445M;

    /* JADX INFO: renamed from: Q */
    public String f38446Q;

    /* JADX INFO: renamed from: T */
    public int f38447T;

    /* JADX INFO: renamed from: U */
    public boolean f38448U;

    /* JADX INFO: renamed from: V */
    public boolean f38449V;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10533A1, AbstractC10432l.a> f38450k;

    /* JADX INFO: renamed from: l */
    public C2456G f38451l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10427i0<C10533A1, AbstractC10432l.a> f38452x;

    /* JADX INFO: renamed from: y */
    public String f38453y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C10533A1, AbstractC10432l.a> interfaceC10427i0 = this.f38452x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.secondarySubtitle, this.f38453y)) {
            throw new IllegalStateException("The attribute secondarySubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38443H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38444L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(0.0f))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38445M)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38446Q)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(56, Integer.valueOf(this.f38447T))) {
            throw new IllegalStateException("The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f38448U))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f38449V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10533A1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10533A1 c10533a1 = (C10533A1) abstractC10469w;
        String str = this.f38453y;
        if (str == null ? c10533a1.f38453y != null : !str.equals(c10533a1.f38453y)) {
            viewDataBinding.mo11688j0(C13449BR.secondarySubtitle, this.f38453y);
        }
        String str2 = this.f38443H;
        if (str2 == null ? c10533a1.f38443H != null : !str2.equals(c10533a1.f38443H)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38443H);
        }
        String str3 = this.f38444L;
        if (str3 == null ? c10533a1.f38444L != null : !str3.equals(c10533a1.f38444L)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38444L);
        }
        if (Float.compare(0.0f, 0.0f) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(0.0f));
        }
        String str4 = this.f38445M;
        if (str4 == null ? c10533a1.f38445M != null : !str4.equals(c10533a1.f38445M)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38445M);
        }
        String str5 = this.f38446Q;
        if (str5 == null ? c10533a1.f38446Q != null : !str5.equals(c10533a1.f38446Q)) {
            viewDataBinding.mo11688j0(26, this.f38446Q);
        }
        int i10 = this.f38447T;
        if (i10 != c10533a1.f38447T) {
            viewDataBinding.mo11688j0(56, Integer.valueOf(i10));
        }
        boolean z10 = this.f38448U;
        if (z10 != c10533a1.f38448U) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38449V;
        if (z11 != c10533a1.f38449V) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        C2456G c2456g = this.f38451l;
        if (c2456g != null) {
            c2456g.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10533A1, AbstractC10432l.a> interfaceC10411b0 = this.f38450k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C10533A1) && super.equals(obj)) {
                C10533A1 c10533a1 = (C10533A1) obj;
                if ((this.f38450k == null) == (c10533a1.f38450k == null)) {
                    if ((this.f38451l == null) == (c10533a1.f38451l == null)) {
                        if ((this.f38452x == null) == (c10533a1.f38452x == null) && ((str = this.f38453y) == null ? c10533a1.f38453y == null : str.equals(c10533a1.f38453y)) && ((str2 = this.f38443H) == null ? c10533a1.f38443H == null : str2.equals(c10533a1.f38443H)) && ((str3 = this.f38444L) == null ? c10533a1.f38444L == null : str3.equals(c10533a1.f38444L)) && Float.compare(0.0f, 0.0f) == 0 && ((str4 = this.f38445M) == null ? c10533a1.f38445M == null : str4.equals(c10533a1.f38445M)) && ((str5 = this.f38446Q) == null ? c10533a1.f38446Q == null : str5.equals(c10533a1.f38446Q)) && this.f38447T == c10533a1.f38447T && this.f38448U == c10533a1.f38448U && this.f38449V == c10533a1.f38449V) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38450k != null ? 1 : 0)) * 31) + (this.f38451l != null ? 1 : 0)) * 31) + (this.f38452x == null ? 0 : 1)) * 961;
        String str = this.f38453y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38443H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38444L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 961;
        String str4 = this.f38445M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38446Q;
        return ((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f38447T) * 31) + (this.f38448U ? 1 : 0)) * 31) + (this.f38449V ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_e7;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridE7BindingModel_{secondarySubtitle=" + this.f38453y + ", title=" + this.f38443H + ", subtitle=" + this.f38444L + ", imageAspectRatio=0.0, imageUrl=" + this.f38445M + ", artworkBGColor=" + this.f38446Q + ", buttonDownloadState=" + this.f38447T + ", isFavorite=" + this.f38448U + ", isExplicit=" + this.f38449V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C10533A1, AbstractC10432l.a> interfaceC10427i0 = this.f38452x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
