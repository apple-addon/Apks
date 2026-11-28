package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.playback.C13449BR;
import p006A6.C0080f;
import p792o7.C21117r;

/* JADX INFO: renamed from: com.apple.android.music.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10571J extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f38634H;

    /* JADX INFO: renamed from: k */
    public C21117r f38635k;

    /* JADX INFO: renamed from: l */
    public C0080f f38636l;

    /* JADX INFO: renamed from: x */
    public String f38637x;

    /* JADX INFO: renamed from: y */
    public String f38638y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38637x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38638y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38634H)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10571J)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10571J c10571j = (C10571J) abstractC10469w;
        String str = this.f38637x;
        if (str == null ? c10571j.f38637x != null : !str.equals(c10571j.f38637x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38637x);
        }
        String str2 = this.f38638y;
        if (str2 == null ? c10571j.f38638y != null : !str2.equals(c10571j.f38638y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38638y);
        }
        Boolean bool = this.f38634H;
        Boolean bool2 = c10571j.f38634H;
        if (bool != null) {
            if (bool.equals(bool2)) {
                return;
            }
        } else if (bool2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38634H);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        if (this.f38636l != null) {
            AlbumPageController.buildModelsInternal$lambda$87$lambda$69$lambda$68(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C21117r c21117r = this.f38635k;
        if (c21117r != null) {
            c21117r.onModelBound(this, aVar, i10);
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
        String str;
        String str2;
        Boolean bool;
        if (obj != this) {
            if ((obj instanceof C10571J) && super.equals(obj)) {
                C10571J c10571j = (C10571J) obj;
                if ((this.f38635k == null) == (c10571j.f38635k == null)) {
                    if ((this.f38636l == null) == (c10571j.f38636l == null) && ((str = this.f38637x) == null ? c10571j.f38637x == null : str.equals(c10571j.f38637x)) && ((str2 = this.f38638y) == null ? c10571j.f38638y == null : str2.equals(c10571j.f38638y)) && ((bool = this.f38634H) == null ? c10571j.f38634H == null : bool.equals(c10571j.f38634H))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38635k != null ? 1 : 0)) * 31) + (this.f38636l == null ? 0 : 1)) * 29791;
        String str = this.f38637x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38638y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.f38634H;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.collection_listitem_work;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "CollectionListitemWorkBindingModel_{title=" + this.f38637x + ", subtitle=" + this.f38638y + ", isDarkArtwork=" + this.f38634H + "}" + super.toString();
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
