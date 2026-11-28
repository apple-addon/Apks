package p828q7;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import p155H4.C1893a;
import p763m7.C20587f;

/* JADX INFO: renamed from: q7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21861e extends AbstractC21860d implements InterfaceC10396N<AbstractC21860d.a> {

    /* JADX INFO: renamed from: m0 */
    public InterfaceC10411b0<C21861e, AbstractC21860d.a> f71195m0;

    /* JADX INFO: renamed from: n0 */
    public C1893a f71196n0;

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        AbstractC21860d.a aVar = (AbstractC21860d.a) obj;
        super.mo2337A(aVar);
        if (this.f71196n0 != null) {
            AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new AbstractC21860d.a();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        super.mo2348x(i10, (AbstractC21860d.a) abstractC10467u);
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        AbstractC21860d.a aVar = (AbstractC21860d.a) abstractC10467u;
        super.mo2337A(aVar);
        if (this.f71196n0 != null) {
            AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(this, aVar);
        }
    }

    @Override // p828q7.AbstractC21860d
    /* JADX INFO: renamed from: L */
    public final boolean mo28534L() {
        return this.f71155W;
    }

    @Override // p828q7.AbstractC21860d
    /* JADX INFO: renamed from: M */
    public final boolean mo28535M() {
        return this.f71157Y;
    }

    @Override // p828q7.AbstractC21860d
    /* JADX INFO: renamed from: N */
    public final boolean mo28536N() {
        return this.f71164f0;
    }

    @Override // p828q7.AbstractC21860d
    /* JADX INFO: renamed from: O */
    public final boolean mo28537O() {
        return this.f71162d0;
    }

    @Override // p828q7.AbstractC21860d
    /* JADX INFO: renamed from: P */
    public final boolean mo28538P() {
        return this.f71156X;
    }

    @Override // p828q7.AbstractC21860d
    /* JADX INFO: renamed from: Q */
    public final boolean mo28539Q() {
        return this.f71159a0;
    }

    /* JADX INFO: renamed from: R */
    public final C21861e m28550R(int i10) {
        m14991t();
        this.f71160b0 = i10;
        return this;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC21860d.a aVar = (AbstractC21860d.a) obj;
        InterfaceC10411b0<C21861e, AbstractC21860d.a> interfaceC10411b0 = this.f71195m0;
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
        C20587f c20587f;
        if (obj != this) {
            if ((obj instanceof C21861e) && super.equals(obj)) {
                C21861e c21861e = (C21861e) obj;
                if ((this.f71195m0 == null) == (c21861e.f71195m0 == null)) {
                    if ((this.f71196n0 == null) == (c21861e.f71196n0 == null)) {
                        String str4 = c21861e.f71172y;
                        String str5 = this.f71172y;
                        if (str5 == null ? str4 == null : str5.equals(str4)) {
                            if (this.f71148H == c21861e.f71148H && this.f71149L == c21861e.f71149L && ((str = this.f71150M) == null ? c21861e.f71150M == null : str.equals(c21861e.f71150M)) && ((str2 = this.f71151Q) == null ? c21861e.f71151Q == null : str2.equals(c21861e.f71151Q)) && ((str3 = this.f71152T) == null ? c21861e.f71152T == null : str3.equals(c21861e.f71152T)) && this.f71153U == c21861e.f71153U && this.f71154V == c21861e.f71154V && this.f71155W == c21861e.f71155W && this.f71156X == c21861e.f71156X && this.f71157Y == c21861e.f71157Y && ((c20587f = this.f71158Z) == null ? c21861e.f71158Z == null : c20587f.equals(c21861e.f71158Z)) && this.f71159a0 == c21861e.f71159a0 && this.f71160b0 == c21861e.f71160b0 && Float.compare(c21861e.f71161c0, this.f71161c0) == 0 && this.f71162d0 == c21861e.f71162d0 && Float.compare(c21861e.f71163e0, this.f71163e0) == 0 && this.f71164f0 == c21861e.f71164f0 && this.f71165g0 == c21861e.f71165g0) {
                                if ((this.f71166h0 == null) == (c21861e.f71166h0 == null)) {
                                    if ((this.f71167i0 == null) == (c21861e.f71167i0 == null)) {
                                        if ((this.f71168j0 == null) == (c21861e.f71168j0 == null)) {
                                            if ((this.f71169k0 == null) != (c21861e.f71169k0 == null)) {
                                            }
                                        }
                                    }
                                }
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
        int iHashCode = ((((super.hashCode() * 31) + (this.f71195m0 != null ? 1 : 0)) * 31) + (this.f71196n0 != null ? 1 : 0)) * 29791;
        String str = this.f71172y;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f71148H) * 31) + this.f71149L) * 31;
        String str2 = this.f71150M;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f71151Q;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f71152T;
        int iHashCode5 = (((((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f71153U ? 1 : 0)) * 31) + (this.f71154V ? 1 : 0)) * 31) + (this.f71155W ? 1 : 0)) * 31) + (this.f71156X ? 1 : 0)) * 31) + (this.f71157Y ? 1 : 0)) * 31;
        C20587f c20587f = this.f71158Z;
        int iHashCode6 = (((((iHashCode5 + (c20587f != null ? c20587f.hashCode() : 0)) * 31) + (this.f71159a0 ? 1 : 0)) * 31) + this.f71160b0) * 31;
        float f10 = this.f71161c0;
        int iFloatToIntBits = (((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f71162d0 ? 1 : 0)) * 31;
        float f11 = this.f71163e0;
        return ((((((((((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f71164f0 ? 1 : 0)) * 31) + (this.f71165g0 ? 1 : 0)) * 31) + (this.f71166h0 != null ? 1 : 0)) * 31) + (this.f71167i0 != null ? 1 : 0)) * 31) + (this.f71168j0 != null ? 1 : 0)) * 31) + (this.f71169k0 == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.collection_page_list_item_with_artwork;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "CollectionPlaylistItemViewHolder_{entityId=" + this.f71172y + ", chartPosition=" + this.f71148H + ", maxChartPosition=" + this.f71149L + ", itemTitle=" + this.f71150M + ", itemSubTitle=" + this.f71151Q + ", itemDuration=" + this.f71152T + ", shouldShowPlaying=" + this.f71153U + ", isExplicit=" + this.f71154V + ", isAddMusicMode=" + this.f71155W + ", isSelected=" + this.f71156X + ", isAvailable=" + this.f71157Y + ", colorScheme=" + this.f71158Z + ", isViewOffline=" + this.f71159a0 + ", buttonState=" + this.f71160b0 + ", downloadProgress=" + this.f71161c0 + ", isPreviewPlaying=" + this.f71162d0 + ", previewProgress=" + this.f71163e0 + ", isFavorite=" + this.f71164f0 + ", hasCollaborator=" + this.f71165g0 + ", clickListener=" + this.f71166h0 + ", longClickListener=" + this.f71167i0 + ", menuActionButtonClickListener=" + this.f71168j0 + ", reactionsClickListener=" + this.f71169k0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        super.mo2348x(i10, (AbstractC21860d.a) obj);
    }
}
