package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.K1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10576K1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38665H;

    /* JADX INFO: renamed from: L */
    public String f38666L;

    /* JADX INFO: renamed from: M */
    public Integer f38667M;

    /* JADX INFO: renamed from: k */
    public ListenNowEpoxyController.C13112q f38668k;

    /* JADX INFO: renamed from: l */
    public ListenNowEpoxyController.C13113r f38669l;

    /* JADX INFO: renamed from: x */
    public String f38670x;

    /* JADX INFO: renamed from: y */
    public String f38671y;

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
        ListenNowEpoxyController.C13113r c13113r = this.f38669l;
        if (c13113r != null) {
            c13113r.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38670x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38671y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38665H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(9, this.f38666L)) {
            throw new IllegalStateException("The attribute actionLabel was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38667M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10576K1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10576K1 c10576k1 = (C10576K1) abstractC10469w;
        String str = this.f38670x;
        if (str == null ? c10576k1.f38670x != null : !str.equals(c10576k1.f38670x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38670x);
        }
        String str2 = this.f38671y;
        if (str2 == null ? c10576k1.f38671y != null : !str2.equals(c10576k1.f38671y)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38671y);
        }
        String str3 = this.f38665H;
        if (str3 == null ? c10576k1.f38665H != null : !str3.equals(c10576k1.f38665H)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38665H);
        }
        String str4 = this.f38666L;
        if (str4 == null ? c10576k1.f38666L != null : !str4.equals(c10576k1.f38666L)) {
            viewDataBinding.mo11688j0(9, this.f38666L);
        }
        Integer num = this.f38667M;
        Integer num2 = c10576k1.f38667M;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(131, this.f38667M);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13112q c13112q = this.f38668k;
        if (c13112q != null) {
            c13112q.onModelBound(this, aVar, i10);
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
        Integer num;
        if (obj != this) {
            if ((obj instanceof C10576K1) && super.equals(obj)) {
                C10576K1 c10576k1 = (C10576K1) obj;
                if ((this.f38668k == null) == (c10576k1.f38668k == null)) {
                    if ((this.f38669l == null) == (c10576k1.f38669l == null) && ((str = this.f38670x) == null ? c10576k1.f38670x == null : str.equals(c10576k1.f38670x)) && ((str2 = this.f38671y) == null ? c10576k1.f38671y == null : str2.equals(c10576k1.f38671y)) && ((str3 = this.f38665H) == null ? c10576k1.f38665H == null : str3.equals(c10576k1.f38665H)) && ((str4 = this.f38666L) == null ? c10576k1.f38666L == null : str4.equals(c10576k1.f38666L)) && ((num = this.f38667M) == null ? c10576k1.f38667M == null : num.equals(c10576k1.f38667M))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38668k != null ? 1 : 0)) * 961) + (this.f38669l == null ? 0 : 1)) * 961;
        String str = this.f38670x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38671y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38665H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38666L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f38667M;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.view_listen_now_set_up_social_profile_block;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ViewListenNowSetUpSocialProfileBlockBindingModel_{imageUrl=" + this.f38670x + ", title=" + this.f38671y + ", subtitle=" + this.f38665H + ", actionLabel=" + this.f38666L + ", entityType=" + this.f38667M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ListenNowEpoxyController.C13113r c13113r = this.f38669l;
        if (c13113r != null) {
            c13113r.mo218g(this, aVar, i10);
        }
    }
}
