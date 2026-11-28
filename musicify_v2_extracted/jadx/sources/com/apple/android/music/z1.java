package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Integer f51721H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public EnumC3607i0 f51722L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f51723M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f51724Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Integer f51725T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f51726U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f51727V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f51728W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EditorialGroupingEpoxyController.q f51729k;
    public EditorialGroupingEpoxyController.r l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f51730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f51731y;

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
        EditorialGroupingEpoxyController.r rVar = this.l;
        if (rVar != null) {
            rVar.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f51730x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f51731y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f51721H)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f51722L)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f51723M)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, this.f51724Q)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f51725T)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51726U))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f51727V))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f51728W))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof z1)) {
            K(viewDataBinding);
            return;
        }
        z1 z1Var = (z1) abstractC3245w;
        String str = this.f51730x;
        if (str == null ? z1Var.f51730x != null : !str.equals(z1Var.f51730x)) {
            viewDataBinding.j0(BR.imageUrl, this.f51730x);
        }
        String str2 = this.f51731y;
        if (str2 == null ? z1Var.f51731y != null : !str2.equals(z1Var.f51731y)) {
            viewDataBinding.j0(26, this.f51731y);
        }
        Integer num = this.f51721H;
        if (num == null ? z1Var.f51721H != null : !num.equals(z1Var.f51721H)) {
            viewDataBinding.j0(323, this.f51721H);
        }
        EnumC3607i0 enumC3607i0 = this.f51722L;
        if (enumC3607i0 == null ? z1Var.f51722L != null : !enumC3607i0.equals(z1Var.f51722L)) {
            viewDataBinding.j0(28, this.f51722L);
        }
        String str3 = this.f51723M;
        if (str3 == null ? z1Var.f51723M != null : !str3.equals(z1Var.f51723M)) {
            viewDataBinding.j0(BR.title, this.f51723M);
        }
        String str4 = this.f51724Q;
        if (str4 == null ? z1Var.f51724Q != null : !str4.equals(z1Var.f51724Q)) {
            viewDataBinding.j0(68, this.f51724Q);
        }
        Integer num2 = this.f51725T;
        if (num2 == null ? z1Var.f51725T != null : !num2.equals(z1Var.f51725T)) {
            viewDataBinding.j0(131, this.f51725T);
        }
        if (Float.compare(z1Var.f51726U, this.f51726U) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51726U));
        }
        boolean z10 = this.f51727V;
        if (z10 != z1Var.f51727V) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f51728W;
        if (z11 != z1Var.f51728W) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        EditorialGroupingEpoxyController.q qVar = this.f51729k;
        if (qVar != null) {
            qVar.onModelBound(this, aVar, i10);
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
        Integer num;
        EnumC3607i0 enumC3607i0;
        String str3;
        String str4;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof z1) && super.equals(obj)) {
                z1 z1Var = (z1) obj;
                if ((this.f51729k == null) == (z1Var.f51729k == null)) {
                    if ((this.l == null) == (z1Var.l == null) && ((str = this.f51730x) == null ? z1Var.f51730x == null : str.equals(z1Var.f51730x)) && ((str2 = this.f51731y) == null ? z1Var.f51731y == null : str2.equals(z1Var.f51731y)) && ((num = this.f51721H) == null ? z1Var.f51721H == null : num.equals(z1Var.f51721H)) && ((enumC3607i0 = this.f51722L) == null ? z1Var.f51722L == null : enumC3607i0.equals(z1Var.f51722L)) && ((str3 = this.f51723M) == null ? z1Var.f51723M == null : str3.equals(z1Var.f51723M)) && ((str4 = this.f51724Q) == null ? z1Var.f51724Q == null : str4.equals(z1Var.f51724Q)) && ((num2 = this.f51725T) == null ? z1Var.f51725T == null : num2.equals(z1Var.f51725T)) && Float.compare(z1Var.f51726U, this.f51726U) == 0 && this.f51727V == z1Var.f51727V && this.f51728W == z1Var.f51728W) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f51729k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f51730x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51731y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f51721H;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f51722L;
        int iHashCode5 = (iHashCode4 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f51723M;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51724Q;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num2 = this.f51725T;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f51726U;
        return ((((iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f51727V ? 1 : 0)) * 31) + (this.f51728W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_d;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridDBindingModel_{imageUrl=" + this.f51730x + ", artworkBGColor=" + this.f51731y + ", placeholderId=" + this.f51721H + ", artworkShapeType=" + this.f51722L + ", title=" + this.f51723M + ", caption=" + this.f51724Q + ", entityType=" + this.f51725T + ", imageAspectRatio=" + this.f51726U + ", isExplicit=" + this.f51727V + ", isFavorite=" + this.f51728W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        EditorialGroupingEpoxyController.r rVar = this.l;
        if (rVar != null) {
            rVar.g(this, aVar, i10);
        }
    }
}
