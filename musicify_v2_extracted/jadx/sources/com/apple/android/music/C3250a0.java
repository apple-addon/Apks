package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.C4013e;
import com.apple.android.music.profiles.C4033z;

/* JADX INFO: renamed from: com.apple.android.music.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3250a0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38281H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Integer f38282L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38283M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f38284Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f38285T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f38286U;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C4033z f38287k;
    public C4013e l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38289y;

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
        C4013e c4013e = this.l;
        if (c4013e != null) {
            c4013e.g(this, aVar, i10);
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
        if (!viewDataBinding.j0(BR.title, this.f38288x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38289y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38281H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38282L)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f38283M)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38284Q))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f38285T))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38286U))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3250a0)) {
            K(viewDataBinding);
            return;
        }
        C3250a0 c3250a0 = (C3250a0) abstractC3245w;
        String str = this.f38288x;
        if (str == null ? c3250a0.f38288x != null : !str.equals(c3250a0.f38288x)) {
            viewDataBinding.j0(BR.title, this.f38288x);
        }
        String str2 = this.f38289y;
        if (str2 == null ? c3250a0.f38289y != null : !str2.equals(c3250a0.f38289y)) {
            viewDataBinding.j0(BR.subtitle, this.f38289y);
        }
        String str3 = this.f38281H;
        if (str3 == null ? c3250a0.f38281H != null : !str3.equals(c3250a0.f38281H)) {
            viewDataBinding.j0(108, this.f38281H);
        }
        Integer num = this.f38282L;
        if (num == null ? c3250a0.f38282L != null : !num.equals(c3250a0.f38282L)) {
            viewDataBinding.j0(131, this.f38282L);
        }
        String str4 = this.f38283M;
        if (str4 == null ? c3250a0.f38283M != null : !str4.equals(c3250a0.f38283M)) {
            viewDataBinding.j0(BR.imageUrl, this.f38283M);
        }
        if (Float.compare(c3250a0.f38284Q, this.f38284Q) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38284Q));
        }
        boolean z10 = this.f38285T;
        if (z10 != c3250a0.f38285T) {
            viewDataBinding.j0(224, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38286U;
        if (z11 != c3250a0.f38286U) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4033z c4033z = this.f38287k;
        if (c4033z != null) {
            c4033z.onModelBound(this, aVar, i10);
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
        Integer num;
        String str4;
        if (obj != this) {
            if ((obj instanceof C3250a0) && super.equals(obj)) {
                C3250a0 c3250a0 = (C3250a0) obj;
                if ((this.f38287k == null) == (c3250a0.f38287k == null)) {
                    if ((this.l == null) == (c3250a0.l == null) && ((str = this.f38288x) == null ? c3250a0.f38288x == null : str.equals(c3250a0.f38288x)) && ((str2 = this.f38289y) == null ? c3250a0.f38289y == null : str2.equals(c3250a0.f38289y)) && ((str3 = this.f38281H) == null ? c3250a0.f38281H == null : str3.equals(c3250a0.f38281H)) && ((num = this.f38282L) == null ? c3250a0.f38282L == null : num.equals(c3250a0.f38282L)) && ((str4 = this.f38283M) == null ? c3250a0.f38283M == null : str4.equals(c3250a0.f38283M)) && Float.compare(c3250a0.f38284Q, this.f38284Q) == 0 && this.f38285T == c3250a0.f38285T && this.f38286U == c3250a0.f38286U) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38287k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f38288x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38289y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38281H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.f38282L;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.f38283M;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        float f10 = this.f38284Q;
        return ((((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f38285T ? 1 : 0)) * 31) + (this.f38286U ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.feature_list_b;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "FeatureListBBindingModel_{position=0, title=" + this.f38288x + ", subtitle=" + this.f38289y + ", description=" + this.f38281H + ", entityType=" + this.f38282L + ", imageUrl=" + this.f38283M + ", imageAspectRatio=" + this.f38284Q + ", isFavorite=" + this.f38285T + ", isExplicit=" + this.f38286U + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4013e c4013e = this.l;
        if (c4013e != null) {
            c4013e.g(this, aVar, i10);
        }
    }
}
