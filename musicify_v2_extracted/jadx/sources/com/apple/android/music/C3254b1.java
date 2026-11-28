package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3254b1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f38332H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f38333L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f38334M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f38335Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f38336T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f38337U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f38338V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ShareLyricsEpoxyController.a f38339k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f38340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38341y;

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
        if (!viewDataBinding.j0(BR.isFirst, Boolean.valueOf(this.l))) {
            throw new IllegalStateException("The attribute isFirst was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isLast, Boolean.valueOf(this.f38340x))) {
            throw new IllegalStateException("The attribute isLast was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.lineText, this.f38341y)) {
            throw new IllegalStateException("The attribute lineText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isActivated, Boolean.valueOf(this.f38332H))) {
            throw new IllegalStateException("The attribute isActivated was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelected, Boolean.valueOf(this.f38333L))) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.maskShapeAppearanceOverlayResource, Integer.valueOf(this.f38334M))) {
            throw new IllegalStateException("The attribute maskShapeAppearanceOverlayResource was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.maskCornerRadiusTop, Float.valueOf(this.f38335Q))) {
            throw new IllegalStateException("The attribute maskCornerRadiusTop was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.maskCornerRadiusBottom, Float.valueOf(this.f38336T))) {
            throw new IllegalStateException("The attribute maskCornerRadiusBottom was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.maskResource, Integer.valueOf(this.f38337U))) {
            throw new IllegalStateException("The attribute maskResource was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.outlineResource, Integer.valueOf(this.f38338V))) {
            throw new IllegalStateException("The attribute outlineResource was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3254b1)) {
            K(viewDataBinding);
            return;
        }
        C3254b1 c3254b1 = (C3254b1) abstractC3245w;
        boolean z10 = this.l;
        if (z10 != c3254b1.l) {
            viewDataBinding.j0(BR.isFirst, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38340x;
        if (z11 != c3254b1.f38340x) {
            viewDataBinding.j0(BR.isLast, Boolean.valueOf(z11));
        }
        String str = this.f38341y;
        if (str == null ? c3254b1.f38341y != null : !str.equals(c3254b1.f38341y)) {
            viewDataBinding.j0(BR.lineText, this.f38341y);
        }
        boolean z12 = this.f38332H;
        if (z12 != c3254b1.f38332H) {
            viewDataBinding.j0(BR.isActivated, Boolean.valueOf(z12));
        }
        boolean z13 = this.f38333L;
        if (z13 != c3254b1.f38333L) {
            viewDataBinding.j0(BR.isSelected, Boolean.valueOf(z13));
        }
        int i10 = this.f38334M;
        if (i10 != c3254b1.f38334M) {
            viewDataBinding.j0(BR.maskShapeAppearanceOverlayResource, Integer.valueOf(i10));
        }
        if (Float.compare(c3254b1.f38335Q, this.f38335Q) != 0) {
            viewDataBinding.j0(BR.maskCornerRadiusTop, Float.valueOf(this.f38335Q));
        }
        if (Float.compare(c3254b1.f38336T, this.f38336T) != 0) {
            viewDataBinding.j0(BR.maskCornerRadiusBottom, Float.valueOf(this.f38336T));
        }
        int i11 = this.f38337U;
        if (i11 != c3254b1.f38337U) {
            viewDataBinding.j0(BR.maskResource, Integer.valueOf(i11));
        }
        int i12 = this.f38338V;
        if (i12 != c3254b1.f38338V) {
            viewDataBinding.j0(BR.outlineResource, Integer.valueOf(i12));
        }
    }

    public final C3254b1 N(long j10, String str) {
        long j11 = j10 ^ (j10 << 21);
        long j12 = j11 ^ (j11 >>> 35);
        super.o((j12 ^ (j12 << 4)) + (Fd.d.k(str) * 31));
        return this;
    }

    public final void O(long j10, String str) {
        long j11 = j10 ^ (j10 << 21);
        long j12 = j11 ^ (j11 >>> 35);
        super.o((j12 ^ (j12 << 4)) + (Fd.d.k(str) * 31));
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ShareLyricsEpoxyController.a aVar2 = this.f38339k;
        if (aVar2 != null) {
            aVar2.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C3254b1) && super.equals(obj)) {
                C3254b1 c3254b1 = (C3254b1) obj;
                if ((this.f38339k == null) == (c3254b1.f38339k == null) && this.l == c3254b1.l && this.f38340x == c3254b1.f38340x && ((str = this.f38341y) == null ? c3254b1.f38341y == null : str.equals(c3254b1.f38341y)) && this.f38332H == c3254b1.f38332H && this.f38333L == c3254b1.f38333L && this.f38334M == c3254b1.f38334M && Float.compare(c3254b1.f38335Q, this.f38335Q) == 0 && Float.compare(c3254b1.f38336T, this.f38336T) == 0 && this.f38337U == c3254b1.f38337U && this.f38338V == c3254b1.f38338V) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38339k != null ? 1 : 0)) * 923521) + (this.l ? 1 : 0)) * 31) + (this.f38340x ? 1 : 0)) * 31;
        String str = this.f38341y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f38332H ? 1 : 0)) * 31) + (this.f38333L ? 1 : 0)) * 31) + this.f38334M) * 31;
        float f10 = this.f38335Q;
        int iFloatToIntBits = (iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f38336T;
        return ((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + this.f38337U) * 31) + this.f38338V;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.share_lyrics_line;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ShareLyricsLineBindingModel_{isFirst=" + this.l + ", isLast=" + this.f38340x + ", lineText=" + this.f38341y + ", isActivated=" + this.f38332H + ", isSelected=" + this.f38333L + ", maskShapeAppearanceOverlayResource=" + this.f38334M + ", maskCornerRadiusTop=" + this.f38335Q + ", maskCornerRadiusBottom=" + this.f38336T + ", maskResource=" + this.f38337U + ", outlineResource=" + this.f38338V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
