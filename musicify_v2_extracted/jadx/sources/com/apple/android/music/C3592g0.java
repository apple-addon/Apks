package com.apple.android.music;

import J4.C1411i1;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.ArtistEpoxyController;

/* JADX INFO: renamed from: com.apple.android.music.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3592g0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f43125H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f43126L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f43127M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f43128Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f43129T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C1411i1 f43130k;
    public ArtistEpoxyController.e l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f43131x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f43132y;

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((AbstractC3235l.a) obj);
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        ArtistEpoxyController.e eVar = this.l;
        if (eVar != null) {
            eVar.a(this, aVar, f10, f11, i10, i11);
        }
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
        if (!viewDataBinding.j0(BR.title, this.f43131x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f43132y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f43125H)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f43126L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.textColor, Integer.valueOf(this.f43127M))) {
            throw new IllegalStateException("The attribute textColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(192, Integer.valueOf(this.f43128Q))) {
            throw new IllegalStateException("The attribute imageViewVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(20, this.f43129T)) {
            throw new IllegalStateException("The attribute artistBadge was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3592g0)) {
            K(viewDataBinding);
            return;
        }
        C3592g0 c3592g0 = (C3592g0) abstractC3245w;
        String str = this.f43131x;
        if (str == null ? c3592g0.f43131x != null : !str.equals(c3592g0.f43131x)) {
            viewDataBinding.j0(BR.title, this.f43131x);
        }
        String str2 = this.f43132y;
        if (str2 == null ? c3592g0.f43132y != null : !str2.equals(c3592g0.f43132y)) {
            viewDataBinding.j0(BR.imageUrl, this.f43132y);
        }
        String str3 = this.f43125H;
        if (str3 == null ? c3592g0.f43125H != null : !str3.equals(c3592g0.f43125H)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f43125H);
        }
        String str4 = this.f43126L;
        if (str4 == null ? c3592g0.f43126L != null : !str4.equals(c3592g0.f43126L)) {
            viewDataBinding.j0(26, this.f43126L);
        }
        int i10 = this.f43127M;
        if (i10 != c3592g0.f43127M) {
            viewDataBinding.j0(BR.textColor, Integer.valueOf(i10));
        }
        int i11 = this.f43128Q;
        if (i11 != c3592g0.f43128Q) {
            viewDataBinding.j0(192, Integer.valueOf(i11));
        }
        String str5 = this.f43129T;
        String str6 = c3592g0.f43129T;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return;
            }
        } else if (str6 == null) {
            return;
        }
        viewDataBinding.j0(20, this.f43129T);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C1411i1 c1411i1 = this.f43130k;
        if (c1411i1 != null) {
            c1411i1.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C3592g0) && super.equals(obj)) {
                C3592g0 c3592g0 = (C3592g0) obj;
                if ((this.f43130k == null) == (c3592g0.f43130k == null)) {
                    if ((this.l == null) == (c3592g0.l == null) && ((str = this.f43131x) == null ? c3592g0.f43131x == null : str.equals(c3592g0.f43131x)) && ((str2 = this.f43132y) == null ? c3592g0.f43132y == null : str2.equals(c3592g0.f43132y)) && ((str3 = this.f43125H) == null ? c3592g0.f43125H == null : str3.equals(c3592g0.f43125H)) && ((str4 = this.f43126L) == null ? c3592g0.f43126L == null : str4.equals(c3592g0.f43126L)) && this.f43127M == c3592g0.f43127M && this.f43128Q == c3592g0.f43128Q && ((str5 = this.f43129T) == null ? c3592g0.f43129T == null : str5.equals(c3592g0.f43129T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f43130k != null ? 1 : 0)) * 29791) + (this.l == null ? 0 : 1)) * 31;
        String str = this.f43131x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43132y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f43125H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f43126L;
        int iHashCode5 = (((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.f43127M) * 31) + this.f43128Q) * 31;
        String str5 = this.f43129T;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.header_page_h_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "HeaderPageHParamBasicTypesBindingModel_{title=" + this.f43131x + ", imageUrl=" + this.f43132y + ", videoAssetUrl=" + this.f43125H + ", artworkBGColor=" + this.f43126L + ", textColor=" + this.f43127M + ", imageViewVisible=" + this.f43128Q + ", artistBadge=" + this.f43129T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ArtistEpoxyController.e eVar = this.l;
        if (eVar != null) {
            eVar.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
