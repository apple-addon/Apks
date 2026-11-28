package p828q7;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.R;
import p792o7.C21066I;

/* JADX INFO: renamed from: q7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21863g extends AbstractC21862f implements InterfaceC10396N<AbstractC21862f.a> {

    /* JADX INFO: renamed from: U */
    public C21066I f71212U;

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC21862f.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new AbstractC21862f.a();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        super.mo2348x(i10, (AbstractC21862f.a) abstractC10467u);
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC21862f.a) abstractC10467u);
    }

    @Override // p828q7.AbstractC21862f
    /* JADX INFO: renamed from: L */
    public final boolean mo28553L() {
        return this.f71200Q;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC21862f.a aVar = (AbstractC21862f.a) obj;
        C21066I c21066i = this.f71212U;
        if (c21066i != null) {
            c21066i.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C21863g) && super.equals(obj)) {
                C21863g c21863g = (C21863g) obj;
                if ((this.f71212U == null) == (c21863g.f71212U == null) && ((str = this.f71203y) == null ? c21863g.f71203y == null : str.equals(c21863g.f71203y)) && ((str2 = this.f71197H) == null ? c21863g.f71197H == null : str2.equals(c21863g.f71197H)) && this.f71198L == c21863g.f71198L && this.f71199M == c21863g.f71199M && this.f71200Q == c21863g.f71200Q) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f71212U != null ? 1 : 0)) * 923521;
        String str = this.f71203y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f71197H;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f71198L ? 1 : 0)) * 31) + this.f71199M) * 31) + (this.f71200Q ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.edit_playlist_list_item_with_artwork;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "EditPlaylistItemViewHolder_{itemTitle=" + this.f71203y + ", itemSubTitle=" + this.f71197H + ", isExplicit=" + this.f71198L + ", position=" + this.f71199M + ", isSelected=" + this.f71200Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        super.mo2348x(i10, (AbstractC21862f.a) obj);
    }
}
