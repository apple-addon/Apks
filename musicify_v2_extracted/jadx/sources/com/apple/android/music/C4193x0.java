package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4193x0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f51681H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f51682L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f51683M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Float f51684Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C4193x0, AbstractC3235l.a> f51685k;
    public com.airbnb.epoxy.g0<C4193x0, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public G8.w f51686x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f51687y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        G8.w wVar = this.f51686x;
        if (wVar != null) {
            wVar.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(318, this.f51687y)) {
            throw new IllegalStateException("The attribute pageTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(341, this.f51681H)) {
            throw new IllegalStateException("The attribute profileImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f51682L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.profileUserName, this.f51683M)) {
            throw new IllegalStateException("The attribute profileUserName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(50, this.f51684Q)) {
            throw new IllegalStateException("The attribute bottomMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C4193x0)) {
            K(viewDataBinding);
            return;
        }
        C4193x0 c4193x0 = (C4193x0) abstractC3245w;
        String str = this.f51687y;
        if (str == null ? c4193x0.f51687y != null : !str.equals(c4193x0.f51687y)) {
            viewDataBinding.j0(318, this.f51687y);
        }
        String str2 = this.f51681H;
        if (str2 == null ? c4193x0.f51681H != null : !str2.equals(c4193x0.f51681H)) {
            viewDataBinding.j0(341, this.f51681H);
        }
        String str3 = this.f51682L;
        if (str3 == null ? c4193x0.f51682L != null : !str3.equals(c4193x0.f51682L)) {
            viewDataBinding.j0(26, this.f51682L);
        }
        String str4 = this.f51683M;
        if (str4 == null ? c4193x0.f51683M != null : !str4.equals(c4193x0.f51683M)) {
            viewDataBinding.j0(BR.profileUserName, this.f51683M);
        }
        Float f10 = this.f51684Q;
        Float f11 = c4193x0.f51684Q;
        if (f10 != null) {
            if (f10.equals(f11)) {
                return;
            }
        } else if (f11 == null) {
            return;
        }
        viewDataBinding.j0(50, this.f51684Q);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        com.airbnb.epoxy.g0<C4193x0, AbstractC3235l.a> g0Var = this.l;
        if (g0Var != null) {
            g0Var.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C4193x0, AbstractC3235l.a> b0Var = this.f51685k;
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
        Float f10;
        if (obj != this) {
            if ((obj instanceof C4193x0) && super.equals(obj)) {
                C4193x0 c4193x0 = (C4193x0) obj;
                if ((this.f51685k == null) == (c4193x0.f51685k == null)) {
                    if ((this.l == null) == (c4193x0.l == null)) {
                        if ((this.f51686x == null) == (c4193x0.f51686x == null) && ((str = this.f51687y) == null ? c4193x0.f51687y == null : str.equals(c4193x0.f51687y)) && ((str2 = this.f51681H) == null ? c4193x0.f51681H == null : str2.equals(c4193x0.f51681H)) && ((str3 = this.f51682L) == null ? c4193x0.f51682L == null : str3.equals(c4193x0.f51682L)) && ((str4 = this.f51683M) == null ? c4193x0.f51683M == null : str4.equals(c4193x0.f51683M)) && ((f10 = this.f51684Q) == null ? c4193x0.f51684Q == null : f10.equals(c4193x0.f51684Q))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f51685k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f51686x == null ? 0 : 1)) * 961;
        String str = this.f51687y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51681H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f51682L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51683M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Float f10 = this.f51684Q;
        return iHashCode5 + (f10 != null ? f10.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.listen_now_page_header_c2_profile;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ListenNowPageHeaderC2ProfileBindingModel_{pageTitle=" + this.f51687y + ", profileImageUrl=" + this.f51681H + ", artworkBGColor=" + this.f51682L + ", profileUserName=" + this.f51683M + ", bottomMarginOverride=" + this.f51684Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        G8.w wVar = this.f51686x;
        if (wVar != null) {
            wVar.g(this, aVar, i10);
        }
    }
}
