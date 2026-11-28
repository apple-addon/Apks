package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3615l extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f43608H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f43609L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f43610M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f43611Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f43612T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f43613U;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public A6.k f43614k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f43615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f43616y;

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
        A6.k kVar = this.f43614k;
        if (kVar != null) {
            kVar.g(this, aVar, i10);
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
        if (!viewDataBinding.j0(108, this.f43615x)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hideEllipse, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute hideEllipse was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hometown, this.f43616y)) {
            throw new IllegalStateException("The attribute hometown was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isGroup, this.f43608H)) {
            throw new IllegalStateException("The attribute isGroup was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(47, this.f43609L)) {
            throw new IllegalStateException("The attribute bornDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.genre, this.f43610M)) {
            throw new IllegalStateException("The attribute genre was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.widthPercent, Float.valueOf(this.f43611Q))) {
            throw new IllegalStateException("The attribute widthPercent was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExpanded, this.f43612T)) {
            throw new IllegalStateException("The attribute isExpanded was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(134, this.f43613U)) {
            throw new IllegalStateException("The attribute expandCollapseListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3615l)) {
            K(viewDataBinding);
            return;
        }
        C3615l c3615l = (C3615l) abstractC3245w;
        String str = this.l;
        if (str == null ? c3615l.l != null : !str.equals(c3615l.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        String str2 = this.f43615x;
        if (str2 == null ? c3615l.f43615x != null : !str2.equals(c3615l.f43615x)) {
            viewDataBinding.j0(108, this.f43615x);
        }
        String str3 = this.f43616y;
        if (str3 == null ? c3615l.f43616y != null : !str3.equals(c3615l.f43616y)) {
            viewDataBinding.j0(BR.hometown, this.f43616y);
        }
        Boolean bool = this.f43608H;
        if (bool == null ? c3615l.f43608H != null : !bool.equals(c3615l.f43608H)) {
            viewDataBinding.j0(BR.isGroup, this.f43608H);
        }
        String str4 = this.f43609L;
        if (str4 == null ? c3615l.f43609L != null : !str4.equals(c3615l.f43609L)) {
            viewDataBinding.j0(47, this.f43609L);
        }
        String str5 = this.f43610M;
        if (str5 == null ? c3615l.f43610M != null : !str5.equals(c3615l.f43610M)) {
            viewDataBinding.j0(BR.genre, this.f43610M);
        }
        if (Float.compare(c3615l.f43611Q, this.f43611Q) != 0) {
            viewDataBinding.j0(BR.widthPercent, Float.valueOf(this.f43611Q));
        }
        Boolean bool2 = this.f43612T;
        if (bool2 == null ? c3615l.f43612T != null : !bool2.equals(c3615l.f43612T)) {
            viewDataBinding.j0(BR.isExpanded, this.f43612T);
        }
        com.airbnb.epoxy.q0 q0Var = this.f43613U;
        if ((q0Var == null) != (c3615l.f43613U == null)) {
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
            if ((obj instanceof C3615l) && super.equals(obj)) {
                C3615l c3615l = (C3615l) obj;
                c3615l.getClass();
                if ((this.f43614k == null) == (c3615l.f43614k == null) && ((str = this.l) == null ? c3615l.l == null : str.equals(c3615l.l)) && ((str2 = this.f43615x) == null ? c3615l.f43615x == null : str2.equals(c3615l.f43615x)) && ((str3 = this.f43616y) == null ? c3615l.f43616y == null : str3.equals(c3615l.f43616y)) && ((bool = this.f43608H) == null ? c3615l.f43608H == null : bool.equals(c3615l.f43608H)) && ((str4 = this.f43609L) == null ? c3615l.f43609L == null : str4.equals(c3615l.f43609L)) && ((str5 = this.f43610M) == null ? c3615l.f43610M == null : str5.equals(c3615l.f43610M)) && Float.compare(c3615l.f43611Q, this.f43611Q) == 0 && ((bool2 = this.f43612T) == null ? c3615l.f43612T == null : bool2.equals(c3615l.f43612T))) {
                    if ((this.f43613U == null) != (c3615l.f43613U == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 29791) + (this.f43614k != null ? 1 : 0)) * 961;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43615x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.f43616y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f43608H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str4 = this.f43609L;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f43610M;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        float f10 = this.f43611Q;
        int iFloatToIntBits = (iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Boolean bool2 = this.f43612T;
        return ((iFloatToIntBits + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f43613U == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.about_paragraph_horizontal;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "AboutParagraphHorizontalBindingModel_{title=" + this.l + ", description=" + this.f43615x + ", hideEllipse=false, hometown=" + this.f43616y + ", isGroup=" + this.f43608H + ", bornDate=" + this.f43609L + ", genre=" + this.f43610M + ", widthPercent=" + this.f43611Q + ", isExpanded=" + this.f43612T + ", expandCollapseListener=" + this.f43613U + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        A6.k kVar = this.f43614k;
        if (kVar != null) {
            kVar.g(this, aVar, i10);
        }
    }
}
