package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p973ya.C25352d;

/* JADX INFO: renamed from: com.apple.android.music.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10590R0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Integer f39323H;

    /* JADX INFO: renamed from: L */
    public String f39324L;

    /* JADX INFO: renamed from: M */
    public Integer f39325M;

    /* JADX INFO: renamed from: Q */
    public boolean f39326Q;

    /* JADX INFO: renamed from: T */
    public boolean f39327T;

    /* JADX INFO: renamed from: k */
    public C25352d f39328k;

    /* JADX INFO: renamed from: l */
    public String f39329l;

    /* JADX INFO: renamed from: x */
    public String f39330x;

    /* JADX INFO: renamed from: y */
    public float f39331y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39329l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39330x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39331y))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f39323H)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f39324L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f39325M)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f39326Q))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(224, Boolean.valueOf(this.f39327T))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10590R0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10590R0 c10590r0 = (C10590R0) abstractC10469w;
        String str = this.f39329l;
        if (str == null ? c10590r0.f39329l != null : !str.equals(c10590r0.f39329l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39329l);
        }
        String str2 = this.f39330x;
        if (str2 == null ? c10590r0.f39330x != null : !str2.equals(c10590r0.f39330x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39330x);
        }
        if (Float.compare(c10590r0.f39331y, this.f39331y) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39331y));
        }
        Integer num = this.f39323H;
        if (num == null ? c10590r0.f39323H != null : !num.equals(c10590r0.f39323H)) {
            viewDataBinding.mo11688j0(131, this.f39323H);
        }
        String str3 = this.f39324L;
        if (str3 == null ? c10590r0.f39324L != null : !str3.equals(c10590r0.f39324L)) {
            viewDataBinding.mo11688j0(26, this.f39324L);
        }
        Integer num2 = this.f39325M;
        if (num2 == null ? c10590r0.f39325M != null : !num2.equals(c10590r0.f39325M)) {
            viewDataBinding.mo11688j0(323, this.f39325M);
        }
        boolean z10 = this.f39326Q;
        if (z10 != c10590r0.f39326Q) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f39327T;
        if (z11 != c10590r0.f39327T) {
            viewDataBinding.mo11688j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C25352d c25352d = this.f39328k;
        if (c25352d != null) {
            c25352d.onModelBound(this, aVar, i10);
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
        Integer num;
        String str3;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof C10590R0) && super.equals(obj)) {
                C10590R0 c10590r0 = (C10590R0) obj;
                if ((this.f39328k == null) == (c10590r0.f39328k == null) && ((str = this.f39329l) == null ? c10590r0.f39329l == null : str.equals(c10590r0.f39329l)) && ((str2 = this.f39330x) == null ? c10590r0.f39330x == null : str2.equals(c10590r0.f39330x)) && Float.compare(c10590r0.f39331y, this.f39331y) == 0 && ((num = this.f39323H) == null ? c10590r0.f39323H == null : num.equals(c10590r0.f39323H)) && ((str3 = this.f39324L) == null ? c10590r0.f39324L == null : str3.equals(c10590r0.f39324L)) && ((num2 = this.f39325M) == null ? c10590r0.f39325M == null : num2.equals(c10590r0.f39325M)) && this.f39326Q == c10590r0.f39326Q && this.f39327T == c10590r0.f39327T) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f39328k != null ? 1 : 0)) * 923521;
        String str = this.f39329l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f39330x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        float f10 = this.f39331y;
        int iFloatToIntBits = (iHashCode3 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Integer num = this.f39323H;
        int iHashCode4 = (iFloatToIntBits + (num != null ? num.hashCode() : 0)) * 961;
        String str3 = this.f39324L;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f39325M;
        return ((((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f39326Q ? 1 : 0)) * 31) + (this.f39327T ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.room_artist_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "RoomArtistListItemBindingModel_{imageUrl=" + this.f39329l + ", title=" + this.f39330x + ", imageAspectRatio=" + this.f39331y + ", entityType=" + this.f39323H + ", artworkShapeType=null, artworkBGColor=" + this.f39324L + ", placeholderId=" + this.f39325M + ", isExplicit=" + this.f39326Q + ", isFavorite=" + this.f39327T + "}" + super.toString();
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
