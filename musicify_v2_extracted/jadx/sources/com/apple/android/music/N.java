package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.C4031x;
import com.apple.android.music.profiles.C4032y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38102H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38103L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f38104M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C4031x f38105k;
    public C4032y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38107y;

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
        C4032y c4032y = this.l;
        if (c4032y != null) {
            c4032y.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.title, this.f38106x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38107y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.month, this.f38102H)) {
            throw new IllegalStateException("The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(103, this.f38103L)) {
            throw new IllegalStateException("The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, this.f38104M)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof N)) {
            K(viewDataBinding);
            return;
        }
        N n10 = (N) abstractC3245w;
        String str = this.f38106x;
        if (str == null ? n10.f38106x != null : !str.equals(n10.f38106x)) {
            viewDataBinding.j0(BR.title, this.f38106x);
        }
        String str2 = this.f38107y;
        if (str2 == null ? n10.f38107y != null : !str2.equals(n10.f38107y)) {
            viewDataBinding.j0(BR.subtitle, this.f38107y);
        }
        String str3 = this.f38102H;
        if (str3 == null ? n10.f38102H != null : !str3.equals(n10.f38102H)) {
            viewDataBinding.j0(BR.month, this.f38102H);
        }
        String str4 = this.f38103L;
        if (str4 == null ? n10.f38103L != null : !str4.equals(n10.f38103L)) {
            viewDataBinding.j0(103, this.f38103L);
        }
        Integer num = this.f38104M;
        Integer num2 = n10.f38104M;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(336, this.f38104M);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4031x c4031x = this.f38105k;
        if (c4031x != null) {
            c4031x.onModelBound(this, aVar, i10);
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
        Integer num;
        if (obj != this) {
            if ((obj instanceof N) && super.equals(obj)) {
                N n10 = (N) obj;
                if ((this.f38105k == null) == (n10.f38105k == null)) {
                    if ((this.l == null) == (n10.l == null) && ((str = this.f38106x) == null ? n10.f38106x == null : str.equals(n10.f38106x)) && ((str2 = this.f38107y) == null ? n10.f38107y == null : str2.equals(n10.f38107y)) && ((str3 = this.f38102H) == null ? n10.f38102H == null : str3.equals(n10.f38102H)) && ((str4 = this.f38103L) == null ? n10.f38103L == null : str4.equals(n10.f38103L)) && ((num = this.f38104M) == null ? n10.f38104M == null : num.equals(n10.f38104M))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38105k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f38106x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38107y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38102H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38103L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f38104M;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.concert_layout_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ConcertLayoutItemBindingModel_{title=" + this.f38106x + ", subtitle=" + this.f38107y + ", month=" + this.f38102H + ", day=" + this.f38103L + ", position=" + this.f38104M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4032y c4032y = this.l;
        if (c4032y != null) {
            c4032y.g(this, aVar, i10);
        }
    }
}
