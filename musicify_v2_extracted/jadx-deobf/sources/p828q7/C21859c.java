package p828q7;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.actionsheet.C11656a0;
import p134G4.C1505A;
import p763m7.C20587f;

/* JADX INFO: renamed from: q7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21859c extends AbstractC21858b implements InterfaceC10396N<C21857a> {

    /* JADX INFO: renamed from: l0 */
    public C11656a0 f71146l0;

    /* JADX INFO: renamed from: m0 */
    public C1505A f71147m0;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new C21857a();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: L */
    public final boolean mo28524L() {
        return this.f71125U;
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: M */
    public final boolean mo28525M() {
        return this.f71127W;
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: N */
    public final boolean mo28526N() {
        return this.f71135e0;
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: O */
    public final boolean mo28527O() {
        return this.f71129Y;
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: P */
    public final boolean mo28528P() {
        return this.f71132b0;
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: Q */
    public final boolean mo28529Q() {
        return this.f71126V;
    }

    @Override // p828q7.AbstractC21858b
    /* JADX INFO: renamed from: R */
    public final boolean mo28530R() {
        return this.f71134d0;
    }

    @Override // p828q7.AbstractC21858b, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void mo2337A(C21857a c21857a) {
        super.mo2337A(c21857a);
        if (this.f71147m0 != null) {
            AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$85(this, c21857a);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        C21857a c21857a = (C21857a) obj;
        C11656a0 c11656a0 = this.f71146l0;
        if (c11656a0 != null) {
            c11656a0.onModelBound(this, c21857a, i10);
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
        String str5;
        C20587f c20587f;
        if (obj != this) {
            if ((obj instanceof C21859c) && super.equals(obj)) {
                C21859c c21859c = (C21859c) obj;
                if ((this.f71146l0 == null) == (c21859c.f71146l0 == null)) {
                    if ((this.f71147m0 == null) == (c21859c.f71147m0 == null) && ((str = this.f71143l) == null ? c21859c.f71143l == null : str.equals(c21859c.f71143l)) && ((str2 = this.f71144x) == null ? c21859c.f71144x == null : str2.equals(c21859c.f71144x)) && this.f71145y == c21859c.f71145y && this.f71120H == c21859c.f71120H && ((str3 = this.f71121L) == null ? c21859c.f71121L == null : str3.equals(c21859c.f71121L)) && ((str4 = this.f71122M) == null ? c21859c.f71122M == null : str4.equals(c21859c.f71122M)) && ((str5 = this.f71123Q) == null ? c21859c.f71123Q == null : str5.equals(c21859c.f71123Q)) && this.f71124T == c21859c.f71124T && this.f71125U == c21859c.f71125U && this.f71126V == c21859c.f71126V && this.f71127W == c21859c.f71127W && this.f71128X == c21859c.f71128X && this.f71129Y == c21859c.f71129Y && this.f71130Z == c21859c.f71130Z && Float.compare(c21859c.f71131a0, this.f71131a0) == 0 && this.f71132b0 == c21859c.f71132b0 && Float.compare(c21859c.f71133c0, this.f71133c0) == 0 && this.f71134d0 == c21859c.f71134d0 && this.f71135e0 == c21859c.f71135e0 && ((c20587f = this.f71136f0) == null ? c21859c.f71136f0 == null : c20587f.equals(c21859c.f71136f0))) {
                        if ((this.f71137g0 == null) == (c21859c.f71137g0 == null)) {
                            if ((this.f71138h0 == null) != (c21859c.f71138h0 == null)) {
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
        int iHashCode = ((((super.hashCode() * 31) + (this.f71146l0 != null ? 1 : 0)) * 31) + (this.f71147m0 != null ? 1 : 0)) * 29791;
        String str = this.f71143l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f71144x;
        int iHashCode3 = (((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f71145y ? 1 : 0)) * 31) + (this.f71120H ? 1 : 0)) * 31;
        String str3 = this.f71121L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f71122M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f71123Q;
        int iHashCode6 = (((((((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.f71124T ? 1 : 0)) * 31) + (this.f71125U ? 1 : 0)) * 31) + (this.f71126V ? 1 : 0)) * 31) + (this.f71127W ? 1 : 0)) * 31) + (this.f71128X ? 1 : 0)) * 31) + (this.f71129Y ? 1 : 0)) * 31) + this.f71130Z) * 31;
        float f10 = this.f71131a0;
        int iFloatToIntBits = (((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f71132b0 ? 1 : 0)) * 31;
        float f11 = this.f71133c0;
        int iFloatToIntBits2 = (((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f71134d0 ? 1 : 0)) * 31) + (this.f71135e0 ? 1 : 0)) * 31;
        C20587f c20587f = this.f71136f0;
        return ((((iFloatToIntBits2 + (c20587f != null ? c20587f.hashCode() : 0)) * 31) + (this.f71137g0 != null ? 1 : 0)) * 31) + (this.f71138h0 == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.collection_page_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "CollectionAlbumItemViewHolder_{itemTitle=" + this.f71143l + ", itemSubtitle=" + this.f71144x + ", hasPopularityIndicator=" + this.f71145y + ", shouldShowPlaying=" + this.f71120H + ", itemIndex=" + this.f71121L + ", itemDuration=" + this.f71122M + ", highlightedTrackId=" + this.f71123Q + ", isExplicit=" + this.f71124T + ", isAddMusicMode=" + this.f71125U + ", isSelected=" + this.f71126V + ", isAvailable=" + this.f71127W + ", hasCoAuthor=" + this.f71128X + ", isMusicVideo=" + this.f71129Y + ", buttonState=" + this.f71130Z + ", downloadProgress=" + this.f71131a0 + ", isPreviewPlaying=" + this.f71132b0 + ", previewProgress=" + this.f71133c0 + ", isViewOffline=" + this.f71134d0 + ", isFavorite=" + this.f71135e0 + ", colorScheme=" + this.f71136f0 + ", clickListener=" + this.f71137g0 + ", longClickListener=" + this.f71138h0 + "}" + super.toString();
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
