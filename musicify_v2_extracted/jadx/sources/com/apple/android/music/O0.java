package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f38134k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Float f38135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f38136y;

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
        if (!viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f38134k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.message, this.l)) {
            throw new IllegalStateException("The attribute message was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.progress, this.f38135x)) {
            throw new IllegalStateException("The attribute progress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.indicatorColor, Integer.valueOf(this.f38136y))) {
            throw new IllegalStateException("The attribute indicatorColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof O0)) {
            K(viewDataBinding);
            return;
        }
        O0 o10 = (O0) abstractC3245w;
        if (Float.compare(o10.f38134k, this.f38134k) != 0) {
            viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f38134k));
        }
        String str = this.l;
        if (str == null ? o10.l != null : !str.equals(o10.l)) {
            viewDataBinding.j0(BR.message, this.l);
        }
        Float f10 = this.f38135x;
        if (f10 == null ? o10.f38135x != null : !f10.equals(o10.f38135x)) {
            viewDataBinding.j0(BR.progress, this.f38135x);
        }
        int i10 = this.f38136y;
        if (i10 != o10.f38136y) {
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
        if (!(obj instanceof O0) || !super.equals(obj)) {
            return false;
        }
        O0 o10 = (O0) obj;
        o10.getClass();
        if (Float.compare(o10.f38134k, this.f38134k) != 0) {
            return false;
        }
        String str = this.l;
        if (str == null ? o10.l != null : !str.equals(o10.l)) {
            return false;
        }
        Float f10 = this.f38135x;
        if (f10 == null ? o10.f38135x == null : f10.equals(o10.f38135x)) {
            return this.f38136y == o10.f38136y;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        float f10 = this.f38134k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.l;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        Float f11 = this.f38135x;
        return ((iHashCode2 + (f11 != null ? f11.hashCode() : 0)) * 31) + this.f38136y;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.progress_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ProgressBannerBindingModel_{horizontalMargin=" + this.f38134k + ", message=" + this.l + ", progress=" + this.f38135x + ", indicatorColor=" + this.f38136y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
