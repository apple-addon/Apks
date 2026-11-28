package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.playback.C13449BR;
import p047C3.C0532k;

/* JADX INFO: renamed from: com.apple.android.music.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12565k1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f44823H;

    /* JADX INFO: renamed from: L */
    public boolean f44824L;

    /* JADX INFO: renamed from: M */
    public Float f44825M;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C12565k1, AbstractC10432l.a> f44826k;

    /* JADX INFO: renamed from: l */
    public C0532k f44827l;

    /* JADX INFO: renamed from: x */
    public String f44828x;

    /* JADX INFO: renamed from: y */
    public String f44829y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.displayTextTitle, this.f44828x)) {
            throw new IllegalStateException("The attribute displayTextTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(115, this.f44829y)) {
            throw new IllegalStateException("The attribute displayTextSubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelected, this.f44823H)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.skipTopPadding, Boolean.valueOf(this.f44824L))) {
            throw new IllegalStateException("The attribute skipTopPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalPaddingOverride, this.f44825M)) {
            throw new IllegalStateException("The attribute horizontalPaddingOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12565k1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12565k1 c12565k1 = (C12565k1) abstractC10469w;
        String str = this.f44828x;
        if (str == null ? c12565k1.f44828x != null : !str.equals(c12565k1.f44828x)) {
            viewDataBinding.mo11688j0(C13449BR.displayTextTitle, this.f44828x);
        }
        String str2 = this.f44829y;
        if (str2 == null ? c12565k1.f44829y != null : !str2.equals(c12565k1.f44829y)) {
            viewDataBinding.mo11688j0(115, this.f44829y);
        }
        Boolean bool = this.f44823H;
        if (bool == null ? c12565k1.f44823H != null : !bool.equals(c12565k1.f44823H)) {
            viewDataBinding.mo11688j0(C13449BR.isSelected, this.f44823H);
        }
        boolean z10 = this.f44824L;
        if (z10 != c12565k1.f44824L) {
            viewDataBinding.mo11688j0(C13449BR.skipTopPadding, Boolean.valueOf(z10));
        }
        Float f10 = this.f44825M;
        Float f11 = c12565k1.f44825M;
        if (f10 != null) {
            if (f10.equals(f11)) {
                return;
            }
        } else if (f11 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.horizontalPaddingOverride, this.f44825M);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        if (this.f44827l != null) {
            ManageCollabEpoxyController.buildModels$lambda$35$lambda$34(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C12565k1, AbstractC10432l.a> interfaceC10411b0 = this.f44826k;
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
        Boolean bool;
        Float f10;
        if (obj != this) {
            if ((obj instanceof C12565k1) && super.equals(obj)) {
                C12565k1 c12565k1 = (C12565k1) obj;
                if ((this.f44826k == null) == (c12565k1.f44826k == null)) {
                    if ((this.f44827l == null) == (c12565k1.f44827l == null) && ((str = this.f44828x) == null ? c12565k1.f44828x == null : str.equals(c12565k1.f44828x)) && ((str2 = this.f44829y) == null ? c12565k1.f44829y == null : str2.equals(c12565k1.f44829y)) && ((bool = this.f44823H) == null ? c12565k1.f44823H == null : bool.equals(c12565k1.f44823H)) && this.f44824L == c12565k1.f44824L && ((f10 = this.f44825M) == null ? c12565k1.f44825M == null : f10.equals(c12565k1.f44825M))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f44826k != null ? 1 : 0)) * 31) + (this.f44827l == null ? 0 : 1)) * 29791;
        String str = this.f44828x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44829y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.f44823H;
        int iHashCode4 = (((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f44824L ? 1 : 0)) * 31;
        Float f10 = this.f44825M;
        return iHashCode4 + (f10 != null ? f10.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.small_switch;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SmallSwitchBindingModel_{displayTextTitle=" + this.f44828x + ", displayTextSubTitle=" + this.f44829y + ", isSelected=" + this.f44823H + ", skipTopPadding=" + this.f44824L + ", horizontalPaddingOverride=" + this.f44825M + "}" + super.toString();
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
