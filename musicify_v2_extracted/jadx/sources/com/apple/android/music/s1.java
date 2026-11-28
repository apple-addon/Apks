package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f48703H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f48704L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f48705M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f48706Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f48707T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f48708U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f48709V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Boolean f48710W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f48711X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f48712Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f48713Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f48714a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f48715b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f48716c0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<s1, AbstractC3235l.a> f48717k;
    public com.airbnb.epoxy.i0<s1, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f48718x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f48719y;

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
        com.airbnb.epoxy.i0<s1, AbstractC3235l.a> i0Var = this.l;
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
        if (!viewDataBinding.j0(BR.imageUrl, this.f48718x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f48719y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, this.f48703H)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f48704L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, this.f48705M)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f48706Q)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.footnote, null)) {
            throw new IllegalStateException("The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, Integer.valueOf(this.f48707T))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f48708U))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(56, Integer.valueOf(this.f48709V))) {
            throw new IllegalStateException("The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelected, this.f48710W)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(320, Long.valueOf(this.f48711X))) {
            throw new IllegalStateException("The attribute persistentId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hideEndMargin, Boolean.valueOf(this.f48712Y))) {
            throw new IllegalStateException("The attribute hideEndMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isAddMusicMode, Boolean.valueOf(this.f48713Z))) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f48714a0))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f48715b0))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isGreyedOut, Boolean.valueOf(this.f48716c0))) {
            throw new IllegalStateException("The attribute isGreyedOut was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(240, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute isNowPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof s1)) {
            K(viewDataBinding);
            return;
        }
        s1 s1Var = (s1) abstractC3245w;
        String str = this.f48718x;
        if (str == null ? s1Var.f48718x != null : !str.equals(s1Var.f48718x)) {
            viewDataBinding.j0(BR.imageUrl, this.f48718x);
        }
        String str2 = this.f48719y;
        if (str2 == null ? s1Var.f48719y != null : !str2.equals(s1Var.f48719y)) {
            viewDataBinding.j0(26, this.f48719y);
        }
        String str3 = this.f48703H;
        if (str3 == null ? s1Var.f48703H != null : !str3.equals(s1Var.f48703H)) {
            viewDataBinding.j0(68, this.f48703H);
        }
        String str4 = this.f48704L;
        if (str4 == null ? s1Var.f48704L != null : !str4.equals(s1Var.f48704L)) {
            viewDataBinding.j0(BR.title, this.f48704L);
        }
        Integer num = this.f48705M;
        if (num == null ? s1Var.f48705M != null : !num.equals(s1Var.f48705M)) {
            viewDataBinding.j0(336, this.f48705M);
        }
        String str5 = this.f48706Q;
        if (str5 == null ? s1Var.f48706Q != null : !str5.equals(s1Var.f48706Q)) {
            viewDataBinding.j0(BR.subtitle, this.f48706Q);
        }
        int i10 = this.f48707T;
        if (i10 != s1Var.f48707T) {
            viewDataBinding.j0(131, Integer.valueOf(i10));
        }
        if (Float.compare(s1Var.f48708U, this.f48708U) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f48708U));
        }
        int i11 = this.f48709V;
        if (i11 != s1Var.f48709V) {
            viewDataBinding.j0(56, Integer.valueOf(i11));
        }
        Boolean bool = this.f48710W;
        if (bool == null ? s1Var.f48710W != null : !bool.equals(s1Var.f48710W)) {
            viewDataBinding.j0(BR.isSelected, this.f48710W);
        }
        long j10 = this.f48711X;
        if (j10 != s1Var.f48711X) {
            viewDataBinding.j0(320, Long.valueOf(j10));
        }
        boolean z10 = this.f48712Y;
        if (z10 != s1Var.f48712Y) {
            viewDataBinding.j0(BR.hideEndMargin, Boolean.valueOf(z10));
        }
        boolean z11 = this.f48713Z;
        if (z11 != s1Var.f48713Z) {
            viewDataBinding.j0(BR.isAddMusicMode, Boolean.valueOf(z11));
        }
        boolean z12 = this.f48714a0;
        if (z12 != s1Var.f48714a0) {
            viewDataBinding.j0(224, Boolean.valueOf(z12));
        }
        boolean z13 = this.f48715b0;
        if (z13 != s1Var.f48715b0) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z13));
        }
        boolean z14 = this.f48716c0;
        if (z14 != s1Var.f48716c0) {
            viewDataBinding.j0(BR.isGreyedOut, Boolean.valueOf(z14));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<s1, AbstractC3235l.a> b0Var = this.f48717k;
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
        String str3;
        String str4;
        Integer num;
        String str5;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof s1) && super.equals(obj)) {
                s1 s1Var = (s1) obj;
                if ((this.f48717k == null) == (s1Var.f48717k == null)) {
                    if ((this.l == null) == (s1Var.l == null) && ((str = this.f48718x) == null ? s1Var.f48718x == null : str.equals(s1Var.f48718x)) && ((str2 = this.f48719y) == null ? s1Var.f48719y == null : str2.equals(s1Var.f48719y)) && ((str3 = this.f48703H) == null ? s1Var.f48703H == null : str3.equals(s1Var.f48703H)) && ((str4 = this.f48704L) == null ? s1Var.f48704L == null : str4.equals(s1Var.f48704L)) && ((num = this.f48705M) == null ? s1Var.f48705M == null : num.equals(s1Var.f48705M)) && ((str5 = this.f48706Q) == null ? s1Var.f48706Q == null : str5.equals(s1Var.f48706Q)) && this.f48707T == s1Var.f48707T && Float.compare(s1Var.f48708U, this.f48708U) == 0 && this.f48709V == s1Var.f48709V && ((bool = this.f48710W) == null ? s1Var.f48710W == null : bool.equals(s1Var.f48710W)) && this.f48711X == s1Var.f48711X && this.f48712Y == s1Var.f48712Y && this.f48713Z == s1Var.f48713Z && this.f48714a0 == s1Var.f48714a0 && this.f48715b0 == s1Var.f48715b0 && this.f48716c0 == s1Var.f48716c0) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f48717k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f48718x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f48719y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 29791;
        String str3 = this.f48703H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f48704L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f48705M;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        String str5 = this.f48706Q;
        int iHashCode7 = (((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 961) + this.f48707T) * 31;
        float f10 = this.f48708U;
        int iFloatToIntBits = (((iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f48709V) * 31;
        Boolean bool = this.f48710W;
        int iHashCode8 = bool != null ? bool.hashCode() : 0;
        long j10 = this.f48711X;
        return (((((((((((((iFloatToIntBits + iHashCode8) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f48712Y ? 1 : 0)) * 31) + (this.f48713Z ? 1 : 0)) * 31) + (this.f48714a0 ? 1 : 0)) * 31) + (this.f48715b0 ? 1 : 0)) * 31) + (this.f48716c0 ? 1 : 0)) * 31;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_chart_list_a2;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingChartListA2BindingModel_{imageUrl=" + this.f48718x + ", artworkBGColor=" + this.f48719y + ", placeholderId=null, artworkShapeType=null, caption=" + this.f48703H + ", title=" + this.f48704L + ", position=" + this.f48705M + ", subtitle=" + this.f48706Q + ", footnote=null, entityType=" + this.f48707T + ", imageAspectRatio=" + this.f48708U + ", buttonDownloadState=" + this.f48709V + ", isSelected=" + this.f48710W + ", persistentId=" + this.f48711X + ", hideEndMargin=" + this.f48712Y + ", isAddMusicMode=" + this.f48713Z + ", isFavorite=" + this.f48714a0 + ", isExplicit=" + this.f48715b0 + ", isGreyedOut=" + this.f48716c0 + ", isNowPlaying=false}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<s1, AbstractC3235l.a> i0Var = this.l;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
