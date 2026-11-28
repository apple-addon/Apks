package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14177q0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public ViewOnClickListenerC10448q0 f49271H;

    /* JADX INFO: renamed from: k */
    public String f49272k;

    /* JADX INFO: renamed from: l */
    public Float f49273l;

    /* JADX INFO: renamed from: x */
    public String f49274x;

    /* JADX INFO: renamed from: y */
    public ViewOnClickListenerC10448q0 f49275y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.statusMessage, this.f49272k)) {
            throw new IllegalStateException("The attribute statusMessage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.progress, this.f49273l)) {
            throw new IllegalStateException("The attribute progress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(132, this.f49274x)) {
            throw new IllegalStateException("The attribute errorButtonMessage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.retryClickListener, this.f49275y)) {
            throw new IllegalStateException("The attribute retryClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(112, this.f49271H)) {
            throw new IllegalStateException("The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C14177q0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C14177q0 c14177q0 = (C14177q0) abstractC10469w;
        String str = this.f49272k;
        if (str == null ? c14177q0.f49272k != null : !str.equals(c14177q0.f49272k)) {
            viewDataBinding.mo11688j0(C13449BR.statusMessage, this.f49272k);
        }
        Float f10 = this.f49273l;
        if (f10 == null ? c14177q0.f49273l != null : !f10.equals(c14177q0.f49273l)) {
            viewDataBinding.mo11688j0(C13449BR.progress, this.f49273l);
        }
        String str2 = this.f49274x;
        if (str2 == null ? c14177q0.f49274x != null : !str2.equals(c14177q0.f49274x)) {
            viewDataBinding.mo11688j0(132, this.f49274x);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f49275y;
        if ((viewOnClickListenerC10448q0 == null) != (c14177q0.f49275y == null)) {
            viewDataBinding.mo11688j0(C13449BR.retryClickListener, viewOnClickListenerC10448q0);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q1 = this.f49271H;
        if ((viewOnClickListenerC10448q1 == null) != (c14177q0.f49271H == null)) {
            viewDataBinding.mo11688j0(112, viewOnClickListenerC10448q1);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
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
        if (obj != this) {
            if ((obj instanceof C14177q0) && super.equals(obj)) {
                C14177q0 c14177q0 = (C14177q0) obj;
                c14177q0.getClass();
                String str = this.f49272k;
                if (str == null ? c14177q0.f49272k == null : str.equals(c14177q0.f49272k)) {
                    Float f10 = this.f49273l;
                    if (f10 == null ? c14177q0.f49273l == null : f10.equals(c14177q0.f49273l)) {
                        String str2 = this.f49274x;
                        if (str2 == null ? c14177q0.f49274x == null : str2.equals(c14177q0.f49274x)) {
                            if ((this.f49275y == null) == (c14177q0.f49275y == null)) {
                                if ((this.f49271H == null) != (c14177q0.f49271H == null)) {
                                }
                            }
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
        int iHashCode = super.hashCode() * 28629151;
        String str = this.f49272k;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Float f10 = this.f49273l;
        int iHashCode3 = (iHashCode2 + (f10 != null ? f10.hashCode() : 0)) * 31;
        String str2 = this.f49274x;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f49275y != null ? 1 : 0)) * 31) + (this.f49271H != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.library_update_banner_basic_param_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "LibraryUpdateBannerBasicParamTypesBindingModel_{statusMessage=" + this.f49272k + ", progress=" + this.f49273l + ", errorButtonMessage=" + this.f49274x + ", retryClickListener=" + this.f49275y + ", dismissClickListener=" + this.f49271H + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
