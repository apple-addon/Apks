package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38049H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38050L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f38051M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListenNowEpoxyController.C3741q f38052k;
    public ListenNowEpoxyController.C3742r l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38053x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38054y;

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
        ListenNowEpoxyController.C3742r c3742r = this.l;
        if (c3742r != null) {
            c3742r.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f38053x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38054y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38049H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(9, this.f38050L)) {
            throw new IllegalStateException("The attribute actionLabel was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38051M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof K1)) {
            K(viewDataBinding);
            return;
        }
        K1 k10 = (K1) abstractC3245w;
        String str = this.f38053x;
        if (str == null ? k10.f38053x != null : !str.equals(k10.f38053x)) {
            viewDataBinding.j0(BR.imageUrl, this.f38053x);
        }
        String str2 = this.f38054y;
        if (str2 == null ? k10.f38054y != null : !str2.equals(k10.f38054y)) {
            viewDataBinding.j0(BR.title, this.f38054y);
        }
        String str3 = this.f38049H;
        if (str3 == null ? k10.f38049H != null : !str3.equals(k10.f38049H)) {
            viewDataBinding.j0(BR.subtitle, this.f38049H);
        }
        String str4 = this.f38050L;
        if (str4 == null ? k10.f38050L != null : !str4.equals(k10.f38050L)) {
            viewDataBinding.j0(9, this.f38050L);
        }
        Integer num = this.f38051M;
        Integer num2 = k10.f38051M;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(131, this.f38051M);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.C3741q c3741q = this.f38052k;
        if (c3741q != null) {
            c3741q.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof K1) && super.equals(obj)) {
                K1 k10 = (K1) obj;
                if ((this.f38052k == null) == (k10.f38052k == null)) {
                    if ((this.l == null) == (k10.l == null) && ((str = this.f38053x) == null ? k10.f38053x == null : str.equals(k10.f38053x)) && ((str2 = this.f38054y) == null ? k10.f38054y == null : str2.equals(k10.f38054y)) && ((str3 = this.f38049H) == null ? k10.f38049H == null : str3.equals(k10.f38049H)) && ((str4 = this.f38050L) == null ? k10.f38050L == null : str4.equals(k10.f38050L)) && ((num = this.f38051M) == null ? k10.f38051M == null : num.equals(k10.f38051M))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38052k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f38053x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38054y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38049H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38050L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f38051M;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.view_listen_now_set_up_social_profile_block;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ViewListenNowSetUpSocialProfileBlockBindingModel_{imageUrl=" + this.f38053x + ", title=" + this.f38054y + ", subtitle=" + this.f38049H + ", actionLabel=" + this.f38050L + ", entityType=" + this.f38051M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.C3742r c3742r = this.l;
        if (c3742r != null) {
            c3742r.g(this, aVar, i10);
        }
    }
}
