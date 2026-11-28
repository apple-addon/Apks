package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f38001H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f38002L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38003M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f38004Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.G f38005k;
    public I3.B l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38007y;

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
        I3.B b10 = this.l;
        if (b10 != null) {
            b10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.secondarySubTitle, null)) {
            throw new IllegalStateException("The attribute secondarySubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38006x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38007y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(391, null)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38001H))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, Integer.valueOf(this.f38002L))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(138, null)) {
            throw new IllegalStateException("The attribute explicitDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f38003M)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38004Q)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof G1)) {
            K(viewDataBinding);
            return;
        }
        G1 g10 = (G1) abstractC3245w;
        String str = this.f38006x;
        if (str == null ? g10.f38006x != null : !str.equals(g10.f38006x)) {
            viewDataBinding.j0(BR.title, this.f38006x);
        }
        String str2 = this.f38007y;
        if (str2 == null ? g10.f38007y != null : !str2.equals(g10.f38007y)) {
            viewDataBinding.j0(BR.subtitle, this.f38007y);
        }
        boolean z10 = this.f38001H;
        if (z10 != g10.f38001H) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        int i10 = this.f38002L;
        if (i10 != g10.f38002L) {
            viewDataBinding.j0(336, Integer.valueOf(i10));
        }
        String str3 = this.f38003M;
        if (str3 == null ? g10.f38003M != null : !str3.equals(g10.f38003M)) {
            viewDataBinding.j0(BR.imageUrl, this.f38003M);
        }
        String str4 = this.f38004Q;
        String str5 = g10.f38004Q;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.j0(26, this.f38004Q);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.G g10 = this.f38005k;
        if (g10 != null) {
            g10.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof G1) && super.equals(obj)) {
                G1 g10 = (G1) obj;
                if ((this.f38005k == null) == (g10.f38005k == null)) {
                    if ((this.l == null) == (g10.l == null) && ((str = this.f38006x) == null ? g10.f38006x == null : str.equals(g10.f38006x)) && ((str2 = this.f38007y) == null ? g10.f38007y == null : str2.equals(g10.f38007y)) && this.f38001H == g10.f38001H && this.f38002L == g10.f38002L && ((str3 = this.f38003M) == null ? g10.f38003M == null : str3.equals(g10.f38003M)) && ((str4 = this.f38004Q) == null ? g10.f38004Q == null : str4.equals(g10.f38004Q))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38005k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f38006x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38007y;
        int iHashCode3 = (((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961) + (this.f38001H ? 1 : 0)) * 31) + this.f38002L) * 961;
        String str3 = this.f38003M;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38004Q;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swping_large_list_d2_station;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwpingLargeListD2StationBindingModel_{secondarySubTitle=null, title=" + this.f38006x + ", subtitle=" + this.f38007y + ", showProviderName=null, isExplicit=" + this.f38001H + ", position=" + this.f38002L + ", explicitDescription=null, imageUrl=" + this.f38003M + ", artworkBGColor=" + this.f38004Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        I3.B b10 = this.l;
        if (b10 != null) {
            b10.g(this, aVar, i10);
        }
    }
}
