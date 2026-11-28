package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.search2.C14767h;
import java.util.ArrayList;
import p196J4.C2654X0;

/* JADX INFO: renamed from: com.apple.android.music.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10604Y0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public float f39418H;

    /* JADX INFO: renamed from: k */
    public C14767h f39419k;

    /* JADX INFO: renamed from: l */
    public C2654X0 f39420l;

    /* JADX INFO: renamed from: x */
    public ArrayList f39421x;

    /* JADX INFO: renamed from: y */
    public ArrayList f39422y;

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
        if (!viewDataBinding.mo11688j0(367, this.f39421x)) {
            throw new IllegalStateException("The attribute searchTileViews was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.impressionIds, this.f39422y)) {
            throw new IllegalStateException("The attribute impressionIds was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.marginTop, Float.valueOf(this.f39418H))) {
            throw new IllegalStateException("The attribute marginTop was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10604Y0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10604Y0 c10604y0 = (C10604Y0) abstractC10469w;
        ArrayList arrayList = this.f39421x;
        if ((arrayList == null) != (c10604y0.f39421x == null)) {
            viewDataBinding.mo11688j0(367, arrayList);
        }
        ArrayList arrayList2 = this.f39422y;
        if (arrayList2 == null ? c10604y0.f39422y != null : !arrayList2.equals(c10604y0.f39422y)) {
            viewDataBinding.mo11688j0(C13449BR.impressionIds, this.f39422y);
        }
        if (Float.compare(c10604y0.f39418H, this.f39418H) != 0) {
            viewDataBinding.mo11688j0(C13449BR.marginTop, Float.valueOf(this.f39418H));
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        C2654X0 c2654x0 = this.f39420l;
        if (c2654x0 != null) {
            c2654x0.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14767h c14767h = this.f39419k;
        if (c14767h != null) {
            c14767h.onModelBound(this, aVar, i10);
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
        ArrayList arrayList;
        if (obj != this) {
            if ((obj instanceof C10604Y0) && super.equals(obj)) {
                C10604Y0 c10604y0 = (C10604Y0) obj;
                if ((this.f39419k == null) == (c10604y0.f39419k == null)) {
                    if ((this.f39420l == null) == (c10604y0.f39420l == null)) {
                        if ((this.f39421x == null) == (c10604y0.f39421x == null) && ((arrayList = this.f39422y) == null ? c10604y0.f39422y == null : arrayList.equals(c10604y0.f39422y)) && Float.compare(c10604y0.f39418H, this.f39418H) == 0) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f39419k != null ? 1 : 0)) * 31) + (this.f39420l != null ? 1 : 0)) * 29791) + (this.f39421x == null ? 0 : 1)) * 31;
        ArrayList arrayList = this.f39422y;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        float f10 = this.f39418H;
        return iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.search_landing_row;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SearchLandingRowBindingModel_{searchTileViews=" + this.f39421x + ", impressionIds=" + this.f39422y + ", marginTop=" + this.f39418H + "}" + super.toString();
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
