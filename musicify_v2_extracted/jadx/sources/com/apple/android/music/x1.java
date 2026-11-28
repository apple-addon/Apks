package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public EnumC3607i0 f51688H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f51689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f51690M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f51691Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Integer f51692T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f51693U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f51694V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f51695W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.Z f51696k;
    public X8.a0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f51697x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f51698y;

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
        X8.a0 a0Var = this.l;
        if (a0Var != null) {
            a0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f51697x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f51698y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f51688H)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f51689L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f51690M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f51691Q)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f51692T)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51693U))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f51694V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f51695W))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof x1)) {
            K(viewDataBinding);
            return;
        }
        x1 x1Var = (x1) abstractC3245w;
        String str = this.f51697x;
        if (str == null ? x1Var.f51697x != null : !str.equals(x1Var.f51697x)) {
            viewDataBinding.j0(BR.imageUrl, this.f51697x);
        }
        String str2 = this.f51698y;
        if (str2 == null ? x1Var.f51698y != null : !str2.equals(x1Var.f51698y)) {
            viewDataBinding.j0(26, this.f51698y);
        }
        EnumC3607i0 enumC3607i0 = this.f51688H;
        if (enumC3607i0 == null ? x1Var.f51688H != null : !enumC3607i0.equals(x1Var.f51688H)) {
            viewDataBinding.j0(28, this.f51688H);
        }
        String str3 = this.f51689L;
        if (str3 == null ? x1Var.f51689L != null : !str3.equals(x1Var.f51689L)) {
            viewDataBinding.j0(BR.title, this.f51689L);
        }
        String str4 = this.f51690M;
        if (str4 == null ? x1Var.f51690M != null : !str4.equals(x1Var.f51690M)) {
            viewDataBinding.j0(BR.subtitle, this.f51690M);
        }
        String str5 = this.f51691Q;
        if (str5 == null ? x1Var.f51691Q != null : !str5.equals(x1Var.f51691Q)) {
            viewDataBinding.j0(108, this.f51691Q);
        }
        Integer num = this.f51692T;
        if (num == null ? x1Var.f51692T != null : !num.equals(x1Var.f51692T)) {
            viewDataBinding.j0(131, this.f51692T);
        }
        if (Float.compare(x1Var.f51693U, this.f51693U) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51693U));
        }
        boolean z10 = this.f51694V;
        if (z10 != x1Var.f51694V) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f51695W;
        if (z11 != x1Var.f51695W) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.Z z10 = this.f51696k;
        if (z10 != null) {
            z10.onModelBound(this, aVar, i10);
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
        EnumC3607i0 enumC3607i0;
        String str3;
        String str4;
        String str5;
        Integer num;
        if (obj != this) {
            if ((obj instanceof x1) && super.equals(obj)) {
                x1 x1Var = (x1) obj;
                if ((this.f51696k == null) == (x1Var.f51696k == null)) {
                    if ((this.l == null) == (x1Var.l == null) && ((str = this.f51697x) == null ? x1Var.f51697x == null : str.equals(x1Var.f51697x)) && ((str2 = this.f51698y) == null ? x1Var.f51698y == null : str2.equals(x1Var.f51698y)) && ((enumC3607i0 = this.f51688H) == null ? x1Var.f51688H == null : enumC3607i0.equals(x1Var.f51688H)) && ((str3 = this.f51689L) == null ? x1Var.f51689L == null : str3.equals(x1Var.f51689L)) && ((str4 = this.f51690M) == null ? x1Var.f51690M == null : str4.equals(x1Var.f51690M)) && ((str5 = this.f51691Q) == null ? x1Var.f51691Q == null : str5.equals(x1Var.f51691Q)) && ((num = this.f51692T) == null ? x1Var.f51692T == null : num.equals(x1Var.f51692T)) && Float.compare(x1Var.f51693U, this.f51693U) == 0 && this.f51694V == x1Var.f51694V && this.f51695W == x1Var.f51695W) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f51696k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f51697x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51698y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        EnumC3607i0 enumC3607i0 = this.f51688H;
        int iHashCode4 = (iHashCode3 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f51689L;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51690M;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f51691Q;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num = this.f51692T;
        int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
        float f10 = this.f51693U;
        return ((((iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f51694V ? 1 : 0)) * 31) + (this.f51695W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_b_multiroom;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridBMultiroomBindingModel_{imageUrl=" + this.f51697x + ", artworkBGColor=" + this.f51698y + ", placeholderId=null, artworkShapeType=" + this.f51688H + ", title=" + this.f51689L + ", subtitle=" + this.f51690M + ", description=" + this.f51691Q + ", entityType=" + this.f51692T + ", imageAspectRatio=" + this.f51693U + ", isExplicit=" + this.f51694V + ", isFavorite=" + this.f51695W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.a0 a0Var = this.l;
        if (a0Var != null) {
            a0Var.g(this, aVar, i10);
        }
    }
}
