package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;
import p174I3.C2190J;

/* JADX INFO: renamed from: com.apple.android.music.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13212m extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f46558H;

    /* JADX INFO: renamed from: L */
    public String f46559L;

    /* JADX INFO: renamed from: M */
    public String f46560M;

    /* JADX INFO: renamed from: Q */
    public Boolean f46561Q;

    /* JADX INFO: renamed from: T */
    public ViewOnClickListenerC10448q0 f46562T;

    /* JADX INFO: renamed from: k */
    public C2190J f46563k;

    /* JADX INFO: renamed from: l */
    public String f46564l;

    /* JADX INFO: renamed from: x */
    public String f46565x;

    /* JADX INFO: renamed from: y */
    public String f46566y;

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
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        C2190J c2190j = this.f46563k;
        if (c2190j != null) {
            c2190j.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f46564l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f46565x)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hideEllipse, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute hideEllipse was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hometown, this.f46566y)) {
            throw new IllegalStateException("The attribute hometown was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isGroup, this.f46558H)) {
            throw new IllegalStateException("The attribute isGroup was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(47, this.f46559L)) {
            throw new IllegalStateException("The attribute bornDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.genre, this.f46560M)) {
            throw new IllegalStateException("The attribute genre was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExpanded, this.f46561Q)) {
            throw new IllegalStateException("The attribute isExpanded was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(134, this.f46562T)) {
            throw new IllegalStateException("The attribute expandCollapseListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C13212m)) {
            mo14956K(viewDataBinding);
            return;
        }
        C13212m c13212m = (C13212m) abstractC10469w;
        String str = this.f46564l;
        if (str == null ? c13212m.f46564l != null : !str.equals(c13212m.f46564l)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f46564l);
        }
        String str2 = this.f46565x;
        if (str2 == null ? c13212m.f46565x != null : !str2.equals(c13212m.f46565x)) {
            viewDataBinding.mo11688j0(108, this.f46565x);
        }
        String str3 = this.f46566y;
        if (str3 == null ? c13212m.f46566y != null : !str3.equals(c13212m.f46566y)) {
            viewDataBinding.mo11688j0(C13449BR.hometown, this.f46566y);
        }
        Boolean bool = this.f46558H;
        if (bool == null ? c13212m.f46558H != null : !bool.equals(c13212m.f46558H)) {
            viewDataBinding.mo11688j0(C13449BR.isGroup, this.f46558H);
        }
        String str4 = this.f46559L;
        if (str4 == null ? c13212m.f46559L != null : !str4.equals(c13212m.f46559L)) {
            viewDataBinding.mo11688j0(47, this.f46559L);
        }
        String str5 = this.f46560M;
        if (str5 == null ? c13212m.f46560M != null : !str5.equals(c13212m.f46560M)) {
            viewDataBinding.mo11688j0(C13449BR.genre, this.f46560M);
        }
        Boolean bool2 = this.f46561Q;
        if (bool2 == null ? c13212m.f46561Q != null : !bool2.equals(c13212m.f46561Q)) {
            viewDataBinding.mo11688j0(C13449BR.isExpanded, this.f46561Q);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f46562T;
        if ((viewOnClickListenerC10448q0 == null) != (c13212m.f46562T == null)) {
            viewDataBinding.mo11688j0(134, viewOnClickListenerC10448q0);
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
        String str;
        String str2;
        String str3;
        Boolean bool;
        String str4;
        String str5;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof C13212m) && super.equals(obj)) {
                C13212m c13212m = (C13212m) obj;
                c13212m.getClass();
                if ((this.f46563k == null) == (c13212m.f46563k == null) && ((str = this.f46564l) == null ? c13212m.f46564l == null : str.equals(c13212m.f46564l)) && ((str2 = this.f46565x) == null ? c13212m.f46565x == null : str2.equals(c13212m.f46565x)) && ((str3 = this.f46566y) == null ? c13212m.f46566y == null : str3.equals(c13212m.f46566y)) && ((bool = this.f46558H) == null ? c13212m.f46558H == null : bool.equals(c13212m.f46558H)) && ((str4 = this.f46559L) == null ? c13212m.f46559L == null : str4.equals(c13212m.f46559L)) && ((str5 = this.f46560M) == null ? c13212m.f46560M == null : str5.equals(c13212m.f46560M)) && ((bool2 = this.f46561Q) == null ? c13212m.f46561Q == null : bool2.equals(c13212m.f46561Q))) {
                    if ((this.f46562T == null) != (c13212m.f46562T == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 29791) + (this.f46563k != null ? 1 : 0)) * 961;
        String str = this.f46564l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f46565x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.f46566y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f46558H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str4 = this.f46559L;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f46560M;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool2 = this.f46561Q;
        return ((iHashCode7 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f46562T == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.about_paragraph_vertical;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "AboutParagraphVerticalBindingModel_{title=" + this.f46564l + ", description=" + this.f46565x + ", hideEllipse=false, hometown=" + this.f46566y + ", isGroup=" + this.f46558H + ", bornDate=" + this.f46559L + ", genre=" + this.f46560M + ", isExpanded=" + this.f46561Q + ", expandCollapseListener=" + this.f46562T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2190J c2190j = this.f46563k;
        if (c2190j != null) {
            c2190j.mo218g(this, aVar, i10);
        }
    }
}
