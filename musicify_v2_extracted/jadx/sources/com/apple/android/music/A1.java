package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37847H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f37848L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f37849M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f37850Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f37851T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f37852U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f37853V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<A1, AbstractC3235l.a> f37854k;
    public J3.G l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<A1, AbstractC3235l.a> f37855x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f37856y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<A1, AbstractC3235l.a> i0Var = this.f37855x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.secondarySubtitle, this.f37856y)) {
            throw new IllegalStateException("The attribute secondarySubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f37847H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37848L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(0.0f))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f37849M)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37850Q)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(56, Integer.valueOf(this.f37851T))) {
            throw new IllegalStateException("The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f37852U))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f37853V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof A1)) {
            K(viewDataBinding);
            return;
        }
        A1 a10 = (A1) abstractC3245w;
        String str = this.f37856y;
        if (str == null ? a10.f37856y != null : !str.equals(a10.f37856y)) {
            viewDataBinding.j0(BR.secondarySubtitle, this.f37856y);
        }
        String str2 = this.f37847H;
        if (str2 == null ? a10.f37847H != null : !str2.equals(a10.f37847H)) {
            viewDataBinding.j0(BR.title, this.f37847H);
        }
        String str3 = this.f37848L;
        if (str3 == null ? a10.f37848L != null : !str3.equals(a10.f37848L)) {
            viewDataBinding.j0(BR.subtitle, this.f37848L);
        }
        if (Float.compare(0.0f, 0.0f) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(0.0f));
        }
        String str4 = this.f37849M;
        if (str4 == null ? a10.f37849M != null : !str4.equals(a10.f37849M)) {
            viewDataBinding.j0(BR.imageUrl, this.f37849M);
        }
        String str5 = this.f37850Q;
        if (str5 == null ? a10.f37850Q != null : !str5.equals(a10.f37850Q)) {
            viewDataBinding.j0(26, this.f37850Q);
        }
        int i10 = this.f37851T;
        if (i10 != a10.f37851T) {
            viewDataBinding.j0(56, Integer.valueOf(i10));
        }
        boolean z10 = this.f37852U;
        if (z10 != a10.f37852U) {
            viewDataBinding.j0(224, Boolean.valueOf(z10));
        }
        boolean z11 = this.f37853V;
        if (z11 != a10.f37853V) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        J3.G g10 = this.l;
        if (g10 != null) {
            g10.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<A1, AbstractC3235l.a> b0Var = this.f37854k;
        if (b0Var != null) {
            b0Var.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof A1) && super.equals(obj)) {
                A1 a10 = (A1) obj;
                if ((this.f37854k == null) == (a10.f37854k == null)) {
                    if ((this.l == null) == (a10.l == null)) {
                        if ((this.f37855x == null) == (a10.f37855x == null) && ((str = this.f37856y) == null ? a10.f37856y == null : str.equals(a10.f37856y)) && ((str2 = this.f37847H) == null ? a10.f37847H == null : str2.equals(a10.f37847H)) && ((str3 = this.f37848L) == null ? a10.f37848L == null : str3.equals(a10.f37848L)) && Float.compare(0.0f, 0.0f) == 0 && ((str4 = this.f37849M) == null ? a10.f37849M == null : str4.equals(a10.f37849M)) && ((str5 = this.f37850Q) == null ? a10.f37850Q == null : str5.equals(a10.f37850Q)) && this.f37851T == a10.f37851T && this.f37852U == a10.f37852U && this.f37853V == a10.f37853V) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f37854k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f37855x == null ? 0 : 1)) * 961;
        String str = this.f37856y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37847H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37848L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 961;
        String str4 = this.f37849M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f37850Q;
        return ((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f37851T) * 31) + (this.f37852U ? 1 : 0)) * 31) + (this.f37853V ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_e7;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridE7BindingModel_{secondarySubtitle=" + this.f37856y + ", title=" + this.f37847H + ", subtitle=" + this.f37848L + ", imageAspectRatio=0.0, imageUrl=" + this.f37849M + ", artworkBGColor=" + this.f37850Q + ", buttonDownloadState=" + this.f37851T + ", isFavorite=" + this.f37852U + ", isExplicit=" + this.f37853V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<A1, AbstractC3235l.a> i0Var = this.f37855x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
