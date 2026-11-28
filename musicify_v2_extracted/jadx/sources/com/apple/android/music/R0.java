package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Integer f38172H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38173L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f38174M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f38175Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f38176T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ya.d f38177k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38178x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f38179y;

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
        if (!viewDataBinding.j0(BR.imageUrl, this.l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38178x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38179y))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38172H)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38173L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38174M)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38175Q))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f38176T))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof R0)) {
            K(viewDataBinding);
            return;
        }
        R0 r10 = (R0) abstractC3245w;
        String str = this.l;
        if (str == null ? r10.l != null : !str.equals(r10.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        String str2 = this.f38178x;
        if (str2 == null ? r10.f38178x != null : !str2.equals(r10.f38178x)) {
            viewDataBinding.j0(BR.title, this.f38178x);
        }
        if (Float.compare(r10.f38179y, this.f38179y) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38179y));
        }
        Integer num = this.f38172H;
        if (num == null ? r10.f38172H != null : !num.equals(r10.f38172H)) {
            viewDataBinding.j0(131, this.f38172H);
        }
        String str3 = this.f38173L;
        if (str3 == null ? r10.f38173L != null : !str3.equals(r10.f38173L)) {
            viewDataBinding.j0(26, this.f38173L);
        }
        Integer num2 = this.f38174M;
        if (num2 == null ? r10.f38174M != null : !num2.equals(r10.f38174M)) {
            viewDataBinding.j0(323, this.f38174M);
        }
        boolean z10 = this.f38175Q;
        if (z10 != r10.f38175Q) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38176T;
        if (z11 != r10.f38176T) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ya.d dVar = this.f38177k;
        if (dVar != null) {
            dVar.onModelBound(this, aVar, i10);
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
        Integer num;
        String str3;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof R0) && super.equals(obj)) {
                R0 r10 = (R0) obj;
                if ((this.f38177k == null) == (r10.f38177k == null) && ((str = this.l) == null ? r10.l == null : str.equals(r10.l)) && ((str2 = this.f38178x) == null ? r10.f38178x == null : str2.equals(r10.f38178x)) && Float.compare(r10.f38179y, this.f38179y) == 0 && ((num = this.f38172H) == null ? r10.f38172H == null : num.equals(r10.f38172H)) && ((str3 = this.f38173L) == null ? r10.f38173L == null : str3.equals(r10.f38173L)) && ((num2 = this.f38174M) == null ? r10.f38174M == null : num2.equals(r10.f38174M)) && this.f38175Q == r10.f38175Q && this.f38176T == r10.f38176T) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38177k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38178x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        float f10 = this.f38179y;
        int iFloatToIntBits = (iHashCode3 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Integer num = this.f38172H;
        int iHashCode4 = (iFloatToIntBits + (num != null ? num.hashCode() : 0)) * 961;
        String str3 = this.f38173L;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f38174M;
        return ((((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f38175Q ? 1 : 0)) * 31) + (this.f38176T ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.room_artist_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "RoomArtistListItemBindingModel_{imageUrl=" + this.l + ", title=" + this.f38178x + ", imageAspectRatio=" + this.f38179y + ", entityType=" + this.f38172H + ", artworkShapeType=null, artworkBGColor=" + this.f38173L + ", placeholderId=" + this.f38174M + ", isExplicit=" + this.f38175Q + ", isFavorite=" + this.f38176T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
