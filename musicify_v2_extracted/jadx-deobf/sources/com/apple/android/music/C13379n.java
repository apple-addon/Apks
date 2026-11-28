package com.apple.android.music;

import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13379n extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Integer f46790H;

    /* JADX INFO: renamed from: L */
    public String f46791L;

    /* JADX INFO: renamed from: M */
    public String f46792M;

    /* JADX INFO: renamed from: Q */
    public String f46793Q;

    /* JADX INFO: renamed from: T */
    public ViewOnClickListenerC10448q0 f46794T;

    /* JADX INFO: renamed from: U */
    public ViewOnClickListenerC10448q0 f46795U;

    /* JADX INFO: renamed from: k */
    public float f46796k;

    /* JADX INFO: renamed from: l */
    public float f46797l;

    /* JADX INFO: renamed from: x */
    public float f46798x;

    /* JADX INFO: renamed from: y */
    public Drawable f46799y;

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
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f46796k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageWidth, Float.valueOf(this.f46797l))) {
            throw new IllegalStateException("The attribute imageWidth was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageHeight, Float.valueOf(this.f46798x))) {
            throw new IllegalStateException("The attribute imageHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(188, this.f46799y)) {
            throw new IllegalStateException("The attribute imageSrc was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(189, this.f46790H)) {
            throw new IllegalStateException("The attribute imageTint was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f46791L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f46792M)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(12, this.f46793Q)) {
            throw new IllegalStateException("The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(8, this.f46794T)) {
            throw new IllegalStateException("The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(112, this.f46795U)) {
            throw new IllegalStateException("The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C13379n)) {
            mo14956K(viewDataBinding);
            return;
        }
        C13379n c13379n = (C13379n) abstractC10469w;
        if (Float.compare(c13379n.f46796k, this.f46796k) != 0) {
            viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f46796k));
        }
        if (Float.compare(c13379n.f46797l, this.f46797l) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageWidth, Float.valueOf(this.f46797l));
        }
        if (Float.compare(c13379n.f46798x, this.f46798x) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageHeight, Float.valueOf(this.f46798x));
        }
        Drawable drawable = this.f46799y;
        if (drawable == null ? c13379n.f46799y != null : !drawable.equals(c13379n.f46799y)) {
            viewDataBinding.mo11688j0(188, this.f46799y);
        }
        Integer num = this.f46790H;
        if (num == null ? c13379n.f46790H != null : !num.equals(c13379n.f46790H)) {
            viewDataBinding.mo11688j0(189, this.f46790H);
        }
        String str = this.f46791L;
        if (str == null ? c13379n.f46791L != null : !str.equals(c13379n.f46791L)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f46791L);
        }
        String str2 = this.f46792M;
        if (str2 == null ? c13379n.f46792M != null : !str2.equals(c13379n.f46792M)) {
            viewDataBinding.mo11688j0(108, this.f46792M);
        }
        String str3 = this.f46793Q;
        if (str3 == null ? c13379n.f46793Q != null : !str3.equals(c13379n.f46793Q)) {
            viewDataBinding.mo11688j0(12, this.f46793Q);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f46794T;
        if ((viewOnClickListenerC10448q0 == null) != (c13379n.f46794T == null)) {
            viewDataBinding.mo11688j0(8, viewOnClickListenerC10448q0);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q1 = this.f46795U;
        if ((viewOnClickListenerC10448q1 == null) != (c13379n.f46795U == null)) {
            viewDataBinding.mo11688j0(112, viewOnClickListenerC10448q1);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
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
        Drawable drawable;
        Integer num;
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if ((obj instanceof C13379n) && super.equals(obj)) {
                C13379n c13379n = (C13379n) obj;
                c13379n.getClass();
                if (Float.compare(c13379n.f46796k, this.f46796k) == 0 && Float.compare(c13379n.f46797l, this.f46797l) == 0 && Float.compare(c13379n.f46798x, this.f46798x) == 0 && ((drawable = this.f46799y) == null ? c13379n.f46799y == null : drawable.equals(c13379n.f46799y)) && ((num = this.f46790H) == null ? c13379n.f46790H == null : num.equals(c13379n.f46790H)) && ((str = this.f46791L) == null ? c13379n.f46791L == null : str.equals(c13379n.f46791L)) && ((str2 = this.f46792M) == null ? c13379n.f46792M == null : str2.equals(c13379n.f46792M)) && ((str3 = this.f46793Q) == null ? c13379n.f46793Q == null : str3.equals(c13379n.f46793Q))) {
                    if ((this.f46794T == null) == (c13379n.f46794T == null)) {
                        if ((this.f46795U == null) != (c13379n.f46795U == null)) {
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
        int iHashCode = super.hashCode() * 28629151;
        float f10 = this.f46796k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f46797l;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
        float f12 = this.f46798x;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
        Drawable drawable = this.f46799y;
        int iHashCode2 = (iFloatToIntBits3 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num = this.f46790H;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f46791L;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f46792M;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f46793Q;
        return ((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f46794T != null ? 1 : 0)) * 31) + (this.f46795U != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.action_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ActionBannerBindingModel_{horizontalMargin=" + this.f46796k + ", imageWidth=" + this.f46797l + ", imageHeight=" + this.f46798x + ", imageSrc=" + this.f46799y + ", imageTint=" + this.f46790H + ", title=" + this.f46791L + ", description=" + this.f46792M + ", actionText=" + this.f46793Q + ", actionClickListener=" + this.f46794T + ", dismissClickListener=" + this.f46795U + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
