package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.ArtistEpoxyController;
import p196J4.C2718i1;

/* JADX INFO: renamed from: com.apple.android.music.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12386g0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f44339H;

    /* JADX INFO: renamed from: L */
    public String f44340L;

    /* JADX INFO: renamed from: M */
    public int f44341M;

    /* JADX INFO: renamed from: Q */
    public int f44342Q;

    /* JADX INFO: renamed from: T */
    public String f44343T;

    /* JADX INFO: renamed from: k */
    public C2718i1 f44344k;

    /* JADX INFO: renamed from: l */
    public ArtistEpoxyController.C14012e f44345l;

    /* JADX INFO: renamed from: x */
    public String f44346x;

    /* JADX INFO: renamed from: y */
    public String f44347y;

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((AbstractC10432l.a) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        ArtistEpoxyController.C14012e c14012e = this.f44345l;
        if (c14012e != null) {
            c14012e.mo4045a(this, aVar, f10, f11, i10, i11);
        }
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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f44346x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f44347y)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f44339H)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f44340L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.textColor, Integer.valueOf(this.f44341M))) {
            throw new IllegalStateException("The attribute textColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(192, Integer.valueOf(this.f44342Q))) {
            throw new IllegalStateException("The attribute imageViewVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(20, this.f44343T)) {
            throw new IllegalStateException("The attribute artistBadge was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12386g0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12386g0 c12386g0 = (C12386g0) abstractC10469w;
        String str = this.f44346x;
        if (str == null ? c12386g0.f44346x != null : !str.equals(c12386g0.f44346x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f44346x);
        }
        String str2 = this.f44347y;
        if (str2 == null ? c12386g0.f44347y != null : !str2.equals(c12386g0.f44347y)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f44347y);
        }
        String str3 = this.f44339H;
        if (str3 == null ? c12386g0.f44339H != null : !str3.equals(c12386g0.f44339H)) {
            viewDataBinding.mo11688j0(C13449BR.videoAssetUrl, this.f44339H);
        }
        String str4 = this.f44340L;
        if (str4 == null ? c12386g0.f44340L != null : !str4.equals(c12386g0.f44340L)) {
            viewDataBinding.mo11688j0(26, this.f44340L);
        }
        int i10 = this.f44341M;
        if (i10 != c12386g0.f44341M) {
            viewDataBinding.mo11688j0(C13449BR.textColor, Integer.valueOf(i10));
        }
        int i11 = this.f44342Q;
        if (i11 != c12386g0.f44342Q) {
            viewDataBinding.mo11688j0(192, Integer.valueOf(i11));
        }
        String str5 = this.f44343T;
        String str6 = c12386g0.f44343T;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return;
            }
        } else if (str6 == null) {
            return;
        }
        viewDataBinding.mo11688j0(20, this.f44343T);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2718i1 c2718i1 = this.f44344k;
        if (c2718i1 != null) {
            c2718i1.onModelBound(this, aVar, i10);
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
        String str3;
        String str4;
        String str5;
        if (obj != this) {
            if ((obj instanceof C12386g0) && super.equals(obj)) {
                C12386g0 c12386g0 = (C12386g0) obj;
                if ((this.f44344k == null) == (c12386g0.f44344k == null)) {
                    if ((this.f44345l == null) == (c12386g0.f44345l == null) && ((str = this.f44346x) == null ? c12386g0.f44346x == null : str.equals(c12386g0.f44346x)) && ((str2 = this.f44347y) == null ? c12386g0.f44347y == null : str2.equals(c12386g0.f44347y)) && ((str3 = this.f44339H) == null ? c12386g0.f44339H == null : str3.equals(c12386g0.f44339H)) && ((str4 = this.f44340L) == null ? c12386g0.f44340L == null : str4.equals(c12386g0.f44340L)) && this.f44341M == c12386g0.f44341M && this.f44342Q == c12386g0.f44342Q && ((str5 = this.f44343T) == null ? c12386g0.f44343T == null : str5.equals(c12386g0.f44343T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f44344k != null ? 1 : 0)) * 29791) + (this.f44345l == null ? 0 : 1)) * 31;
        String str = this.f44346x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44347y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44339H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f44340L;
        int iHashCode5 = (((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.f44341M) * 31) + this.f44342Q) * 31;
        String str5 = this.f44343T;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.header_page_h_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "HeaderPageHParamBasicTypesBindingModel_{title=" + this.f44346x + ", imageUrl=" + this.f44347y + ", videoAssetUrl=" + this.f44339H + ", artworkBGColor=" + this.f44340L + ", textColor=" + this.f44341M + ", imageViewVisible=" + this.f44342Q + ", artistBadge=" + this.f44343T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ArtistEpoxyController.C14012e c14012e = this.f44345l;
        if (c14012e != null) {
            c14012e.mo4045a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final /* bridge */ /* synthetic */ void mo2348x(int i10, Object obj) {
    }
}
