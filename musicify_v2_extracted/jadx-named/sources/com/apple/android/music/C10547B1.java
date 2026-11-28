package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.B1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10547B1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38500H;

    /* JADX INFO: renamed from: L */
    public String f38501L;

    /* JADX INFO: renamed from: M */
    public String f38502M;

    /* JADX INFO: renamed from: Q */
    public Integer f38503Q;

    /* JADX INFO: renamed from: T */
    public SocialProfileStatus f38504T;

    /* JADX INFO: renamed from: k */
    public ListenNowEpoxyController.C13070K f38505k;

    /* JADX INFO: renamed from: l */
    public ListenNowEpoxyController.C13071L f38506l;

    /* JADX INFO: renamed from: x */
    public String f38507x;

    /* JADX INFO: renamed from: y */
    public String f38508y;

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
        ListenNowEpoxyController.C13071L c13071l = this.f38506l;
        if (c13071l != null) {
            c13071l.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38507x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38508y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38500H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38501L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.nonProfileFollowButtonText, this.f38502M)) {
            throw new IllegalStateException("The attribute nonProfileFollowButtonText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38503Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(404, this.f38504T)) {
            throw new IllegalStateException("The attribute socialProfileFollowStatus was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10547B1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10547B1 c10547b1 = (C10547B1) abstractC10469w;
        String str = this.f38507x;
        if (str == null ? c10547b1.f38507x != null : !str.equals(c10547b1.f38507x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38507x);
        }
        String str2 = this.f38508y;
        if (str2 == null ? c10547b1.f38508y != null : !str2.equals(c10547b1.f38508y)) {
            viewDataBinding.mo11688j0(26, this.f38508y);
        }
        String str3 = this.f38500H;
        if (str3 == null ? c10547b1.f38500H != null : !str3.equals(c10547b1.f38500H)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38500H);
        }
        String str4 = this.f38501L;
        if (str4 == null ? c10547b1.f38501L != null : !str4.equals(c10547b1.f38501L)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38501L);
        }
        String str5 = this.f38502M;
        if (str5 == null ? c10547b1.f38502M != null : !str5.equals(c10547b1.f38502M)) {
            viewDataBinding.mo11688j0(C13449BR.nonProfileFollowButtonText, this.f38502M);
        }
        Integer num = this.f38503Q;
        if (num == null ? c10547b1.f38503Q != null : !num.equals(c10547b1.f38503Q)) {
            viewDataBinding.mo11688j0(131, this.f38503Q);
        }
        SocialProfileStatus socialProfileStatus = this.f38504T;
        SocialProfileStatus socialProfileStatus2 = c10547b1.f38504T;
        if (socialProfileStatus != null) {
            if (socialProfileStatus.equals(socialProfileStatus2)) {
                return;
            }
        } else if (socialProfileStatus2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(404, this.f38504T);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13070K c13070k = this.f38505k;
        if (c13070k != null) {
            c13070k.onModelBound(this, aVar, i10);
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
        Integer num;
        SocialProfileStatus socialProfileStatus;
        if (obj != this) {
            if ((obj instanceof C10547B1) && super.equals(obj)) {
                C10547B1 c10547b1 = (C10547B1) obj;
                if ((this.f38505k == null) == (c10547b1.f38505k == null)) {
                    if ((this.f38506l == null) == (c10547b1.f38506l == null) && ((str = this.f38507x) == null ? c10547b1.f38507x == null : str.equals(c10547b1.f38507x)) && ((str2 = this.f38508y) == null ? c10547b1.f38508y == null : str2.equals(c10547b1.f38508y)) && ((str3 = this.f38500H) == null ? c10547b1.f38500H == null : str3.equals(c10547b1.f38500H)) && ((str4 = this.f38501L) == null ? c10547b1.f38501L == null : str4.equals(c10547b1.f38501L)) && ((str5 = this.f38502M) == null ? c10547b1.f38502M == null : str5.equals(c10547b1.f38502M)) && ((num = this.f38503Q) == null ? c10547b1.f38503Q == null : num.equals(c10547b1.f38503Q)) && ((socialProfileStatus = this.f38504T) == null ? c10547b1.f38504T == null : socialProfileStatus.equals(c10547b1.f38504T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38505k != null ? 1 : 0)) * 961) + (this.f38506l == null ? 0 : 1)) * 961;
        String str = this.f38507x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38508y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38500H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38501L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38502M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num = this.f38503Q;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        SocialProfileStatus socialProfileStatus = this.f38504T;
        return iHashCode7 + (socialProfileStatus != null ? socialProfileStatus.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_l_friend;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridLFriendBindingModel_{imageUrl=" + this.f38507x + ", artworkBGColor=" + this.f38508y + ", title=" + this.f38500H + ", subtitle=" + this.f38501L + ", nonProfileFollowButtonText=" + this.f38502M + ", entityType=" + this.f38503Q + ", socialProfileFollowStatus=" + this.f38504T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13071L c13071l = this.f38506l;
        if (c13071l != null) {
            c13071l.mo218g(this, aVar, i10);
        }
    }
}
