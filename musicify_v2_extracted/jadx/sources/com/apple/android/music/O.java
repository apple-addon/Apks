package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38127H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38128L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f38129M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f38130Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListenNowEpoxyController.C3739o f38131k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Integer f38132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38133y;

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
        if (!viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.l))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(188, null)) {
            throw new IllegalStateException("The attribute imageSrc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(189, this.f38132x)) {
            throw new IllegalStateException("The attribute imageTint was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38133y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38127H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(12, this.f38128L)) {
            throw new IllegalStateException("The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(8, null)) {
            throw new IllegalStateException("The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(383, Boolean.valueOf(this.f38129M))) {
            throw new IllegalStateException("The attribute showCloseButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.symbolImageRes, Integer.valueOf(this.f38130Q))) {
            throw new IllegalStateException("The attribute symbolImageRes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof O)) {
            K(viewDataBinding);
            return;
        }
        O o10 = (O) abstractC3245w;
        if (Float.compare(o10.l, this.l) != 0) {
            viewDataBinding.j0(BR.horizontalMargin, Float.valueOf(this.l));
        }
        Integer num = this.f38132x;
        if (num == null ? o10.f38132x != null : !num.equals(o10.f38132x)) {
            viewDataBinding.j0(189, this.f38132x);
        }
        String str = this.f38133y;
        if (str == null ? o10.f38133y != null : !str.equals(o10.f38133y)) {
            viewDataBinding.j0(BR.title, this.f38133y);
        }
        String str2 = this.f38127H;
        if (str2 == null ? o10.f38127H != null : !str2.equals(o10.f38127H)) {
            viewDataBinding.j0(108, this.f38127H);
        }
        String str3 = this.f38128L;
        if (str3 == null ? o10.f38128L != null : !str3.equals(o10.f38128L)) {
            viewDataBinding.j0(12, this.f38128L);
        }
        boolean z10 = this.f38129M;
        if (z10 != o10.f38129M) {
            viewDataBinding.j0(383, Boolean.valueOf(z10));
        }
        int i10 = this.f38130Q;
        if (i10 != o10.f38130Q) {
            viewDataBinding.j0(BR.symbolImageRes, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.C3739o c3739o = this.f38131k;
        if (c3739o != null) {
            c3739o.onModelBound(this, aVar, i10);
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
        Integer num;
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if ((obj instanceof O) && super.equals(obj)) {
                O o10 = (O) obj;
                if ((this.f38131k == null) == (o10.f38131k == null) && Float.compare(o10.l, this.l) == 0 && ((num = this.f38132x) == null ? o10.f38132x == null : num.equals(o10.f38132x)) && ((str = this.f38133y) == null ? o10.f38133y == null : str.equals(o10.f38133y)) && ((str2 = this.f38127H) == null ? o10.f38127H == null : str2.equals(o10.f38127H)) && ((str3 = this.f38128L) == null ? o10.f38128L == null : str3.equals(o10.f38128L)) && this.f38129M == o10.f38129M && this.f38130Q == o10.f38130Q) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38131k != null ? 1 : 0)) * 923521;
        float f10 = this.l;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 961;
        Integer num = this.f38132x;
        int iHashCode2 = (iFloatToIntBits + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f38133y;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38127H;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38128L;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 961) + (this.f38129M ? 1 : 0)) * 31) + this.f38130Q;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.concerts_tooltip_layout;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ConcertsTooltipLayoutBindingModel_{horizontalMargin=" + this.l + ", imageSrc=null, imageTint=" + this.f38132x + ", title=" + this.f38133y + ", description=" + this.f38127H + ", actionText=" + this.f38128L + ", actionClickListener=null, showCloseButton=" + this.f38129M + ", symbolImageRes=" + this.f38130Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
