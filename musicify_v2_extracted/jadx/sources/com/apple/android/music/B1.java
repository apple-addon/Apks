package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37902H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f37903L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f37904M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f37905Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public SocialProfileStatus f37906T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListenNowEpoxyController.K f37907k;
    public ListenNowEpoxyController.L l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37908x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f37909y;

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
        ListenNowEpoxyController.L l = this.l;
        if (l != null) {
            l.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f37908x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37909y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f37902H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37903L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.nonProfileFollowButtonText, this.f37904M)) {
            throw new IllegalStateException("The attribute nonProfileFollowButtonText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f37905Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(404, this.f37906T)) {
            throw new IllegalStateException("The attribute socialProfileFollowStatus was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof B1)) {
            K(viewDataBinding);
            return;
        }
        B1 b10 = (B1) abstractC3245w;
        String str = this.f37908x;
        if (str == null ? b10.f37908x != null : !str.equals(b10.f37908x)) {
            viewDataBinding.j0(BR.imageUrl, this.f37908x);
        }
        String str2 = this.f37909y;
        if (str2 == null ? b10.f37909y != null : !str2.equals(b10.f37909y)) {
            viewDataBinding.j0(26, this.f37909y);
        }
        String str3 = this.f37902H;
        if (str3 == null ? b10.f37902H != null : !str3.equals(b10.f37902H)) {
            viewDataBinding.j0(BR.title, this.f37902H);
        }
        String str4 = this.f37903L;
        if (str4 == null ? b10.f37903L != null : !str4.equals(b10.f37903L)) {
            viewDataBinding.j0(BR.subtitle, this.f37903L);
        }
        String str5 = this.f37904M;
        if (str5 == null ? b10.f37904M != null : !str5.equals(b10.f37904M)) {
            viewDataBinding.j0(BR.nonProfileFollowButtonText, this.f37904M);
        }
        Integer num = this.f37905Q;
        if (num == null ? b10.f37905Q != null : !num.equals(b10.f37905Q)) {
            viewDataBinding.j0(131, this.f37905Q);
        }
        SocialProfileStatus socialProfileStatus = this.f37906T;
        SocialProfileStatus socialProfileStatus2 = b10.f37906T;
        if (socialProfileStatus != null) {
            if (socialProfileStatus.equals(socialProfileStatus2)) {
                return;
            }
        } else if (socialProfileStatus2 == null) {
            return;
        }
        viewDataBinding.j0(404, this.f37906T);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.K k10 = this.f37907k;
        if (k10 != null) {
            k10.onModelBound(this, aVar, i10);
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
        Integer num;
        SocialProfileStatus socialProfileStatus;
        if (obj != this) {
            if ((obj instanceof B1) && super.equals(obj)) {
                B1 b10 = (B1) obj;
                if ((this.f37907k == null) == (b10.f37907k == null)) {
                    if ((this.l == null) == (b10.l == null) && ((str = this.f37908x) == null ? b10.f37908x == null : str.equals(b10.f37908x)) && ((str2 = this.f37909y) == null ? b10.f37909y == null : str2.equals(b10.f37909y)) && ((str3 = this.f37902H) == null ? b10.f37902H == null : str3.equals(b10.f37902H)) && ((str4 = this.f37903L) == null ? b10.f37903L == null : str4.equals(b10.f37903L)) && ((str5 = this.f37904M) == null ? b10.f37904M == null : str5.equals(b10.f37904M)) && ((num = this.f37905Q) == null ? b10.f37905Q == null : num.equals(b10.f37905Q)) && ((socialProfileStatus = this.f37906T) == null ? b10.f37906T == null : socialProfileStatus.equals(b10.f37906T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f37907k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f37908x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37909y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37902H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f37903L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f37904M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num = this.f37905Q;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        SocialProfileStatus socialProfileStatus = this.f37906T;
        return iHashCode7 + (socialProfileStatus != null ? socialProfileStatus.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_l_friend;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridLFriendBindingModel_{imageUrl=" + this.f37908x + ", artworkBGColor=" + this.f37909y + ", title=" + this.f37902H + ", subtitle=" + this.f37903L + ", nonProfileFollowButtonText=" + this.f37904M + ", entityType=" + this.f37905Q + ", socialProfileFollowStatus=" + this.f37906T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.L l = this.l;
        if (l != null) {
            l.g(this, aVar, i10);
        }
    }
}
