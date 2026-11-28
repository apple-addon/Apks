package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f38156H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G8.w f38157k;
    public J3.B l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38158x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f38159y;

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
        if (!viewDataBinding.j0(BR.title, this.f38158x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.softKeyboardHeight, Integer.valueOf(this.f38159y))) {
            throw new IllegalStateException("The attribute softKeyboardHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f38156H)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof Q)) {
            K(viewDataBinding);
            return;
        }
        Q q2 = (Q) abstractC3245w;
        String str = this.f38158x;
        if (str == null ? q2.f38158x != null : !str.equals(q2.f38158x)) {
            viewDataBinding.j0(BR.title, this.f38158x);
        }
        int i10 = this.f38159y;
        if (i10 != q2.f38159y) {
            viewDataBinding.j0(BR.softKeyboardHeight, Integer.valueOf(i10));
        }
        Boolean bool = this.f38156H;
        Boolean bool2 = q2.f38156H;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.j0(BR.isDarkArtwork, this.f38156H);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        if (this.l != null) {
            PlaylistPageController.addNoSearchResultsModel$lambda$102$lambda$101(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        G8.w wVar = this.f38157k;
        if (wVar != null) {
            wVar.onModelBound(this, aVar, i10);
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
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof Q) && super.equals(obj)) {
                Q q2 = (Q) obj;
                if ((this.f38157k == null) == (q2.f38157k == null)) {
                    if ((this.l == null) == (q2.l == null) && ((str = this.f38158x) == null ? q2.f38158x == null : str.equals(q2.f38158x)) && this.f38159y == q2.f38159y && ((bool = this.f38156H) == null ? q2.f38156H == null : bool.equals(q2.f38156H))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38157k != null ? 1 : 0)) * 31) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f38158x;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f38159y) * 31;
        Boolean bool = this.f38156H;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.container_no_search_results;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ContainerNoSearchResultsBindingModel_{title=" + this.f38158x + ", softKeyboardHeight=" + this.f38159y + ", isDarkArtwork=" + this.f38156H + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
