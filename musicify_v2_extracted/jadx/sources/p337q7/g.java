package p337q7;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.r;
import com.apple.android.music.R;
import p297o7.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends f implements N<f.a> {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public I f69504U;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((f.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new f.a();
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        super.x(i10, (f.a) abstractC3243u);
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((f.a) abstractC3243u);
    }

    @Override // p337q7.f
    public final boolean L() {
        return this.f69492Q;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        f.a aVar = (f.a) obj;
        I i11 = this.f69504U;
        if (i11 != null) {
            i11.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof g) && super.equals(obj)) {
                g gVar = (g) obj;
                if ((this.f69504U == null) == (gVar.f69504U == null) && ((str = this.f69495y) == null ? gVar.f69495y == null : str.equals(gVar.f69495y)) && ((str2 = this.f69489H) == null ? gVar.f69489H == null : str2.equals(gVar.f69489H)) && this.f69490L == gVar.f69490L && this.f69491M == gVar.f69491M && this.f69492Q == gVar.f69492Q) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f69504U != null ? 1 : 0)) * 923521;
        String str = this.f69495y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f69489H;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f69490L ? 1 : 0)) * 31) + this.f69491M) * 31) + (this.f69492Q ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.edit_playlist_list_item_with_artwork;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "EditPlaylistItemViewHolder_{itemTitle=" + this.f69495y + ", itemSubTitle=" + this.f69489H + ", isExplicit=" + this.f69490L + ", position=" + this.f69491M + ", isSelected=" + this.f69492Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        super.x(i10, (f.a) obj);
    }
}
