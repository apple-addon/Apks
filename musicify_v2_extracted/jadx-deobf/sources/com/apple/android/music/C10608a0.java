package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14086e;
import com.apple.android.music.profiles.C14118z;

/* JADX INFO: renamed from: com.apple.android.music.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10608a0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f39444H;

    /* JADX INFO: renamed from: L */
    public Integer f39445L;

    /* JADX INFO: renamed from: M */
    public String f39446M;

    /* JADX INFO: renamed from: Q */
    public float f39447Q;

    /* JADX INFO: renamed from: T */
    public boolean f39448T;

    /* JADX INFO: renamed from: U */
    public boolean f39449U;

    /* JADX INFO: renamed from: k */
    public C14118z f39450k;

    /* JADX INFO: renamed from: l */
    public C14086e f39451l;

    /* JADX INFO: renamed from: x */
    public String f39452x;

    /* JADX INFO: renamed from: y */
    public String f39453y;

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
        C14086e c14086e = this.f39451l;
        if (c14086e != null) {
            c14086e.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(336, 0)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39452x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39453y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f39444H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f39445L)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39446M)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39447Q))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f39448T))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f39449U))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10608a0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10608a0 c10608a0 = (C10608a0) abstractC10469w;
        String str = this.f39452x;
        if (str == null ? c10608a0.f39452x != null : !str.equals(c10608a0.f39452x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39452x);
        }
        String str2 = this.f39453y;
        if (str2 == null ? c10608a0.f39453y != null : !str2.equals(c10608a0.f39453y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39453y);
        }
        String str3 = this.f39444H;
        if (str3 == null ? c10608a0.f39444H != null : !str3.equals(c10608a0.f39444H)) {
            viewDataBinding.mo11688j0(108, this.f39444H);
        }
        Integer num = this.f39445L;
        if (num == null ? c10608a0.f39445L != null : !num.equals(c10608a0.f39445L)) {
            viewDataBinding.mo11688j0(131, this.f39445L);
        }
        String str4 = this.f39446M;
        if (str4 == null ? c10608a0.f39446M != null : !str4.equals(c10608a0.f39446M)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39446M);
        }
        if (Float.compare(c10608a0.f39447Q, this.f39447Q) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39447Q));
        }
        boolean z10 = this.f39448T;
        if (z10 != c10608a0.f39448T) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z10));
        }
        boolean z11 = this.f39449U;
        if (z11 != c10608a0.f39449U) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14118z c14118z = this.f39450k;
        if (c14118z != null) {
            c14118z.onModelBound(this, aVar, i10);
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
        Integer num;
        String str4;
        if (obj != this) {
            if ((obj instanceof C10608a0) && super.equals(obj)) {
                C10608a0 c10608a0 = (C10608a0) obj;
                if ((this.f39450k == null) == (c10608a0.f39450k == null)) {
                    if ((this.f39451l == null) == (c10608a0.f39451l == null) && ((str = this.f39452x) == null ? c10608a0.f39452x == null : str.equals(c10608a0.f39452x)) && ((str2 = this.f39453y) == null ? c10608a0.f39453y == null : str2.equals(c10608a0.f39453y)) && ((str3 = this.f39444H) == null ? c10608a0.f39444H == null : str3.equals(c10608a0.f39444H)) && ((num = this.f39445L) == null ? c10608a0.f39445L == null : num.equals(c10608a0.f39445L)) && ((str4 = this.f39446M) == null ? c10608a0.f39446M == null : str4.equals(c10608a0.f39446M)) && Float.compare(c10608a0.f39447Q, this.f39447Q) == 0 && this.f39448T == c10608a0.f39448T && this.f39449U == c10608a0.f39449U) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f39450k != null ? 1 : 0)) * 961) + (this.f39451l == null ? 0 : 1)) * 29791;
        String str = this.f39452x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f39453y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f39444H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.f39445L;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.f39446M;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        float f10 = this.f39447Q;
        return ((((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f39448T ? 1 : 0)) * 31) + (this.f39449U ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.feature_list_b;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "FeatureListBBindingModel_{position=0, title=" + this.f39452x + ", subtitle=" + this.f39453y + ", description=" + this.f39444H + ", entityType=" + this.f39445L + ", imageUrl=" + this.f39446M + ", imageAspectRatio=" + this.f39447Q + ", isFavorite=" + this.f39448T + ", isExplicit=" + this.f39449U + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14086e c14086e = this.f39451l;
        if (c14086e != null) {
            c14086e.mo218g(this, aVar, i10);
        }
    }
}
