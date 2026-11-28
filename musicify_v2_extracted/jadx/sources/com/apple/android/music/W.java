package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f38232H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public NewPlaylistPageController.g f38233k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String[] f38234x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List<String> f38235y;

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
        if (!viewDataBinding.j0(332, this.l)) {
            throw new IllegalStateException("The attribute playlistName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(102, this.f38234x)) {
            throw new IllegalStateException("The attribute customImages was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(86, this.f38235y)) {
            throw new IllegalStateException("The attribute colors was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(331, Boolean.valueOf(this.f38232H))) {
            throw new IllegalStateException("The attribute playlistCollaborator was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof W)) {
            K(viewDataBinding);
            return;
        }
        W w = (W) abstractC3245w;
        String str = this.l;
        if (str == null ? w.l != null : !str.equals(w.l)) {
            viewDataBinding.j0(332, this.l);
        }
        if (!Arrays.equals(this.f38234x, w.f38234x)) {
            viewDataBinding.j0(102, this.f38234x);
        }
        List<String> list = this.f38235y;
        if (list == null ? w.f38235y != null : !list.equals(w.f38235y)) {
            viewDataBinding.j0(86, this.f38235y);
        }
        boolean z10 = this.f38232H;
        if (z10 != w.f38232H) {
            viewDataBinding.j0(331, Boolean.valueOf(z10));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        NewPlaylistPageController.g gVar = this.f38233k;
        if (gVar != null) {
            gVar.onModelBound(this, aVar, i10);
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
        List<String> list;
        if (obj != this) {
            if ((obj instanceof W) && super.equals(obj)) {
                W w = (W) obj;
                if ((this.f38233k == null) == (w.f38233k == null) && ((str = this.l) == null ? w.l == null : str.equals(w.l)) && Arrays.equals(this.f38234x, w.f38234x) && ((list = this.f38235y) == null ? w.f38235y == null : list.equals(w.f38235y)) && this.f38232H == w.f38232H) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38233k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f38234x)) * 31;
        List<String> list = this.f38235y;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.f38232H ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.edit_playlist_artwork_viewpager;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "EditPlaylistArtworkViewpagerBindingModel_{playlistName=" + this.l + ", customImages=" + this.f38234x + ", colors=" + this.f38235y + ", playlistCollaborator=" + this.f38232H + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
