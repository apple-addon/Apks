package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10577L extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public AbstractC9138H<String[]> f38672H;

    /* JADX INFO: renamed from: L */
    public MutableLiveData f38673L;

    /* JADX INFO: renamed from: M */
    public String f38674M;

    /* JADX INFO: renamed from: Q */
    public Integer f38675Q;

    /* JADX INFO: renamed from: T */
    public String f38676T;

    /* JADX INFO: renamed from: U */
    public String f38677U;

    /* JADX INFO: renamed from: V */
    public String f38678V;

    /* JADX INFO: renamed from: W */
    public String f38679W;

    /* JADX INFO: renamed from: X */
    public Integer f38680X;

    /* JADX INFO: renamed from: Y */
    public Boolean f38681Y;

    /* JADX INFO: renamed from: Z */
    public boolean f38682Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f38683a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f38684b0;

    /* JADX INFO: renamed from: c0 */
    public Integer f38685c0;

    /* JADX INFO: renamed from: d0 */
    public Integer f38686d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f38687e0;

    /* JADX INFO: renamed from: f0 */
    public Integer f38688f0;

    /* JADX INFO: renamed from: g0 */
    public C11148b f38689g0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10577L, AbstractC10432l.a> f38690k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10423g0<C10577L, AbstractC10432l.a> f38691l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10427i0<C10577L, AbstractC10432l.a> f38692x;

    /* JADX INFO: renamed from: y */
    public InterfaceC10425h0<C10577L, AbstractC10432l.a> f38693y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10425h0<C10577L, AbstractC10432l.a> interfaceC10425h0 = this.f38693y;
        if (interfaceC10425h0 != null) {
            interfaceC10425h0.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C10577L, AbstractC10432l.a> interfaceC10427i0 = this.f38692x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38672H)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.statusBarHeight, this.f38673L)) {
            throw new IllegalStateException("The attribute statusBarHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38674M)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38675Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38676T)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38677U)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38678V)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.notes, this.f38679W)) {
            throw new IllegalStateException("The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(32, this.f38680X)) {
            throw new IllegalStateException("The attribute audioTraits was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, this.f38681Y)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelectAllChecked, Boolean.valueOf(this.f38682Z))) {
            throw new IllegalStateException("The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, Boolean.valueOf(this.f38683a0))) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.titleExistsInImage, Boolean.valueOf(this.f38684b0))) {
            throw new IllegalStateException("The attribute titleExistsInImage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(140, null)) {
            throw new IllegalStateException("The attribute extendGradientHeightPercent was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38685c0)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.extendGradientColor, this.f38686d0)) {
            throw new IllegalStateException("The attribute extendGradientColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f38687e0))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f38688f0)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(7, this.f38689g0)) {
            throw new IllegalStateException("The attribute actionButtonState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10577L)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10577L c10577l = (C10577L) abstractC10469w;
        AbstractC9138H<String[]> abstractC9138H = this.f38672H;
        if (abstractC9138H == null ? c10577l.f38672H != null : !abstractC9138H.equals(c10577l.f38672H)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38672H);
        }
        MutableLiveData mutableLiveData = this.f38673L;
        if (mutableLiveData == null ? c10577l.f38673L != null : !mutableLiveData.equals(c10577l.f38673L)) {
            viewDataBinding.mo11688j0(C13449BR.statusBarHeight, this.f38673L);
        }
        String str = this.f38674M;
        if (str == null ? c10577l.f38674M != null : !str.equals(c10577l.f38674M)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38674M);
        }
        Integer num = this.f38675Q;
        if (num == null ? c10577l.f38675Q != null : !num.equals(c10577l.f38675Q)) {
            viewDataBinding.mo11688j0(131, this.f38675Q);
        }
        String str2 = this.f38676T;
        if (str2 == null ? c10577l.f38676T != null : !str2.equals(c10577l.f38676T)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38676T);
        }
        String str3 = this.f38677U;
        if (str3 == null ? c10577l.f38677U != null : !str3.equals(c10577l.f38677U)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38677U);
        }
        String str4 = this.f38678V;
        if (str4 == null ? c10577l.f38678V != null : !str4.equals(c10577l.f38678V)) {
            viewDataBinding.mo11688j0(108, this.f38678V);
        }
        String str5 = this.f38679W;
        if (str5 == null ? c10577l.f38679W != null : !str5.equals(c10577l.f38679W)) {
            viewDataBinding.mo11688j0(C13449BR.notes, this.f38679W);
        }
        Integer num2 = this.f38680X;
        if (num2 == null ? c10577l.f38680X != null : !num2.equals(c10577l.f38680X)) {
            viewDataBinding.mo11688j0(32, this.f38680X);
        }
        Boolean bool = this.f38681Y;
        if (bool == null ? c10577l.f38681Y != null : !bool.equals(c10577l.f38681Y)) {
            viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, this.f38681Y);
        }
        boolean z10 = this.f38682Z;
        if (z10 != c10577l.f38682Z) {
            viewDataBinding.mo11688j0(C13449BR.isSelectAllChecked, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38683a0;
        if (z11 != c10577l.f38683a0) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38684b0;
        if (z12 != c10577l.f38684b0) {
            viewDataBinding.mo11688j0(C13449BR.titleExistsInImage, Boolean.valueOf(z12));
        }
        Integer num3 = this.f38685c0;
        if (num3 == null ? c10577l.f38685c0 != null : !num3.equals(c10577l.f38685c0)) {
            viewDataBinding.mo11688j0(26, this.f38685c0);
        }
        Integer num4 = this.f38686d0;
        if (num4 == null ? c10577l.f38686d0 != null : !num4.equals(c10577l.f38686d0)) {
            viewDataBinding.mo11688j0(C13449BR.extendGradientColor, this.f38686d0);
        }
        boolean z13 = this.f38687e0;
        if (z13 != c10577l.f38687e0) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z13));
        }
        Integer num5 = this.f38688f0;
        if (num5 == null ? c10577l.f38688f0 != null : !num5.equals(c10577l.f38688f0)) {
            viewDataBinding.mo11688j0(323, this.f38688f0);
        }
        C11148b c11148b = this.f38689g0;
        C11148b c11148b2 = c10577l.f38689g0;
        if (c11148b != null) {
            if (c11148b.equals(c11148b2)) {
                return;
            }
        } else if (c11148b2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(7, this.f38689g0);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        InterfaceC10423g0<C10577L, AbstractC10432l.a> interfaceC10423g0 = this.f38691l;
        if (interfaceC10423g0 != null) {
            interfaceC10423g0.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10577L, AbstractC10432l.a> interfaceC10411b0 = this.f38690k;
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
        AbstractC9138H<String[]> abstractC9138H;
        MutableLiveData mutableLiveData;
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num2;
        Boolean bool;
        Integer num3;
        Integer num4;
        Integer num5;
        C11148b c11148b;
        if (obj != this) {
            if ((obj instanceof C10577L) && super.equals(obj)) {
                C10577L c10577l = (C10577L) obj;
                if ((this.f38690k == null) == (c10577l.f38690k == null)) {
                    if ((this.f38691l == null) == (c10577l.f38691l == null)) {
                        if ((this.f38692x == null) == (c10577l.f38692x == null)) {
                            if ((this.f38693y == null) == (c10577l.f38693y == null) && ((abstractC9138H = this.f38672H) == null ? c10577l.f38672H == null : abstractC9138H.equals(c10577l.f38672H)) && ((mutableLiveData = this.f38673L) == null ? c10577l.f38673L == null : mutableLiveData.equals(c10577l.f38673L)) && ((str = this.f38674M) == null ? c10577l.f38674M == null : str.equals(c10577l.f38674M)) && ((num = this.f38675Q) == null ? c10577l.f38675Q == null : num.equals(c10577l.f38675Q)) && ((str2 = this.f38676T) == null ? c10577l.f38676T == null : str2.equals(c10577l.f38676T)) && ((str3 = this.f38677U) == null ? c10577l.f38677U == null : str3.equals(c10577l.f38677U)) && ((str4 = this.f38678V) == null ? c10577l.f38678V == null : str4.equals(c10577l.f38678V)) && ((str5 = this.f38679W) == null ? c10577l.f38679W == null : str5.equals(c10577l.f38679W)) && ((num2 = this.f38680X) == null ? c10577l.f38680X == null : num2.equals(c10577l.f38680X)) && ((bool = this.f38681Y) == null ? c10577l.f38681Y == null : bool.equals(c10577l.f38681Y)) && this.f38682Z == c10577l.f38682Z && this.f38683a0 == c10577l.f38683a0 && this.f38684b0 == c10577l.f38684b0 && ((num3 = this.f38685c0) == null ? c10577l.f38685c0 == null : num3.equals(c10577l.f38685c0)) && ((num4 = this.f38686d0) == null ? c10577l.f38686d0 == null : num4.equals(c10577l.f38686d0)) && this.f38687e0 == c10577l.f38687e0 && ((num5 = this.f38688f0) == null ? c10577l.f38688f0 == null : num5.equals(c10577l.f38688f0)) && ((c11148b = this.f38689g0) == null ? c10577l.f38689g0 == null : c11148b.equals(c10577l.f38689g0))) {
                            }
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
        int iHashCode = ((((((((super.hashCode() * 31) + (this.f38690k != null ? 1 : 0)) * 31) + (this.f38691l != null ? 1 : 0)) * 31) + (this.f38692x != null ? 1 : 0)) * 31) + (this.f38693y == null ? 0 : 1)) * 31;
        AbstractC9138H<String[]> abstractC9138H = this.f38672H;
        int iHashCode2 = (iHashCode + (abstractC9138H != null ? abstractC9138H.hashCode() : 0)) * 31;
        MutableLiveData mutableLiveData = this.f38673L;
        int iHashCode3 = (iHashCode2 + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f38674M;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f38675Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f38676T;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38677U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38678V;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38679W;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Integer num2 = this.f38680X;
        int iHashCode10 = (iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Boolean bool = this.f38681Y;
        int iHashCode11 = (((((((iHashCode10 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f38682Z ? 1 : 0)) * 31) + (this.f38683a0 ? 1 : 0)) * 31) + (this.f38684b0 ? 1 : 0)) * 961;
        Integer num3 = this.f38685c0;
        int iHashCode12 = (iHashCode11 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.f38686d0;
        int iHashCode13 = (((iHashCode12 + (num4 != null ? num4.hashCode() : 0)) * 31) + (this.f38687e0 ? 1 : 0)) * 31;
        Integer num5 = this.f38688f0;
        int iHashCode14 = (iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 31;
        C11148b c11148b = this.f38689g0;
        return iHashCode14 + (c11148b != null ? c11148b.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.epoxy_layout_collection_page_uber_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "CollectionPageUberHeaderBindingModel_{imageUrls=" + this.f38672H + ", statusBarHeight=" + this.f38673L + ", videoAssetUrl=" + this.f38674M + ", entityType=" + this.f38675Q + ", title=" + this.f38676T + ", subtitle=" + this.f38677U + ", description=" + this.f38678V + ", notes=" + this.f38679W + ", audioTraits=" + this.f38680X + ", isAddMusicMode=" + this.f38681Y + ", isSelectAllChecked=" + this.f38682Z + ", isDarkArtwork=" + this.f38683a0 + ", titleExistsInImage=" + this.f38684b0 + ", extendGradientHeightPercent=null, artworkBGColor=" + this.f38685c0 + ", extendGradientColor=" + this.f38686d0 + ", isFavorite=" + this.f38687e0 + ", placeholderId=" + this.f38688f0 + ", actionButtonState=" + this.f38689g0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10425h0<C10577L, AbstractC10432l.a> interfaceC10425h0 = this.f38693y;
        if (interfaceC10425h0 != null) {
            interfaceC10425h0.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C10577L, AbstractC10432l.a> interfaceC10427i0 = this.f38692x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
