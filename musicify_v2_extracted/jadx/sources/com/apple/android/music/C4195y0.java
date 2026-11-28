package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4195y0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f51699k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f51700x;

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
        if (!viewDataBinding.j0(BR.title, this.f51699k)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subTitle, this.l)) {
            throw new IllegalStateException("The attribute subTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hideSchedule, Boolean.valueOf(this.f51700x))) {
            throw new IllegalStateException("The attribute hideSchedule was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C4195y0)) {
            K(viewDataBinding);
            return;
        }
        C4195y0 c4195y0 = (C4195y0) abstractC3245w;
        String str = this.f51699k;
        if (str == null ? c4195y0.f51699k != null : !str.equals(c4195y0.f51699k)) {
            viewDataBinding.j0(BR.title, this.f51699k);
        }
        String str2 = this.l;
        if (str2 == null ? c4195y0.l != null : !str2.equals(c4195y0.l)) {
            viewDataBinding.j0(BR.subTitle, this.l);
        }
        boolean z10 = this.f51700x;
        if (z10 != c4195y0.f51700x) {
            viewDataBinding.j0(BR.hideSchedule, Boolean.valueOf(z10));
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4195y0) || !super.equals(obj)) {
            return false;
        }
        C4195y0 c4195y0 = (C4195y0) obj;
        c4195y0.getClass();
        String str = this.f51699k;
        if (str != null) {
            if (!str.equals(c4195y0.f51699k)) {
                return false;
            }
        } else if (c4195y0.f51699k != null) {
            return false;
        }
        String str2 = this.l;
        if (str2 != null) {
            if (!str2.equals(c4195y0.l)) {
                return false;
            }
        } else if (c4195y0.l != null) {
            return false;
        }
        return this.f51700x == c4195y0.f51700x;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        String str = this.f51699k;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.l;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f51700x ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.live_radio_showcase_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "LiveRadioShowcaseHeaderBindingModel_{title=" + this.f51699k + ", subTitle=" + this.l + ", hideSchedule=" + this.f51700x + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
