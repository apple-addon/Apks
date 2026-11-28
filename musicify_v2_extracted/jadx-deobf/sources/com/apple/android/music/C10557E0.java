package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p196J4.C2565F0;
import p196J4.C2756o3;

/* JADX INFO: renamed from: com.apple.android.music.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10557E0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38561H;

    /* JADX INFO: renamed from: L */
    public boolean f38562L;

    /* JADX INFO: renamed from: M */
    public boolean f38563M;

    /* JADX INFO: renamed from: k */
    public C2756o3 f38564k;

    /* JADX INFO: renamed from: l */
    public C2565F0 f38565l;

    /* JADX INFO: renamed from: x */
    public String f38566x;

    /* JADX INFO: renamed from: y */
    public boolean f38567y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38566x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isTitleEditable, Boolean.valueOf(this.f38567y))) {
            throw new IllegalStateException("The attribute isTitleEditable was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38561H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDescriptionVisible, Boolean.valueOf(this.f38562L))) {
            throw new IllegalStateException("The attribute isDescriptionVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDescriptionEnabled, Boolean.valueOf(this.f38563M))) {
            throw new IllegalStateException("The attribute isDescriptionEnabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10557E0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10557E0 c10557e0 = (C10557E0) abstractC10469w;
        String str = this.f38566x;
        if (str == null ? c10557e0.f38566x != null : !str.equals(c10557e0.f38566x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38566x);
        }
        boolean z10 = this.f38567y;
        if (z10 != c10557e0.f38567y) {
            viewDataBinding.mo11688j0(C13449BR.isTitleEditable, Boolean.valueOf(z10));
        }
        String str2 = this.f38561H;
        if (str2 == null ? c10557e0.f38561H != null : !str2.equals(c10557e0.f38561H)) {
            viewDataBinding.mo11688j0(108, this.f38561H);
        }
        boolean z11 = this.f38562L;
        if (z11 != c10557e0.f38562L) {
            viewDataBinding.mo11688j0(C13449BR.isDescriptionVisible, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38563M;
        if (z12 != c10557e0.f38563M) {
            viewDataBinding.mo11688j0(C13449BR.isDescriptionEnabled, Boolean.valueOf(z12));
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        C2565F0 c2565f0 = this.f38565l;
        if (c2565f0 != null) {
            c2565f0.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2756o3 c2756o3 = this.f38564k;
        if (c2756o3 != null) {
            c2756o3.onModelBound(this, aVar, i10);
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
        String str2;
        if (obj != this) {
            if ((obj instanceof C10557E0) && super.equals(obj)) {
                C10557E0 c10557e0 = (C10557E0) obj;
                if ((this.f38564k == null) == (c10557e0.f38564k == null)) {
                    if ((this.f38565l == null) == (c10557e0.f38565l == null) && ((str = this.f38566x) == null ? c10557e0.f38566x == null : str.equals(c10557e0.f38566x)) && this.f38567y == c10557e0.f38567y && ((str2 = this.f38561H) == null ? c10557e0.f38561H == null : str2.equals(c10557e0.f38561H)) && this.f38562L == c10557e0.f38562L && this.f38563M == c10557e0.f38563M) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38564k != null ? 1 : 0)) * 31) + (this.f38565l == null ? 0 : 1)) * 29791;
        String str = this.f38566x;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f38567y ? 1 : 0)) * 31;
        String str2 = this.f38561H;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f38562L ? 1 : 0)) * 31) + (this.f38563M ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.new_playlist_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "NewPlaylistHeaderBindingModel_{title=" + this.f38566x + ", isTitleEditable=" + this.f38567y + ", description=" + this.f38561H + ", isDescriptionVisible=" + this.f38562L + ", isDescriptionEnabled=" + this.f38563M + "}" + super.toString();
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
