package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3774m extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f45323H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f45324L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f45325M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Boolean f45326Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f45327T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public I3.J f45328k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f45329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f45330y;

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
        I3.J j10 = this.f45328k;
        if (j10 != null) {
            j10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.title, this.l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f45329x)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hideEllipse, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute hideEllipse was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hometown, this.f45330y)) {
            throw new IllegalStateException("The attribute hometown was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isGroup, this.f45323H)) {
            throw new IllegalStateException("The attribute isGroup was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(47, this.f45324L)) {
            throw new IllegalStateException("The attribute bornDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.genre, this.f45325M)) {
            throw new IllegalStateException("The attribute genre was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExpanded, this.f45326Q)) {
            throw new IllegalStateException("The attribute isExpanded was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(134, this.f45327T)) {
            throw new IllegalStateException("The attribute expandCollapseListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3774m)) {
            K(viewDataBinding);
            return;
        }
        C3774m c3774m = (C3774m) abstractC3245w;
        String str = this.l;
        if (str == null ? c3774m.l != null : !str.equals(c3774m.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        String str2 = this.f45329x;
        if (str2 == null ? c3774m.f45329x != null : !str2.equals(c3774m.f45329x)) {
            viewDataBinding.j0(108, this.f45329x);
        }
        String str3 = this.f45330y;
        if (str3 == null ? c3774m.f45330y != null : !str3.equals(c3774m.f45330y)) {
            viewDataBinding.j0(BR.hometown, this.f45330y);
        }
        Boolean bool = this.f45323H;
        if (bool == null ? c3774m.f45323H != null : !bool.equals(c3774m.f45323H)) {
            viewDataBinding.j0(BR.isGroup, this.f45323H);
        }
        String str4 = this.f45324L;
        if (str4 == null ? c3774m.f45324L != null : !str4.equals(c3774m.f45324L)) {
            viewDataBinding.j0(47, this.f45324L);
        }
        String str5 = this.f45325M;
        if (str5 == null ? c3774m.f45325M != null : !str5.equals(c3774m.f45325M)) {
            viewDataBinding.j0(BR.genre, this.f45325M);
        }
        Boolean bool2 = this.f45326Q;
        if (bool2 == null ? c3774m.f45326Q != null : !bool2.equals(c3774m.f45326Q)) {
            viewDataBinding.j0(BR.isExpanded, this.f45326Q);
        }
        com.airbnb.epoxy.q0 q0Var = this.f45327T;
        if ((q0Var == null) != (c3774m.f45327T == null)) {
            viewDataBinding.j0(134, q0Var);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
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
        Boolean bool;
        String str4;
        String str5;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof C3774m) && super.equals(obj)) {
                C3774m c3774m = (C3774m) obj;
                c3774m.getClass();
                if ((this.f45328k == null) == (c3774m.f45328k == null) && ((str = this.l) == null ? c3774m.l == null : str.equals(c3774m.l)) && ((str2 = this.f45329x) == null ? c3774m.f45329x == null : str2.equals(c3774m.f45329x)) && ((str3 = this.f45330y) == null ? c3774m.f45330y == null : str3.equals(c3774m.f45330y)) && ((bool = this.f45323H) == null ? c3774m.f45323H == null : bool.equals(c3774m.f45323H)) && ((str4 = this.f45324L) == null ? c3774m.f45324L == null : str4.equals(c3774m.f45324L)) && ((str5 = this.f45325M) == null ? c3774m.f45325M == null : str5.equals(c3774m.f45325M)) && ((bool2 = this.f45326Q) == null ? c3774m.f45326Q == null : bool2.equals(c3774m.f45326Q))) {
                    if ((this.f45327T == null) != (c3774m.f45327T == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 29791) + (this.f45328k != null ? 1 : 0)) * 961;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f45329x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.f45330y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f45323H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str4 = this.f45324L;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f45325M;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool2 = this.f45326Q;
        return ((iHashCode7 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f45327T == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.about_paragraph_vertical;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "AboutParagraphVerticalBindingModel_{title=" + this.l + ", description=" + this.f45329x + ", hideEllipse=false, hometown=" + this.f45330y + ", isGroup=" + this.f45323H + ", bornDate=" + this.f45324L + ", genre=" + this.f45325M + ", isExpanded=" + this.f45326Q + ", expandCollapseListener=" + this.f45327T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        I3.J j10 = this.f45328k;
        if (j10 != null) {
            j10.g(this, aVar, i10);
        }
    }
}
