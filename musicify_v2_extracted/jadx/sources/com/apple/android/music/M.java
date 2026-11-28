package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38078H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38079L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f38080k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38082y;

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
        if (!viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f38080k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38081x)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(12, this.f38082y)) {
            throw new IllegalStateException("The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(8, this.f38078H)) {
            throw new IllegalStateException("The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(112, this.f38079L)) {
            throw new IllegalStateException("The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof M)) {
            K(viewDataBinding);
            return;
        }
        M m10 = (M) abstractC3245w;
        if (Float.compare(m10.f38080k, this.f38080k) != 0) {
            viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f38080k));
        }
        String str = this.l;
        if (str == null ? m10.l != null : !str.equals(m10.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        String str2 = this.f38081x;
        if (str2 == null ? m10.f38081x != null : !str2.equals(m10.f38081x)) {
            viewDataBinding.j0(108, this.f38081x);
        }
        String str3 = this.f38082y;
        if (str3 == null ? m10.f38082y != null : !str3.equals(m10.f38082y)) {
            viewDataBinding.j0(12, this.f38082y);
        }
        com.airbnb.epoxy.q0 q0Var = this.f38078H;
        if ((q0Var == null) != (m10.f38078H == null)) {
            viewDataBinding.j0(8, q0Var);
        }
        com.airbnb.epoxy.q0 q0Var2 = this.f38079L;
        if ((q0Var2 == null) != (m10.f38079L == null)) {
            viewDataBinding.j0(112, q0Var2);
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
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if ((obj instanceof M) && super.equals(obj)) {
                M m10 = (M) obj;
                m10.getClass();
                if (Float.compare(m10.f38080k, this.f38080k) == 0 && ((str = this.l) == null ? m10.l == null : str.equals(m10.l)) && ((str2 = this.f38081x) == null ? m10.f38081x == null : str2.equals(m10.f38081x)) && ((str3 = this.f38082y) == null ? m10.f38082y == null : str3.equals(m10.f38082y))) {
                    if ((this.f38078H == null) == (m10.f38078H == null)) {
                        if ((this.f38079L == null) != (m10.f38079L == null)) {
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
        int iHashCode = super.hashCode() * 28629151;
        float f10 = this.f38080k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.l;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38081x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38082y;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f38078H != null ? 1 : 0)) * 31) + (this.f38079L != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.completion_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "CompletionBannerBindingModel_{horizontalMargin=" + this.f38080k + ", title=" + this.l + ", description=" + this.f38081x + ", actionText=" + this.f38082y + ", actionClickListener=" + this.f38078H + ", dismissClickListener=" + this.f38079L + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
