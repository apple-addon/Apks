package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class r1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f47985H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f47986L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f47987M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f47988Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f47989T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f47990U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f47991V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListenNowEpoxyController.X f47992k;
    public ListenNowEpoxyController.Y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f47993x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f47994y;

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
        ListenNowEpoxyController.Y y10 = this.l;
        if (y10 != null) {
            y10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f47993x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f47994y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f47985H)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.notes, this.f47986L)) {
            throw new IllegalStateException("The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f47987M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(113, Boolean.valueOf(this.f47988Q))) {
            throw new IllegalStateException("The attribute displayLegibilityGradient was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isLive, this.f47989T)) {
            throw new IllegalStateException("The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.upcomingTime, this.f47990U)) {
            throw new IllegalStateException("The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f47991V)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof r1)) {
            K(viewDataBinding);
            return;
        }
        r1 r1Var = (r1) abstractC3245w;
        String str = this.f47993x;
        if (str == null ? r1Var.f47993x != null : !str.equals(r1Var.f47993x)) {
            viewDataBinding.j0(BR.imageUrl, this.f47993x);
        }
        String str2 = this.f47994y;
        if (str2 == null ? r1Var.f47994y != null : !str2.equals(r1Var.f47994y)) {
            viewDataBinding.j0(26, this.f47994y);
        }
        String str3 = this.f47985H;
        if (str3 == null ? r1Var.f47985H != null : !str3.equals(r1Var.f47985H)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f47985H);
        }
        String str4 = this.f47986L;
        if (str4 == null ? r1Var.f47986L != null : !str4.equals(r1Var.f47986L)) {
            viewDataBinding.j0(BR.notes, this.f47986L);
        }
        Integer num = this.f47987M;
        if (num == null ? r1Var.f47987M != null : !num.equals(r1Var.f47987M)) {
            viewDataBinding.j0(131, this.f47987M);
        }
        boolean z10 = this.f47988Q;
        if (z10 != r1Var.f47988Q) {
            viewDataBinding.j0(113, Boolean.valueOf(z10));
        }
        Boolean bool = this.f47989T;
        if (bool == null ? r1Var.f47989T != null : !bool.equals(r1Var.f47989T)) {
            viewDataBinding.j0(BR.isLive, this.f47989T);
        }
        String str5 = this.f47990U;
        if (str5 == null ? r1Var.f47990U != null : !str5.equals(r1Var.f47990U)) {
            viewDataBinding.j0(BR.upcomingTime, this.f47990U);
        }
        List<p020ai.u<String, String, String>> list = this.f47991V;
        List<p020ai.u<String, String, String>> list2 = r1Var.f47991V;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.j0(41, this.f47991V);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.X x10 = this.f47992k;
        if (x10 != null) {
            x10.onModelBound(this, aVar, i10);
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
        Integer num;
        Boolean bool;
        String str5;
        List<p020ai.u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof r1) && super.equals(obj)) {
                r1 r1Var = (r1) obj;
                if ((this.f47992k == null) == (r1Var.f47992k == null)) {
                    if ((this.l == null) == (r1Var.l == null) && ((str = this.f47993x) == null ? r1Var.f47993x == null : str.equals(r1Var.f47993x)) && ((str2 = this.f47994y) == null ? r1Var.f47994y == null : str2.equals(r1Var.f47994y)) && ((str3 = this.f47985H) == null ? r1Var.f47985H == null : str3.equals(r1Var.f47985H)) && ((str4 = this.f47986L) == null ? r1Var.f47986L == null : str4.equals(r1Var.f47986L)) && ((num = this.f47987M) == null ? r1Var.f47987M == null : num.equals(r1Var.f47987M)) && this.f47988Q == r1Var.f47988Q && ((bool = this.f47989T) == null ? r1Var.f47989T == null : bool.equals(r1Var.f47989T)) && ((str5 = this.f47990U) == null ? r1Var.f47990U == null : str5.equals(r1Var.f47990U)) && ((list = this.f47991V) == null ? r1Var.f47991V == null : list.equals(r1Var.f47991V))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f47992k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f47993x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f47994y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f47985H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f47986L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f47987M;
        int iHashCode6 = (((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + (this.f47988Q ? 1 : 0)) * 31;
        Boolean bool = this.f47989T;
        int iHashCode7 = (iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str5 = this.f47990U;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f47991V;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.super_hero_container_a;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SuperHeroContainerABindingModel_{imageUrl=" + this.f47993x + ", artworkBGColor=" + this.f47994y + ", videoAssetUrl=" + this.f47985H + ", notes=" + this.f47986L + ", entityType=" + this.f47987M + ", displayLegibilityGradient=" + this.f47988Q + ", isLive=" + this.f47989T + ", upcomingTime=" + this.f47990U + ", badgeProfileAttributesList=" + this.f47991V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.Y y10 = this.l;
        if (y10 != null) {
            y10.g(this, aVar, i10);
        }
    }
}
