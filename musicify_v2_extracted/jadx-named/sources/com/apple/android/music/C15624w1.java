package com.apple.android.music;

import ai.C8544u;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15624w1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f52944H;

    /* JADX INFO: renamed from: L */
    public boolean f52945L;

    /* JADX INFO: renamed from: M */
    public String f52946M;

    /* JADX INFO: renamed from: Q */
    public Integer f52947Q;

    /* JADX INFO: renamed from: T */
    public EnumC12444i0 f52948T;

    /* JADX INFO: renamed from: U */
    public String f52949U;

    /* JADX INFO: renamed from: V */
    public String f52950V;

    /* JADX INFO: renamed from: W */
    public Integer f52951W;

    /* JADX INFO: renamed from: X */
    public float f52952X;

    /* JADX INFO: renamed from: Y */
    public boolean f52953Y;

    /* JADX INFO: renamed from: Z */
    public boolean f52954Z;

    /* JADX INFO: renamed from: a0 */
    public List<C8544u<String, String, String>> f52955a0;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C15624w1, AbstractC10432l.a> f52956k;

    /* JADX INFO: renamed from: l */
    public ListenNowEpoxyController.C13077R f52957l;

    /* JADX INFO: renamed from: x */
    public InterfaceC10427i0<C15624w1, AbstractC10432l.a> f52958x;

    /* JADX INFO: renamed from: y */
    public MutableLiveData f52959y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        InterfaceC10427i0<C15624w1, AbstractC10432l.a> interfaceC10427i0 = this.f52958x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f52959y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(80, this.f52944H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(this.f52945L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f52946M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f52947Q)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f52948T)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f52949U)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52950V)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f52951W)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f52952X))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f52953Y))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f52954Z))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(41, this.f52955a0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15624w1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15624w1 c15624w1 = (C15624w1) abstractC10469w;
        MutableLiveData mutableLiveData = this.f52959y;
        if (mutableLiveData == null ? c15624w1.f52959y != null : !mutableLiveData.equals(c15624w1.f52959y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f52959y);
        }
        String str = this.f52944H;
        if (str == null ? c15624w1.f52944H != null : !str.equals(c15624w1.f52944H)) {
            viewDataBinding.mo11688j0(80, this.f52944H);
        }
        boolean z10 = this.f52945L;
        if (z10 != c15624w1.f52945L) {
            viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str2 = this.f52946M;
        if (str2 == null ? c15624w1.f52946M != null : !str2.equals(c15624w1.f52946M)) {
            viewDataBinding.mo11688j0(26, this.f52946M);
        }
        Integer num = this.f52947Q;
        if (num == null ? c15624w1.f52947Q != null : !num.equals(c15624w1.f52947Q)) {
            viewDataBinding.mo11688j0(323, this.f52947Q);
        }
        EnumC12444i0 enumC12444i0 = this.f52948T;
        if (enumC12444i0 == null ? c15624w1.f52948T != null : !enumC12444i0.equals(c15624w1.f52948T)) {
            viewDataBinding.mo11688j0(28, this.f52948T);
        }
        String str3 = this.f52949U;
        if (str3 == null ? c15624w1.f52949U != null : !str3.equals(c15624w1.f52949U)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f52949U);
        }
        String str4 = this.f52950V;
        if (str4 == null ? c15624w1.f52950V != null : !str4.equals(c15624w1.f52950V)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f52950V);
        }
        Integer num2 = this.f52951W;
        if (num2 == null ? c15624w1.f52951W != null : !num2.equals(c15624w1.f52951W)) {
            viewDataBinding.mo11688j0(131, this.f52951W);
        }
        if (Float.compare(c15624w1.f52952X, this.f52952X) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f52952X));
        }
        boolean z11 = this.f52953Y;
        if (z11 != c15624w1.f52953Y) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
        boolean z12 = this.f52954Z;
        if (z12 != c15624w1.f52954Z) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z12));
        }
        List<C8544u<String, String, String>> list = this.f52955a0;
        List<C8544u<String, String, String>> list2 = c15624w1.f52955a0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(41, this.f52955a0);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        ListenNowEpoxyController.C13077R c13077r = this.f52957l;
        if (c13077r != null) {
            c13077r.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C15624w1, AbstractC10432l.a> interfaceC10411b0 = this.f52956k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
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
        MutableLiveData mutableLiveData;
        String str;
        String str2;
        Integer num;
        EnumC12444i0 enumC12444i0;
        String str3;
        String str4;
        Integer num2;
        List<C8544u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof C15624w1) && super.equals(obj)) {
                C15624w1 c15624w1 = (C15624w1) obj;
                if ((this.f52956k == null) == (c15624w1.f52956k == null)) {
                    if ((this.f52957l == null) == (c15624w1.f52957l == null)) {
                        if ((this.f52958x == null) == (c15624w1.f52958x == null) && ((mutableLiveData = this.f52959y) == null ? c15624w1.f52959y == null : mutableLiveData.equals(c15624w1.f52959y)) && ((str = this.f52944H) == null ? c15624w1.f52944H == null : str.equals(c15624w1.f52944H)) && this.f52945L == c15624w1.f52945L && ((str2 = this.f52946M) == null ? c15624w1.f52946M == null : str2.equals(c15624w1.f52946M)) && ((num = this.f52947Q) == null ? c15624w1.f52947Q == null : num.equals(c15624w1.f52947Q)) && ((enumC12444i0 = this.f52948T) == null ? c15624w1.f52948T == null : enumC12444i0.equals(c15624w1.f52948T)) && ((str3 = this.f52949U) == null ? c15624w1.f52949U == null : str3.equals(c15624w1.f52949U)) && ((str4 = this.f52950V) == null ? c15624w1.f52950V == null : str4.equals(c15624w1.f52950V)) && ((num2 = this.f52951W) == null ? c15624w1.f52951W == null : num2.equals(c15624w1.f52951W)) && Float.compare(c15624w1.f52952X, this.f52952X) == 0 && this.f52953Y == c15624w1.f52953Y && this.f52954Z == c15624w1.f52954Z && ((list = this.f52955a0) == null ? c15624w1.f52955a0 == null : list.equals(c15624w1.f52955a0))) {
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
        int iHashCode = ((((((super.hashCode() * 31) + (this.f52956k != null ? 1 : 0)) * 31) + (this.f52957l != null ? 1 : 0)) * 31) + (this.f52958x == null ? 0 : 1)) * 961;
        MutableLiveData mutableLiveData = this.f52959y;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f52944H;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.f52945L ? 1 : 0)) * 31;
        String str2 = this.f52946M;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f52947Q;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f52948T;
        int iHashCode6 = (iHashCode5 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f52949U;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f52950V;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num2 = this.f52951W;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f52952X;
        int iFloatToIntBits = (((((iHashCode9 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f52953Y ? 1 : 0)) * 31) + (this.f52954Z ? 1 : 0)) * 31;
        List<C8544u<String, String, String>> list = this.f52955a0;
        return iFloatToIntBits + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_a_standard;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridAStandardBindingModel_{imageUrls=" + this.f52959y + ", cloudLibraryId=" + this.f52944H + ", isCloudIdUniversal=" + this.f52945L + ", artworkBGColor=" + this.f52946M + ", placeholderId=" + this.f52947Q + ", artworkShapeType=" + this.f52948T + ", title=" + this.f52949U + ", subtitle=" + this.f52950V + ", entityType=" + this.f52951W + ", imageAspectRatio=" + this.f52952X + ", isFavorite=" + this.f52953Y + ", isExplicit=" + this.f52954Z + ", badgeProfileAttributesList=" + this.f52955a0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C15624w1, AbstractC10432l.a> interfaceC10427i0 = this.f52958x;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
