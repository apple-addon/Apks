package Fa;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.r;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends k implements N<c> {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.apple.android.music.search2.a f4192X;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((c) obj);
    }

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new c();
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        super.x(i10, (c) abstractC3243u);
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((c) abstractC3243u);
    }

    @Override // Fa.k
    public final boolean K() {
        return this.f4182H;
    }

    @Override // Fa.k
    public final boolean L() {
        return this.f4187U;
    }

    @Override // Fa.k
    public final boolean M() {
        return this.f4189W;
    }

    @Override // Fa.k
    public final boolean N() {
        return this.f4184M;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        c cVar = (c) obj;
        com.apple.android.music.search2.a aVar = this.f4192X;
        if (aVar != null) {
            aVar.onModelBound(this, cVar, i10);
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
        Integer num;
        if (obj != this) {
            if ((obj instanceof l) && super.equals(obj)) {
                l lVar = (l) obj;
                if ((this.f4192X == null) == (lVar.f4192X == null)) {
                    String str = lVar.f4191y;
                    String str2 = this.f4191y;
                    if (str2 == null ? str == null : str2.equals(str)) {
                        if (this.f4182H == lVar.f4182H && this.f4184M == lVar.f4184M && this.f4185Q == lVar.f4185Q && Float.compare(lVar.f4186T, this.f4186T) == 0 && this.f4187U == lVar.f4187U && ((num = this.f4188V) == null ? lVar.f4188V == null : num.equals(lVar.f4188V)) && this.f4189W == lVar.f4189W) {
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
        int iHashCode = ((super.hashCode() * 31) + (this.f4192X != null ? 1 : 0)) * 923521;
        String str = this.f4191y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f4182H ? 1 : 0)) * 31) + (this.f4184M ? 1 : 0)) * 31) + this.f4185Q) * 31;
        float f10 = this.f4186T;
        int iFloatToIntBits = (((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f4187U ? 1 : 0)) * 31;
        Integer num = this.f4188V;
        return ((iFloatToIntBits + (num != null ? num.hashCode() : 0)) * 31) + (this.f4189W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.search_list_a;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SingleRecentlySearchedModel_{mediaEntityId=" + this.f4191y + ", isAddMusicMode=" + this.f4182H + ", isSelected=" + this.f4184M + ", buttonState=" + this.f4185Q + ", downloadProgress=" + this.f4186T + ", isFavorite=" + this.f4187U + ", horizontalMarginOverride=" + this.f4188V + ", isNowPlaying=" + this.f4189W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        super.x(i10, (c) obj);
    }
}
