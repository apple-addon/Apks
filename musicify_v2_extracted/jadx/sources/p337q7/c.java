package p337q7;

import G4.A;
import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.r;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.actionsheet.a0;
import p258m7.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends b implements N<a> {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public a0 f69439l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public A f69440m0;

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new a();
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // p337q7.b
    public final boolean L() {
        return this.f69419U;
    }

    @Override // p337q7.b
    public final boolean M() {
        return this.f69421W;
    }

    @Override // p337q7.b
    public final boolean N() {
        return this.f69429e0;
    }

    @Override // p337q7.b
    public final boolean O() {
        return this.f69423Y;
    }

    @Override // p337q7.b
    public final boolean P() {
        return this.f69426b0;
    }

    @Override // p337q7.b
    public final boolean Q() {
        return this.f69420V;
    }

    @Override // p337q7.b
    public final boolean R() {
        return this.f69428d0;
    }

    @Override // p337q7.b, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void A(a aVar) {
        super.A(aVar);
        if (this.f69440m0 != null) {
            AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$85(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        a aVar = (a) obj;
        a0 a0Var = this.f69439l0;
        if (a0Var != null) {
            a0Var.onModelBound(this, aVar, i10);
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
        String str4;
        String str5;
        f fVar;
        if (obj != this) {
            if ((obj instanceof c) && super.equals(obj)) {
                c cVar = (c) obj;
                if ((this.f69439l0 == null) == (cVar.f69439l0 == null)) {
                    if ((this.f69440m0 == null) == (cVar.f69440m0 == null) && ((str = this.l) == null ? cVar.l == null : str.equals(cVar.l)) && ((str2 = this.f69437x) == null ? cVar.f69437x == null : str2.equals(cVar.f69437x)) && this.f69438y == cVar.f69438y && this.f69414H == cVar.f69414H && ((str3 = this.f69415L) == null ? cVar.f69415L == null : str3.equals(cVar.f69415L)) && ((str4 = this.f69416M) == null ? cVar.f69416M == null : str4.equals(cVar.f69416M)) && ((str5 = this.f69417Q) == null ? cVar.f69417Q == null : str5.equals(cVar.f69417Q)) && this.f69418T == cVar.f69418T && this.f69419U == cVar.f69419U && this.f69420V == cVar.f69420V && this.f69421W == cVar.f69421W && this.f69422X == cVar.f69422X && this.f69423Y == cVar.f69423Y && this.f69424Z == cVar.f69424Z && Float.compare(cVar.f69425a0, this.f69425a0) == 0 && this.f69426b0 == cVar.f69426b0 && Float.compare(cVar.f69427c0, this.f69427c0) == 0 && this.f69428d0 == cVar.f69428d0 && this.f69429e0 == cVar.f69429e0 && ((fVar = this.f69430f0) == null ? cVar.f69430f0 == null : fVar.equals(cVar.f69430f0))) {
                        if ((this.f69431g0 == null) == (cVar.f69431g0 == null)) {
                            if ((this.f69432h0 == null) != (cVar.f69432h0 == null)) {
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
        int iHashCode = ((((super.hashCode() * 31) + (this.f69439l0 != null ? 1 : 0)) * 31) + (this.f69440m0 != null ? 1 : 0)) * 29791;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f69437x;
        int iHashCode3 = (((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f69438y ? 1 : 0)) * 31) + (this.f69414H ? 1 : 0)) * 31;
        String str3 = this.f69415L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f69416M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f69417Q;
        int iHashCode6 = (((((((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.f69418T ? 1 : 0)) * 31) + (this.f69419U ? 1 : 0)) * 31) + (this.f69420V ? 1 : 0)) * 31) + (this.f69421W ? 1 : 0)) * 31) + (this.f69422X ? 1 : 0)) * 31) + (this.f69423Y ? 1 : 0)) * 31) + this.f69424Z) * 31;
        float f10 = this.f69425a0;
        int iFloatToIntBits = (((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f69426b0 ? 1 : 0)) * 31;
        float f11 = this.f69427c0;
        int iFloatToIntBits2 = (((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f69428d0 ? 1 : 0)) * 31) + (this.f69429e0 ? 1 : 0)) * 31;
        f fVar = this.f69430f0;
        return ((((iFloatToIntBits2 + (fVar != null ? fVar.hashCode() : 0)) * 31) + (this.f69431g0 != null ? 1 : 0)) * 31) + (this.f69432h0 == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.collection_page_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "CollectionAlbumItemViewHolder_{itemTitle=" + this.l + ", itemSubtitle=" + this.f69437x + ", hasPopularityIndicator=" + this.f69438y + ", shouldShowPlaying=" + this.f69414H + ", itemIndex=" + this.f69415L + ", itemDuration=" + this.f69416M + ", highlightedTrackId=" + this.f69417Q + ", isExplicit=" + this.f69418T + ", isAddMusicMode=" + this.f69419U + ", isSelected=" + this.f69420V + ", isAvailable=" + this.f69421W + ", hasCoAuthor=" + this.f69422X + ", isMusicVideo=" + this.f69423Y + ", buttonState=" + this.f69424Z + ", downloadProgress=" + this.f69425a0 + ", isPreviewPlaying=" + this.f69426b0 + ", previewProgress=" + this.f69427c0 + ", isViewOffline=" + this.f69428d0 + ", isFavorite=" + this.f69429e0 + ", colorScheme=" + this.f69430f0 + ", clickListener=" + this.f69431g0 + ", longClickListener=" + this.f69432h0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
