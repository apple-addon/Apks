package com.apple.android.music;

import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3830n extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Integer f45544H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f45545L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f45546M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f45547Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f45548T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f45549U;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f45550k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f45551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f45552y;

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
        if (!viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f45550k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageWidth, Float.valueOf(this.l))) {
            throw new IllegalStateException("The attribute imageWidth was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageHeight, Float.valueOf(this.f45551x))) {
            throw new IllegalStateException("The attribute imageHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(188, this.f45552y)) {
            throw new IllegalStateException("The attribute imageSrc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(189, this.f45544H)) {
            throw new IllegalStateException("The attribute imageTint was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f45545L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f45546M)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(12, this.f45547Q)) {
            throw new IllegalStateException("The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(8, this.f45548T)) {
            throw new IllegalStateException("The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(112, this.f45549U)) {
            throw new IllegalStateException("The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3830n)) {
            K(viewDataBinding);
            return;
        }
        C3830n c3830n = (C3830n) abstractC3245w;
        if (Float.compare(c3830n.f45550k, this.f45550k) != 0) {
            viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.f45550k));
        }
        if (Float.compare(c3830n.l, this.l) != 0) {
            viewDataBinding.j0(BR.imageWidth, Float.valueOf(this.l));
        }
        if (Float.compare(c3830n.f45551x, this.f45551x) != 0) {
            viewDataBinding.j0(BR.imageHeight, Float.valueOf(this.f45551x));
        }
        Drawable drawable = this.f45552y;
        if (drawable == null ? c3830n.f45552y != null : !drawable.equals(c3830n.f45552y)) {
            viewDataBinding.j0(188, this.f45552y);
        }
        Integer num = this.f45544H;
        if (num == null ? c3830n.f45544H != null : !num.equals(c3830n.f45544H)) {
            viewDataBinding.j0(189, this.f45544H);
        }
        String str = this.f45545L;
        if (str == null ? c3830n.f45545L != null : !str.equals(c3830n.f45545L)) {
            viewDataBinding.j0(BR.title, this.f45545L);
        }
        String str2 = this.f45546M;
        if (str2 == null ? c3830n.f45546M != null : !str2.equals(c3830n.f45546M)) {
            viewDataBinding.j0(108, this.f45546M);
        }
        String str3 = this.f45547Q;
        if (str3 == null ? c3830n.f45547Q != null : !str3.equals(c3830n.f45547Q)) {
            viewDataBinding.j0(12, this.f45547Q);
        }
        com.airbnb.epoxy.q0 q0Var = this.f45548T;
        if ((q0Var == null) != (c3830n.f45548T == null)) {
            viewDataBinding.j0(8, q0Var);
        }
        com.airbnb.epoxy.q0 q0Var2 = this.f45549U;
        if ((q0Var2 == null) != (c3830n.f45549U == null)) {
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
        Drawable drawable;
        Integer num;
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if ((obj instanceof C3830n) && super.equals(obj)) {
                C3830n c3830n = (C3830n) obj;
                c3830n.getClass();
                if (Float.compare(c3830n.f45550k, this.f45550k) == 0 && Float.compare(c3830n.l, this.l) == 0 && Float.compare(c3830n.f45551x, this.f45551x) == 0 && ((drawable = this.f45552y) == null ? c3830n.f45552y == null : drawable.equals(c3830n.f45552y)) && ((num = this.f45544H) == null ? c3830n.f45544H == null : num.equals(c3830n.f45544H)) && ((str = this.f45545L) == null ? c3830n.f45545L == null : str.equals(c3830n.f45545L)) && ((str2 = this.f45546M) == null ? c3830n.f45546M == null : str2.equals(c3830n.f45546M)) && ((str3 = this.f45547Q) == null ? c3830n.f45547Q == null : str3.equals(c3830n.f45547Q))) {
                    if ((this.f45548T == null) == (c3830n.f45548T == null)) {
                        if ((this.f45549U == null) != (c3830n.f45549U == null)) {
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
        float f10 = this.f45550k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.l;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
        float f12 = this.f45551x;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
        Drawable drawable = this.f45552y;
        int iHashCode2 = (iFloatToIntBits3 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num = this.f45544H;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f45545L;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f45546M;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f45547Q;
        return ((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f45548T != null ? 1 : 0)) * 31) + (this.f45549U != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.action_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ActionBannerBindingModel_{horizontalMargin=" + this.f45550k + ", imageWidth=" + this.l + ", imageHeight=" + this.f45551x + ", imageSrc=" + this.f45552y + ", imageTint=" + this.f45544H + ", title=" + this.f45545L + ", description=" + this.f45546M + ", actionText=" + this.f45547Q + ", actionClickListener=" + this.f45548T + ", dismissClickListener=" + this.f45549U + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
