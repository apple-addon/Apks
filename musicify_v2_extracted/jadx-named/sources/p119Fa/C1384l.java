package p119Fa;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.R;
import com.apple.android.music.search2.C14760a;

/* JADX INFO: renamed from: Fa.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1384l extends AbstractC1383k implements InterfaceC10396N<C1375c> {

    /* JADX INFO: renamed from: X */
    public C14760a f4210X;

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((C1375c) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new C1375c();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        super.mo2348x(i10, (C1375c) abstractC10467u);
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((C1375c) abstractC10467u);
    }

    @Override // p119Fa.AbstractC1383k
    /* JADX INFO: renamed from: K */
    public final boolean mo2378K() {
        return this.f4200H;
    }

    @Override // p119Fa.AbstractC1383k
    /* JADX INFO: renamed from: L */
    public final boolean mo2379L() {
        return this.f4205U;
    }

    @Override // p119Fa.AbstractC1383k
    /* JADX INFO: renamed from: M */
    public final boolean mo2380M() {
        return this.f4207W;
    }

    @Override // p119Fa.AbstractC1383k
    /* JADX INFO: renamed from: N */
    public final boolean mo2381N() {
        return this.f4202M;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        C1375c c1375c = (C1375c) obj;
        C14760a c14760a = this.f4210X;
        if (c14760a != null) {
            c14760a.onModelBound(this, c1375c, i10);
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
        Integer num;
        if (obj != this) {
            if ((obj instanceof C1384l) && super.equals(obj)) {
                C1384l c1384l = (C1384l) obj;
                if ((this.f4210X == null) == (c1384l.f4210X == null)) {
                    String str = c1384l.f4209y;
                    String str2 = this.f4209y;
                    if (str2 == null ? str == null : str2.equals(str)) {
                        if (this.f4200H == c1384l.f4200H && this.f4202M == c1384l.f4202M && this.f4203Q == c1384l.f4203Q && Float.compare(c1384l.f4204T, this.f4204T) == 0 && this.f4205U == c1384l.f4205U && ((num = this.f4206V) == null ? c1384l.f4206V == null : num.equals(c1384l.f4206V)) && this.f4207W == c1384l.f4207W) {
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
        int iHashCode = ((super.hashCode() * 31) + (this.f4210X != null ? 1 : 0)) * 923521;
        String str = this.f4209y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f4200H ? 1 : 0)) * 31) + (this.f4202M ? 1 : 0)) * 31) + this.f4203Q) * 31;
        float f10 = this.f4204T;
        int iFloatToIntBits = (((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f4205U ? 1 : 0)) * 31;
        Integer num = this.f4206V;
        return ((iFloatToIntBits + (num != null ? num.hashCode() : 0)) * 31) + (this.f4207W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.search_list_a;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SingleRecentlySearchedModel_{mediaEntityId=" + this.f4209y + ", isAddMusicMode=" + this.f4200H + ", isSelected=" + this.f4202M + ", buttonState=" + this.f4203Q + ", downloadProgress=" + this.f4204T + ", isFavorite=" + this.f4205U + ", horizontalMarginOverride=" + this.f4206V + ", isNowPlaying=" + this.f4207W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        super.mo2348x(i10, (C1375c) obj);
    }
}
