package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10552D0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: k */
    public String f38544k;

    /* JADX INFO: renamed from: l */
    public ViewOnClickListenerC10448q0 f38545l;

    /* JADX INFO: renamed from: x */
    public Boolean f38546x;

    /* JADX INFO: renamed from: y */
    public Integer f38547y;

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
        if (!viewDataBinding.mo11688j0(114, this.f38544k)) {
            throw new IllegalStateException("The attribute displayText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalPaddingOverride, null)) {
            throw new IllegalStateException("The attribute horizontalPaddingOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(79, this.f38545l)) {
            throw new IllegalStateException("The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38546x)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38547y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10552D0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10552D0 c10552d0 = (C10552D0) abstractC10469w;
        String str = this.f38544k;
        if (str == null ? c10552d0.f38544k != null : !str.equals(c10552d0.f38544k)) {
            viewDataBinding.mo11688j0(114, this.f38544k);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f38545l;
        if ((viewOnClickListenerC10448q0 == null) != (c10552d0.f38545l == null)) {
            viewDataBinding.mo11688j0(79, viewOnClickListenerC10448q0);
        }
        Boolean bool = this.f38546x;
        if (bool == null ? c10552d0.f38546x != null : !bool.equals(c10552d0.f38546x)) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38546x);
        }
        Integer num = this.f38547y;
        Integer num2 = c10552d0.f38547y;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(26, this.f38547y);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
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
        Boolean bool;
        Integer num;
        if (obj != this) {
            if ((obj instanceof C10552D0) && super.equals(obj)) {
                C10552D0 c10552d0 = (C10552D0) obj;
                c10552d0.getClass();
                String str = this.f38544k;
                if (str == null ? c10552d0.f38544k == null : str.equals(c10552d0.f38544k)) {
                    if ((this.f38545l == null) == (c10552d0.f38545l == null) && ((bool = this.f38546x) == null ? c10552d0.f38546x == null : bool.equals(c10552d0.f38546x)) && ((num = this.f38547y) == null ? c10552d0.f38547y == null : num.equals(c10552d0.f38547y))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        String str = this.f38544k;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 961) + (this.f38545l != null ? 1 : 0)) * 31;
        Boolean bool = this.f38546x;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.f38547y;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.new_playlist_add_music;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "NewPlaylistAddMusicBindingModel_{displayText=" + this.f38544k + ", horizontalPaddingOverride=null, clickListener=" + this.f38545l + ", isDarkArtwork=" + this.f38546x + ", artworkBGColor=" + this.f38547y + "}" + super.toString();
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
