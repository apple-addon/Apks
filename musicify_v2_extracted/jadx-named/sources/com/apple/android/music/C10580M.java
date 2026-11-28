package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10580M extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public ViewOnClickListenerC10448q0 f38697H;

    /* JADX INFO: renamed from: L */
    public ViewOnClickListenerC10448q0 f38698L;

    /* JADX INFO: renamed from: k */
    public float f38699k;

    /* JADX INFO: renamed from: l */
    public String f38700l;

    /* JADX INFO: renamed from: x */
    public String f38701x;

    /* JADX INFO: renamed from: y */
    public String f38702y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f38699k))) {
            throw new IllegalStateException("The attribute horizontalMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38700l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38701x)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(12, this.f38702y)) {
            throw new IllegalStateException("The attribute actionText was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(8, this.f38697H)) {
            throw new IllegalStateException("The attribute actionClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(112, this.f38698L)) {
            throw new IllegalStateException("The attribute dismissClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10580M)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10580M c10580m = (C10580M) abstractC10469w;
        if (Float.compare(c10580m.f38699k, this.f38699k) != 0) {
            viewDataBinding.mo11688j0(C13449BR.horizontalMargin, Float.valueOf(this.f38699k));
        }
        String str = this.f38700l;
        if (str == null ? c10580m.f38700l != null : !str.equals(c10580m.f38700l)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38700l);
        }
        String str2 = this.f38701x;
        if (str2 == null ? c10580m.f38701x != null : !str2.equals(c10580m.f38701x)) {
            viewDataBinding.mo11688j0(108, this.f38701x);
        }
        String str3 = this.f38702y;
        if (str3 == null ? c10580m.f38702y != null : !str3.equals(c10580m.f38702y)) {
            viewDataBinding.mo11688j0(12, this.f38702y);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f38697H;
        if ((viewOnClickListenerC10448q0 == null) != (c10580m.f38697H == null)) {
            viewDataBinding.mo11688j0(8, viewOnClickListenerC10448q0);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q1 = this.f38698L;
        if ((viewOnClickListenerC10448q1 == null) != (c10580m.f38698L == null)) {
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
        String str;
        String str2;
        String str3;
        if (obj != this) {
            if ((obj instanceof C10580M) && super.equals(obj)) {
                C10580M c10580m = (C10580M) obj;
                c10580m.getClass();
                if (Float.compare(c10580m.f38699k, this.f38699k) == 0 && ((str = this.f38700l) == null ? c10580m.f38700l == null : str.equals(c10580m.f38700l)) && ((str2 = this.f38701x) == null ? c10580m.f38701x == null : str2.equals(c10580m.f38701x)) && ((str3 = this.f38702y) == null ? c10580m.f38702y == null : str3.equals(c10580m.f38702y))) {
                    if ((this.f38697H == null) == (c10580m.f38697H == null)) {
                        if ((this.f38698L == null) != (c10580m.f38698L == null)) {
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
        float f10 = this.f38699k;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.f38700l;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38701x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38702y;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f38697H != null ? 1 : 0)) * 31) + (this.f38698L != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.completion_banner;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "CompletionBannerBindingModel_{horizontalMargin=" + this.f38699k + ", title=" + this.f38700l + ", description=" + this.f38701x + ", actionText=" + this.f38702y + ", actionClickListener=" + this.f38697H + ", dismissClickListener=" + this.f38698L + "}" + super.toString();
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
