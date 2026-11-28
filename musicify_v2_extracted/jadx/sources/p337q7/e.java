package p337q7;

import H4.a;
import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.r;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import p258m7.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends d implements N<d.a> {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public b0<e, d.a> f69487m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public a f69488n0;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        d.a aVar = (d.a) obj;
        super.A(aVar);
        if (this.f69488n0 != null) {
            AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new d.a();
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        super.x(i10, (d.a) abstractC3243u);
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        d.a aVar = (d.a) abstractC3243u;
        super.A(aVar);
        if (this.f69488n0 != null) {
            AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(this, aVar);
        }
    }

    @Override // p337q7.d
    public final boolean L() {
        return this.f69448W;
    }

    @Override // p337q7.d
    public final boolean M() {
        return this.f69450Y;
    }

    @Override // p337q7.d
    public final boolean N() {
        return this.f69457f0;
    }

    @Override // p337q7.d
    public final boolean O() {
        return this.f69455d0;
    }

    @Override // p337q7.d
    public final boolean P() {
        return this.f69449X;
    }

    @Override // p337q7.d
    public final boolean Q() {
        return this.f69452a0;
    }

    public final e R(int i10) {
        t();
        this.f69453b0 = i10;
        return this;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        d.a aVar = (d.a) obj;
        b0<e, d.a> b0Var = this.f69487m0;
        if (b0Var != null) {
            b0Var.onModelBound(this, aVar, i10);
        }
        B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int i10, Object obj) {
        B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void d(r rVar) {
        rVar.addInternal(this);
        e(rVar);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        f fVar;
        if (obj != this) {
            if ((obj instanceof e) && super.equals(obj)) {
                e eVar = (e) obj;
                if ((this.f69487m0 == null) == (eVar.f69487m0 == null)) {
                    if ((this.f69488n0 == null) == (eVar.f69488n0 == null)) {
                        String str4 = eVar.f69465y;
                        String str5 = this.f69465y;
                        if (str5 == null ? str4 == null : str5.equals(str4)) {
                            if (this.f69441H == eVar.f69441H && this.f69442L == eVar.f69442L && ((str = this.f69443M) == null ? eVar.f69443M == null : str.equals(eVar.f69443M)) && ((str2 = this.f69444Q) == null ? eVar.f69444Q == null : str2.equals(eVar.f69444Q)) && ((str3 = this.f69445T) == null ? eVar.f69445T == null : str3.equals(eVar.f69445T)) && this.f69446U == eVar.f69446U && this.f69447V == eVar.f69447V && this.f69448W == eVar.f69448W && this.f69449X == eVar.f69449X && this.f69450Y == eVar.f69450Y && ((fVar = this.f69451Z) == null ? eVar.f69451Z == null : fVar.equals(eVar.f69451Z)) && this.f69452a0 == eVar.f69452a0 && this.f69453b0 == eVar.f69453b0 && Float.compare(eVar.f69454c0, this.f69454c0) == 0 && this.f69455d0 == eVar.f69455d0 && Float.compare(eVar.f69456e0, this.f69456e0) == 0 && this.f69457f0 == eVar.f69457f0 && this.f69458g0 == eVar.f69458g0) {
                                if ((this.f69459h0 == null) == (eVar.f69459h0 == null)) {
                                    if ((this.f69460i0 == null) == (eVar.f69460i0 == null)) {
                                        if ((this.f69461j0 == null) == (eVar.f69461j0 == null)) {
                                            if ((this.f69462k0 == null) != (eVar.f69462k0 == null)) {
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

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f69487m0 != null ? 1 : 0)) * 31) + (this.f69488n0 != null ? 1 : 0)) * 29791;
        String str = this.f69465y;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f69441H) * 31) + this.f69442L) * 31;
        String str2 = this.f69443M;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f69444Q;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f69445T;
        int iHashCode5 = (((((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f69446U ? 1 : 0)) * 31) + (this.f69447V ? 1 : 0)) * 31) + (this.f69448W ? 1 : 0)) * 31) + (this.f69449X ? 1 : 0)) * 31) + (this.f69450Y ? 1 : 0)) * 31;
        f fVar = this.f69451Z;
        int iHashCode6 = (((((iHashCode5 + (fVar != null ? fVar.hashCode() : 0)) * 31) + (this.f69452a0 ? 1 : 0)) * 31) + this.f69453b0) * 31;
        float f10 = this.f69454c0;
        int iFloatToIntBits = (((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f69455d0 ? 1 : 0)) * 31;
        float f11 = this.f69456e0;
        return ((((((((((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f69457f0 ? 1 : 0)) * 31) + (this.f69458g0 ? 1 : 0)) * 31) + (this.f69459h0 != null ? 1 : 0)) * 31) + (this.f69460i0 != null ? 1 : 0)) * 31) + (this.f69461j0 != null ? 1 : 0)) * 31) + (this.f69462k0 == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.collection_page_list_item_with_artwork;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "CollectionPlaylistItemViewHolder_{entityId=" + this.f69465y + ", chartPosition=" + this.f69441H + ", maxChartPosition=" + this.f69442L + ", itemTitle=" + this.f69443M + ", itemSubTitle=" + this.f69444Q + ", itemDuration=" + this.f69445T + ", shouldShowPlaying=" + this.f69446U + ", isExplicit=" + this.f69447V + ", isAddMusicMode=" + this.f69448W + ", isSelected=" + this.f69449X + ", isAvailable=" + this.f69450Y + ", colorScheme=" + this.f69451Z + ", isViewOffline=" + this.f69452a0 + ", buttonState=" + this.f69453b0 + ", downloadProgress=" + this.f69454c0 + ", isPreviewPlaying=" + this.f69455d0 + ", previewProgress=" + this.f69456e0 + ", isFavorite=" + this.f69457f0 + ", hasCollaborator=" + this.f69458g0 + ", clickListener=" + this.f69459h0 + ", longClickListener=" + this.f69460i0 + ", menuActionButtonClickListener=" + this.f69461j0 + ", reactionsClickListener=" + this.f69462k0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        super.x(i10, (d.a) obj);
    }
}
