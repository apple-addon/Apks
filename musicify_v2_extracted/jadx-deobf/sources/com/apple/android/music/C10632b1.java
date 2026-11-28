package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController;
import com.apple.android.music.playback.C13449BR;
import p122Fd.C1417d;

/* JADX INFO: renamed from: com.apple.android.music.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10632b1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public boolean f39496H;

    /* JADX INFO: renamed from: L */
    public boolean f39497L;

    /* JADX INFO: renamed from: M */
    public int f39498M;

    /* JADX INFO: renamed from: Q */
    public float f39499Q;

    /* JADX INFO: renamed from: T */
    public float f39500T;

    /* JADX INFO: renamed from: U */
    public int f39501U;

    /* JADX INFO: renamed from: V */
    public int f39502V;

    /* JADX INFO: renamed from: k */
    public ShareLyricsEpoxyController.C11698a f39503k;

    /* JADX INFO: renamed from: l */
    public boolean f39504l;

    /* JADX INFO: renamed from: x */
    public boolean f39505x;

    /* JADX INFO: renamed from: y */
    public String f39506y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.isFirst, Boolean.valueOf(this.f39504l))) {
            throw new IllegalStateException("The attribute isFirst was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isLast, Boolean.valueOf(this.f39505x))) {
            throw new IllegalStateException("The attribute isLast was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.lineText, this.f39506y)) {
            throw new IllegalStateException("The attribute lineText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isActivated, Boolean.valueOf(this.f39496H))) {
            throw new IllegalStateException("The attribute isActivated was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelected, Boolean.valueOf(this.f39497L))) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.maskShapeAppearanceOverlayResource, Integer.valueOf(this.f39498M))) {
            throw new IllegalStateException("The attribute maskShapeAppearanceOverlayResource was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.maskCornerRadiusTop, Float.valueOf(this.f39499Q))) {
            throw new IllegalStateException("The attribute maskCornerRadiusTop was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.maskCornerRadiusBottom, Float.valueOf(this.f39500T))) {
            throw new IllegalStateException("The attribute maskCornerRadiusBottom was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.maskResource, Integer.valueOf(this.f39501U))) {
            throw new IllegalStateException("The attribute maskResource was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.outlineResource, Integer.valueOf(this.f39502V))) {
            throw new IllegalStateException("The attribute outlineResource was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10632b1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10632b1 c10632b1 = (C10632b1) abstractC10469w;
        boolean z10 = this.f39504l;
        if (z10 != c10632b1.f39504l) {
            viewDataBinding.mo11688j0(C13449BR.isFirst, Boolean.valueOf(z10));
        }
        boolean z11 = this.f39505x;
        if (z11 != c10632b1.f39505x) {
            viewDataBinding.mo11688j0(C13449BR.isLast, Boolean.valueOf(z11));
        }
        String str = this.f39506y;
        if (str == null ? c10632b1.f39506y != null : !str.equals(c10632b1.f39506y)) {
            viewDataBinding.mo11688j0(C13449BR.lineText, this.f39506y);
        }
        boolean z12 = this.f39496H;
        if (z12 != c10632b1.f39496H) {
            viewDataBinding.mo11688j0(C13449BR.isActivated, Boolean.valueOf(z12));
        }
        boolean z13 = this.f39497L;
        if (z13 != c10632b1.f39497L) {
            viewDataBinding.mo11688j0(C13449BR.isSelected, Boolean.valueOf(z13));
        }
        int i10 = this.f39498M;
        if (i10 != c10632b1.f39498M) {
            viewDataBinding.mo11688j0(C13449BR.maskShapeAppearanceOverlayResource, Integer.valueOf(i10));
        }
        if (Float.compare(c10632b1.f39499Q, this.f39499Q) != 0) {
            viewDataBinding.mo11688j0(C13449BR.maskCornerRadiusTop, Float.valueOf(this.f39499Q));
        }
        if (Float.compare(c10632b1.f39500T, this.f39500T) != 0) {
            viewDataBinding.mo11688j0(C13449BR.maskCornerRadiusBottom, Float.valueOf(this.f39500T));
        }
        int i11 = this.f39501U;
        if (i11 != c10632b1.f39501U) {
            viewDataBinding.mo11688j0(C13449BR.maskResource, Integer.valueOf(i11));
        }
        int i12 = this.f39502V;
        if (i12 != c10632b1.f39502V) {
            viewDataBinding.mo11688j0(C13449BR.outlineResource, Integer.valueOf(i12));
        }
    }

    /* JADX INFO: renamed from: N */
    public final C10632b1 m15235N(long j10, String str) {
        long j11 = j10 ^ (j10 << 21);
        long j12 = j11 ^ (j11 >>> 35);
        super.mo2346o((j12 ^ (j12 << 4)) + (C1417d.m2446k(str) * 31));
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final void m15236O(long j10, String str) {
        long j11 = j10 ^ (j10 << 21);
        long j12 = j11 ^ (j11 >>> 35);
        super.mo2346o((j12 ^ (j12 << 4)) + (C1417d.m2446k(str) * 31));
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ShareLyricsEpoxyController.C11698a c11698a = this.f39503k;
        if (c11698a != null) {
            c11698a.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C10632b1) && super.equals(obj)) {
                C10632b1 c10632b1 = (C10632b1) obj;
                if ((this.f39503k == null) == (c10632b1.f39503k == null) && this.f39504l == c10632b1.f39504l && this.f39505x == c10632b1.f39505x && ((str = this.f39506y) == null ? c10632b1.f39506y == null : str.equals(c10632b1.f39506y)) && this.f39496H == c10632b1.f39496H && this.f39497L == c10632b1.f39497L && this.f39498M == c10632b1.f39498M && Float.compare(c10632b1.f39499Q, this.f39499Q) == 0 && Float.compare(c10632b1.f39500T, this.f39500T) == 0 && this.f39501U == c10632b1.f39501U && this.f39502V == c10632b1.f39502V) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f39503k != null ? 1 : 0)) * 923521) + (this.f39504l ? 1 : 0)) * 31) + (this.f39505x ? 1 : 0)) * 31;
        String str = this.f39506y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f39496H ? 1 : 0)) * 31) + (this.f39497L ? 1 : 0)) * 31) + this.f39498M) * 31;
        float f10 = this.f39499Q;
        int iFloatToIntBits = (iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f39500T;
        return ((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + this.f39501U) * 31) + this.f39502V;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.share_lyrics_line;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ShareLyricsLineBindingModel_{isFirst=" + this.f39504l + ", isLast=" + this.f39505x + ", lineText=" + this.f39506y + ", isActivated=" + this.f39496H + ", isSelected=" + this.f39497L + ", maskShapeAppearanceOverlayResource=" + this.f39498M + ", maskCornerRadiusTop=" + this.f39499Q + ", maskCornerRadiusBottom=" + this.f39500T + ", maskResource=" + this.f39501U + ", outlineResource=" + this.f39502V + "}" + super.toString();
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
