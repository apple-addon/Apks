package p119Fa;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.R;
import com.apple.android.music.search.fragments.viewpager.C14677B;

/* JADX INFO: renamed from: Fa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1386n extends AbstractC1385m implements InterfaceC10396N<C1375c> {

    /* JADX INFO: renamed from: W */
    public C14677B f4220W;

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

    @Override // p119Fa.AbstractC1385m
    /* JADX INFO: renamed from: K */
    public final boolean mo2383K() {
        return this.f4212L;
    }

    @Override // p119Fa.AbstractC1385m
    /* JADX INFO: renamed from: L */
    public final boolean mo2384L() {
        return this.f4215T;
    }

    @Override // p119Fa.AbstractC1385m
    /* JADX INFO: renamed from: M */
    public final boolean mo2385M() {
        return this.f4217V;
    }

    @Override // p119Fa.AbstractC1385m
    /* JADX INFO: renamed from: N */
    public final boolean mo2386N() {
        return this.f4213M;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        C1375c c1375c = (C1375c) obj;
        C14677B c14677b = this.f4220W;
        if (c14677b != null) {
            c14677b.onModelBound(this, c1375c, i10);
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
        if (obj != this) {
            if ((obj instanceof C1386n) && super.equals(obj)) {
                C1386n c1386n = (C1386n) obj;
                if ((this.f4220W == null) == (c1386n.f4220W == null)) {
                    String str = c1386n.f4219y;
                    String str2 = this.f4219y;
                    if (str2 == null ? str == null : str2.equals(str)) {
                        if (this.f4211H == c1386n.f4211H && this.f4212L == c1386n.f4212L && this.f4213M == c1386n.f4213M && Float.compare(c1386n.f4214Q, this.f4214Q) == 0 && this.f4215T == c1386n.f4215T && this.f4217V == c1386n.f4217V) {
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
        int iHashCode = ((super.hashCode() * 31) + (this.f4220W != null ? 1 : 0)) * 923521;
        String str = this.f4219y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f4211H) * 31) + (this.f4212L ? 1 : 0)) * 31) + (this.f4213M ? 1 : 0)) * 31;
        float f10 = this.f4214Q;
        return ((((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f4215T ? 1 : 0)) * 31) + (this.f4217V ? 1 : 0);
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
        return "SingleSearchResultModel_{mediaEntity=" + this.f4219y + ", buttonState=" + this.f4211H + ", isAddMusicMode=" + this.f4212L + ", isSelected=" + this.f4213M + ", downloadProgress=" + this.f4214Q + ", isFavorite=" + this.f4215T + ", isNowPlaying=" + this.f4217V + "}" + super.toString();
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
