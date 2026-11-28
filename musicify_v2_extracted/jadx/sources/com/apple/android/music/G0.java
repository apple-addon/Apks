package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f37995H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f37996L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f37997M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p223ka.b f37998k;
    public SpannableString l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37999x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f38000y;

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
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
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
        if (!viewDataBinding.j0(BR.subtitle, this.f37999x)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(207, Boolean.valueOf(this.f38000y))) {
            throw new IllegalStateException("The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.horizontalMarginOverride, null)) {
            throw new IllegalStateException("The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.onHeaderClickListener, this.f37995H)) {
            throw new IllegalStateException("The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(101, this.f37996L)) {
            throw new IllegalStateException("The attribute currentLocationCity was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(60, Integer.valueOf(this.f37997M))) {
            throw new IllegalStateException("The attribute buttonHeaderGraphicResId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof G0)) {
            K(viewDataBinding);
            return;
        }
        G0 g10 = (G0) abstractC3245w;
        SpannableString spannableString = this.l;
        if (spannableString == null ? g10.l != null : !spannableString.equals(g10.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        String str = this.f37999x;
        if (str == null ? g10.f37999x != null : !str.equals(g10.f37999x)) {
            viewDataBinding.j0(BR.subtitle, this.f37999x);
        }
        boolean z10 = this.f38000y;
        if (z10 != g10.f38000y) {
            viewDataBinding.j0(207, Boolean.valueOf(z10));
        }
        com.airbnb.epoxy.q0 q0Var = this.f37995H;
        if ((q0Var == null) != (g10.f37995H == null)) {
            viewDataBinding.j0(BR.onHeaderClickListener, q0Var);
        }
        String str2 = this.f37996L;
        if (str2 == null ? g10.f37996L != null : !str2.equals(g10.f37996L)) {
            viewDataBinding.j0(101, this.f37996L);
        }
        int i10 = this.f37997M;
        if (i10 != g10.f37997M) {
            viewDataBinding.j0(60, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        p223ka.b bVar = this.f37998k;
        if (bVar != null) {
            bVar.onModelBound(this, aVar, i10);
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
        String str2;
        if (obj != this) {
            if ((obj instanceof G0) && super.equals(obj)) {
                G0 g10 = (G0) obj;
                if ((this.f37998k == null) == (g10.f37998k == null) && ((spannableString = this.l) == null ? g10.l == null : spannableString.equals(g10.l)) && ((str = this.f37999x) == null ? g10.f37999x == null : str.equals(g10.f37999x)) && this.f38000y == g10.f38000y) {
                    if ((this.f37995H == null) == (g10.f37995H == null) && ((str2 = this.f37996L) == null ? g10.f37996L == null : str2.equals(g10.f37996L)) && this.f37997M == g10.f37997M) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f37998k != null ? 1 : 0)) * 923521;
        SpannableString spannableString = this.l;
        int iHashCode2 = (iHashCode + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str = this.f37999x;
        int iHashCode3 = (((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f38000y ? 1 : 0)) * 961) + (this.f37995H == null ? 0 : 1)) * 31;
        String str2 = this.f37996L;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f37997M;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.new_row_linked_header_concert;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "NewRowLinkedHeaderConcertBindingModel_{title=" + ((Object) this.l) + ", subtitle=" + this.f37999x + ", isBottomMarginBare=" + this.f38000y + ", horizontalMarginOverride=null, onHeaderClickListener=" + this.f37995H + ", currentLocationCity=" + this.f37996L + ", buttonHeaderGraphicResId=" + this.f37997M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
