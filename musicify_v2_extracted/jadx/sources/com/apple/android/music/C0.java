package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37912H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f37913L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f37914M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f37915Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f37916T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f37917U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f37918V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f37919W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f37920X;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C0, AbstractC3235l.a> f37921k;
    public com.airbnb.epoxy.i0<C0, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RadioEpoxyController.C4054q f37922x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f37923y;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        RadioEpoxyController.C4054q c4054q = this.f37922x;
        if (c4054q != null) {
            c4054q.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<C0, AbstractC3235l.a> i0Var = this.l;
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
        if (!viewDataBinding.j0(BR.stationTitle, null)) {
            throw new IllegalStateException("The attribute stationTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.stationSubTitle, null)) {
            throw new IllegalStateException("The attribute stationSubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37923y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f37912H)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f37913L)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.timeCaption, this.f37914M)) {
            throw new IllegalStateException("The attribute timeCaption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(394, this.f37915Q)) {
            throw new IllegalStateException("The attribute showTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showDescription, this.f37916T)) {
            throw new IllegalStateException("The attribute showDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, Integer.valueOf(this.f37917U))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f37918V)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hideSchedule, Boolean.valueOf(this.f37919W))) {
            throw new IllegalStateException("The attribute hideSchedule was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(172, Boolean.valueOf(this.f37920X))) {
            throw new IllegalStateException("The attribute hidePlayButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C0)) {
            K(viewDataBinding);
            return;
        }
        C0 c10 = (C0) abstractC3245w;
        String str = this.f37923y;
        if (str == null ? c10.f37923y != null : !str.equals(c10.f37923y)) {
            viewDataBinding.j0(26, this.f37923y);
        }
        String str2 = this.f37912H;
        if (str2 == null ? c10.f37912H != null : !str2.equals(c10.f37912H)) {
            viewDataBinding.j0(BR.imageUrl, this.f37912H);
        }
        String str3 = this.f37913L;
        if (str3 == null ? c10.f37913L != null : !str3.equals(c10.f37913L)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f37913L);
        }
        String str4 = this.f37914M;
        if (str4 == null ? c10.f37914M != null : !str4.equals(c10.f37914M)) {
            viewDataBinding.j0(BR.timeCaption, this.f37914M);
        }
        String str5 = this.f37915Q;
        if (str5 == null ? c10.f37915Q != null : !str5.equals(c10.f37915Q)) {
            viewDataBinding.j0(394, this.f37915Q);
        }
        String str6 = this.f37916T;
        if (str6 == null ? c10.f37916T != null : !str6.equals(c10.f37916T)) {
            viewDataBinding.j0(BR.showDescription, this.f37916T);
        }
        int i10 = this.f37917U;
        if (i10 != c10.f37917U) {
            viewDataBinding.j0(336, Integer.valueOf(i10));
        }
        List<p020ai.u<String, String, String>> list = this.f37918V;
        if (list == null ? c10.f37918V != null : !list.equals(c10.f37918V)) {
            viewDataBinding.j0(41, this.f37918V);
        }
        boolean z10 = this.f37919W;
        if (z10 != c10.f37919W) {
            viewDataBinding.j0(BR.hideSchedule, Boolean.valueOf(z10));
        }
        boolean z11 = this.f37920X;
        if (z11 != c10.f37920X) {
            viewDataBinding.j0(172, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C0, AbstractC3235l.a> b0Var = this.f37921k;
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
        List<p020ai.u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C0) && super.equals(obj)) {
                C0 c10 = (C0) obj;
                if ((this.f37921k == null) == (c10.f37921k == null)) {
                    if ((this.l == null) == (c10.l == null)) {
                        if ((this.f37922x == null) == (c10.f37922x == null) && ((str = this.f37923y) == null ? c10.f37923y == null : str.equals(c10.f37923y)) && ((str2 = this.f37912H) == null ? c10.f37912H == null : str2.equals(c10.f37912H)) && ((str3 = this.f37913L) == null ? c10.f37913L == null : str3.equals(c10.f37913L)) && ((str4 = this.f37914M) == null ? c10.f37914M == null : str4.equals(c10.f37914M)) && ((str5 = this.f37915Q) == null ? c10.f37915Q == null : str5.equals(c10.f37915Q)) && ((str6 = this.f37916T) == null ? c10.f37916T == null : str6.equals(c10.f37916T)) && this.f37917U == c10.f37917U && ((list = this.f37918V) == null ? c10.f37918V == null : list.equals(c10.f37918V)) && this.f37919W == c10.f37919W && this.f37920X == c10.f37920X) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f37921k != null ? 1 : 0)) * 961) + (this.l != null ? 1 : 0)) * 31) + (this.f37922x == null ? 0 : 1)) * 29791;
        String str = this.f37923y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37912H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37913L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f37914M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f37915Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f37916T;
        int iHashCode7 = (((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f37917U) * 31;
        List<p020ai.u<String, String, String>> list = this.f37918V;
        return ((((iHashCode7 + (list != null ? list.hashCode() : 0)) * 31) + (this.f37919W ? 1 : 0)) * 31) + (this.f37920X ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.multiply_radio_showcase_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "MultiplyRadioShowcaseParamBasicTypesBindingModel_{stationTitle=null, stationSubTitle=null, artworkBGColor=" + this.f37923y + ", imageUrl=" + this.f37912H + ", videoAssetUrl=" + this.f37913L + ", timeCaption=" + this.f37914M + ", showTitle=" + this.f37915Q + ", showDescription=" + this.f37916T + ", position=" + this.f37917U + ", badgeProfileAttributesList=" + this.f37918V + ", hideSchedule=" + this.f37919W + ", hidePlayButton=" + this.f37920X + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        RadioEpoxyController.C4054q c4054q = this.f37922x;
        if (c4054q != null) {
            c4054q.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<C0, AbstractC3235l.a> i0Var = this.l;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
