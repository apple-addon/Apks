package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15602v0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a>, InterfaceC15358u0 {

    /* JADX INFO: renamed from: H */
    public Boolean f52882H;

    /* JADX INFO: renamed from: L */
    public Boolean f52883L;

    /* JADX INFO: renamed from: M */
    public Boolean f52884M;

    /* JADX INFO: renamed from: Q */
    public String f52885Q;

    /* JADX INFO: renamed from: T */
    public String f52886T;

    /* JADX INFO: renamed from: U */
    public Boolean f52887U;

    /* JADX INFO: renamed from: V */
    public int f52888V;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C15602v0, AbstractC10432l.a> f52889k;

    /* JADX INFO: renamed from: l */
    public String f52890l;

    /* JADX INFO: renamed from: x */
    public String f52891x;

    /* JADX INFO: renamed from: y */
    public String f52892y;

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
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f52890l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52891x)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f52892y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(382, this.f52882H)) {
            throw new IllegalStateException("The attribute showButtons was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(386, this.f52883L)) {
            throw new IllegalStateException("The attribute showFollowButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(385, this.f52884M)) {
            throw new IllegalStateException("The attribute showDivider was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(405, this.f52885Q)) {
            throw new IllegalStateException("The attribute socialProfileId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(65, this.f52886T)) {
            throw new IllegalStateException("The attribute buttonText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isFollowButtonInactive, this.f52887U)) {
            throw new IllegalStateException("The attribute isFollowButtonInactive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, Integer.valueOf(this.f52888V))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15602v0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15602v0 c15602v0 = (C15602v0) abstractC10469w;
        String str = this.f52890l;
        if (str == null ? c15602v0.f52890l != null : !str.equals(c15602v0.f52890l)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f52890l);
        }
        String str2 = this.f52891x;
        if (str2 == null ? c15602v0.f52891x != null : !str2.equals(c15602v0.f52891x)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52891x);
        }
        String str3 = this.f52892y;
        if (str3 == null ? c15602v0.f52892y != null : !str3.equals(c15602v0.f52892y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f52892y);
        }
        Boolean bool = this.f52882H;
        if (bool == null ? c15602v0.f52882H != null : !bool.equals(c15602v0.f52882H)) {
            viewDataBinding.mo11688j0(382, this.f52882H);
        }
        Boolean bool2 = this.f52883L;
        if (bool2 == null ? c15602v0.f52883L != null : !bool2.equals(c15602v0.f52883L)) {
            viewDataBinding.mo11688j0(386, this.f52883L);
        }
        Boolean bool3 = this.f52884M;
        if (bool3 == null ? c15602v0.f52884M != null : !bool3.equals(c15602v0.f52884M)) {
            viewDataBinding.mo11688j0(385, this.f52884M);
        }
        String str4 = this.f52885Q;
        if (str4 == null ? c15602v0.f52885Q != null : !str4.equals(c15602v0.f52885Q)) {
            viewDataBinding.mo11688j0(405, this.f52885Q);
        }
        String str5 = this.f52886T;
        if (str5 == null ? c15602v0.f52886T != null : !str5.equals(c15602v0.f52886T)) {
            viewDataBinding.mo11688j0(65, this.f52886T);
        }
        Boolean bool4 = this.f52887U;
        if (bool4 == null ? c15602v0.f52887U != null : !bool4.equals(c15602v0.f52887U)) {
            viewDataBinding.mo11688j0(C13449BR.isFollowButtonInactive, this.f52887U);
        }
        int i10 = this.f52888V;
        if (i10 != c15602v0.f52888V) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C15602v0, AbstractC10432l.a> interfaceC10411b0 = this.f52889k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C15602v0) || !super.equals(obj)) {
            return false;
        }
        C15602v0 c15602v0 = (C15602v0) obj;
        if ((this.f52889k == null) != (c15602v0.f52889k == null)) {
            return false;
        }
        String str = this.f52890l;
        if (str == null ? c15602v0.f52890l != null : !str.equals(c15602v0.f52890l)) {
            return false;
        }
        String str2 = this.f52891x;
        if (str2 == null ? c15602v0.f52891x != null : !str2.equals(c15602v0.f52891x)) {
            return false;
        }
        String str3 = this.f52892y;
        if (str3 == null ? c15602v0.f52892y != null : !str3.equals(c15602v0.f52892y)) {
            return false;
        }
        Boolean bool = this.f52882H;
        if (bool == null ? c15602v0.f52882H != null : !bool.equals(c15602v0.f52882H)) {
            return false;
        }
        Boolean bool2 = this.f52883L;
        if (bool2 == null ? c15602v0.f52883L != null : !bool2.equals(c15602v0.f52883L)) {
            return false;
        }
        Boolean bool3 = this.f52884M;
        if (bool3 == null ? c15602v0.f52884M != null : !bool3.equals(c15602v0.f52884M)) {
            return false;
        }
        String str4 = this.f52885Q;
        if (str4 == null ? c15602v0.f52885Q != null : !str4.equals(c15602v0.f52885Q)) {
            return false;
        }
        String str5 = this.f52886T;
        if (str5 == null ? c15602v0.f52886T != null : !str5.equals(c15602v0.f52886T)) {
            return false;
        }
        Boolean bool4 = this.f52887U;
        if (bool4 == null ? c15602v0.f52887U == null : bool4.equals(c15602v0.f52887U)) {
            return this.f52888V == c15602v0.f52888V;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f52889k != null ? 1 : 0)) * 923521;
        String str = this.f52890l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f52891x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f52892y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f52882H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f52883L;
        int iHashCode6 = (iHashCode5 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.f52884M;
        int iHashCode7 = (iHashCode6 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        String str4 = this.f52885Q;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f52886T;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool4 = this.f52887U;
        return ((iHashCode9 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + this.f52888V;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.list_item_collab_invitee;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ListItemCollabInviteeBindingModel_{title=" + this.f52890l + ", subtitle=" + this.f52891x + ", imageUrl=" + this.f52892y + ", showButtons=" + this.f52882H + ", showFollowButton=" + this.f52883L + ", showDivider=" + this.f52884M + ", socialProfileId=" + this.f52885Q + ", buttonText=" + this.f52886T + ", isFollowButtonInactive=" + this.f52887U + ", position=" + this.f52888V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
