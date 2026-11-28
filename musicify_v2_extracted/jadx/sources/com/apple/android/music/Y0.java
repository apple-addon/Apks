package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f38258H;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.search2.h f38259k;
    public J4.X0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f38260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f38261y;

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
        if (!viewDataBinding.j0(367, this.f38260x)) {
            throw new IllegalStateException("The attribute searchTileViews was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.impressionIds, this.f38261y)) {
            throw new IllegalStateException("The attribute impressionIds was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.marginTop, Float.valueOf(this.f38258H))) {
            throw new IllegalStateException("The attribute marginTop was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof Y0)) {
            K(viewDataBinding);
            return;
        }
        Y0 y10 = (Y0) abstractC3245w;
        ArrayList arrayList = this.f38260x;
        if ((arrayList == null) != (y10.f38260x == null)) {
            viewDataBinding.j0(367, arrayList);
        }
        ArrayList arrayList2 = this.f38261y;
        if (arrayList2 == null ? y10.f38261y != null : !arrayList2.equals(y10.f38261y)) {
            viewDataBinding.j0(BR.impressionIds, this.f38261y);
        }
        if (Float.compare(y10.f38258H, this.f38258H) != 0) {
            viewDataBinding.j0(BR.marginTop, Float.valueOf(this.f38258H));
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        J4.X0 x10 = this.l;
        if (x10 != null) {
            x10.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.apple.android.music.search2.h hVar = this.f38259k;
        if (hVar != null) {
            hVar.onModelBound(this, aVar, i10);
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
        ArrayList arrayList;
        if (obj != this) {
            if ((obj instanceof Y0) && super.equals(obj)) {
                Y0 y10 = (Y0) obj;
                if ((this.f38259k == null) == (y10.f38259k == null)) {
                    if ((this.l == null) == (y10.l == null)) {
                        if ((this.f38260x == null) == (y10.f38260x == null) && ((arrayList = this.f38261y) == null ? y10.f38261y == null : arrayList.equals(y10.f38261y)) && Float.compare(y10.f38258H, this.f38258H) == 0) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38259k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 29791) + (this.f38260x == null ? 0 : 1)) * 31;
        ArrayList arrayList = this.f38261y;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        float f10 = this.f38258H;
        return iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.search_landing_row;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SearchLandingRowBindingModel_{searchTileViews=" + this.f38260x + ", impressionIds=" + this.f38261y + ", marginTop=" + this.f38258H + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
