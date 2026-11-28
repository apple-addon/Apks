package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37985H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f37986L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f37987M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f37988Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.j0 f37989k;
    public X8.k0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f37990x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f37991y;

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
        X8.k0 k0Var = this.l;
        if (k0Var != null) {
            k0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37990x))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f37991y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.explicit, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute explicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(138, null)) {
            throw new IllegalStateException("The attribute explicitDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37985H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f37986L)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(93, Integer.valueOf(this.f37987M))) {
            throw new IllegalStateException("The attribute contentType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f37988Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof F1)) {
            K(viewDataBinding);
            return;
        }
        F1 f10 = (F1) abstractC3245w;
        if (Float.compare(f10.f37990x, this.f37990x) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37990x));
        }
        String str = this.f37991y;
        if (str == null ? f10.f37991y != null : !str.equals(f10.f37991y)) {
            viewDataBinding.j0(BR.title, this.f37991y);
        }
        String str2 = this.f37985H;
        if (str2 == null ? f10.f37985H != null : !str2.equals(f10.f37985H)) {
            viewDataBinding.j0(BR.subtitle, this.f37985H);
        }
        String str3 = this.f37986L;
        if (str3 == null ? f10.f37986L != null : !str3.equals(f10.f37986L)) {
            viewDataBinding.j0(108, this.f37986L);
        }
        int i10 = this.f37987M;
        if (i10 != f10.f37987M) {
            viewDataBinding.j0(93, Integer.valueOf(i10));
        }
        String str4 = this.f37988Q;
        String str5 = f10.f37988Q;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.j0(BR.imageUrl, this.f37988Q);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.j0 j0Var = this.f37989k;
        if (j0Var != null) {
            j0Var.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof F1) && super.equals(obj)) {
                F1 f10 = (F1) obj;
                if ((this.f37989k == null) == (f10.f37989k == null)) {
                    if ((this.l == null) == (f10.l == null) && Float.compare(f10.f37990x, this.f37990x) == 0 && ((str = this.f37991y) == null ? f10.f37991y == null : str.equals(f10.f37991y)) && ((str2 = this.f37985H) == null ? f10.f37985H == null : str2.equals(f10.f37985H)) && ((str3 = this.f37986L) == null ? f10.f37986L == null : str3.equals(f10.f37986L)) && this.f37987M == f10.f37987M && ((str4 = this.f37988Q) == null ? f10.f37988Q == null : str4.equals(f10.f37988Q))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f37989k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        float f10 = this.f37990x;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.f37991y;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 29791;
        String str2 = this.f37985H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37986L;
        int iHashCode4 = (((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f37987M) * 31;
        String str4 = this.f37988Q;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_multiroom_feature_b;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingMultiroomFeatureBBindingModel_{imageAspectRatio=" + this.f37990x + ", title=" + this.f37991y + ", explicit=false, explicitDescription=null, subtitle=" + this.f37985H + ", description=" + this.f37986L + ", contentType=" + this.f37987M + ", imageUrl=" + this.f37988Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.k0 k0Var = this.l;
        if (k0Var != null) {
            k0Var.g(this, aVar, i10);
        }
    }
}
