package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14615s1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f50065H;

    /* JADX INFO: renamed from: L */
    public String f50066L;

    /* JADX INFO: renamed from: M */
    public Integer f50067M;

    /* JADX INFO: renamed from: Q */
    public String f50068Q;

    /* JADX INFO: renamed from: T */
    public int f50069T;

    /* JADX INFO: renamed from: U */
    public float f50070U;

    /* JADX INFO: renamed from: V */
    public int f50071V;

    /* JADX INFO: renamed from: W */
    public Boolean f50072W;

    /* JADX INFO: renamed from: X */
    public long f50073X;

    /* JADX INFO: renamed from: Y */
    public boolean f50074Y;

    /* JADX INFO: renamed from: Z */
    public boolean f50075Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f50076a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f50077b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f50078c0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C14615s1, AbstractC10432l.a> f50079k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10427i0<C14615s1, AbstractC10432l.a> f50080l;

    /* JADX INFO: renamed from: x */
    public String f50081x;

    /* JADX INFO: renamed from: y */
    public String f50082y;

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
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C14615s1, AbstractC10432l.a> interfaceC10427i0 = this.f50080l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f50081x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f50082y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, this.f50065H)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f50066L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, this.f50067M)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f50068Q)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.footnote, null)) {
            throw new IllegalStateException("The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, Integer.valueOf(this.f50069T))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f50070U))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(56, Integer.valueOf(this.f50071V))) {
            throw new IllegalStateException("The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelected, this.f50072W)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(320, Long.valueOf(this.f50073X))) {
            throw new IllegalStateException("The attribute persistentId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hideEndMargin, Boolean.valueOf(this.f50074Y))) {
            throw new IllegalStateException("The attribute hideEndMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, Boolean.valueOf(this.f50075Z))) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f50076a0))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f50077b0))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isGreyedOut, Boolean.valueOf(this.f50078c0))) {
            throw new IllegalStateException("The attribute isGreyedOut was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(240, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute isNowPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C14615s1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C14615s1 c14615s1 = (C14615s1) abstractC10469w;
        String str = this.f50081x;
        if (str == null ? c14615s1.f50081x != null : !str.equals(c14615s1.f50081x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f50081x);
        }
        String str2 = this.f50082y;
        if (str2 == null ? c14615s1.f50082y != null : !str2.equals(c14615s1.f50082y)) {
            viewDataBinding.mo11688j0(26, this.f50082y);
        }
        String str3 = this.f50065H;
        if (str3 == null ? c14615s1.f50065H != null : !str3.equals(c14615s1.f50065H)) {
            viewDataBinding.mo11688j0(68, this.f50065H);
        }
        String str4 = this.f50066L;
        if (str4 == null ? c14615s1.f50066L != null : !str4.equals(c14615s1.f50066L)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f50066L);
        }
        Integer num = this.f50067M;
        if (num == null ? c14615s1.f50067M != null : !num.equals(c14615s1.f50067M)) {
            viewDataBinding.mo11688j0(336, this.f50067M);
        }
        String str5 = this.f50068Q;
        if (str5 == null ? c14615s1.f50068Q != null : !str5.equals(c14615s1.f50068Q)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f50068Q);
        }
        int i10 = this.f50069T;
        if (i10 != c14615s1.f50069T) {
            viewDataBinding.mo11688j0(131, Integer.valueOf(i10));
        }
        if (Float.compare(c14615s1.f50070U, this.f50070U) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f50070U));
        }
        int i11 = this.f50071V;
        if (i11 != c14615s1.f50071V) {
            viewDataBinding.mo11688j0(56, Integer.valueOf(i11));
        }
        Boolean bool = this.f50072W;
        if (bool == null ? c14615s1.f50072W != null : !bool.equals(c14615s1.f50072W)) {
            viewDataBinding.mo11688j0(C13449BR.isSelected, this.f50072W);
        }
        long j10 = this.f50073X;
        if (j10 != c14615s1.f50073X) {
            viewDataBinding.mo11688j0(320, Long.valueOf(j10));
        }
        boolean z10 = this.f50074Y;
        if (z10 != c14615s1.f50074Y) {
            viewDataBinding.mo11688j0(C13449BR.hideEndMargin, Boolean.valueOf(z10));
        }
        boolean z11 = this.f50075Z;
        if (z11 != c14615s1.f50075Z) {
            viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, Boolean.valueOf(z11));
        }
        boolean z12 = this.f50076a0;
        if (z12 != c14615s1.f50076a0) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z12));
        }
        boolean z13 = this.f50077b0;
        if (z13 != c14615s1.f50077b0) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z13));
        }
        boolean z14 = this.f50078c0;
        if (z14 != c14615s1.f50078c0) {
            viewDataBinding.mo11688j0(C13449BR.isGreyedOut, Boolean.valueOf(z14));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C14615s1, AbstractC10432l.a> interfaceC10411b0 = this.f50079k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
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
        String str3;
        String str4;
        Integer num;
        String str5;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof C14615s1) && super.equals(obj)) {
                C14615s1 c14615s1 = (C14615s1) obj;
                if ((this.f50079k == null) == (c14615s1.f50079k == null)) {
                    if ((this.f50080l == null) == (c14615s1.f50080l == null) && ((str = this.f50081x) == null ? c14615s1.f50081x == null : str.equals(c14615s1.f50081x)) && ((str2 = this.f50082y) == null ? c14615s1.f50082y == null : str2.equals(c14615s1.f50082y)) && ((str3 = this.f50065H) == null ? c14615s1.f50065H == null : str3.equals(c14615s1.f50065H)) && ((str4 = this.f50066L) == null ? c14615s1.f50066L == null : str4.equals(c14615s1.f50066L)) && ((num = this.f50067M) == null ? c14615s1.f50067M == null : num.equals(c14615s1.f50067M)) && ((str5 = this.f50068Q) == null ? c14615s1.f50068Q == null : str5.equals(c14615s1.f50068Q)) && this.f50069T == c14615s1.f50069T && Float.compare(c14615s1.f50070U, this.f50070U) == 0 && this.f50071V == c14615s1.f50071V && ((bool = this.f50072W) == null ? c14615s1.f50072W == null : bool.equals(c14615s1.f50072W)) && this.f50073X == c14615s1.f50073X && this.f50074Y == c14615s1.f50074Y && this.f50075Z == c14615s1.f50075Z && this.f50076a0 == c14615s1.f50076a0 && this.f50077b0 == c14615s1.f50077b0 && this.f50078c0 == c14615s1.f50078c0) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f50079k != null ? 1 : 0)) * 961) + (this.f50080l == null ? 0 : 1)) * 961;
        String str = this.f50081x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f50082y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 29791;
        String str3 = this.f50065H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f50066L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f50067M;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        String str5 = this.f50068Q;
        int iHashCode7 = (((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 961) + this.f50069T) * 31;
        float f10 = this.f50070U;
        int iFloatToIntBits = (((iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f50071V) * 31;
        Boolean bool = this.f50072W;
        int iHashCode8 = bool != null ? bool.hashCode() : 0;
        long j10 = this.f50073X;
        return (((((((((((((iFloatToIntBits + iHashCode8) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f50074Y ? 1 : 0)) * 31) + (this.f50075Z ? 1 : 0)) * 31) + (this.f50076a0 ? 1 : 0)) * 31) + (this.f50077b0 ? 1 : 0)) * 31) + (this.f50078c0 ? 1 : 0)) * 31;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_chart_list_a2;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingChartListA2BindingModel_{imageUrl=" + this.f50081x + ", artworkBGColor=" + this.f50082y + ", placeholderId=null, artworkShapeType=null, caption=" + this.f50065H + ", title=" + this.f50066L + ", position=" + this.f50067M + ", subtitle=" + this.f50068Q + ", footnote=null, entityType=" + this.f50069T + ", imageAspectRatio=" + this.f50070U + ", buttonDownloadState=" + this.f50071V + ", isSelected=" + this.f50072W + ", persistentId=" + this.f50073X + ", hideEndMargin=" + this.f50074Y + ", isAddMusicMode=" + this.f50075Z + ", isFavorite=" + this.f50076a0 + ", isExplicit=" + this.f50077b0 + ", isGreyedOut=" + this.f50078c0 + ", isNowPlaying=false}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C14615s1, AbstractC10432l.a> interfaceC10427i0 = this.f50080l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
