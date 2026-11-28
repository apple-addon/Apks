package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.playback.C13449BR;
import p134G4.C1524f;

/* JADX INFO: renamed from: com.apple.android.music.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13446p extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f46941H;

    /* JADX INFO: renamed from: L */
    public String f46942L;

    /* JADX INFO: renamed from: M */
    public boolean f46943M;

    /* JADX INFO: renamed from: Q */
    public String f46944Q;

    /* JADX INFO: renamed from: T */
    public Boolean f46945T;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C13446p, AbstractC10432l.a> f46946k;

    /* JADX INFO: renamed from: l */
    public C1524f f46947l;

    /* JADX INFO: renamed from: x */
    public AbstractC9138H<String[]> f46948x;

    /* JADX INFO: renamed from: y */
    public Integer f46949y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f46948x)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f46949y)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f46941H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f46942L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isAddMusicMode, null)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelectAllChecked, Boolean.valueOf(this.f46943M))) {
            throw new IllegalStateException("The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.numberSongs, this.f46944Q)) {
            throw new IllegalStateException("The attribute numberSongs was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isPlaylist, this.f46945T)) {
            throw new IllegalStateException("The attribute isPlaylist was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C13446p)) {
            mo14956K(viewDataBinding);
            return;
        }
        C13446p c13446p = (C13446p) abstractC10469w;
        AbstractC9138H<String[]> abstractC9138H = this.f46948x;
        if (abstractC9138H == null ? c13446p.f46948x != null : !abstractC9138H.equals(c13446p.f46948x)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f46948x);
        }
        Integer num = this.f46949y;
        if (num == null ? c13446p.f46949y != null : !num.equals(c13446p.f46949y)) {
            viewDataBinding.mo11688j0(26, this.f46949y);
        }
        String str = this.f46941H;
        if (str == null ? c13446p.f46941H != null : !str.equals(c13446p.f46941H)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f46941H);
        }
        String str2 = this.f46942L;
        if (str2 == null ? c13446p.f46942L != null : !str2.equals(c13446p.f46942L)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f46942L);
        }
        boolean z10 = this.f46943M;
        if (z10 != c13446p.f46943M) {
            viewDataBinding.mo11688j0(C13449BR.isSelectAllChecked, Boolean.valueOf(z10));
        }
        String str3 = this.f46944Q;
        if (str3 == null ? c13446p.f46944Q != null : !str3.equals(c13446p.f46944Q)) {
            viewDataBinding.mo11688j0(C13449BR.numberSongs, this.f46944Q);
        }
        Boolean bool = this.f46945T;
        Boolean bool2 = c13446p.f46945T;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.isPlaylist, this.f46945T);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        if (this.f46947l != null) {
            AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$7(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C13446p, AbstractC10432l.a> interfaceC10411b0 = this.f46946k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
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
        AbstractC9138H<String[]> abstractC9138H;
        Integer num;
        String str;
        String str2;
        String str3;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof C13446p) && super.equals(obj)) {
                C13446p c13446p = (C13446p) obj;
                if ((this.f46946k == null) == (c13446p.f46946k == null)) {
                    if ((this.f46947l == null) == (c13446p.f46947l == null) && ((abstractC9138H = this.f46948x) == null ? c13446p.f46948x == null : abstractC9138H.equals(c13446p.f46948x)) && ((num = this.f46949y) == null ? c13446p.f46949y == null : num.equals(c13446p.f46949y)) && ((str = this.f46941H) == null ? c13446p.f46941H == null : str.equals(c13446p.f46941H)) && ((str2 = this.f46942L) == null ? c13446p.f46942L == null : str2.equals(c13446p.f46942L)) && this.f46943M == c13446p.f46943M && ((str3 = this.f46944Q) == null ? c13446p.f46944Q == null : str3.equals(c13446p.f46944Q)) && ((bool = this.f46945T) == null ? c13446p.f46945T == null : bool.equals(c13446p.f46945T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f46946k != null ? 1 : 0)) * 31) + (this.f46947l == null ? 0 : 1)) * 29791;
        AbstractC9138H<String[]> abstractC9138H = this.f46948x;
        int iHashCode2 = (iHashCode + (abstractC9138H != null ? abstractC9138H.hashCode() : 0)) * 31;
        Integer num = this.f46949y;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 961;
        String str = this.f46941H;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f46942L;
        int iHashCode5 = (((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 961) + (this.f46943M ? 1 : 0)) * 31;
        String str3 = this.f46944Q;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.f46945T;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.added_music_collection_page_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "AddedMusicCollectionPageHeaderBindingModel_{imageUrls=" + this.f46948x + ", artworkBGColor=" + this.f46949y + ", placeholderId=null, title=" + this.f46941H + ", subtitle=" + this.f46942L + ", isAddMusicMode=null, isSelectAllChecked=" + this.f46943M + ", numberSongs=" + this.f46944Q + ", isPlaylist=" + this.f46945T + "}" + super.toString();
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
