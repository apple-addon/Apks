package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4035q0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f47975H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f47976k;
    public Float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f47977x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f47978y;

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
        if (!viewDataBinding.j0(BR.statusMessage, this.f47976k)) {
            throw new IllegalStateException("The attribute statusMessage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.progress, this.l)) {
            throw new IllegalStateException("The attribute progress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(132, this.f47977x)) {
            throw new IllegalStateException("The attribute errorButtonMessage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.retryClickListener, this.f47978y)) {
            throw new IllegalStateException("The attribute retryClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(112, this.f47975H)) {
            throw new IllegalStateException("The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C4035q0)) {
            K(viewDataBinding);
            return;
        }
        C4035q0 c4035q0 = (C4035q0) abstractC3245w;
        String str = this.f47976k;
        if (str == null ? c4035q0.f47976k != null : !str.equals(c4035q0.f47976k)) {
            viewDataBinding.j0(BR.statusMessage, this.f47976k);
        }
        Float f10 = this.l;
        if (f10 == null ? c4035q0.l != null : !f10.equals(c4035q0.l)) {
            viewDataBinding.j0(BR.progress, this.l);
        }
        String str2 = this.f47977x;
        if (str2 == null ? c4035q0.f47977x != null : !str2.equals(c4035q0.f47977x)) {
            viewDataBinding.j0(132, this.f47977x);
        }
        com.airbnb.epoxy.q0 q0Var = this.f47978y;
        if ((q0Var == null) != (c4035q0.f47978y == null)) {
            viewDataBinding.j0(BR.retryClickListener, q0Var);
        }
        com.airbnb.epoxy.q0 q0Var2 = this.f47975H;
        if ((q0Var2 == null) != (c4035q0.f47975H == null)) {
            viewDataBinding.j0(112, q0Var2);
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
        if (obj != this) {
            if ((obj instanceof C4035q0) && super.equals(obj)) {
                C4035q0 c4035q0 = (C4035q0) obj;
                c4035q0.getClass();
                String str = this.f47976k;
                if (str == null ? c4035q0.f47976k == null : str.equals(c4035q0.f47976k)) {
                    Float f10 = this.l;
                    if (f10 == null ? c4035q0.l == null : f10.equals(c4035q0.l)) {
                        String str2 = this.f47977x;
                        if (str2 == null ? c4035q0.f47977x == null : str2.equals(c4035q0.f47977x)) {
                            if ((this.f47978y == null) == (c4035q0.f47978y == null)) {
                                if ((this.f47975H == null) != (c4035q0.f47975H == null)) {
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

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        String str = this.f47976k;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Float f10 = this.l;
        int iHashCode3 = (iHashCode2 + (f10 != null ? f10.hashCode() : 0)) * 31;
        String str2 = this.f47977x;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f47978y != null ? 1 : 0)) * 31) + (this.f47975H != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.library_update_banner_basic_param_types;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "LibraryUpdateBannerBasicParamTypesBindingModel_{statusMessage=" + this.f47976k + ", progress=" + this.l + ", errorButtonMessage=" + this.f47977x + ", retryClickListener=" + this.f47978y + ", dismissClickListener=" + this.f47975H + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
