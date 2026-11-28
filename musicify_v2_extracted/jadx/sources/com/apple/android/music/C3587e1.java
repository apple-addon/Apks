package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.radio2.RadioEpoxyController;

/* JADX INFO: renamed from: com.apple.android.music.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3587e1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f43064H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f43065L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f43066M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f43067Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f43068T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f43069U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f43070V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f43071W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f43072X;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C3587e1, AbstractC3235l.a> f43073k;
    public RadioEpoxyController.C l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RadioEpoxyController.B f43074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f43075y;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        RadioEpoxyController.B b10 = this.f43074x;
        if (b10 != null) {
            b10.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        RadioEpoxyController.C c10 = this.l;
        if (c10 != null) {
            c10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(68, this.f43075y)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f43064H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f43065L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.heroImageUrl, this.f43066M)) {
            throw new IllegalStateException("The attribute heroImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.heroBGColor, this.f43067Q)) {
            throw new IllegalStateException("The attribute heroBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f43068T)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.heroOverlayTitle, this.f43069U)) {
            throw new IllegalStateException("The attribute heroOverlayTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.heroOverlayDesc, this.f43070V)) {
            throw new IllegalStateException("The attribute heroOverlayDesc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.thumbnailImageUrl, this.f43071W)) {
            throw new IllegalStateException("The attribute thumbnailImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.thumbnailBGColor, this.f43072X)) {
            throw new IllegalStateException("The attribute thumbnailBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3587e1)) {
            K(viewDataBinding);
            return;
        }
        C3587e1 c3587e1 = (C3587e1) abstractC3245w;
        String str = this.f43075y;
        if (str == null ? c3587e1.f43075y != null : !str.equals(c3587e1.f43075y)) {
            viewDataBinding.j0(68, this.f43075y);
        }
        String str2 = this.f43064H;
        if (str2 == null ? c3587e1.f43064H != null : !str2.equals(c3587e1.f43064H)) {
            viewDataBinding.j0(BR.title, this.f43064H);
        }
        String str3 = this.f43065L;
        if (str3 == null ? c3587e1.f43065L != null : !str3.equals(c3587e1.f43065L)) {
            viewDataBinding.j0(BR.subtitle, this.f43065L);
        }
        String str4 = this.f43066M;
        if (str4 == null ? c3587e1.f43066M != null : !str4.equals(c3587e1.f43066M)) {
            viewDataBinding.j0(BR.heroImageUrl, this.f43066M);
        }
        String str5 = this.f43067Q;
        if (str5 == null ? c3587e1.f43067Q != null : !str5.equals(c3587e1.f43067Q)) {
            viewDataBinding.j0(BR.heroBGColor, this.f43067Q);
        }
        String str6 = this.f43068T;
        if (str6 == null ? c3587e1.f43068T != null : !str6.equals(c3587e1.f43068T)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f43068T);
        }
        String str7 = this.f43069U;
        if (str7 == null ? c3587e1.f43069U != null : !str7.equals(c3587e1.f43069U)) {
            viewDataBinding.j0(BR.heroOverlayTitle, this.f43069U);
        }
        String str8 = this.f43070V;
        if (str8 == null ? c3587e1.f43070V != null : !str8.equals(c3587e1.f43070V)) {
            viewDataBinding.j0(BR.heroOverlayDesc, this.f43070V);
        }
        String str9 = this.f43071W;
        if (str9 == null ? c3587e1.f43071W != null : !str9.equals(c3587e1.f43071W)) {
            viewDataBinding.j0(BR.thumbnailImageUrl, this.f43071W);
        }
        String str10 = this.f43072X;
        String str11 = c3587e1.f43072X;
        if (str10 != null) {
            if (str10.equals(str11)) {
                return;
            }
        } else if (str11 == null) {
            return;
        }
        viewDataBinding.j0(BR.thumbnailBGColor, this.f43072X);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C3587e1, AbstractC3235l.a> b0Var = this.f43073k;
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
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj != this) {
            if ((obj instanceof C3587e1) && super.equals(obj)) {
                C3587e1 c3587e1 = (C3587e1) obj;
                if ((this.f43073k == null) == (c3587e1.f43073k == null)) {
                    if ((this.l == null) == (c3587e1.l == null)) {
                        if ((this.f43074x == null) == (c3587e1.f43074x == null) && ((str = this.f43075y) == null ? c3587e1.f43075y == null : str.equals(c3587e1.f43075y)) && ((str2 = this.f43064H) == null ? c3587e1.f43064H == null : str2.equals(c3587e1.f43064H)) && ((str3 = this.f43065L) == null ? c3587e1.f43065L == null : str3.equals(c3587e1.f43065L)) && ((str4 = this.f43066M) == null ? c3587e1.f43066M == null : str4.equals(c3587e1.f43066M)) && ((str5 = this.f43067Q) == null ? c3587e1.f43067Q == null : str5.equals(c3587e1.f43067Q)) && ((str6 = this.f43068T) == null ? c3587e1.f43068T == null : str6.equals(c3587e1.f43068T)) && ((str7 = this.f43069U) == null ? c3587e1.f43069U == null : str7.equals(c3587e1.f43069U)) && ((str8 = this.f43070V) == null ? c3587e1.f43070V == null : str8.equals(c3587e1.f43070V)) && ((str9 = this.f43071W) == null ? c3587e1.f43071W == null : str9.equals(c3587e1.f43071W)) && ((str10 = this.f43072X) == null ? c3587e1.f43072X == null : str10.equals(c3587e1.f43072X))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f43073k != null ? 1 : 0)) * 961) + (this.l != null ? 1 : 0)) * 31) + (this.f43074x == null ? 0 : 1)) * 31;
        String str = this.f43075y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43064H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f43065L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f43066M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f43067Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f43068T;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f43069U;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f43070V;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f43071W;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.f43072X;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.showcase_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ShowcaseParamBasicTypesBindingModel_{caption=" + this.f43075y + ", title=" + this.f43064H + ", subtitle=" + this.f43065L + ", heroImageUrl=" + this.f43066M + ", heroBGColor=" + this.f43067Q + ", videoAssetUrl=" + this.f43068T + ", heroOverlayTitle=" + this.f43069U + ", heroOverlayDesc=" + this.f43070V + ", thumbnailImageUrl=" + this.f43071W + ", thumbnailBGColor=" + this.f43072X + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        RadioEpoxyController.B b10 = this.f43074x;
        if (b10 != null) {
            b10.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        RadioEpoxyController.C c10 = this.l;
        if (c10 != null) {
            c10.g(this, aVar, i10);
        }
    }
}
