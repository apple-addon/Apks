package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37974H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f37975L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Float f37976M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Float f37977Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f37978T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Integer f37979U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f37980V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f37981W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<F0, AbstractC3235l.a> f37982k;
    public J4.N l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.i0<F0, AbstractC3235l.a> f37983x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public SpannableString f37984y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.i0<F0, AbstractC3235l.a> i0Var = this.f37983x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.title, this.f37984y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37974H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(207, Boolean.valueOf(this.f37975L))) {
            throw new IllegalStateException("The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.horizontalMarginOverride, this.f37976M)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.topPadding, this.f37977Q)) {
            throw new IllegalStateException("The attribute topPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f37978T)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37979U)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(38, this.f37980V)) {
            throw new IllegalStateException("The attribute backgroundColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.onHeaderClickListener, this.f37981W)) {
            throw new IllegalStateException("The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof F0)) {
            K(viewDataBinding);
            return;
        }
        F0 f10 = (F0) abstractC3245w;
        SpannableString spannableString = this.f37984y;
        if (spannableString == null ? f10.f37984y != null : !spannableString.equals(f10.f37984y)) {
            viewDataBinding.j0(BR.title, this.f37984y);
        }
        String str = this.f37974H;
        if (str == null ? f10.f37974H != null : !str.equals(f10.f37974H)) {
            viewDataBinding.j0(BR.subtitle, this.f37974H);
        }
        boolean z10 = this.f37975L;
        if (z10 != f10.f37975L) {
            viewDataBinding.j0(207, Boolean.valueOf(z10));
        }
        Float f11 = this.f37976M;
        if (f11 == null ? f10.f37976M != null : !f11.equals(f10.f37976M)) {
            viewDataBinding.j0(BR.horizontalMarginOverride, this.f37976M);
        }
        Float f12 = this.f37977Q;
        if (f12 == null ? f10.f37977Q != null : !f12.equals(f10.f37977Q)) {
            viewDataBinding.j0(BR.topPadding, this.f37977Q);
        }
        Boolean bool = this.f37978T;
        if (bool == null ? f10.f37978T != null : !bool.equals(f10.f37978T)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.f37978T);
        }
        Integer num = this.f37979U;
        if (num == null ? f10.f37979U != null : !num.equals(f10.f37979U)) {
            viewDataBinding.j0(26, this.f37979U);
        }
        Integer num2 = this.f37980V;
        if (num2 == null ? f10.f37980V != null : !num2.equals(f10.f37980V)) {
            viewDataBinding.j0(38, this.f37980V);
        }
        com.airbnb.epoxy.q0 q0Var = this.f37981W;
        if ((q0Var == null) != (f10.f37981W == null)) {
            viewDataBinding.j0(BR.onHeaderClickListener, q0Var);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        J4.N n10 = this.l;
        if (n10 != null) {
            n10.d(this, aVar);
        }
    }

    public final F0 N(boolean z10) {
        t();
        this.f37975L = z10;
        return this;
    }

    public final F0 O(SpannableString spannableString) {
        t();
        this.f37984y = spannableString;
        return this;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<F0, AbstractC3235l.a> b0Var = this.f37982k;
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
        SpannableString spannableString;
        String str;
        Float f10;
        Float f11;
        Boolean bool;
        Integer num;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof F0) && super.equals(obj)) {
                F0 f12 = (F0) obj;
                if ((this.f37982k == null) == (f12.f37982k == null)) {
                    if ((this.l == null) == (f12.l == null)) {
                        if ((this.f37983x == null) == (f12.f37983x == null) && ((spannableString = this.f37984y) == null ? f12.f37984y == null : spannableString.equals(f12.f37984y)) && ((str = this.f37974H) == null ? f12.f37974H == null : str.equals(f12.f37974H)) && this.f37975L == f12.f37975L && ((f10 = this.f37976M) == null ? f12.f37976M == null : f10.equals(f12.f37976M)) && ((f11 = this.f37977Q) == null ? f12.f37977Q == null : f11.equals(f12.f37977Q)) && ((bool = this.f37978T) == null ? f12.f37978T == null : bool.equals(f12.f37978T)) && ((num = this.f37979U) == null ? f12.f37979U == null : num.equals(f12.f37979U)) && ((num2 = this.f37980V) == null ? f12.f37980V == null : num2.equals(f12.f37980V))) {
                            if ((this.f37981W == null) != (f12.f37981W == null)) {
                            }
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f37982k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f37983x != null ? 1 : 0)) * 961;
        SpannableString spannableString = this.f37984y;
        int iHashCode2 = (iHashCode + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str = this.f37974H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f37975L ? 1 : 0)) * 31;
        Float f10 = this.f37976M;
        int iHashCode4 = (iHashCode3 + (f10 != null ? f10.hashCode() : 0)) * 31;
        Float f11 = this.f37977Q;
        int iHashCode5 = (iHashCode4 + (f11 != null ? f11.hashCode() : 0)) * 31;
        Boolean bool = this.f37978T;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.f37979U;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f37980V;
        return ((iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f37981W == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.new_row_linked_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "NewRowLinkedHeaderBindingModel_{title=" + ((Object) this.f37984y) + ", subtitle=" + this.f37974H + ", isBottomMarginBare=" + this.f37975L + ", horizontalMarginOverride=" + this.f37976M + ", topPadding=" + this.f37977Q + ", isDarkArtwork=" + this.f37978T + ", artworkBGColor=" + this.f37979U + ", backgroundColor=" + this.f37980V + ", onHeaderClickListener=" + this.f37981W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.i0<F0, AbstractC3235l.a> i0Var = this.f37983x;
        if (i0Var != null) {
            i0Var.g(this, aVar, i10);
        }
    }
}
