package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38265H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f38266L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f38267M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f38268Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f38269T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38270U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Boolean f38271V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f38272W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p297o7.t0 f38273k;
    public MutableLiveData l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38274x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f38275y;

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
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrls, this.l)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38274x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38275y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(80, this.f38265H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(this.f38266L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38267M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38268Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38269T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(79, this.f38270U)) {
            throw new IllegalStateException("The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.hasCollab, this.f38271V)) {
            throw new IllegalStateException("The attribute hasCollab was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f38272W))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof Z0)) {
            K(viewDataBinding);
            return;
        }
        Z0 z10 = (Z0) abstractC3245w;
        MutableLiveData mutableLiveData = this.l;
        if (mutableLiveData == null ? z10.l != null : !mutableLiveData.equals(z10.l)) {
            viewDataBinding.j0(BR.imageUrls, this.l);
        }
        String str = this.f38274x;
        if (str == null ? z10.f38274x != null : !str.equals(z10.f38274x)) {
            viewDataBinding.j0(26, this.f38274x);
        }
        Integer num = this.f38275y;
        if (num == null ? z10.f38275y != null : !num.equals(z10.f38275y)) {
            viewDataBinding.j0(323, this.f38275y);
        }
        String str2 = this.f38265H;
        if (str2 == null ? z10.f38265H != null : !str2.equals(z10.f38265H)) {
            viewDataBinding.j0(80, this.f38265H);
        }
        boolean z11 = this.f38266L;
        if (z11 != z10.f38266L) {
            viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(z11));
        }
        Integer num2 = this.f38267M;
        if (num2 == null ? z10.f38267M != null : !num2.equals(z10.f38267M)) {
            viewDataBinding.j0(131, this.f38267M);
        }
        String str3 = this.f38268Q;
        if (str3 == null ? z10.f38268Q != null : !str3.equals(z10.f38268Q)) {
            viewDataBinding.j0(BR.title, this.f38268Q);
        }
        String str4 = this.f38269T;
        if (str4 == null ? z10.f38269T != null : !str4.equals(z10.f38269T)) {
            viewDataBinding.j0(BR.subtitle, this.f38269T);
        }
        com.airbnb.epoxy.q0 q0Var = this.f38270U;
        if ((q0Var == null) != (z10.f38270U == null)) {
            viewDataBinding.j0(79, q0Var);
        }
        Boolean bool = this.f38271V;
        if (bool == null ? z10.f38271V != null : !bool.equals(z10.f38271V)) {
            viewDataBinding.j0(BR.hasCollab, this.f38271V);
        }
        boolean z12 = this.f38272W;
        if (z12 != z10.f38272W) {
            viewDataBinding.j0(224, Boolean.valueOf(z12));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        p297o7.t0 t0Var = this.f38273k;
        if (t0Var != null) {
            t0Var.onModelBound(this, aVar, i10);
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
        MutableLiveData mutableLiveData;
        String str;
        Integer num;
        String str2;
        Integer num2;
        String str3;
        String str4;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof Z0) && super.equals(obj)) {
                Z0 z10 = (Z0) obj;
                if ((this.f38273k == null) == (z10.f38273k == null) && ((mutableLiveData = this.l) == null ? z10.l == null : mutableLiveData.equals(z10.l)) && ((str = this.f38274x) == null ? z10.f38274x == null : str.equals(z10.f38274x)) && ((num = this.f38275y) == null ? z10.f38275y == null : num.equals(z10.f38275y)) && ((str2 = this.f38265H) == null ? z10.f38265H == null : str2.equals(z10.f38265H)) && this.f38266L == z10.f38266L && ((num2 = this.f38267M) == null ? z10.f38267M == null : num2.equals(z10.f38267M)) && ((str3 = this.f38268Q) == null ? z10.f38268Q == null : str3.equals(z10.f38268Q)) && ((str4 = this.f38269T) == null ? z10.f38269T == null : str4.equals(z10.f38269T))) {
                    if ((this.f38270U == null) == (z10.f38270U == null) && ((bool = this.f38271V) == null ? z10.f38271V == null : bool.equals(z10.f38271V)) && this.f38272W == z10.f38272W) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38273k != null ? 1 : 0)) * 923521;
        MutableLiveData mutableLiveData = this.l;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f38274x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f38275y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f38265H;
        int iHashCode5 = (((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f38266L ? 1 : 0)) * 31;
        Integer num2 = this.f38267M;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str3 = this.f38268Q;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38269T;
        int iHashCode8 = (((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f38270U == null ? 0 : 1)) * 31;
        Boolean bool = this.f38271V;
        return ((iHashCode8 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f38272W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.select_playlist_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SelectPlaylistListItemBindingModel_{imageUrls=" + this.l + ", artworkBGColor=" + this.f38274x + ", placeholderId=" + this.f38275y + ", cloudLibraryId=" + this.f38265H + ", isCloudIdUniversal=" + this.f38266L + ", entityType=" + this.f38267M + ", title=" + this.f38268Q + ", subtitle=" + this.f38269T + ", clickListener=" + this.f38270U + ", hasCollab=" + this.f38271V + ", isFavorite=" + this.f38272W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
