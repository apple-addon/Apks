package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;
import p792o7.C21122t0;

/* JADX INFO: renamed from: com.apple.android.music.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10606Z0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f39427H;

    /* JADX INFO: renamed from: L */
    public boolean f39428L;

    /* JADX INFO: renamed from: M */
    public Integer f39429M;

    /* JADX INFO: renamed from: Q */
    public String f39430Q;

    /* JADX INFO: renamed from: T */
    public String f39431T;

    /* JADX INFO: renamed from: U */
    public ViewOnClickListenerC10448q0 f39432U;

    /* JADX INFO: renamed from: V */
    public Boolean f39433V;

    /* JADX INFO: renamed from: W */
    public boolean f39434W;

    /* JADX INFO: renamed from: k */
    public C21122t0 f39435k;

    /* JADX INFO: renamed from: l */
    public MutableLiveData f39436l;

    /* JADX INFO: renamed from: x */
    public String f39437x;

    /* JADX INFO: renamed from: y */
    public Integer f39438y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f39436l)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f39437x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f39438y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(80, this.f39427H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(this.f39428L))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f39429M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39430Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39431T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(79, this.f39432U)) {
            throw new IllegalStateException("The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.hasCollab, this.f39433V)) {
            throw new IllegalStateException("The attribute hasCollab was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f39434W))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10606Z0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10606Z0 c10606z0 = (C10606Z0) abstractC10469w;
        MutableLiveData mutableLiveData = this.f39436l;
        if (mutableLiveData == null ? c10606z0.f39436l != null : !mutableLiveData.equals(c10606z0.f39436l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f39436l);
        }
        String str = this.f39437x;
        if (str == null ? c10606z0.f39437x != null : !str.equals(c10606z0.f39437x)) {
            viewDataBinding.mo11688j0(26, this.f39437x);
        }
        Integer num = this.f39438y;
        if (num == null ? c10606z0.f39438y != null : !num.equals(c10606z0.f39438y)) {
            viewDataBinding.mo11688j0(323, this.f39438y);
        }
        String str2 = this.f39427H;
        if (str2 == null ? c10606z0.f39427H != null : !str2.equals(c10606z0.f39427H)) {
            viewDataBinding.mo11688j0(80, this.f39427H);
        }
        boolean z10 = this.f39428L;
        if (z10 != c10606z0.f39428L) {
            viewDataBinding.mo11688j0(C13449BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        Integer num2 = this.f39429M;
        if (num2 == null ? c10606z0.f39429M != null : !num2.equals(c10606z0.f39429M)) {
            viewDataBinding.mo11688j0(131, this.f39429M);
        }
        String str3 = this.f39430Q;
        if (str3 == null ? c10606z0.f39430Q != null : !str3.equals(c10606z0.f39430Q)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39430Q);
        }
        String str4 = this.f39431T;
        if (str4 == null ? c10606z0.f39431T != null : !str4.equals(c10606z0.f39431T)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39431T);
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f39432U;
        if ((viewOnClickListenerC10448q0 == null) != (c10606z0.f39432U == null)) {
            viewDataBinding.mo11688j0(79, viewOnClickListenerC10448q0);
        }
        Boolean bool = this.f39433V;
        if (bool == null ? c10606z0.f39433V != null : !bool.equals(c10606z0.f39433V)) {
            viewDataBinding.mo11688j0(C13449BR.hasCollab, this.f39433V);
        }
        boolean z11 = this.f39434W;
        if (z11 != c10606z0.f39434W) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C21122t0 c21122t0 = this.f39435k;
        if (c21122t0 != null) {
            c21122t0.onModelBound(this, aVar, i10);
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
        Integer num;
        String str2;
        Integer num2;
        String str3;
        String str4;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof C10606Z0) && super.equals(obj)) {
                C10606Z0 c10606z0 = (C10606Z0) obj;
                if ((this.f39435k == null) == (c10606z0.f39435k == null) && ((mutableLiveData = this.f39436l) == null ? c10606z0.f39436l == null : mutableLiveData.equals(c10606z0.f39436l)) && ((str = this.f39437x) == null ? c10606z0.f39437x == null : str.equals(c10606z0.f39437x)) && ((num = this.f39438y) == null ? c10606z0.f39438y == null : num.equals(c10606z0.f39438y)) && ((str2 = this.f39427H) == null ? c10606z0.f39427H == null : str2.equals(c10606z0.f39427H)) && this.f39428L == c10606z0.f39428L && ((num2 = this.f39429M) == null ? c10606z0.f39429M == null : num2.equals(c10606z0.f39429M)) && ((str3 = this.f39430Q) == null ? c10606z0.f39430Q == null : str3.equals(c10606z0.f39430Q)) && ((str4 = this.f39431T) == null ? c10606z0.f39431T == null : str4.equals(c10606z0.f39431T))) {
                    if ((this.f39432U == null) == (c10606z0.f39432U == null) && ((bool = this.f39433V) == null ? c10606z0.f39433V == null : bool.equals(c10606z0.f39433V)) && this.f39434W == c10606z0.f39434W) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f39435k != null ? 1 : 0)) * 923521;
        MutableLiveData mutableLiveData = this.f39436l;
        int iHashCode2 = (iHashCode + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str = this.f39437x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f39438y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f39427H;
        int iHashCode5 = (((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f39428L ? 1 : 0)) * 31;
        Integer num2 = this.f39429M;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str3 = this.f39430Q;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f39431T;
        int iHashCode8 = (((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f39432U == null ? 0 : 1)) * 31;
        Boolean bool = this.f39433V;
        return ((iHashCode8 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f39434W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.select_playlist_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SelectPlaylistListItemBindingModel_{imageUrls=" + this.f39436l + ", artworkBGColor=" + this.f39437x + ", placeholderId=" + this.f39438y + ", cloudLibraryId=" + this.f39427H + ", isCloudIdUniversal=" + this.f39428L + ", entityType=" + this.f39429M + ", title=" + this.f39430Q + ", subtitle=" + this.f39431T + ", clickListener=" + this.f39432U + ", hasCollab=" + this.f39433V + ", isFavorite=" + this.f39434W + "}" + super.toString();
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
