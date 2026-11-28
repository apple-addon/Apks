package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4189v0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a>, InterfaceC4085u0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f51498H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Boolean f51499L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Boolean f51500M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f51501Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f51502T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Boolean f51503U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f51504V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C4189v0, AbstractC3235l.a> f51505k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f51506x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f51507y;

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
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.title, this.l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f51506x)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f51507y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(382, this.f51498H)) {
            throw new IllegalStateException("The attribute showButtons was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(386, this.f51499L)) {
            throw new IllegalStateException("The attribute showFollowButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(385, this.f51500M)) {
            throw new IllegalStateException("The attribute showDivider was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(405, this.f51501Q)) {
            throw new IllegalStateException("The attribute socialProfileId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(65, this.f51502T)) {
            throw new IllegalStateException("The attribute buttonText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isFollowButtonInactive, this.f51503U)) {
            throw new IllegalStateException("The attribute isFollowButtonInactive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, Integer.valueOf(this.f51504V))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C4189v0)) {
            K(viewDataBinding);
            return;
        }
        C4189v0 c4189v0 = (C4189v0) abstractC3245w;
        String str = this.l;
        if (str == null ? c4189v0.l != null : !str.equals(c4189v0.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        String str2 = this.f51506x;
        if (str2 == null ? c4189v0.f51506x != null : !str2.equals(c4189v0.f51506x)) {
            viewDataBinding.j0(BR.subtitle, this.f51506x);
        }
        String str3 = this.f51507y;
        if (str3 == null ? c4189v0.f51507y != null : !str3.equals(c4189v0.f51507y)) {
            viewDataBinding.j0(BR.imageUrl, this.f51507y);
        }
        Boolean bool = this.f51498H;
        if (bool == null ? c4189v0.f51498H != null : !bool.equals(c4189v0.f51498H)) {
            viewDataBinding.j0(382, this.f51498H);
        }
        Boolean bool2 = this.f51499L;
        if (bool2 == null ? c4189v0.f51499L != null : !bool2.equals(c4189v0.f51499L)) {
            viewDataBinding.j0(386, this.f51499L);
        }
        Boolean bool3 = this.f51500M;
        if (bool3 == null ? c4189v0.f51500M != null : !bool3.equals(c4189v0.f51500M)) {
            viewDataBinding.j0(385, this.f51500M);
        }
        String str4 = this.f51501Q;
        if (str4 == null ? c4189v0.f51501Q != null : !str4.equals(c4189v0.f51501Q)) {
            viewDataBinding.j0(405, this.f51501Q);
        }
        String str5 = this.f51502T;
        if (str5 == null ? c4189v0.f51502T != null : !str5.equals(c4189v0.f51502T)) {
            viewDataBinding.j0(65, this.f51502T);
        }
        Boolean bool4 = this.f51503U;
        if (bool4 == null ? c4189v0.f51503U != null : !bool4.equals(c4189v0.f51503U)) {
            viewDataBinding.j0(BR.isFollowButtonInactive, this.f51503U);
        }
        int i10 = this.f51504V;
        if (i10 != c4189v0.f51504V) {
            viewDataBinding.j0(336, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C4189v0, AbstractC3235l.a> b0Var = this.f51505k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4189v0) || !super.equals(obj)) {
            return false;
        }
        C4189v0 c4189v0 = (C4189v0) obj;
        if ((this.f51505k == null) != (c4189v0.f51505k == null)) {
            return false;
        }
        String str = this.l;
        if (str == null ? c4189v0.l != null : !str.equals(c4189v0.l)) {
            return false;
        }
        String str2 = this.f51506x;
        if (str2 == null ? c4189v0.f51506x != null : !str2.equals(c4189v0.f51506x)) {
            return false;
        }
        String str3 = this.f51507y;
        if (str3 == null ? c4189v0.f51507y != null : !str3.equals(c4189v0.f51507y)) {
            return false;
        }
        Boolean bool = this.f51498H;
        if (bool == null ? c4189v0.f51498H != null : !bool.equals(c4189v0.f51498H)) {
            return false;
        }
        Boolean bool2 = this.f51499L;
        if (bool2 == null ? c4189v0.f51499L != null : !bool2.equals(c4189v0.f51499L)) {
            return false;
        }
        Boolean bool3 = this.f51500M;
        if (bool3 == null ? c4189v0.f51500M != null : !bool3.equals(c4189v0.f51500M)) {
            return false;
        }
        String str4 = this.f51501Q;
        if (str4 == null ? c4189v0.f51501Q != null : !str4.equals(c4189v0.f51501Q)) {
            return false;
        }
        String str5 = this.f51502T;
        if (str5 == null ? c4189v0.f51502T != null : !str5.equals(c4189v0.f51502T)) {
            return false;
        }
        Boolean bool4 = this.f51503U;
        if (bool4 == null ? c4189v0.f51503U == null : bool4.equals(c4189v0.f51503U)) {
            return this.f51504V == c4189v0.f51504V;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f51505k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51506x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f51507y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f51498H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f51499L;
        int iHashCode6 = (iHashCode5 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.f51500M;
        int iHashCode7 = (iHashCode6 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        String str4 = this.f51501Q;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f51502T;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool4 = this.f51503U;
        return ((iHashCode9 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + this.f51504V;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.list_item_collab_invitee;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ListItemCollabInviteeBindingModel_{title=" + this.l + ", subtitle=" + this.f51506x + ", imageUrl=" + this.f51507y + ", showButtons=" + this.f51498H + ", showFollowButton=" + this.f51499L + ", showDivider=" + this.f51500M + ", socialProfileId=" + this.f51501Q + ", buttonText=" + this.f51502T + ", isFollowButtonInactive=" + this.f51503U + ", position=" + this.f51504V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
