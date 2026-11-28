package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37964H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f37965L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f37966M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f37967Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Integer f37968T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.e0 f37969k;
    public X8.f0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37970x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f37971y;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        X8.f0 f0Var = this.l;
        if (f0Var != null) {
            f0Var.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(336, 0)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f37970x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37971y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f37964H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37965L))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37966M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f37967Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(391, null)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f37968T)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof E1)) {
            K(viewDataBinding);
            return;
        }
        E1 e10 = (E1) abstractC3245w;
        String str = this.f37970x;
        if (str == null ? e10.f37970x != null : !str.equals(e10.f37970x)) {
            viewDataBinding.j0(BR.title, this.f37970x);
        }
        String str2 = this.f37971y;
        if (str2 == null ? e10.f37971y != null : !str2.equals(e10.f37971y)) {
            viewDataBinding.j0(BR.subtitle, this.f37971y);
        }
        String str3 = this.f37964H;
        if (str3 == null ? e10.f37964H != null : !str3.equals(e10.f37964H)) {
            viewDataBinding.j0(108, this.f37964H);
        }
        if (Float.compare(e10.f37965L, this.f37965L) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37965L));
        }
        String str4 = this.f37966M;
        if (str4 == null ? e10.f37966M != null : !str4.equals(e10.f37966M)) {
            viewDataBinding.j0(26, this.f37966M);
        }
        String str5 = this.f37967Q;
        if (str5 == null ? e10.f37967Q != null : !str5.equals(e10.f37967Q)) {
            viewDataBinding.j0(BR.imageUrl, this.f37967Q);
        }
        Integer num = this.f37968T;
        Integer num2 = e10.f37968T;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(323, this.f37968T);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.e0 e0Var = this.f37969k;
        if (e0Var != null) {
            e0Var.onModelBound(this, aVar, i10);
        }
        B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int i10, Object obj) {
        B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void d(com.airbnb.epoxy.r rVar) {
        rVar.addInternal(this);
        e(rVar);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        if (obj != this) {
            if ((obj instanceof E1) && super.equals(obj)) {
                E1 e10 = (E1) obj;
                if ((this.f37969k == null) == (e10.f37969k == null)) {
                    if ((this.l == null) == (e10.l == null) && ((str = this.f37970x) == null ? e10.f37970x == null : str.equals(e10.f37970x)) && ((str2 = this.f37971y) == null ? e10.f37971y == null : str2.equals(e10.f37971y)) && ((str3 = this.f37964H) == null ? e10.f37964H == null : str3.equals(e10.f37964H)) && Float.compare(e10.f37965L, this.f37965L) == 0 && ((str4 = this.f37966M) == null ? e10.f37966M == null : str4.equals(e10.f37966M)) && ((str5 = this.f37967Q) == null ? e10.f37967Q == null : str5.equals(e10.f37967Q)) && ((num = this.f37968T) == null ? e10.f37968T == null : num.equals(e10.f37968T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f37969k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f37970x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37971y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37964H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        float f10 = this.f37965L;
        int iFloatToIntBits = (iHashCode4 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str4 = this.f37966M;
        int iHashCode5 = (iFloatToIntBits + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f37967Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 961;
        Integer num = this.f37968T;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_large_list_d_multiroom_spotlight_video;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingLargeListDMultiroomSpotlightVideoBindingModel_{position=0, title=" + this.f37970x + ", subtitle=" + this.f37971y + ", description=" + this.f37964H + ", imageAspectRatio=" + this.f37965L + ", artworkBGColor=" + this.f37966M + ", imageUrl=" + this.f37967Q + ", showProviderName=null, placeholderId=" + this.f37968T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.f0 f0Var = this.l;
        if (f0Var != null) {
            f0Var.g(this, aVar, i10);
        }
    }
}
