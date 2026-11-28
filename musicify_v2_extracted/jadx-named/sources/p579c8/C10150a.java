package p579c8;

import android.view.View;
import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: renamed from: c8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C10150a extends AbstractC10469w<AbsolutePeekCarousel> implements InterfaceC10396N<AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: Q */
    public int f37179Q;

    /* JADX INFO: renamed from: W */
    public ArrayList f37183W;

    /* JADX INFO: renamed from: l */
    public InterfaceC10411b0<C10150a, AbsolutePeekCarousel> f37185l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10423g0<C10150a, AbsolutePeekCarousel> f37186x;

    /* JADX INFO: renamed from: y */
    public InterfaceC10427i0<C10150a, AbsolutePeekCarousel> f37187y;

    /* JADX INFO: renamed from: k */
    public final BitSet f37184k = new BitSet(11);

    /* JADX INFO: renamed from: H */
    public String f37176H = null;

    /* JADX INFO: renamed from: L */
    public int f37177L = 0;

    /* JADX INFO: renamed from: M */
    public int f37178M = 0;

    /* JADX INFO: renamed from: T */
    public float f37180T = 0.0f;

    /* JADX INFO: renamed from: U */
    public int f37181U = -1;

    /* JADX INFO: renamed from: V */
    public Carousel.C10380b f37182V = null;

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
        InterfaceC10423g0<C10150a, AbsolutePeekCarousel> interfaceC10423g0 = this.f37186x;
        if (interfaceC10423g0 != null) {
            interfaceC10423g0.mo220d(this, absolutePeekCarousel2);
        }
        absolutePeekCarousel2.m14892z0();
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(AbsolutePeekCarousel absolutePeekCarousel) {
        BitSet bitSet = this.f37184k;
        if (bitSet.get(7)) {
            absolutePeekCarousel.setPaddingRes(0);
        } else if (!bitSet.get(8) && bitSet.get(9)) {
            absolutePeekCarousel.setPadding(this.f37182V);
        } else {
            absolutePeekCarousel.setPaddingDp(this.f37181U);
        }
        absolutePeekCarousel.setPeek(this.f37178M);
        absolutePeekCarousel.setHasFixedSize(false);
        if (!bitSet.get(5) && bitSet.get(6)) {
            absolutePeekCarousel.setInitialPrefetchItemCount(0);
        } else {
            absolutePeekCarousel.setNumViewsToShowOnScreen(this.f37180T);
        }
        absolutePeekCarousel.setImpressionId(this.f37176H);
        absolutePeekCarousel.setArtworkBGColor(this.f37177L);
        absolutePeekCarousel.setModels(this.f37183W);
        if (bitSet.get(3)) {
            absolutePeekCarousel.setCarouselSpanCount(this.f37179Q);
        } else {
            absolutePeekCarousel.setCarouselSpanCount(1);
        }
    }

    /* JADX INFO: renamed from: D */
    public final C10150a m14682D(int i10) {
        this.f37184k.set(3);
        m14991t();
        this.f37179Q = i10;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public final C10150a m14683E(String str) {
        m14991t();
        this.f37176H = str;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final C10150a m14684F(ArrayList arrayList) {
        this.f37184k.set(10);
        m14991t();
        this.f37183W = arrayList;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final C10150a m14685G(float f10) {
        BitSet bitSet = this.f37184k;
        bitSet.set(5);
        bitSet.clear(6);
        m14991t();
        this.f37180T = f10;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public final C10150a m14686H(InterfaceC10411b0 interfaceC10411b0) {
        m14991t();
        this.f37185l = interfaceC10411b0;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final C10150a m14687I(InterfaceC10423g0 interfaceC10423g0) {
        m14991t();
        this.f37186x = interfaceC10423g0;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public final C10150a m14688J(InterfaceC10427i0 interfaceC10427i0) {
        m14991t();
        this.f37187y = interfaceC10427i0;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public final void m14689K(Carousel.C10380b c10380b) {
        BitSet bitSet = this.f37184k;
        bitSet.set(9);
        bitSet.clear(7);
        bitSet.clear(8);
        this.f37181U = -1;
        m14991t();
        this.f37182V = c10380b;
    }

    /* JADX INFO: renamed from: L */
    public final C10150a m14690L(int i10) {
        m14991t();
        this.f37178M = i10;
        return this;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) obj;
        InterfaceC10411b0<C10150a, AbsolutePeekCarousel> interfaceC10411b0 = this.f37185l;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, absolutePeekCarousel, i10);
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
        if (!this.f37184k.get(10)) {
            throw new IllegalStateException("A value is required for setModels");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final boolean equals(Object obj) {
        Carousel.C10380b c10380b;
        ArrayList arrayList;
        if (obj != this) {
            if ((obj instanceof C10150a) && super.equals(obj)) {
                C10150a c10150a = (C10150a) obj;
                if ((this.f37185l == null) == (c10150a.f37185l == null)) {
                    if ((this.f37186x == null) == (c10150a.f37186x == null)) {
                        if ((this.f37187y == null) == (c10150a.f37187y == null)) {
                            if ((this.f37176H == null) == (c10150a.f37176H == null) && this.f37177L == c10150a.f37177L && this.f37178M == c10150a.f37178M && this.f37179Q == c10150a.f37179Q && Float.compare(c10150a.f37180T, this.f37180T) == 0 && this.f37181U == c10150a.f37181U && ((c10380b = this.f37182V) == null ? c10150a.f37182V == null : c10380b.equals(c10150a.f37182V)) && ((arrayList = this.f37183W) == null ? c10150a.f37183W == null : arrayList.equals(c10150a.f37183W))) {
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
    /* JADX INFO: renamed from: h */
    public final void mo14691h(AbstractC10469w abstractC10469w, Object obj) {
        AbsolutePeekCarousel absolutePeekCarousel = (AbsolutePeekCarousel) obj;
        if (!(abstractC10469w instanceof C10150a)) {
            mo2334i(absolutePeekCarousel);
            return;
        }
        C10150a c10150a = (C10150a) abstractC10469w;
        BitSet bitSet = this.f37184k;
        boolean z10 = bitSet.get(7);
        BitSet bitSet2 = c10150a.f37184k;
        if (!z10) {
            if (bitSet.get(8)) {
                int i10 = this.f37181U;
                if (i10 != c10150a.f37181U) {
                    absolutePeekCarousel.setPaddingDp(i10);
                }
            } else if (bitSet.get(9)) {
                if (!bitSet2.get(9)) {
                    absolutePeekCarousel.setPadding(this.f37182V);
                } else if ((r1 = this.f37182V) != null) {
                    absolutePeekCarousel.setPadding(this.f37182V);
                } else {
                    absolutePeekCarousel.setPadding(this.f37182V);
                }
            } else if (bitSet2.get(7) || bitSet2.get(8) || bitSet2.get(9)) {
                absolutePeekCarousel.setPaddingDp(this.f37181U);
            }
        }
        int i11 = this.f37178M;
        if (i11 != c10150a.f37178M) {
            absolutePeekCarousel.setPeek(i11);
        }
        if (bitSet.get(5)) {
            if (Float.compare(c10150a.f37180T, this.f37180T) != 0) {
                absolutePeekCarousel.setNumViewsToShowOnScreen(this.f37180T);
            }
        } else if (!bitSet.get(6) && (bitSet2.get(5) || bitSet2.get(6))) {
            absolutePeekCarousel.setNumViewsToShowOnScreen(this.f37180T);
        }
        String str = this.f37176H;
        if ((str == null) != (c10150a.f37176H == null)) {
            absolutePeekCarousel.setImpressionId(str);
        }
        int i12 = this.f37177L;
        if (i12 != c10150a.f37177L) {
            absolutePeekCarousel.setArtworkBGColor(i12);
        }
        ArrayList arrayList = this.f37183W;
        if (arrayList == null ? c10150a.f37183W != null : !arrayList.equals(c10150a.f37183W)) {
            absolutePeekCarousel.setModels(this.f37183W);
        }
        if (!bitSet.get(3)) {
            if (bitSet2.get(3)) {
                absolutePeekCarousel.setCarouselSpanCount(1);
            }
        } else {
            int i13 = this.f37179Q;
            if (i13 != c10150a.f37179Q) {
                absolutePeekCarousel.setCarouselSpanCount(i13);
            }
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((((((((((super.hashCode() * 31) + (this.f37185l != null ? 1 : 0)) * 31) + (this.f37186x != null ? 1 : 0)) * 31) + (this.f37187y != null ? 1 : 0)) * 961) + (this.f37176H == null ? 0 : 1)) * 31) + this.f37177L) * 31) + this.f37178M) * 31) + this.f37179Q) * 961;
        float f10 = this.f37180T;
        int iFloatToIntBits = (((iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 29791) + this.f37181U) * 31;
        Carousel.C10380b c10380b = this.f37182V;
        int iHashCode2 = (iFloatToIntBits + (c10380b != null ? c10380b.hashCode() : 0)) * 31;
        ArrayList arrayList = this.f37183W;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: k */
    public final View mo14692k(ViewGroup viewGroup) {
        AbsolutePeekCarousel absolutePeekCarousel = new AbsolutePeekCarousel(viewGroup.getContext());
        absolutePeekCarousel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return absolutePeekCarousel;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: n */
    public final int mo14694n() {
        return 0;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w<AbsolutePeekCarousel> mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "AbsolutePeekCarouselModel_{impressionId_String=" + this.f37176H + ", artworkBGColor_Int=" + this.f37177L + ", peek_Int=" + this.f37178M + ", carouselSpanCount_Int=" + this.f37179Q + ", hasFixedSize_Boolean=false, numViewsToShowOnScreen_Float=" + this.f37180T + ", initialPrefetchItemCount_Int=0, paddingRes_Int=0, paddingDp_Int=" + this.f37181U + ", padding_Padding=" + this.f37182V + ", models_List=" + this.f37183W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbsolutePeekCarousel absolutePeekCarousel) {
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, AbsolutePeekCarousel absolutePeekCarousel) {
        AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
        InterfaceC10427i0<C10150a, AbsolutePeekCarousel> interfaceC10427i0 = this.f37187y;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, absolutePeekCarousel2, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: y */
    public final boolean mo14695y() {
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: m */
    public final int mo14693m(int i10, int i11, int i12) {
        return i10;
    }
}
