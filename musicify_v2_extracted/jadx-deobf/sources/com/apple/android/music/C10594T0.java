package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p973ya.C25366r;

/* JADX INFO: renamed from: com.apple.android.music.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10594T0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Integer f39364H;

    /* JADX INFO: renamed from: L */
    public String f39365L;

    /* JADX INFO: renamed from: M */
    public int f39366M;

    /* JADX INFO: renamed from: Q */
    public float f39367Q;

    /* JADX INFO: renamed from: T */
    public int f39368T;

    /* JADX INFO: renamed from: U */
    public long f39369U;

    /* JADX INFO: renamed from: V */
    public String f39370V;

    /* JADX INFO: renamed from: W */
    public Boolean f39371W;

    /* JADX INFO: renamed from: X */
    public Boolean f39372X;

    /* JADX INFO: renamed from: Y */
    public boolean f39373Y;

    /* JADX INFO: renamed from: Z */
    public boolean f39374Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f39375a0;

    /* JADX INFO: renamed from: k */
    public C25366r f39376k;

    /* JADX INFO: renamed from: l */
    public String f39377l;

    /* JADX INFO: renamed from: x */
    public String f39378x;

    /* JADX INFO: renamed from: y */
    public String f39379y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39377l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f39378x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(68, null)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39379y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, this.f39364H)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39365L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.footnote, null)) {
            throw new IllegalStateException("The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, Integer.valueOf(this.f39366M))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39367Q))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(56, Integer.valueOf(this.f39368T))) {
            throw new IllegalStateException("The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(320, Long.valueOf(this.f39369U))) {
            throw new IllegalStateException("The attribute persistentId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(407, this.f39370V)) {
            throw new IllegalStateException("The attribute songDuration was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, this.f39371W)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelected, this.f39372X)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f39373Y))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f39374Z))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(240, Boolean.valueOf(this.f39375a0))) {
            throw new IllegalStateException("The attribute isNowPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10594T0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10594T0 c10594t0 = (C10594T0) abstractC10469w;
        String str = this.f39377l;
        if (str == null ? c10594t0.f39377l != null : !str.equals(c10594t0.f39377l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39377l);
        }
        String str2 = this.f39378x;
        if (str2 == null ? c10594t0.f39378x != null : !str2.equals(c10594t0.f39378x)) {
            viewDataBinding.mo11688j0(26, this.f39378x);
        }
        String str3 = this.f39379y;
        if (str3 == null ? c10594t0.f39379y != null : !str3.equals(c10594t0.f39379y)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39379y);
        }
        Integer num = this.f39364H;
        if (num == null ? c10594t0.f39364H != null : !num.equals(c10594t0.f39364H)) {
            viewDataBinding.mo11688j0(336, this.f39364H);
        }
        String str4 = this.f39365L;
        if (str4 == null ? c10594t0.f39365L != null : !str4.equals(c10594t0.f39365L)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39365L);
        }
        int i10 = this.f39366M;
        if (i10 != c10594t0.f39366M) {
            viewDataBinding.mo11688j0(131, Integer.valueOf(i10));
        }
        if (Float.compare(c10594t0.f39367Q, this.f39367Q) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39367Q));
        }
        int i11 = this.f39368T;
        if (i11 != c10594t0.f39368T) {
            viewDataBinding.mo11688j0(56, Integer.valueOf(i11));
        }
        long j10 = this.f39369U;
        if (j10 != c10594t0.f39369U) {
            viewDataBinding.mo11688j0(320, Long.valueOf(j10));
        }
        String str5 = this.f39370V;
        if (str5 == null ? c10594t0.f39370V != null : !str5.equals(c10594t0.f39370V)) {
            viewDataBinding.mo11688j0(407, this.f39370V);
        }
        Boolean bool = this.f39371W;
        if (bool == null ? c10594t0.f39371W != null : !bool.equals(c10594t0.f39371W)) {
            viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, this.f39371W);
        }
        Boolean bool2 = this.f39372X;
        if (bool2 == null ? c10594t0.f39372X != null : !bool2.equals(c10594t0.f39372X)) {
            viewDataBinding.mo11688j0(C13449BR.isSelected, this.f39372X);
        }
        boolean z10 = this.f39373Y;
        if (z10 != c10594t0.f39373Y) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f39374Z;
        if (z11 != c10594t0.f39374Z) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        boolean z12 = this.f39375a0;
        if (z12 != c10594t0.f39375a0) {
            viewDataBinding.mo11688j0(240, Boolean.valueOf(z12));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C25366r c25366r = this.f39376k;
        if (c25366r != null) {
            c25366r.onModelBound(this, aVar, i10);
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
        Integer num;
        String str4;
        String str5;
        Boolean bool;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof C10594T0) && super.equals(obj)) {
                C10594T0 c10594t0 = (C10594T0) obj;
                if ((this.f39376k == null) == (c10594t0.f39376k == null) && ((str = this.f39377l) == null ? c10594t0.f39377l == null : str.equals(c10594t0.f39377l)) && ((str2 = this.f39378x) == null ? c10594t0.f39378x == null : str2.equals(c10594t0.f39378x)) && ((str3 = this.f39379y) == null ? c10594t0.f39379y == null : str3.equals(c10594t0.f39379y)) && ((num = this.f39364H) == null ? c10594t0.f39364H == null : num.equals(c10594t0.f39364H)) && ((str4 = this.f39365L) == null ? c10594t0.f39365L == null : str4.equals(c10594t0.f39365L)) && this.f39366M == c10594t0.f39366M && Float.compare(c10594t0.f39367Q, this.f39367Q) == 0 && this.f39368T == c10594t0.f39368T && this.f39369U == c10594t0.f39369U && ((str5 = this.f39370V) == null ? c10594t0.f39370V == null : str5.equals(c10594t0.f39370V)) && ((bool = this.f39371W) == null ? c10594t0.f39371W == null : bool.equals(c10594t0.f39371W)) && ((bool2 = this.f39372X) == null ? c10594t0.f39372X == null : bool2.equals(c10594t0.f39372X)) && this.f39373Y == c10594t0.f39373Y && this.f39374Z == c10594t0.f39374Z && this.f39375a0 == c10594t0.f39375a0) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f39376k != null ? 1 : 0)) * 923521;
        String str = this.f39377l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f39378x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 923521;
        String str3 = this.f39379y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.f39364H;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.f39365L;
        int iHashCode6 = (((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 961) + this.f39366M) * 31;
        float f10 = this.f39367Q;
        int iFloatToIntBits = (((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f39368T) * 31;
        long j10 = this.f39369U;
        int i10 = (iFloatToIntBits + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        String str5 = this.f39370V;
        int iHashCode7 = (i10 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool = this.f39371W;
        int iHashCode8 = (iHashCode7 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f39372X;
        return ((((((iHashCode8 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f39373Y ? 1 : 0)) * 31) + (this.f39374Z ? 1 : 0)) * 31) + (this.f39375a0 ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.room_swiping_chart_list_a2;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "RoomSwipingChartListA2BindingModel_{imageUrl=" + this.f39377l + ", artworkBGColor=" + this.f39378x + ", placeholderId=null, artworkShapeType=null, caption=null, title=" + this.f39379y + ", position=" + this.f39364H + ", subtitle=" + this.f39365L + ", footnote=null, entityType=" + this.f39366M + ", imageAspectRatio=" + this.f39367Q + ", buttonDownloadState=" + this.f39368T + ", persistentId=" + this.f39369U + ", songDuration=" + this.f39370V + ", isAddMusicMode=" + this.f39371W + ", isSelected=" + this.f39372X + ", isExplicit=" + this.f39373Y + ", isFavorite=" + this.f39374Z + ", isNowPlaying=" + this.f39375a0 + "}" + super.toString();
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
