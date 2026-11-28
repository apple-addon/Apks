package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p174I3.C2181B;
import p485X8.C7691G;

/* JADX INFO: renamed from: com.apple.android.music.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10564G1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public boolean f38609H;

    /* JADX INFO: renamed from: L */
    public int f38610L;

    /* JADX INFO: renamed from: M */
    public String f38611M;

    /* JADX INFO: renamed from: Q */
    public String f38612Q;

    /* JADX INFO: renamed from: k */
    public C7691G f38613k;

    /* JADX INFO: renamed from: l */
    public C2181B f38614l;

    /* JADX INFO: renamed from: x */
    public String f38615x;

    /* JADX INFO: renamed from: y */
    public String f38616y;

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
        C2181B c2181b = this.f38614l;
        if (c2181b != null) {
            c2181b.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.secondarySubTitle, null)) {
            throw new IllegalStateException("The attribute secondarySubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38615x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38616y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(391, null)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f38609H))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, Integer.valueOf(this.f38610L))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(138, null)) {
            throw new IllegalStateException("The attribute explicitDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38611M)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38612Q)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10564G1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10564G1 c10564g1 = (C10564G1) abstractC10469w;
        String str = this.f38615x;
        if (str == null ? c10564g1.f38615x != null : !str.equals(c10564g1.f38615x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38615x);
        }
        String str2 = this.f38616y;
        if (str2 == null ? c10564g1.f38616y != null : !str2.equals(c10564g1.f38616y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38616y);
        }
        boolean z10 = this.f38609H;
        if (z10 != c10564g1.f38609H) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        int i10 = this.f38610L;
        if (i10 != c10564g1.f38610L) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(i10));
        }
        String str3 = this.f38611M;
        if (str3 == null ? c10564g1.f38611M != null : !str3.equals(c10564g1.f38611M)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38611M);
        }
        String str4 = this.f38612Q;
        String str5 = c10564g1.f38612Q;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.mo11688j0(26, this.f38612Q);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7691G c7691g = this.f38613k;
        if (c7691g != null) {
            c7691g.onModelBound(this, aVar, i10);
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
            if ((obj instanceof C10564G1) && super.equals(obj)) {
                C10564G1 c10564g1 = (C10564G1) obj;
                if ((this.f38613k == null) == (c10564g1.f38613k == null)) {
                    if ((this.f38614l == null) == (c10564g1.f38614l == null) && ((str = this.f38615x) == null ? c10564g1.f38615x == null : str.equals(c10564g1.f38615x)) && ((str2 = this.f38616y) == null ? c10564g1.f38616y == null : str2.equals(c10564g1.f38616y)) && this.f38609H == c10564g1.f38609H && this.f38610L == c10564g1.f38610L && ((str3 = this.f38611M) == null ? c10564g1.f38611M == null : str3.equals(c10564g1.f38611M)) && ((str4 = this.f38612Q) == null ? c10564g1.f38612Q == null : str4.equals(c10564g1.f38612Q))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38613k != null ? 1 : 0)) * 961) + (this.f38614l == null ? 0 : 1)) * 29791;
        String str = this.f38615x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38616y;
        int iHashCode3 = (((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961) + (this.f38609H ? 1 : 0)) * 31) + this.f38610L) * 961;
        String str3 = this.f38611M;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38612Q;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swping_large_list_d2_station;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwpingLargeListD2StationBindingModel_{secondarySubTitle=null, title=" + this.f38615x + ", subtitle=" + this.f38616y + ", showProviderName=null, isExplicit=" + this.f38609H + ", position=" + this.f38610L + ", explicitDescription=null, imageUrl=" + this.f38611M + ", artworkBGColor=" + this.f38612Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2181B c2181b = this.f38614l;
        if (c2181b != null) {
            c2181b.mo218g(this, aVar, i10);
        }
    }
}
