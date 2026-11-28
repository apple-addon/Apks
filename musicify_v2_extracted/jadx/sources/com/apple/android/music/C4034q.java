package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4034q extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f47968H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f47969L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f47970M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ArrayList f47971Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f47972k;
    public Boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Integer f47973x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f47974y;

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
        if (!viewDataBinding.j0(BR.isDigitalMaster, Boolean.valueOf(this.f47972k))) {
            throw new IllegalStateException("The attribute isDigitalMaster was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.l)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f47973x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.duration, this.f47974y)) {
            throw new IllegalStateException("The attribute duration was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.releaseDate, this.f47968H)) {
            throw new IllegalStateException("The attribute releaseDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(96, this.f47969L)) {
            throw new IllegalStateException("The attribute copyright was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.numOfItems, this.f47970M)) {
            throw new IllegalStateException("The attribute numOfItems was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.labelViews, this.f47971Q)) {
            throw new IllegalStateException("The attribute labelViews was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C4034q)) {
            K(viewDataBinding);
            return;
        }
        C4034q c4034q = (C4034q) abstractC3245w;
        boolean z10 = this.f47972k;
        if (z10 != c4034q.f47972k) {
            viewDataBinding.j0(BR.isDigitalMaster, Boolean.valueOf(z10));
        }
        Boolean bool = this.l;
        if (bool == null ? c4034q.l != null : !bool.equals(c4034q.l)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.l);
        }
        Integer num = this.f47973x;
        if (num == null ? c4034q.f47973x != null : !num.equals(c4034q.f47973x)) {
            viewDataBinding.j0(26, this.f47973x);
        }
        String str = this.f47974y;
        if (str == null ? c4034q.f47974y != null : !str.equals(c4034q.f47974y)) {
            viewDataBinding.j0(BR.duration, this.f47974y);
        }
        String str2 = this.f47968H;
        if (str2 == null ? c4034q.f47968H != null : !str2.equals(c4034q.f47968H)) {
            viewDataBinding.j0(BR.releaseDate, this.f47968H);
        }
        String str3 = this.f47969L;
        if (str3 == null ? c4034q.f47969L != null : !str3.equals(c4034q.f47969L)) {
            viewDataBinding.j0(96, this.f47969L);
        }
        Integer num2 = this.f47970M;
        if (num2 == null ? c4034q.f47970M != null : !num2.equals(c4034q.f47970M)) {
            viewDataBinding.j0(BR.numOfItems, this.f47970M);
        }
        ArrayList arrayList = this.f47971Q;
        if ((arrayList == null) != (c4034q.f47971Q == null)) {
            viewDataBinding.j0(BR.labelViews, arrayList);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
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
        Boolean bool;
        Integer num;
        String str;
        String str2;
        String str3;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof C4034q) && super.equals(obj)) {
                C4034q c4034q = (C4034q) obj;
                c4034q.getClass();
                if (this.f47972k == c4034q.f47972k && ((bool = this.l) == null ? c4034q.l == null : bool.equals(c4034q.l)) && ((num = this.f47973x) == null ? c4034q.f47973x == null : num.equals(c4034q.f47973x)) && ((str = this.f47974y) == null ? c4034q.f47974y == null : str.equals(c4034q.f47974y)) && ((str2 = this.f47968H) == null ? c4034q.f47968H == null : str2.equals(c4034q.f47968H)) && ((str3 = this.f47969L) == null ? c4034q.f47969L == null : str3.equals(c4034q.f47969L)) && ((num2 = this.f47970M) == null ? c4034q.f47970M == null : num2.equals(c4034q.f47970M))) {
                    if ((this.f47971Q == null) != (c4034q.f47971Q == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 28629151) + (this.f47972k ? 1 : 0)) * 31;
        Boolean bool = this.l;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.f47973x;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f47974y;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f47968H;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f47969L;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f47970M;
        return ((iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f47971Q != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.album_page_footer;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "AlbumPageFooterBindingModel_{isDigitalMaster=" + this.f47972k + ", isDarkArtwork=" + this.l + ", artworkBGColor=" + this.f47973x + ", duration=" + this.f47974y + ", releaseDate=" + this.f47968H + ", copyright=" + this.f47969L + ", numOfItems=" + this.f47970M + ", labelViews=" + this.f47971Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
