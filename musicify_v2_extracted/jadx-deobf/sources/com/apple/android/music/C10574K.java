package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10574K extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Integer f38643H;

    /* JADX INFO: renamed from: L */
    public String f38644L;

    /* JADX INFO: renamed from: M */
    public Integer f38645M;

    /* JADX INFO: renamed from: Q */
    public String f38646Q;

    /* JADX INFO: renamed from: T */
    public String f38647T;

    /* JADX INFO: renamed from: U */
    public String f38648U;

    /* JADX INFO: renamed from: V */
    public String f38649V;

    /* JADX INFO: renamed from: W */
    public Boolean f38650W;

    /* JADX INFO: renamed from: X */
    public boolean f38651X;

    /* JADX INFO: renamed from: Y */
    public Integer f38652Y;

    /* JADX INFO: renamed from: Z */
    public List<C8544u<String, String, String>> f38653Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f38654a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f38655b0;

    /* JADX INFO: renamed from: c0 */
    public C11148b f38656c0;

    /* JADX INFO: renamed from: d0 */
    public Integer f38657d0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10574K, AbstractC10432l.a> f38658k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10423g0<C10574K, AbstractC10432l.a> f38659l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10425h0<C10574K, AbstractC10432l.a> f38660x;

    /* JADX INFO: renamed from: y */
    public AbstractC9138H<String[]> f38661y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10425h0<C10574K, AbstractC10432l.a> interfaceC10425h0 = this.f38660x;
        if (interfaceC10425h0 != null) {
            interfaceC10425h0.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38661y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38643H)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38644L)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f38645M)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38646Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38647T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38648U)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.notes, this.f38649V)) {
            throw new IllegalStateException("The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, this.f38650W)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelectAllChecked, Boolean.valueOf(this.f38651X))) {
            throw new IllegalStateException("The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(32, this.f38652Y)) {
            throw new IllegalStateException("The attribute audioTraits was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(339, this.f38653Z)) {
            throw new IllegalStateException("The attribute profileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f38654a0))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, Boolean.valueOf(this.f38655b0))) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(7, this.f38656c0)) {
            throw new IllegalStateException("The attribute actionButtonState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(94, this.f38657d0)) {
            throw new IllegalStateException("The attribute contrastGradientColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10574K)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10574K c10574k = (C10574K) abstractC10469w;
        AbstractC9138H<String[]> abstractC9138H = this.f38661y;
        if (abstractC9138H == null ? c10574k.f38661y != null : !abstractC9138H.equals(c10574k.f38661y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38661y);
        }
        Integer num = this.f38643H;
        if (num == null ? c10574k.f38643H != null : !num.equals(c10574k.f38643H)) {
            viewDataBinding.mo11688j0(26, this.f38643H);
        }
        String str = this.f38644L;
        if (str == null ? c10574k.f38644L != null : !str.equals(c10574k.f38644L)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f38644L);
        }
        Integer num2 = this.f38645M;
        if (num2 == null ? c10574k.f38645M != null : !num2.equals(c10574k.f38645M)) {
            viewDataBinding.mo11688j0(323, this.f38645M);
        }
        String str2 = this.f38646Q;
        if (str2 == null ? c10574k.f38646Q != null : !str2.equals(c10574k.f38646Q)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38646Q);
        }
        String str3 = this.f38647T;
        if (str3 == null ? c10574k.f38647T != null : !str3.equals(c10574k.f38647T)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38647T);
        }
        String str4 = this.f38648U;
        if (str4 == null ? c10574k.f38648U != null : !str4.equals(c10574k.f38648U)) {
            viewDataBinding.mo11688j0(108, this.f38648U);
        }
        String str5 = this.f38649V;
        if (str5 == null ? c10574k.f38649V != null : !str5.equals(c10574k.f38649V)) {
            viewDataBinding.mo11688j0(C13449BR.notes, this.f38649V);
        }
        Boolean bool = this.f38650W;
        if (bool == null ? c10574k.f38650W != null : !bool.equals(c10574k.f38650W)) {
            viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, this.f38650W);
        }
        boolean z10 = this.f38651X;
        if (z10 != c10574k.f38651X) {
            viewDataBinding.mo11688j0(C13449BR.isSelectAllChecked, Boolean.valueOf(z10));
        }
        Integer num3 = this.f38652Y;
        if (num3 == null ? c10574k.f38652Y != null : !num3.equals(c10574k.f38652Y)) {
            viewDataBinding.mo11688j0(32, this.f38652Y);
        }
        List<C8544u<String, String, String>> list = this.f38653Z;
        if (list == null ? c10574k.f38653Z != null : !list.equals(c10574k.f38653Z)) {
            viewDataBinding.mo11688j0(339, this.f38653Z);
        }
        boolean z11 = this.f38654a0;
        if (z11 != c10574k.f38654a0) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38655b0;
        if (z12 != c10574k.f38655b0) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, Boolean.valueOf(z12));
        }
        C11148b c11148b = this.f38656c0;
        if (c11148b == null ? c10574k.f38656c0 != null : !c11148b.equals(c10574k.f38656c0)) {
            viewDataBinding.mo11688j0(7, this.f38656c0);
        }
        Integer num4 = this.f38657d0;
        Integer num5 = c10574k.f38657d0;
        if (num4 != null) {
            if (num4.equals(num5)) {
                return;
            }
        } else if (num5 == null) {
            return;
        }
        viewDataBinding.mo11688j0(94, this.f38657d0);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        InterfaceC10423g0<C10574K, AbstractC10432l.a> interfaceC10423g0 = this.f38659l;
        if (interfaceC10423g0 != null) {
            interfaceC10423g0.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10574K, AbstractC10432l.a> interfaceC10411b0 = this.f38658k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10574K) || !super.equals(obj)) {
            return false;
        }
        C10574K c10574k = (C10574K) obj;
        if ((this.f38658k == null) != (c10574k.f38658k == null)) {
            return false;
        }
        if ((this.f38659l == null) != (c10574k.f38659l == null)) {
            return false;
        }
        if ((this.f38660x == null) != (c10574k.f38660x == null)) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H = this.f38661y;
        if (abstractC9138H == null ? c10574k.f38661y != null : !abstractC9138H.equals(c10574k.f38661y)) {
            return false;
        }
        Integer num = this.f38643H;
        if (num == null ? c10574k.f38643H != null : !num.equals(c10574k.f38643H)) {
            return false;
        }
        String str = this.f38644L;
        if (str == null ? c10574k.f38644L != null : !str.equals(c10574k.f38644L)) {
            return false;
        }
        Integer num2 = this.f38645M;
        if (num2 == null ? c10574k.f38645M != null : !num2.equals(c10574k.f38645M)) {
            return false;
        }
        String str2 = this.f38646Q;
        if (str2 == null ? c10574k.f38646Q != null : !str2.equals(c10574k.f38646Q)) {
            return false;
        }
        String str3 = this.f38647T;
        if (str3 == null ? c10574k.f38647T != null : !str3.equals(c10574k.f38647T)) {
            return false;
        }
        String str4 = this.f38648U;
        if (str4 == null ? c10574k.f38648U != null : !str4.equals(c10574k.f38648U)) {
            return false;
        }
        String str5 = this.f38649V;
        if (str5 == null ? c10574k.f38649V != null : !str5.equals(c10574k.f38649V)) {
            return false;
        }
        Boolean bool = this.f38650W;
        if (bool == null ? c10574k.f38650W != null : !bool.equals(c10574k.f38650W)) {
            return false;
        }
        if (this.f38651X != c10574k.f38651X) {
            return false;
        }
        Integer num3 = this.f38652Y;
        if (num3 == null ? c10574k.f38652Y != null : !num3.equals(c10574k.f38652Y)) {
            return false;
        }
        List<C8544u<String, String, String>> list = this.f38653Z;
        if (list == null ? c10574k.f38653Z != null : !list.equals(c10574k.f38653Z)) {
            return false;
        }
        if (this.f38654a0 != c10574k.f38654a0 || this.f38655b0 != c10574k.f38655b0) {
            return false;
        }
        C11148b c11148b = this.f38656c0;
        if (c11148b == null ? c10574k.f38656c0 != null : !c11148b.equals(c10574k.f38656c0)) {
            return false;
        }
        Integer num4 = this.f38657d0;
        return num4 == null ? c10574k.f38657d0 == null : num4.equals(c10574k.f38657d0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38658k != null ? 1 : 0)) * 31) + (this.f38659l != null ? 1 : 0)) * 961) + (this.f38660x == null ? 0 : 1)) * 31;
        AbstractC9138H<String[]> abstractC9138H = this.f38661y;
        int iHashCode2 = (iHashCode + (abstractC9138H != null ? abstractC9138H.hashCode() : 0)) * 31;
        Integer num = this.f38643H;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f38644L;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.f38645M;
        int iHashCode5 = (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str2 = this.f38646Q;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38647T;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38648U;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38649V;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool = this.f38650W;
        int iHashCode10 = (((iHashCode9 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f38651X ? 1 : 0)) * 31;
        Integer num3 = this.f38652Y;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f38653Z;
        int iHashCode12 = (((((iHashCode11 + (list != null ? list.hashCode() : 0)) * 31) + (this.f38654a0 ? 1 : 0)) * 31) + (this.f38655b0 ? 1 : 0)) * 31;
        C11148b c11148b = this.f38656c0;
        int iHashCode13 = (iHashCode12 + (c11148b != null ? c11148b.hashCode() : 0)) * 31;
        Integer num4 = this.f38657d0;
        return iHashCode13 + (num4 != null ? num4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.epoxy_layout_collection_page_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "CollectionPageHeaderBindingModel_{imageUrls=" + this.f38661y + ", artworkBGColor=" + this.f38643H + ", videoAssetUrl=" + this.f38644L + ", placeholderId=" + this.f38645M + ", title=" + this.f38646Q + ", subtitle=" + this.f38647T + ", description=" + this.f38648U + ", notes=" + this.f38649V + ", isAddMusicMode=" + this.f38650W + ", isSelectAllChecked=" + this.f38651X + ", audioTraits=" + this.f38652Y + ", profileAttributesList=" + this.f38653Z + ", isFavorite=" + this.f38654a0 + ", isDarkArtwork=" + this.f38655b0 + ", actionButtonState=" + this.f38656c0 + ", contrastGradientColor=" + this.f38657d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10425h0<C10574K, AbstractC10432l.a> interfaceC10425h0 = this.f38660x;
        if (interfaceC10425h0 != null) {
            interfaceC10425h0.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
