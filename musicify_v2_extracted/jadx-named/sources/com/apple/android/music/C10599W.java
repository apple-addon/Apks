package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10599W extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public boolean f39389H;

    /* JADX INFO: renamed from: k */
    public NewPlaylistPageController.C10701g f39390k;

    /* JADX INFO: renamed from: l */
    public String f39391l;

    /* JADX INFO: renamed from: x */
    public String[] f39392x;

    /* JADX INFO: renamed from: y */
    public List<String> f39393y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(332, this.f39391l)) {
            throw new IllegalStateException("The attribute playlistName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(102, this.f39392x)) {
            throw new IllegalStateException("The attribute customImages was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(86, this.f39393y)) {
            throw new IllegalStateException("The attribute colors was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(331, Boolean.valueOf(this.f39389H))) {
            throw new IllegalStateException("The attribute playlistCollaborator was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10599W)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10599W c10599w = (C10599W) abstractC10469w;
        String str = this.f39391l;
        if (str == null ? c10599w.f39391l != null : !str.equals(c10599w.f39391l)) {
            viewDataBinding.mo11688j0(332, this.f39391l);
        }
        if (!Arrays.equals(this.f39392x, c10599w.f39392x)) {
            viewDataBinding.mo11688j0(102, this.f39392x);
        }
        List<String> list = this.f39393y;
        if (list == null ? c10599w.f39393y != null : !list.equals(c10599w.f39393y)) {
            viewDataBinding.mo11688j0(86, this.f39393y);
        }
        boolean z10 = this.f39389H;
        if (z10 != c10599w.f39389H) {
            viewDataBinding.mo11688j0(331, Boolean.valueOf(z10));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        NewPlaylistPageController.C10701g c10701g = this.f39390k;
        if (c10701g != null) {
            c10701g.onModelBound(this, aVar, i10);
        }
        m14986B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: c */
    public final void mo2343c(int i10, Object obj) {
        m14986B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: d */
    public final void mo2344d(AbstractC10449r abstractC10449r) {
        abstractC10449r.addInternal(this);
        m14987e(abstractC10449r);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final boolean equals(Object obj) {
        String str;
        List<String> list;
        if (obj != this) {
            if ((obj instanceof C10599W) && super.equals(obj)) {
                C10599W c10599w = (C10599W) obj;
                if ((this.f39390k == null) == (c10599w.f39390k == null) && ((str = this.f39391l) == null ? c10599w.f39391l == null : str.equals(c10599w.f39391l)) && Arrays.equals(this.f39392x, c10599w.f39392x) && ((list = this.f39393y) == null ? c10599w.f39393y == null : list.equals(c10599w.f39393y)) && this.f39389H == c10599w.f39389H) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f39390k != null ? 1 : 0)) * 923521;
        String str = this.f39391l;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f39392x)) * 31;
        List<String> list = this.f39393y;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.f39389H ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.edit_playlist_artwork_viewpager;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "EditPlaylistArtworkViewpagerBindingModel_{playlistName=" + this.f39391l + ", customImages=" + this.f39392x + ", colors=" + this.f39393y + ", playlistCollaborator=" + this.f39389H + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
