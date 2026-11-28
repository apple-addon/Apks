package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p485X8.C7719e0;
import p485X8.C7721f0;

/* JADX INFO: renamed from: com.apple.android.music.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10558E1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38568H;

    /* JADX INFO: renamed from: L */
    public float f38569L;

    /* JADX INFO: renamed from: M */
    public String f38570M;

    /* JADX INFO: renamed from: Q */
    public String f38571Q;

    /* JADX INFO: renamed from: T */
    public Integer f38572T;

    /* JADX INFO: renamed from: k */
    public C7719e0 f38573k;

    /* JADX INFO: renamed from: l */
    public C7721f0 f38574l;

    /* JADX INFO: renamed from: x */
    public String f38575x;

    /* JADX INFO: renamed from: y */
    public String f38576y;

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
        C7721f0 c7721f0 = this.f38574l;
        if (c7721f0 != null) {
            c7721f0.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38575x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38576y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38568H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38569L))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38570M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38571Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(391, null)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f38572T)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10558E1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10558E1 c10558e1 = (C10558E1) abstractC10469w;
        String str = this.f38575x;
        if (str == null ? c10558e1.f38575x != null : !str.equals(c10558e1.f38575x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38575x);
        }
        String str2 = this.f38576y;
        if (str2 == null ? c10558e1.f38576y != null : !str2.equals(c10558e1.f38576y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38576y);
        }
        String str3 = this.f38568H;
        if (str3 == null ? c10558e1.f38568H != null : !str3.equals(c10558e1.f38568H)) {
            viewDataBinding.mo11688j0(108, this.f38568H);
        }
        if (Float.compare(c10558e1.f38569L, this.f38569L) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38569L));
        }
        String str4 = this.f38570M;
        if (str4 == null ? c10558e1.f38570M != null : !str4.equals(c10558e1.f38570M)) {
            viewDataBinding.mo11688j0(26, this.f38570M);
        }
        String str5 = this.f38571Q;
        if (str5 == null ? c10558e1.f38571Q != null : !str5.equals(c10558e1.f38571Q)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38571Q);
        }
        Integer num = this.f38572T;
        Integer num2 = c10558e1.f38572T;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(323, this.f38572T);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7719e0 c7719e0 = this.f38573k;
        if (c7719e0 != null) {
            c7719e0.onModelBound(this, aVar, i10);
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
        String str5;
        Integer num;
        if (obj != this) {
            if ((obj instanceof C10558E1) && super.equals(obj)) {
                C10558E1 c10558e1 = (C10558E1) obj;
                if ((this.f38573k == null) == (c10558e1.f38573k == null)) {
                    if ((this.f38574l == null) == (c10558e1.f38574l == null) && ((str = this.f38575x) == null ? c10558e1.f38575x == null : str.equals(c10558e1.f38575x)) && ((str2 = this.f38576y) == null ? c10558e1.f38576y == null : str2.equals(c10558e1.f38576y)) && ((str3 = this.f38568H) == null ? c10558e1.f38568H == null : str3.equals(c10558e1.f38568H)) && Float.compare(c10558e1.f38569L, this.f38569L) == 0 && ((str4 = this.f38570M) == null ? c10558e1.f38570M == null : str4.equals(c10558e1.f38570M)) && ((str5 = this.f38571Q) == null ? c10558e1.f38571Q == null : str5.equals(c10558e1.f38571Q)) && ((num = this.f38572T) == null ? c10558e1.f38572T == null : num.equals(c10558e1.f38572T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38573k != null ? 1 : 0)) * 961) + (this.f38574l == null ? 0 : 1)) * 29791;
        String str = this.f38575x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38576y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38568H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        float f10 = this.f38569L;
        int iFloatToIntBits = (iHashCode4 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str4 = this.f38570M;
        int iHashCode5 = (iFloatToIntBits + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38571Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 961;
        Integer num = this.f38572T;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_large_list_d_multiroom_spotlight_video;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingLargeListDMultiroomSpotlightVideoBindingModel_{position=0, title=" + this.f38575x + ", subtitle=" + this.f38576y + ", description=" + this.f38568H + ", imageAspectRatio=" + this.f38569L + ", artworkBGColor=" + this.f38570M + ", imageUrl=" + this.f38571Q + ", showProviderName=null, placeholderId=" + this.f38572T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7721f0 c7721f0 = this.f38574l;
        if (c7721f0 != null) {
            c7721f0.mo218g(this, aVar, i10);
        }
    }
}
