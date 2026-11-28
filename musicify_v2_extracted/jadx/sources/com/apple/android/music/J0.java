package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f38026k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f38028y;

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
        if (!viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f38026k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.message, this.f38027x)) {
            throw new IllegalStateException("The attribute message was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.indicatorColor, Integer.valueOf(this.f38028y))) {
            throw new IllegalStateException("The attribute indicatorColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof J0)) {
            K(viewDataBinding);
            return;
        }
        J0 j10 = (J0) abstractC3245w;
        if (Float.compare(j10.f38026k, this.f38026k) != 0) {
            viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f38026k));
        }
        String str = this.l;
        if (str == null ? j10.l != null : !str.equals(j10.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        String str2 = this.f38027x;
        if (str2 == null ? j10.f38027x != null : !str2.equals(j10.f38027x)) {
            viewDataBinding.j0(BR.message, this.f38027x);
        }
        int i10 = this.f38028y;
        if (i10 != j10.f38028y) {
            viewDataBinding.j0(BR.indicatorColor, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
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
        if (!(obj instanceof J0) || !super.equals(obj)) {
            return false;
        }
        J0 j10 = (J0) obj;
        j10.getClass();
        if (Float.compare(j10.f38026k, this.f38026k) != 0) {
            return false;
        }
        String str = this.l;
        if (str != null) {
            if (!str.equals(j10.l)) {
                return false;
            }
        } else if (j10.l != null) {
            return false;
        }
        String str2 = this.f38027x;
        if (str2 != null) {
            if (!str2.equals(j10.f38027x)) {
                return false;
            }
        } else if (j10.f38027x != null) {
            return false;
        }
        return this.f38028y == j10.f38028y;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        float f10 = this.f38026k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.l;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38027x;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f38028y;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.offline_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "OfflineBannerBindingModel_{horizontalMargin=" + this.f38026k + ", title=" + this.l + ", message=" + this.f38027x + ", indicatorColor=" + this.f38028y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
