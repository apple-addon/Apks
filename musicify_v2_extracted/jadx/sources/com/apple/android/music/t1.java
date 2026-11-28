package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Integer f50598H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public EnumC3607i0 f50599L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f50600M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f50601Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f50602T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Integer f50603U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f50604V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f50605W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f50606X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f50607Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Float f50608Z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<t1, AbstractC3235l.a> f50609k;
    public com.airbnb.epoxy.i0<t1, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f50610x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f50611y;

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
        com.airbnb.epoxy.i0<t1, AbstractC3235l.a> i0Var = this.l;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f50610x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f50611y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f50598H)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f50599L)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f50600M)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f50601Q)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle2, this.f50602T)) {
            throw new IllegalStateException("The attribute subtitle2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f50603U)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f50604V))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f50605W)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f50606X))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f50607Y))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.horizontalMarginOverride, this.f50608Z)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof t1)) {
            K(viewDataBinding);
            return;
        }
        t1 t1Var = (t1) abstractC3245w;
        String str = this.f50610x;
        if (str == null ? t1Var.f50610x != null : !str.equals(t1Var.f50610x)) {
            viewDataBinding.j0(BR.imageUrl, this.f50610x);
        }
        String str2 = this.f50611y;
        if (str2 == null ? t1Var.f50611y != null : !str2.equals(t1Var.f50611y)) {
            viewDataBinding.j0(26, this.f50611y);
        }
        Integer num = this.f50598H;
        if (num == null ? t1Var.f50598H != null : !num.equals(t1Var.f50598H)) {
            viewDataBinding.j0(323, this.f50598H);
        }
        EnumC3607i0 enumC3607i0 = this.f50599L;
        if (enumC3607i0 == null ? t1Var.f50599L != null : !enumC3607i0.equals(t1Var.f50599L)) {
            viewDataBinding.j0(28, this.f50599L);
        }
        String str3 = this.f50600M;
        if (str3 == null ? t1Var.f50600M != null : !str3.equals(t1Var.f50600M)) {
            viewDataBinding.j0(BR.title, this.f50600M);
        }
        String str4 = this.f50601Q;
        if (str4 == null ? t1Var.f50601Q != null : !str4.equals(t1Var.f50601Q)) {
            viewDataBinding.j0(BR.subtitle, this.f50601Q);
        }
        String str5 = this.f50602T;
        if (str5 == null ? t1Var.f50602T != null : !str5.equals(t1Var.f50602T)) {
            viewDataBinding.j0(BR.subtitle2, this.f50602T);
        }
        Integer num2 = this.f50603U;
        if (num2 == null ? t1Var.f50603U != null : !num2.equals(t1Var.f50603U)) {
            viewDataBinding.j0(131, this.f50603U);
        }
        if (Float.compare(t1Var.f50604V, this.f50604V) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f50604V));
        }
        List<p020ai.u<String, String, String>> list = this.f50605W;
        if (list == null ? t1Var.f50605W != null : !list.equals(t1Var.f50605W)) {
            viewDataBinding.j0(41, this.f50605W);
        }
        boolean z10 = this.f50606X;
        if (z10 != t1Var.f50606X) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f50607Y;
        if (z11 != t1Var.f50607Y) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        Float f10 = this.f50608Z;
        Float f11 = t1Var.f50608Z;
        if (f10 != null) {
            if (f10.equals(f11)) {
                return;
            }
        } else if (f11 == null) {
            return;
        }
        viewDataBinding.j0(BR.horizontalMarginOverride, this.f50608Z);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<t1, AbstractC3235l.a> b0Var = this.f50609k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t1) || !super.equals(obj)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        if ((this.f50609k == null) != (t1Var.f50609k == null)) {
            return false;
        }
        if ((this.l == null) != (t1Var.l == null)) {
            return false;
        }
        String str = this.f50610x;
        if (str == null ? t1Var.f50610x != null : !str.equals(t1Var.f50610x)) {
            return false;
        }
        String str2 = this.f50611y;
        if (str2 == null ? t1Var.f50611y != null : !str2.equals(t1Var.f50611y)) {
            return false;
        }
        Integer num = this.f50598H;
        if (num == null ? t1Var.f50598H != null : !num.equals(t1Var.f50598H)) {
            return false;
        }
        EnumC3607i0 enumC3607i0 = this.f50599L;
        if (enumC3607i0 == null ? t1Var.f50599L != null : !enumC3607i0.equals(t1Var.f50599L)) {
            return false;
        }
        String str3 = this.f50600M;
        if (str3 == null ? t1Var.f50600M != null : !str3.equals(t1Var.f50600M)) {
            return false;
        }
        String str4 = this.f50601Q;
        if (str4 == null ? t1Var.f50601Q != null : !str4.equals(t1Var.f50601Q)) {
            return false;
        }
        String str5 = this.f50602T;
        if (str5 == null ? t1Var.f50602T != null : !str5.equals(t1Var.f50602T)) {
            return false;
        }
        Integer num2 = this.f50603U;
        if (num2 == null ? t1Var.f50603U != null : !num2.equals(t1Var.f50603U)) {
            return false;
        }
        if (Float.compare(t1Var.f50604V, this.f50604V) != 0) {
            return false;
        }
        List<p020ai.u<String, String, String>> list = this.f50605W;
        if (list == null ? t1Var.f50605W != null : !list.equals(t1Var.f50605W)) {
            return false;
        }
        if (this.f50606X != t1Var.f50606X || this.f50607Y != t1Var.f50607Y) {
            return false;
        }
        Float f10 = this.f50608Z;
        return f10 == null ? t1Var.f50608Z == null : f10.equals(t1Var.f50608Z);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f50609k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f50610x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50611y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f50598H;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f50599L;
        int iHashCode5 = (iHashCode4 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f50600M;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f50601Q;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f50602T;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f50603U;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f50604V;
        int iFloatToIntBits = (iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f50605W;
        int iHashCode10 = (((((iFloatToIntBits + (list != null ? list.hashCode() : 0)) * 31) + (this.f50606X ? 1 : 0)) * 31) + (this.f50607Y ? 1 : 0)) * 31;
        Float f11 = this.f50608Z;
        return iHashCode10 + (f11 != null ? f11.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_feature_b_catalog;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingFeatureBCatalogBindingModel_{imageUrl=" + this.f50610x + ", artworkBGColor=" + this.f50611y + ", placeholderId=" + this.f50598H + ", artworkShapeType=" + this.f50599L + ", title=" + this.f50600M + ", subtitle=" + this.f50601Q + ", subtitle2=" + this.f50602T + ", entityType=" + this.f50603U + ", imageAspectRatio=" + this.f50604V + ", badgeProfileAttributesList=" + this.f50605W + ", isExplicit=" + this.f50606X + ", isFavorite=" + this.f50607Y + ", horizontalMarginOverride=" + this.f50608Z + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<t1, AbstractC3235l.a> i0Var = this.l;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
