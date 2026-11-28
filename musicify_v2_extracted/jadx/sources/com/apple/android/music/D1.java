package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37946H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f37947L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f37948M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f37949Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Integer f37950T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X8.N f37951k;
    public H6.b l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37952x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f37953y;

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
        H6.b bVar = this.l;
        if (bVar != null) {
            bVar.g(this, aVar, i10);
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
        if (!viewDataBinding.j0(BR.title, this.f37952x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37953y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f37946H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37947L))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f37948M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f37949Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(391, null)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f37950T)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof D1)) {
            K(viewDataBinding);
            return;
        }
        D1 d10 = (D1) abstractC3245w;
        String str = this.f37952x;
        if (str == null ? d10.f37952x != null : !str.equals(d10.f37952x)) {
            viewDataBinding.j0(BR.title, this.f37952x);
        }
        String str2 = this.f37953y;
        if (str2 == null ? d10.f37953y != null : !str2.equals(d10.f37953y)) {
            viewDataBinding.j0(BR.subtitle, this.f37953y);
        }
        String str3 = this.f37946H;
        if (str3 == null ? d10.f37946H != null : !str3.equals(d10.f37946H)) {
            viewDataBinding.j0(108, this.f37946H);
        }
        if (Float.compare(d10.f37947L, this.f37947L) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37947L));
        }
        String str4 = this.f37948M;
        if (str4 == null ? d10.f37948M != null : !str4.equals(d10.f37948M)) {
            viewDataBinding.j0(26, this.f37948M);
        }
        String str5 = this.f37949Q;
        if (str5 == null ? d10.f37949Q != null : !str5.equals(d10.f37949Q)) {
            viewDataBinding.j0(BR.imageUrl, this.f37949Q);
        }
        Integer num = this.f37950T;
        Integer num2 = d10.f37950T;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(323, this.f37950T);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        X8.N n10 = this.f37951k;
        if (n10 != null) {
            n10.onModelBound(this, aVar, i10);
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
            if ((obj instanceof D1) && super.equals(obj)) {
                D1 d10 = (D1) obj;
                if ((this.f37951k == null) == (d10.f37951k == null)) {
                    if ((this.l == null) == (d10.l == null) && ((str = this.f37952x) == null ? d10.f37952x == null : str.equals(d10.f37952x)) && ((str2 = this.f37953y) == null ? d10.f37953y == null : str2.equals(d10.f37953y)) && ((str3 = this.f37946H) == null ? d10.f37946H == null : str3.equals(d10.f37946H)) && Float.compare(d10.f37947L, this.f37947L) == 0 && ((str4 = this.f37948M) == null ? d10.f37948M == null : str4.equals(d10.f37948M)) && ((str5 = this.f37949Q) == null ? d10.f37949Q == null : str5.equals(d10.f37949Q)) && ((num = this.f37950T) == null ? d10.f37950T == null : num.equals(d10.f37950T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f37951k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f37952x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37953y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37946H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        float f10 = this.f37947L;
        int iFloatToIntBits = (iHashCode4 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str4 = this.f37948M;
        int iHashCode5 = (iFloatToIntBits + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f37949Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 961;
        Integer num = this.f37950T;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_large_list_d_multiroom;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingLargeListDMultiroomBindingModel_{position=0, title=" + this.f37952x + ", subtitle=" + this.f37953y + ", description=" + this.f37946H + ", imageAspectRatio=" + this.f37947L + ", artworkBGColor=" + this.f37948M + ", imageUrl=" + this.f37949Q + ", showProviderName=null, placeholderId=" + this.f37950T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        H6.b bVar = this.l;
        if (bVar != null) {
            bVar.g(this, aVar, i10);
        }
    }
}
