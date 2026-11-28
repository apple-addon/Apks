package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f45700k;
    public Integer l;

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
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f45700k)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.l)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof p1)) {
            K(viewDataBinding);
            return;
        }
        p1 p1Var = (p1) abstractC3245w;
        Boolean bool = this.f45700k;
        if (bool == null ? p1Var.f45700k != null : !bool.equals(p1Var.f45700k)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.f45700k);
        }
        Integer num = this.l;
        Integer num2 = p1Var.l;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(26, this.l);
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
        if (!(obj instanceof p1) || !super.equals(obj)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        p1Var.getClass();
        Boolean bool = this.f45700k;
        if (bool == null ? p1Var.f45700k != null : !bool.equals(p1Var.f45700k)) {
            return false;
        }
        Integer num = this.l;
        return num == null ? p1Var.l == null : num.equals(p1Var.l);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        Boolean bool = this.f45700k;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.l;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.suggested_songs_bottom_background;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SuggestedSongsBottomBackgroundBindingModel_{isDarkArtwork=" + this.f45700k + ", artworkBGColor=" + this.l + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
