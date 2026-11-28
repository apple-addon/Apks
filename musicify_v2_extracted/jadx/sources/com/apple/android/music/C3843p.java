package com.apple.android.music;

import G4.C1138f;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3843p extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f45691H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f45692L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f45693M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f45694Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f45695T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C3843p, AbstractC3235l.a> f45696k;
    public C1138f l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.lifecycle.H<String[]> f45697x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f45698y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrls, this.f45697x)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f45698y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f45691H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f45692L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isAddMusicMode, null)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelectAllChecked, Boolean.valueOf(this.f45693M))) {
            throw new IllegalStateException("The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.numberSongs, this.f45694Q)) {
            throw new IllegalStateException("The attribute numberSongs was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isPlaylist, this.f45695T)) {
            throw new IllegalStateException("The attribute isPlaylist was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3843p)) {
            K(viewDataBinding);
            return;
        }
        C3843p c3843p = (C3843p) abstractC3245w;
        androidx.lifecycle.H<String[]> h3 = this.f45697x;
        if (h3 == null ? c3843p.f45697x != null : !h3.equals(c3843p.f45697x)) {
            viewDataBinding.j0(BR.imageUrls, this.f45697x);
        }
        Integer num = this.f45698y;
        if (num == null ? c3843p.f45698y != null : !num.equals(c3843p.f45698y)) {
            viewDataBinding.j0(26, this.f45698y);
        }
        String str = this.f45691H;
        if (str == null ? c3843p.f45691H != null : !str.equals(c3843p.f45691H)) {
            viewDataBinding.j0(BR.title, this.f45691H);
        }
        String str2 = this.f45692L;
        if (str2 == null ? c3843p.f45692L != null : !str2.equals(c3843p.f45692L)) {
            viewDataBinding.j0(BR.subtitle, this.f45692L);
        }
        boolean z10 = this.f45693M;
        if (z10 != c3843p.f45693M) {
            viewDataBinding.j0(BR.isSelectAllChecked, Boolean.valueOf(z10));
        }
        String str3 = this.f45694Q;
        if (str3 == null ? c3843p.f45694Q != null : !str3.equals(c3843p.f45694Q)) {
            viewDataBinding.j0(BR.numberSongs, this.f45694Q);
        }
        Boolean bool = this.f45695T;
        Boolean bool2 = c3843p.f45695T;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.j0(BR.isPlaylist, this.f45695T);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        if (this.l != null) {
            AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$7(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C3843p, AbstractC3235l.a> b0Var = this.f45696k;
        if (b0Var != null) {
            b0Var.onModelBound(this, aVar, i10);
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
        androidx.lifecycle.H<String[]> h3;
        Integer num;
        String str;
        String str2;
        String str3;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof C3843p) && super.equals(obj)) {
                C3843p c3843p = (C3843p) obj;
                if ((this.f45696k == null) == (c3843p.f45696k == null)) {
                    if ((this.l == null) == (c3843p.l == null) && ((h3 = this.f45697x) == null ? c3843p.f45697x == null : h3.equals(c3843p.f45697x)) && ((num = this.f45698y) == null ? c3843p.f45698y == null : num.equals(c3843p.f45698y)) && ((str = this.f45691H) == null ? c3843p.f45691H == null : str.equals(c3843p.f45691H)) && ((str2 = this.f45692L) == null ? c3843p.f45692L == null : str2.equals(c3843p.f45692L)) && this.f45693M == c3843p.f45693M && ((str3 = this.f45694Q) == null ? c3843p.f45694Q == null : str3.equals(c3843p.f45694Q)) && ((bool = this.f45695T) == null ? c3843p.f45695T == null : bool.equals(c3843p.f45695T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f45696k != null ? 1 : 0)) * 31) + (this.l == null ? 0 : 1)) * 29791;
        androidx.lifecycle.H<String[]> h3 = this.f45697x;
        int iHashCode2 = (iHashCode + (h3 != null ? h3.hashCode() : 0)) * 31;
        Integer num = this.f45698y;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 961;
        String str = this.f45691H;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f45692L;
        int iHashCode5 = (((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 961) + (this.f45693M ? 1 : 0)) * 31;
        String str3 = this.f45694Q;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f45695T;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.added_music_collection_page_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "AddedMusicCollectionPageHeaderBindingModel_{imageUrls=" + this.f45697x + ", artworkBGColor=" + this.f45698y + ", placeholderId=null, title=" + this.f45691H + ", subtitle=" + this.f45692L + ", isAddMusicMode=null, isSelectAllChecked=" + this.f45693M + ", numberSongs=" + this.f45694Q + ", isPlaylist=" + this.f45695T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
