package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10549C0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38511H;

    /* JADX INFO: renamed from: L */
    public String f38512L;

    /* JADX INFO: renamed from: M */
    public String f38513M;

    /* JADX INFO: renamed from: Q */
    public String f38514Q;

    /* JADX INFO: renamed from: T */
    public String f38515T;

    /* JADX INFO: renamed from: U */
    public int f38516U;

    /* JADX INFO: renamed from: V */
    public List<C8544u<String, String, String>> f38517V;

    /* JADX INFO: renamed from: W */
    public boolean f38518W;

    /* JADX INFO: renamed from: X */
    public boolean f38519X;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10549C0, AbstractC10432l.a> f38520k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10427i0<C10549C0, AbstractC10432l.a> f38521l;

    /* JADX INFO: renamed from: x */
    public RadioEpoxyController.C14220q f38522x;

    /* JADX INFO: renamed from: y */
    public String f38523y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        RadioEpoxyController.C14220q c14220q = this.f38522x;
        if (c14220q != null) {
            c14220q.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C10549C0, AbstractC10432l.a> interfaceC10427i0 = this.f38521l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.stationTitle, null)) {
            throw new IllegalStateException("The attribute stationTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.stationSubTitle, null)) {
            throw new IllegalStateException("The attribute stationSubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38523y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38511H)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38512L)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.timeCaption, this.f38513M)) {
            throw new IllegalStateException("The attribute timeCaption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(394, this.f38514Q)) {
            throw new IllegalStateException("The attribute showTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showDescription, this.f38515T)) {
            throw new IllegalStateException("The attribute showDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, Integer.valueOf(this.f38516U))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f38517V)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hideSchedule, Boolean.valueOf(this.f38518W))) {
            throw new IllegalStateException("The attribute hideSchedule was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(172, Boolean.valueOf(this.f38519X))) {
            throw new IllegalStateException("The attribute hidePlayButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10549C0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10549C0 c10549c0 = (C10549C0) abstractC10469w;
        String str = this.f38523y;
        if (str == null ? c10549c0.f38523y != null : !str.equals(c10549c0.f38523y)) {
            viewDataBinding.mo11688j0(26, this.f38523y);
        }
        String str2 = this.f38511H;
        if (str2 == null ? c10549c0.f38511H != null : !str2.equals(c10549c0.f38511H)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38511H);
        }
        String str3 = this.f38512L;
        if (str3 == null ? c10549c0.f38512L != null : !str3.equals(c10549c0.f38512L)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38512L);
        }
        String str4 = this.f38513M;
        if (str4 == null ? c10549c0.f38513M != null : !str4.equals(c10549c0.f38513M)) {
            viewDataBinding.mo11688j0(C13449BR.timeCaption, this.f38513M);
        }
        String str5 = this.f38514Q;
        if (str5 == null ? c10549c0.f38514Q != null : !str5.equals(c10549c0.f38514Q)) {
            viewDataBinding.mo11688j0(394, this.f38514Q);
        }
        String str6 = this.f38515T;
        if (str6 == null ? c10549c0.f38515T != null : !str6.equals(c10549c0.f38515T)) {
            viewDataBinding.mo11688j0(C13449BR.showDescription, this.f38515T);
        }
        int i10 = this.f38516U;
        if (i10 != c10549c0.f38516U) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(i10));
        }
        List<C8544u<String, String, String>> list = this.f38517V;
        if (list == null ? c10549c0.f38517V != null : !list.equals(c10549c0.f38517V)) {
            viewDataBinding.mo11688j0(41, this.f38517V);
        }
        boolean z10 = this.f38518W;
        if (z10 != c10549c0.f38518W) {
            viewDataBinding.mo11688j0(C13449BR.hideSchedule, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38519X;
        if (z11 != c10549c0.f38519X) {
            viewDataBinding.mo11688j0(172, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10549C0, AbstractC10432l.a> interfaceC10411b0 = this.f38520k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
        }
        m14986B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: c */
    public final void mo2343c(int i10, Object obj) {
        m14986B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: d */
    public final void mo2344d(AbstractC10449r abstractC10449r) {
        abstractC10449r.addInternal(this);
        m14987e(abstractC10449r);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List<C8544u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C10549C0) && super.equals(obj)) {
                C10549C0 c10549c0 = (C10549C0) obj;
                if ((this.f38520k == null) == (c10549c0.f38520k == null)) {
                    if ((this.f38521l == null) == (c10549c0.f38521l == null)) {
                        if ((this.f38522x == null) == (c10549c0.f38522x == null) && ((str = this.f38523y) == null ? c10549c0.f38523y == null : str.equals(c10549c0.f38523y)) && ((str2 = this.f38511H) == null ? c10549c0.f38511H == null : str2.equals(c10549c0.f38511H)) && ((str3 = this.f38512L) == null ? c10549c0.f38512L == null : str3.equals(c10549c0.f38512L)) && ((str4 = this.f38513M) == null ? c10549c0.f38513M == null : str4.equals(c10549c0.f38513M)) && ((str5 = this.f38514Q) == null ? c10549c0.f38514Q == null : str5.equals(c10549c0.f38514Q)) && ((str6 = this.f38515T) == null ? c10549c0.f38515T == null : str6.equals(c10549c0.f38515T)) && this.f38516U == c10549c0.f38516U && ((list = this.f38517V) == null ? c10549c0.f38517V == null : list.equals(c10549c0.f38517V)) && this.f38518W == c10549c0.f38518W && this.f38519X == c10549c0.f38519X) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38520k != null ? 1 : 0)) * 961) + (this.f38521l != null ? 1 : 0)) * 31) + (this.f38522x == null ? 0 : 1)) * 29791;
        String str = this.f38523y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38511H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38512L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38513M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38514Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f38515T;
        int iHashCode7 = (((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f38516U) * 31;
        List<C8544u<String, String, String>> list = this.f38517V;
        return ((((iHashCode7 + (list != null ? list.hashCode() : 0)) * 31) + (this.f38518W ? 1 : 0)) * 31) + (this.f38519X ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.multiply_radio_showcase_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "MultiplyRadioShowcaseParamBasicTypesBindingModel_{stationTitle=null, stationSubTitle=null, artworkBGColor=" + this.f38523y + ", imageUrl=" + this.f38511H + ", videoAssetUrl=" + this.f38512L + ", timeCaption=" + this.f38513M + ", showTitle=" + this.f38514Q + ", showDescription=" + this.f38515T + ", position=" + this.f38516U + ", badgeProfileAttributesList=" + this.f38517V + ", hideSchedule=" + this.f38518W + ", hidePlayButton=" + this.f38519X + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        RadioEpoxyController.C14220q c14220q = this.f38522x;
        if (c14220q != null) {
            c14220q.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C10549C0, AbstractC10432l.a> interfaceC10427i0 = this.f38521l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
