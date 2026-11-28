package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f51701H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Integer f51702L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public EnumC3607i0 f51703M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f51704Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f51705T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f51706U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f51707V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f51708W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f51709X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f51710Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public String f51711Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f51712a0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<y1, AbstractC3235l.a> f51713k;
    public ListenNowEpoxyController.O l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<y1, AbstractC3235l.a> f51714x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f51715y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<y1, AbstractC3235l.a> i0Var = this.f51714x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f51715y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f51701H)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f51702L)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f51703M)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f51704Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f51705T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f51706U)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f51707V)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51708W))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f51709X))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f51710Y))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.month, this.f51711Z)) {
            throw new IllegalStateException("The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(103, this.f51712a0)) {
            throw new IllegalStateException("The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof y1)) {
            K(viewDataBinding);
            return;
        }
        y1 y1Var = (y1) abstractC3245w;
        String str = this.f51715y;
        if (str == null ? y1Var.f51715y != null : !str.equals(y1Var.f51715y)) {
            viewDataBinding.j0(BR.imageUrl, this.f51715y);
        }
        String str2 = this.f51701H;
        if (str2 == null ? y1Var.f51701H != null : !str2.equals(y1Var.f51701H)) {
            viewDataBinding.j0(26, this.f51701H);
        }
        Integer num = this.f51702L;
        if (num == null ? y1Var.f51702L != null : !num.equals(y1Var.f51702L)) {
            viewDataBinding.j0(323, this.f51702L);
        }
        EnumC3607i0 enumC3607i0 = this.f51703M;
        if (enumC3607i0 == null ? y1Var.f51703M != null : !enumC3607i0.equals(y1Var.f51703M)) {
            viewDataBinding.j0(28, this.f51703M);
        }
        String str3 = this.f51704Q;
        if (str3 == null ? y1Var.f51704Q != null : !str3.equals(y1Var.f51704Q)) {
            viewDataBinding.j0(BR.title, this.f51704Q);
        }
        String str4 = this.f51705T;
        if (str4 == null ? y1Var.f51705T != null : !str4.equals(y1Var.f51705T)) {
            viewDataBinding.j0(BR.subtitle, this.f51705T);
        }
        String str5 = this.f51706U;
        if (str5 == null ? y1Var.f51706U != null : !str5.equals(y1Var.f51706U)) {
            viewDataBinding.j0(108, this.f51706U);
        }
        Integer num2 = this.f51707V;
        if (num2 == null ? y1Var.f51707V != null : !num2.equals(y1Var.f51707V)) {
            viewDataBinding.j0(131, this.f51707V);
        }
        if (Float.compare(y1Var.f51708W, this.f51708W) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f51708W));
        }
        boolean z10 = this.f51709X;
        if (z10 != y1Var.f51709X) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f51710Y;
        if (z11 != y1Var.f51710Y) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        String str6 = this.f51711Z;
        if (str6 == null ? y1Var.f51711Z != null : !str6.equals(y1Var.f51711Z)) {
            viewDataBinding.j0(BR.month, this.f51711Z);
        }
        String str7 = this.f51712a0;
        String str8 = y1Var.f51712a0;
        if (str7 != null) {
            if (str7.equals(str8)) {
                return;
            }
        } else if (str8 == null) {
            return;
        }
        viewDataBinding.j0(103, this.f51712a0);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        ListenNowEpoxyController.O o10 = this.l;
        if (o10 != null) {
            o10.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<y1, AbstractC3235l.a> b0Var = this.f51713k;
        if (b0Var != null) {
            b0Var.onModelBound(this, aVar, i10);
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
        String str5;
        Integer num2;
        String str6;
        String str7;
        if (obj != this) {
            if ((obj instanceof y1) && super.equals(obj)) {
                y1 y1Var = (y1) obj;
                if ((this.f51713k == null) == (y1Var.f51713k == null)) {
                    if ((this.l == null) == (y1Var.l == null)) {
                        if ((this.f51714x == null) == (y1Var.f51714x == null) && ((str = this.f51715y) == null ? y1Var.f51715y == null : str.equals(y1Var.f51715y)) && ((str2 = this.f51701H) == null ? y1Var.f51701H == null : str2.equals(y1Var.f51701H)) && ((num = this.f51702L) == null ? y1Var.f51702L == null : num.equals(y1Var.f51702L)) && ((enumC3607i0 = this.f51703M) == null ? y1Var.f51703M == null : enumC3607i0.equals(y1Var.f51703M)) && ((str3 = this.f51704Q) == null ? y1Var.f51704Q == null : str3.equals(y1Var.f51704Q)) && ((str4 = this.f51705T) == null ? y1Var.f51705T == null : str4.equals(y1Var.f51705T)) && ((str5 = this.f51706U) == null ? y1Var.f51706U == null : str5.equals(y1Var.f51706U)) && ((num2 = this.f51707V) == null ? y1Var.f51707V == null : num2.equals(y1Var.f51707V)) && Float.compare(y1Var.f51708W, this.f51708W) == 0 && this.f51709X == y1Var.f51709X && this.f51710Y == y1Var.f51710Y && ((str6 = this.f51711Z) == null ? y1Var.f51711Z == null : str6.equals(y1Var.f51711Z)) && ((str7 = this.f51712a0) == null ? y1Var.f51712a0 == null : str7.equals(y1Var.f51712a0))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f51713k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f51714x == null ? 0 : 1)) * 961;
        String str = this.f51715y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51701H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f51702L;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f51703M;
        int iHashCode5 = (iHashCode4 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f51704Q;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51705T;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f51706U;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f51707V;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f51708W;
        int iFloatToIntBits = (((((iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f51709X ? 1 : 0)) * 31) + (this.f51710Y ? 1 : 0)) * 31;
        String str6 = this.f51711Z;
        int iHashCode10 = (iFloatToIntBits + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f51712a0;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_b_standard;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridBStandardBindingModel_{imageUrl=" + this.f51715y + ", artworkBGColor=" + this.f51701H + ", placeholderId=" + this.f51702L + ", artworkShapeType=" + this.f51703M + ", title=" + this.f51704Q + ", subtitle=" + this.f51705T + ", description=" + this.f51706U + ", entityType=" + this.f51707V + ", imageAspectRatio=" + this.f51708W + ", isExplicit=" + this.f51709X + ", isFavorite=" + this.f51710Y + ", month=" + this.f51711Z + ", day=" + this.f51712a0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<y1, AbstractC3235l.a> i0Var = this.f51714x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
