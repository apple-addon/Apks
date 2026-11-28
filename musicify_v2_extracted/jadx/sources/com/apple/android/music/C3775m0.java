package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.C4018j;
import com.apple.android.music.profiles.C4019k;

/* JADX INFO: renamed from: com.apple.android.music.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3775m0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f45331H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f45332L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f45333M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f45334Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f45335T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f45336U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f45337V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C4018j f45338k;
    public C4019k l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f45339x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f45340y;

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
        C4019k c4019k = this.l;
        if (c4019k != null) {
            c4019k.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrl, this.f45339x)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f45340y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, this.f45331H)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f45332L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, null)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f45333M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.footnote, null)) {
            throw new IllegalStateException("The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f45334Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f45335T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f45336U))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f45337V))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3775m0)) {
            K(viewDataBinding);
            return;
        }
        C3775m0 c3775m0 = (C3775m0) abstractC3245w;
        String str = this.f45339x;
        if (str == null ? c3775m0.f45339x != null : !str.equals(c3775m0.f45339x)) {
            viewDataBinding.j0(BR.imageUrl, this.f45339x);
        }
        String str2 = this.f45340y;
        if (str2 == null ? c3775m0.f45340y != null : !str2.equals(c3775m0.f45340y)) {
            viewDataBinding.j0(26, this.f45340y);
        }
        String str3 = this.f45331H;
        if (str3 == null ? c3775m0.f45331H != null : !str3.equals(c3775m0.f45331H)) {
            viewDataBinding.j0(68, this.f45331H);
        }
        String str4 = this.f45332L;
        if (str4 == null ? c3775m0.f45332L != null : !str4.equals(c3775m0.f45332L)) {
            viewDataBinding.j0(BR.title, this.f45332L);
        }
        String str5 = this.f45333M;
        if (str5 == null ? c3775m0.f45333M != null : !str5.equals(c3775m0.f45333M)) {
            viewDataBinding.j0(BR.subtitle, this.f45333M);
        }
        Integer num = this.f45334Q;
        if (num == null ? c3775m0.f45334Q != null : !num.equals(c3775m0.f45334Q)) {
            viewDataBinding.j0(131, this.f45334Q);
        }
        if (Float.compare(c3775m0.f45335T, this.f45335T) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f45335T));
        }
        boolean z10 = this.f45336U;
        if (z10 != c3775m0.f45336U) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f45337V;
        if (z11 != c3775m0.f45337V) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4018j c4018j = this.f45338k;
        if (c4018j != null) {
            c4018j.onModelBound(this, aVar, i10);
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
            if ((obj instanceof C3775m0) && super.equals(obj)) {
                C3775m0 c3775m0 = (C3775m0) obj;
                if ((this.f45338k == null) == (c3775m0.f45338k == null)) {
                    if ((this.l == null) == (c3775m0.l == null) && ((str = this.f45339x) == null ? c3775m0.f45339x == null : str.equals(c3775m0.f45339x)) && ((str2 = this.f45340y) == null ? c3775m0.f45340y == null : str2.equals(c3775m0.f45340y)) && ((str3 = this.f45331H) == null ? c3775m0.f45331H == null : str3.equals(c3775m0.f45331H)) && ((str4 = this.f45332L) == null ? c3775m0.f45332L == null : str4.equals(c3775m0.f45332L)) && ((str5 = this.f45333M) == null ? c3775m0.f45333M == null : str5.equals(c3775m0.f45333M)) && ((num = this.f45334Q) == null ? c3775m0.f45334Q == null : num.equals(c3775m0.f45334Q)) && Float.compare(c3775m0.f45335T, this.f45335T) == 0 && this.f45336U == c3775m0.f45336U && this.f45337V == c3775m0.f45337V) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f45338k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        String str = this.f45339x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f45340y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 29791;
        String str3 = this.f45331H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f45332L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 961;
        String str5 = this.f45333M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 961;
        Integer num = this.f45334Q;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        float f10 = this.f45335T;
        return ((((iHashCode7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f45336U ? 1 : 0)) * 31) + (this.f45337V ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.large_list_d3;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "LargeListD3BindingModel_{imageUrl=" + this.f45339x + ", artworkBGColor=" + this.f45340y + ", placeholderId=null, artworkShapeType=null, caption=" + this.f45331H + ", title=" + this.f45332L + ", position=null, subtitle=" + this.f45333M + ", footnote=null, entityType=" + this.f45334Q + ", imageAspectRatio=" + this.f45335T + ", isExplicit=" + this.f45336U + ", isFavorite=" + this.f45337V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4019k c4019k = this.l;
        if (c4019k != null) {
            c4019k.g(this, aVar, i10);
        }
    }
}
