package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Integer f38209H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38210L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f38211M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f38212Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f38213T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f38214U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f38215V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Boolean f38216W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Boolean f38217X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f38218Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f38219Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f38220a0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ya.r f38221k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38222x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38223y;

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
        if (!viewDataBinding.j0(26, this.f38222x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, null)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(68, null)) {
            throw new IllegalStateException("The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38223y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, this.f38209H)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38210L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.footnote, null)) {
            throw new IllegalStateException("The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, Integer.valueOf(this.f38211M))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38212Q))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(56, Integer.valueOf(this.f38213T))) {
            throw new IllegalStateException("The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(320, Long.valueOf(this.f38214U))) {
            throw new IllegalStateException("The attribute persistentId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(407, this.f38215V)) {
            throw new IllegalStateException("The attribute songDuration was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isAddMusicMode, this.f38216W)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelected, this.f38217X)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38218Y))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f38219Z))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(240, Boolean.valueOf(this.f38220a0))) {
            throw new IllegalStateException("The attribute isNowPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof T0)) {
            K(viewDataBinding);
            return;
        }
        T0 t9 = (T0) abstractC3245w;
        String str = this.l;
        if (str == null ? t9.l != null : !str.equals(t9.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        String str2 = this.f38222x;
        if (str2 == null ? t9.f38222x != null : !str2.equals(t9.f38222x)) {
            viewDataBinding.j0(26, this.f38222x);
        }
        String str3 = this.f38223y;
        if (str3 == null ? t9.f38223y != null : !str3.equals(t9.f38223y)) {
            viewDataBinding.j0(BR.title, this.f38223y);
        }
        Integer num = this.f38209H;
        if (num == null ? t9.f38209H != null : !num.equals(t9.f38209H)) {
            viewDataBinding.j0(336, this.f38209H);
        }
        String str4 = this.f38210L;
        if (str4 == null ? t9.f38210L != null : !str4.equals(t9.f38210L)) {
            viewDataBinding.j0(BR.subtitle, this.f38210L);
        }
        int i10 = this.f38211M;
        if (i10 != t9.f38211M) {
            viewDataBinding.j0(131, Integer.valueOf(i10));
        }
        if (Float.compare(t9.f38212Q, this.f38212Q) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38212Q));
        }
        int i11 = this.f38213T;
        if (i11 != t9.f38213T) {
            viewDataBinding.j0(56, Integer.valueOf(i11));
        }
        long j10 = this.f38214U;
        if (j10 != t9.f38214U) {
            viewDataBinding.j0(320, Long.valueOf(j10));
        }
        String str5 = this.f38215V;
        if (str5 == null ? t9.f38215V != null : !str5.equals(t9.f38215V)) {
            viewDataBinding.j0(407, this.f38215V);
        }
        Boolean bool = this.f38216W;
        if (bool == null ? t9.f38216W != null : !bool.equals(t9.f38216W)) {
            viewDataBinding.j0(BR.isAddMusicMode, this.f38216W);
        }
        Boolean bool2 = this.f38217X;
        if (bool2 == null ? t9.f38217X != null : !bool2.equals(t9.f38217X)) {
            viewDataBinding.j0(BR.isSelected, this.f38217X);
        }
        boolean z10 = this.f38218Y;
        if (z10 != t9.f38218Y) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f38219Z;
        if (z11 != t9.f38219Z) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38220a0;
        if (z12 != t9.f38220a0) {
            viewDataBinding.j0(240, Boolean.valueOf(z12));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ya.r rVar = this.f38221k;
        if (rVar != null) {
            rVar.onModelBound(this, aVar, i10);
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
        String str5;
        Boolean bool;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof T0) && super.equals(obj)) {
                T0 t9 = (T0) obj;
                if ((this.f38221k == null) == (t9.f38221k == null) && ((str = this.l) == null ? t9.l == null : str.equals(t9.l)) && ((str2 = this.f38222x) == null ? t9.f38222x == null : str2.equals(t9.f38222x)) && ((str3 = this.f38223y) == null ? t9.f38223y == null : str3.equals(t9.f38223y)) && ((num = this.f38209H) == null ? t9.f38209H == null : num.equals(t9.f38209H)) && ((str4 = this.f38210L) == null ? t9.f38210L == null : str4.equals(t9.f38210L)) && this.f38211M == t9.f38211M && Float.compare(t9.f38212Q, this.f38212Q) == 0 && this.f38213T == t9.f38213T && this.f38214U == t9.f38214U && ((str5 = this.f38215V) == null ? t9.f38215V == null : str5.equals(t9.f38215V)) && ((bool = this.f38216W) == null ? t9.f38216W == null : bool.equals(t9.f38216W)) && ((bool2 = this.f38217X) == null ? t9.f38217X == null : bool2.equals(t9.f38217X)) && this.f38218Y == t9.f38218Y && this.f38219Z == t9.f38219Z && this.f38220a0 == t9.f38220a0) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38221k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38222x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 923521;
        String str3 = this.f38223y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.f38209H;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.f38210L;
        int iHashCode6 = (((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 961) + this.f38211M) * 31;
        float f10 = this.f38212Q;
        int iFloatToIntBits = (((iHashCode6 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f38213T) * 31;
        long j10 = this.f38214U;
        int i10 = (iFloatToIntBits + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        String str5 = this.f38215V;
        int iHashCode7 = (i10 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool = this.f38216W;
        int iHashCode8 = (iHashCode7 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f38217X;
        return ((((((iHashCode8 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f38218Y ? 1 : 0)) * 31) + (this.f38219Z ? 1 : 0)) * 31) + (this.f38220a0 ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.room_swiping_chart_list_a2;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "RoomSwipingChartListA2BindingModel_{imageUrl=" + this.l + ", artworkBGColor=" + this.f38222x + ", placeholderId=null, artworkShapeType=null, caption=null, title=" + this.f38223y + ", position=" + this.f38209H + ", subtitle=" + this.f38210L + ", footnote=null, entityType=" + this.f38211M + ", imageAspectRatio=" + this.f38212Q + ", buttonDownloadState=" + this.f38213T + ", persistentId=" + this.f38214U + ", songDuration=" + this.f38215V + ", isAddMusicMode=" + this.f38216W + ", isSelected=" + this.f38217X + ", isExplicit=" + this.f38218Y + ", isFavorite=" + this.f38219Z + ", isNowPlaying=" + this.f38220a0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
