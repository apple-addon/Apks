package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f37943k;
    public com.airbnb.epoxy.q0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Boolean f37944x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f37945y;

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
        if (!viewDataBinding.j0(114, this.f37943k)) {
            throw new IllegalStateException("The attribute displayText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.horizontalPaddingOverride, null)) {
            throw new IllegalStateException("The attribute horizontalPaddingOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(79, this.l)) {
            throw new IllegalStateException("The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f37944x)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37945y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof D0)) {
            K(viewDataBinding);
            return;
        }
        D0 d10 = (D0) abstractC3245w;
        String str = this.f37943k;
        if (str == null ? d10.f37943k != null : !str.equals(d10.f37943k)) {
            viewDataBinding.j0(114, this.f37943k);
        }
        com.airbnb.epoxy.q0 q0Var = this.l;
        if ((q0Var == null) != (d10.l == null)) {
            viewDataBinding.j0(79, q0Var);
        }
        Boolean bool = this.f37944x;
        if (bool == null ? d10.f37944x != null : !bool.equals(d10.f37944x)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.f37944x);
        }
        Integer num = this.f37945y;
        Integer num2 = d10.f37945y;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(26, this.f37945y);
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
        Boolean bool;
        Integer num;
        if (obj != this) {
            if ((obj instanceof D0) && super.equals(obj)) {
                D0 d10 = (D0) obj;
                d10.getClass();
                String str = this.f37943k;
                if (str == null ? d10.f37943k == null : str.equals(d10.f37943k)) {
                    if ((this.l == null) == (d10.l == null) && ((bool = this.f37944x) == null ? d10.f37944x == null : bool.equals(d10.f37944x)) && ((num = this.f37945y) == null ? d10.f37945y == null : num.equals(d10.f37945y))) {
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
        String str = this.f37943k;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 961) + (this.l != null ? 1 : 0)) * 31;
        Boolean bool = this.f37944x;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.f37945y;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.new_playlist_add_music;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "NewPlaylistAddMusicBindingModel_{displayText=" + this.f37943k + ", horizontalPaddingOverride=null, clickListener=" + this.l + ", isDarkArtwork=" + this.f37944x + ", artworkBGColor=" + this.f37945y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
