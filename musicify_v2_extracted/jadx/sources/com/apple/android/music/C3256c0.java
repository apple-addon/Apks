package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3256c0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a>, InterfaceC3253b0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.G0 f38400k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f38401x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38402y;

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
        J4.G0 g10 = this.f38400k;
        if (g10 != null) {
            g10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subImageUrl, null)) {
            throw new IllegalStateException("The attribute subImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.removeThreeDotsIcon, Boolean.valueOf(this.f38401x))) {
            throw new IllegalStateException("The attribute removeThreeDotsIcon was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showDescription, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute showDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, null)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38402y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3256c0)) {
            K(viewDataBinding);
            return;
        }
        C3256c0 c3256c0 = (C3256c0) abstractC3245w;
        String str = this.l;
        if (str == null ? c3256c0.l != null : !str.equals(c3256c0.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        boolean z10 = this.f38401x;
        if (z10 != c3256c0.f38401x) {
            viewDataBinding.j0(BR.removeThreeDotsIcon, Boolean.valueOf(z10));
        }
        String str2 = this.f38402y;
        String str3 = c3256c0.f38402y;
        if (str2 != null) {
            if (str2.equals(str3)) {
                return;
            }
        } else if (str3 == null) {
            return;
        }
        viewDataBinding.j0(BR.title, this.f38402y);
    }

    @Override // com.apple.android.music.InterfaceC3253b0
    public final C3256c0 a(J4.G0 g10) {
        t();
        this.f38400k = g10;
        return this;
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
        if (obj != this) {
            if ((obj instanceof C3256c0) && super.equals(obj)) {
                C3256c0 c3256c0 = (C3256c0) obj;
                c3256c0.getClass();
                if ((this.f38400k == null) == (c3256c0.f38400k == null) && ((str = this.l) == null ? c3256c0.l == null : str.equals(c3256c0.l)) && this.f38401x == c3256c0.f38401x && ((str2 = this.f38402y) == null ? c3256c0.f38402y == null : str2.equals(c3256c0.f38402y))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 29791) + (this.f38400k != null ? 1 : 0)) * 961;
        String str = this.l;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 961) + (this.f38401x ? 1 : 0)) * 29791;
        String str2 = this.f38402y;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.header_b_artwork;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "HeaderBArtworkBindingModel_{imageUrl=" + this.l + ", subImageUrl=null, removeThreeDotsIcon=" + this.f38401x + ", showDescription=false, description=null, title=" + this.f38402y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        J4.G0 g10 = this.f38400k;
        if (g10 != null) {
            g10.g(this, aVar, i10);
        }
    }
}
