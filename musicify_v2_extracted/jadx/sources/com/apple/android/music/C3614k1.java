package com.apple.android.music;

import C3.C0993k;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3614k1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f43602H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f43603L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Float f43604M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C3614k1, AbstractC3235l.a> f43605k;
    public C0993k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f43606x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f43607y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.displayTextTitle, this.f43606x)) {
            throw new IllegalStateException("The attribute displayTextTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(115, this.f43607y)) {
            throw new IllegalStateException("The attribute displayTextSubTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelected, this.f43602H)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.skipTopPadding, Boolean.valueOf(this.f43603L))) {
            throw new IllegalStateException("The attribute skipTopPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.horizontalPaddingOverride, this.f43604M)) {
            throw new IllegalStateException("The attribute horizontalPaddingOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3614k1)) {
            K(viewDataBinding);
            return;
        }
        C3614k1 c3614k1 = (C3614k1) abstractC3245w;
        String str = this.f43606x;
        if (str == null ? c3614k1.f43606x != null : !str.equals(c3614k1.f43606x)) {
            viewDataBinding.j0(BR.displayTextTitle, this.f43606x);
        }
        String str2 = this.f43607y;
        if (str2 == null ? c3614k1.f43607y != null : !str2.equals(c3614k1.f43607y)) {
            viewDataBinding.j0(115, this.f43607y);
        }
        Boolean bool = this.f43602H;
        if (bool == null ? c3614k1.f43602H != null : !bool.equals(c3614k1.f43602H)) {
            viewDataBinding.j0(BR.isSelected, this.f43602H);
        }
        boolean z10 = this.f43603L;
        if (z10 != c3614k1.f43603L) {
            viewDataBinding.j0(BR.skipTopPadding, Boolean.valueOf(z10));
        }
        Float f10 = this.f43604M;
        Float f11 = c3614k1.f43604M;
        if (f10 != null) {
            if (f10.equals(f11)) {
                return;
            }
        } else if (f11 == null) {
            return;
        }
        viewDataBinding.j0(BR.horizontalPaddingOverride, this.f43604M);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        if (this.l != null) {
            ManageCollabEpoxyController.buildModels$lambda$35$lambda$34(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C3614k1, AbstractC3235l.a> b0Var = this.f43605k;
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
        Boolean bool;
        Float f10;
        if (obj != this) {
            if ((obj instanceof C3614k1) && super.equals(obj)) {
                C3614k1 c3614k1 = (C3614k1) obj;
                if ((this.f43605k == null) == (c3614k1.f43605k == null)) {
                    if ((this.l == null) == (c3614k1.l == null) && ((str = this.f43606x) == null ? c3614k1.f43606x == null : str.equals(c3614k1.f43606x)) && ((str2 = this.f43607y) == null ? c3614k1.f43607y == null : str2.equals(c3614k1.f43607y)) && ((bool = this.f43602H) == null ? c3614k1.f43602H == null : bool.equals(c3614k1.f43602H)) && this.f43603L == c3614k1.f43603L && ((f10 = this.f43604M) == null ? c3614k1.f43604M == null : f10.equals(c3614k1.f43604M))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f43605k != null ? 1 : 0)) * 31) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f43606x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43607y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.f43602H;
        int iHashCode4 = (((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f43603L ? 1 : 0)) * 31;
        Float f10 = this.f43604M;
        return iHashCode4 + (f10 != null ? f10.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.small_switch;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SmallSwitchBindingModel_{displayTextTitle=" + this.f43606x + ", displayTextSubTitle=" + this.f43607y + ", isSelected=" + this.f43602H + ", skipTopPadding=" + this.f43603L + ", horizontalPaddingOverride=" + this.f43604M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
