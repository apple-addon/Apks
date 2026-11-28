package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.playback.C13449BR;
import p138G8.C1602w;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.apple.android.music.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10588Q extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f38782H;

    /* JADX INFO: renamed from: k */
    public C1602w f38783k;

    /* JADX INFO: renamed from: l */
    public C2446B f38784l;

    /* JADX INFO: renamed from: x */
    public String f38785x;

    /* JADX INFO: renamed from: y */
    public int f38786y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38785x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.softKeyboardHeight, Integer.valueOf(this.f38786y))) {
            throw new IllegalStateException("The attribute softKeyboardHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38782H)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10588Q)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10588Q c10588q = (C10588Q) abstractC10469w;
        String str = this.f38785x;
        if (str == null ? c10588q.f38785x != null : !str.equals(c10588q.f38785x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38785x);
        }
        int i10 = this.f38786y;
        if (i10 != c10588q.f38786y) {
            viewDataBinding.mo11688j0(C13449BR.softKeyboardHeight, Integer.valueOf(i10));
        }
        Boolean bool = this.f38782H;
        Boolean bool2 = c10588q.f38782H;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38782H);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        if (this.f38784l != null) {
            PlaylistPageController.addNoSearchResultsModel$lambda$102$lambda$101(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C1602w c1602w = this.f38783k;
        if (c1602w != null) {
            c1602w.onModelBound(this, aVar, i10);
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
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof C10588Q) && super.equals(obj)) {
                C10588Q c10588q = (C10588Q) obj;
                if ((this.f38783k == null) == (c10588q.f38783k == null)) {
                    if ((this.f38784l == null) == (c10588q.f38784l == null) && ((str = this.f38785x) == null ? c10588q.f38785x == null : str.equals(c10588q.f38785x)) && this.f38786y == c10588q.f38786y && ((bool = this.f38782H) == null ? c10588q.f38782H == null : bool.equals(c10588q.f38782H))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38783k != null ? 1 : 0)) * 31) + (this.f38784l == null ? 0 : 1)) * 29791;
        String str = this.f38785x;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f38786y) * 31;
        Boolean bool = this.f38782H;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.container_no_search_results;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ContainerNoSearchResultsBindingModel_{title=" + this.f38785x + ", softKeyboardHeight=" + this.f38786y + ", isDarkArtwork=" + this.f38782H + "}" + super.toString();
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
