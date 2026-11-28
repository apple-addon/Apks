package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p485X8.C7729j0;
import p485X8.C7731k0;

/* JADX INFO: renamed from: com.apple.android.music.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10561F1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38591H;

    /* JADX INFO: renamed from: L */
    public String f38592L;

    /* JADX INFO: renamed from: M */
    public int f38593M;

    /* JADX INFO: renamed from: Q */
    public String f38594Q;

    /* JADX INFO: renamed from: k */
    public C7729j0 f38595k;

    /* JADX INFO: renamed from: l */
    public C7731k0 f38596l;

    /* JADX INFO: renamed from: x */
    public float f38597x;

    /* JADX INFO: renamed from: y */
    public String f38598y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        C7731k0 c7731k0 = this.f38596l;
        if (c7731k0 != null) {
            c7731k0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38597x))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38598y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.explicit, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute explicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(138, null)) {
            throw new IllegalStateException("The attribute explicitDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38591H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38592L)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(93, Integer.valueOf(this.f38593M))) {
            throw new IllegalStateException("The attribute contentType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38594Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10561F1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10561F1 c10561f1 = (C10561F1) abstractC10469w;
        if (Float.compare(c10561f1.f38597x, this.f38597x) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38597x));
        }
        String str = this.f38598y;
        if (str == null ? c10561f1.f38598y != null : !str.equals(c10561f1.f38598y)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38598y);
        }
        String str2 = this.f38591H;
        if (str2 == null ? c10561f1.f38591H != null : !str2.equals(c10561f1.f38591H)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38591H);
        }
        String str3 = this.f38592L;
        if (str3 == null ? c10561f1.f38592L != null : !str3.equals(c10561f1.f38592L)) {
            viewDataBinding.mo11688j0(108, this.f38592L);
        }
        int i10 = this.f38593M;
        if (i10 != c10561f1.f38593M) {
            viewDataBinding.mo11688j0(93, Integer.valueOf(i10));
        }
        String str4 = this.f38594Q;
        String str5 = c10561f1.f38594Q;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38594Q);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7729j0 c7729j0 = this.f38595k;
        if (c7729j0 != null) {
            c7729j0.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C10561F1) && super.equals(obj)) {
                C10561F1 c10561f1 = (C10561F1) obj;
                if ((this.f38595k == null) == (c10561f1.f38595k == null)) {
                    if ((this.f38596l == null) == (c10561f1.f38596l == null) && Float.compare(c10561f1.f38597x, this.f38597x) == 0 && ((str = this.f38598y) == null ? c10561f1.f38598y == null : str.equals(c10561f1.f38598y)) && ((str2 = this.f38591H) == null ? c10561f1.f38591H == null : str2.equals(c10561f1.f38591H)) && ((str3 = this.f38592L) == null ? c10561f1.f38592L == null : str3.equals(c10561f1.f38592L)) && this.f38593M == c10561f1.f38593M && ((str4 = this.f38594Q) == null ? c10561f1.f38594Q == null : str4.equals(c10561f1.f38594Q))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38595k != null ? 1 : 0)) * 961) + (this.f38596l == null ? 0 : 1)) * 961;
        float f10 = this.f38597x;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.f38598y;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 29791;
        String str2 = this.f38591H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38592L;
        int iHashCode4 = (((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f38593M) * 31;
        String str4 = this.f38594Q;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_multiroom_feature_b;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingMultiroomFeatureBBindingModel_{imageAspectRatio=" + this.f38597x + ", title=" + this.f38598y + ", explicit=false, explicitDescription=null, subtitle=" + this.f38591H + ", description=" + this.f38592L + ", contentType=" + this.f38593M + ", imageUrl=" + this.f38594Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7731k0 c7731k0 = this.f38596l;
        if (c7731k0 != null) {
            c7731k0.mo218g(this, aVar, i10);
        }
    }
}
