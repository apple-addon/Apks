package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f50632H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f50633L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f50634M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f50635Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f50636T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f50637U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f50638V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public EnumC3607i0 f50639W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.T f50640k;
    public X8.U l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f50641x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f50642y;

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
        X8.U u9 = this.l;
        if (u9 != null) {
            u9.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.title, this.f50641x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f50642y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f50632H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(69, null)) {
            throw new IllegalStateException("The attribute caption1 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(70, null)) {
            throw new IllegalStateException("The attribute caption2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f50633L))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f50634M))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(93, 0)) {
            throw new IllegalStateException("The attribute contentType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f50635Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f50636T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f50637U)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, Integer.valueOf(this.f50638V))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f50639W)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof u1)) {
            K(viewDataBinding);
            return;
        }
        u1 u1Var = (u1) abstractC3245w;
        String str = this.f50641x;
        if (str == null ? u1Var.f50641x != null : !str.equals(u1Var.f50641x)) {
            viewDataBinding.j0(BR.title, this.f50641x);
        }
        String str2 = this.f50642y;
        if (str2 == null ? u1Var.f50642y != null : !str2.equals(u1Var.f50642y)) {
            viewDataBinding.j0(BR.subtitle, this.f50642y);
        }
        String str3 = this.f50632H;
        if (str3 == null ? u1Var.f50632H != null : !str3.equals(u1Var.f50632H)) {
            viewDataBinding.j0(108, this.f50632H);
        }
        boolean z10 = this.f50633L;
        if (z10 != u1Var.f50633L) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f50634M;
        if (z11 != u1Var.f50634M) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        String str4 = this.f50635Q;
        if (str4 == null ? u1Var.f50635Q != null : !str4.equals(u1Var.f50635Q)) {
            viewDataBinding.j0(BR.imageUrl, this.f50635Q);
        }
        if (Float.compare(u1Var.f50636T, this.f50636T) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f50636T));
        }
        String str5 = this.f50637U;
        if (str5 == null ? u1Var.f50637U != null : !str5.equals(u1Var.f50637U)) {
            viewDataBinding.j0(26, this.f50637U);
        }
        int i10 = this.f50638V;
        if (i10 != u1Var.f50638V) {
            viewDataBinding.j0(131, Integer.valueOf(i10));
        }
        EnumC3607i0 enumC3607i0 = this.f50639W;
        EnumC3607i0 enumC3607i1 = u1Var.f50639W;
        if (enumC3607i0 != null) {
            if (enumC3607i0.equals(enumC3607i1)) {
                return;
            }
        } else if (enumC3607i1 == null) {
            return;
        }
        viewDataBinding.j0(28, this.f50639W);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.T t9 = this.f50640k;
        if (t9 != null) {
            t9.onModelBound(this, aVar, i10);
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
        String str5;
        EnumC3607i0 enumC3607i0;
        if (obj != this) {
            if ((obj instanceof u1) && super.equals(obj)) {
                u1 u1Var = (u1) obj;
                if ((this.f50640k == null) == (u1Var.f50640k == null)) {
                    if ((this.l == null) == (u1Var.l == null) && ((str = this.f50641x) == null ? u1Var.f50641x == null : str.equals(u1Var.f50641x)) && ((str2 = this.f50642y) == null ? u1Var.f50642y == null : str2.equals(u1Var.f50642y)) && ((str3 = this.f50632H) == null ? u1Var.f50632H == null : str3.equals(u1Var.f50632H)) && this.f50633L == u1Var.f50633L && this.f50634M == u1Var.f50634M && ((str4 = this.f50635Q) == null ? u1Var.f50635Q == null : str4.equals(u1Var.f50635Q)) && Float.compare(u1Var.f50636T, this.f50636T) == 0 && ((str5 = this.f50637U) == null ? u1Var.f50637U == null : str5.equals(u1Var.f50637U)) && this.f50638V == u1Var.f50638V && ((enumC3607i0 = this.f50639W) == null ? u1Var.f50639W == null : enumC3607i0.equals(u1Var.f50639W))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f50640k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f50641x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50642y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f50632H;
        int iHashCode4 = (((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 29791) + (this.f50633L ? 1 : 0)) * 31) + (this.f50634M ? 1 : 0)) * 961;
        String str4 = this.f50635Q;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        float f10 = this.f50636T;
        int iFloatToIntBits = (iHashCode5 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str5 = this.f50637U;
        int iHashCode6 = (((iFloatToIntBits + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f50638V) * 31;
        EnumC3607i0 enumC3607i0 = this.f50639W;
        return iHashCode6 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_a_c;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridACBindingModel_{title=" + this.f50641x + ", subtitle=" + this.f50642y + ", description=" + this.f50632H + ", caption1=null, caption2=null, isExplicit=" + this.f50633L + ", isFavorite=" + this.f50634M + ", contentType=0, imageUrl=" + this.f50635Q + ", imageAspectRatio=" + this.f50636T + ", artworkBGColor=" + this.f50637U + ", entityType=" + this.f50638V + ", artworkShapeType=" + this.f50639W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.U u9 = this.l;
        if (u9 != null) {
            u9.g(this, aVar, i10);
        }
    }
}
