package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10585O0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: k */
    public float f38758k;

    /* JADX INFO: renamed from: l */
    public String f38759l;

    /* JADX INFO: renamed from: x */
    public Float f38760x;

    /* JADX INFO: renamed from: y */
    public int f38761y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f38758k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.message, this.f38759l)) {
            throw new IllegalStateException("The attribute message was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.progress, this.f38760x)) {
            throw new IllegalStateException("The attribute progress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.indicatorColor, Integer.valueOf(this.f38761y))) {
            throw new IllegalStateException("The attribute indicatorColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10585O0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10585O0 c10585o0 = (C10585O0) abstractC10469w;
        if (Float.compare(c10585o0.f38758k, this.f38758k) != 0) {
            viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f38758k));
        }
        String str = this.f38759l;
        if (str == null ? c10585o0.f38759l != null : !str.equals(c10585o0.f38759l)) {
            viewDataBinding.mo11688j0(C13449BR.message, this.f38759l);
        }
        Float f10 = this.f38760x;
        if (f10 == null ? c10585o0.f38760x != null : !f10.equals(c10585o0.f38760x)) {
            viewDataBinding.mo11688j0(C13449BR.progress, this.f38760x);
        }
        int i10 = this.f38761y;
        if (i10 != c10585o0.f38761y) {
            viewDataBinding.mo11688j0(C13449BR.indicatorColor, Integer.valueOf(i10));
        }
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10585O0) || !super.equals(obj)) {
            return false;
        }
        C10585O0 c10585o0 = (C10585O0) obj;
        c10585o0.getClass();
        if (Float.compare(c10585o0.f38758k, this.f38758k) != 0) {
            return false;
        }
        String str = this.f38759l;
        if (str == null ? c10585o0.f38759l != null : !str.equals(c10585o0.f38759l)) {
            return false;
        }
        Float f10 = this.f38760x;
        if (f10 == null ? c10585o0.f38760x == null : f10.equals(c10585o0.f38760x)) {
            return this.f38761y == c10585o0.f38761y;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 28629151;
        float f10 = this.f38758k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.f38759l;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        Float f11 = this.f38760x;
        return ((iHashCode2 + (f11 != null ? f11.hashCode() : 0)) * 31) + this.f38761y;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.progress_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ProgressBannerBindingModel_{horizontalMargin=" + this.f38758k + ", message=" + this.f38759l + ", progress=" + this.f38760x + ", indicatorColor=" + this.f38761y + "}" + super.toString();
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
