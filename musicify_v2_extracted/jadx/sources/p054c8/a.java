package p054c8;

import android.view.View;
import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.i0;
import com.airbnb.epoxy.r;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a extends AbstractC3245w<AbsolutePeekCarousel> implements N<AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f36611Q;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ArrayList f36615W;
    public b0<a, AbsolutePeekCarousel> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g0<a, AbsolutePeekCarousel> f36617x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i0<a, AbsolutePeekCarousel> f36618y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BitSet f36616k = new BitSet(11);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f36608H = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f36609L = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f36610M = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f36612T = 0.0f;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f36613U = -1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Carousel.b f36614V = null;

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void A(AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
        g0<a, AbsolutePeekCarousel> g0Var = this.f36617x;
        if (g0Var != null) {
            g0Var.d(this, absolutePeekCarousel2);
        }
        absolutePeekCarousel2.z0();
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final void i(AbsolutePeekCarousel absolutePeekCarousel) {
        BitSet bitSet = this.f36616k;
        if (bitSet.get(7)) {
            absolutePeekCarousel.setPaddingRes(0);
        } else if (!bitSet.get(8) && bitSet.get(9)) {
            absolutePeekCarousel.setPadding(this.f36614V);
        } else {
            absolutePeekCarousel.setPaddingDp(this.f36613U);
        }
        absolutePeekCarousel.setPeek(this.f36610M);
        absolutePeekCarousel.setHasFixedSize(false);
        if (!bitSet.get(5) && bitSet.get(6)) {
            absolutePeekCarousel.setInitialPrefetchItemCount(0);
        } else {
            absolutePeekCarousel.setNumViewsToShowOnScreen(this.f36612T);
        }
        absolutePeekCarousel.setImpressionId(this.f36608H);
        absolutePeekCarousel.setArtworkBGColor(this.f36609L);
        absolutePeekCarousel.setModels(this.f36615W);
        if (bitSet.get(3)) {
            absolutePeekCarousel.setCarouselSpanCount(this.f36611Q);
        } else {
            absolutePeekCarousel.setCarouselSpanCount(1);
        }
    }

    public final a D(int i10) {
        this.f36616k.set(3);
        t();
        this.f36611Q = i10;
        return this;
    }

    public final a E(String str) {
        t();
        this.f36608H = str;
        return this;
    }

    public final a F(ArrayList arrayList) {
        this.f36616k.set(10);
        t();
        this.f36615W = arrayList;
        return this;
    }

    public final a G(float f10) {
        BitSet bitSet = this.f36616k;
        bitSet.set(5);
        bitSet.clear(6);
        t();
        this.f36612T = f10;
        return this;
    }

    public final a H(b0 b0Var) {
        t();
        this.l = b0Var;
        return this;
    }

    public final a I(g0 g0Var) {
        t();
        this.f36617x = g0Var;
        return this;
    }

    public final a J(i0 i0Var) {
        t();
        this.f36618y = i0Var;
        return this;
    }

    public final void K(Carousel.b bVar) {
        BitSet bitSet = this.f36616k;
        bitSet.set(9);
        bitSet.clear(7);
        bitSet.clear(8);
        this.f36613U = -1;
        t();
        this.f36614V = bVar;
    }

    public final a L(int i10) {
        t();
        this.f36610M = i10;
        return this;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) obj;
        b0<a, AbsolutePeekCarousel> b0Var = this.l;
        if (b0Var != null) {
            b0Var.onModelBound(this, absolutePeekCarousel, i10);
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
        if (!this.f36616k.get(10)) {
            throw new IllegalStateException("A value is required for setModels");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(Object obj) {
        Carousel.b bVar;
        ArrayList arrayList;
        if (obj != this) {
            if ((obj instanceof a) && super.equals(obj)) {
                a aVar = (a) obj;
                if ((this.l == null) == (aVar.l == null)) {
                    if ((this.f36617x == null) == (aVar.f36617x == null)) {
                        if ((this.f36618y == null) == (aVar.f36618y == null)) {
                            if ((this.f36608H == null) == (aVar.f36608H == null) && this.f36609L == aVar.f36609L && this.f36610M == aVar.f36610M && this.f36611Q == aVar.f36611Q && Float.compare(aVar.f36612T, this.f36612T) == 0 && this.f36613U == aVar.f36613U && ((bVar = this.f36614V) == null ? aVar.f36614V == null : bVar.equals(aVar.f36614V)) && ((arrayList = this.f36615W) == null ? aVar.f36615W == null : arrayList.equals(aVar.f36615W))) {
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
    public final void h(AbstractC3245w abstractC3245w, Object obj) {
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) obj;
        if (!(abstractC3245w instanceof a)) {
            i(absolutePeekCarousel);
            return;
        }
        a aVar = (a) abstractC3245w;
        BitSet bitSet = this.f36616k;
        boolean z10 = bitSet.get(7);
        BitSet bitSet2 = aVar.f36616k;
        if (!z10) {
            if (bitSet.get(8)) {
                int i10 = this.f36613U;
                if (i10 != aVar.f36613U) {
                    absolutePeekCarousel.setPaddingDp(i10);
                }
            } else if (bitSet.get(9)) {
                if (!bitSet2.get(9)) {
                    absolutePeekCarousel.setPadding(this.f36614V);
                } else if ((r1 = this.f36614V) != null) {
                    absolutePeekCarousel.setPadding(this.f36614V);
                } else {
                    absolutePeekCarousel.setPadding(this.f36614V);
                }
            } else if (bitSet2.get(7) || bitSet2.get(8) || bitSet2.get(9)) {
                absolutePeekCarousel.setPaddingDp(this.f36613U);
            }
        }
        int i11 = this.f36610M;
        if (i11 != aVar.f36610M) {
            absolutePeekCarousel.setPeek(i11);
        }
        if (bitSet.get(5)) {
            if (Float.compare(aVar.f36612T, this.f36612T) != 0) {
                absolutePeekCarousel.setNumViewsToShowOnScreen(this.f36612T);
            }
        } else if (!bitSet.get(6) && (bitSet2.get(5) || bitSet2.get(6))) {
            absolutePeekCarousel.setNumViewsToShowOnScreen(this.f36612T);
        }
        String str = this.f36608H;
        if ((str == null) != (aVar.f36608H == null)) {
            absolutePeekCarousel.setImpressionId(str);
        }
        int i12 = this.f36609L;
        if (i12 != aVar.f36609L) {
            absolutePeekCarousel.setArtworkBGColor(i12);
        }
        ArrayList arrayList = this.f36615W;
        if (arrayList == null ? aVar.f36615W != null : !arrayList.equals(aVar.f36615W)) {
            absolutePeekCarousel.setModels(this.f36615W);
        }
        if (!bitSet.get(3)) {
            if (bitSet2.get(3)) {
                absolutePeekCarousel.setCarouselSpanCount(1);
            }
        } else {
            int i13 = this.f36611Q;
            if (i13 != aVar.f36611Q) {
                absolutePeekCarousel.setCarouselSpanCount(i13);
            }
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((((((((((super.hashCode() * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f36617x != null ? 1 : 0)) * 31) + (this.f36618y != null ? 1 : 0)) * 961) + (this.f36608H == null ? 0 : 1)) * 31) + this.f36609L) * 31) + this.f36610M) * 31) + this.f36611Q) * 961;
        float f10 = this.f36612T;
        int iFloatToIntBits = (((iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 29791) + this.f36613U) * 31;
        Carousel.b bVar = this.f36614V;
        int iHashCode2 = (iFloatToIntBits + (bVar != null ? bVar.hashCode() : 0)) * 31;
        ArrayList arrayList = this.f36615W;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final View k(ViewGroup viewGroup) {
        AbsolutePeekCarousel absolutePeekCarousel = new AbsolutePeekCarousel(viewGroup.getContext());
        absolutePeekCarousel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return absolutePeekCarousel;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int n() {
        return 0;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w<AbsolutePeekCarousel> o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "AbsolutePeekCarouselModel_{impressionId_String=" + this.f36608H + ", artworkBGColor_Int=" + this.f36609L + ", peek_Int=" + this.f36610M + ", carouselSpanCount_Int=" + this.f36611Q + ", hasFixedSize_Boolean=false, numViewsToShowOnScreen_Float=" + this.f36612T + ", initialPrefetchItemCount_Int=0, paddingRes_Int=0, paddingDp_Int=" + this.f36613U + ", padding_Padding=" + this.f36614V + ", models_List=" + this.f36615W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbsolutePeekCarousel absolutePeekCarousel) {
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
        i0<a, AbsolutePeekCarousel> i0Var = this.f36618y;
        if (i0Var != null) {
            i0Var.g(this, absolutePeekCarousel2, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean y() {
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int m(int i10, int i11, int i12) {
        return i10;
    }
}
