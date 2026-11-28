package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14176q extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f49263H;

    /* JADX INFO: renamed from: L */
    public String f49264L;

    /* JADX INFO: renamed from: M */
    public Integer f49265M;

    /* JADX INFO: renamed from: Q */
    public ArrayList f49266Q;

    /* JADX INFO: renamed from: k */
    public boolean f49267k;

    /* JADX INFO: renamed from: l */
    public Boolean f49268l;

    /* JADX INFO: renamed from: x */
    public Integer f49269x;

    /* JADX INFO: renamed from: y */
    public String f49270y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.isDigitalMaster, Boolean.valueOf(this.f49267k))) {
            throw new IllegalStateException("The attribute isDigitalMaster was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f49268l)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f49269x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.duration, this.f49270y)) {
            throw new IllegalStateException("The attribute duration was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.releaseDate, this.f49263H)) {
            throw new IllegalStateException("The attribute releaseDate was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(96, this.f49264L)) {
            throw new IllegalStateException("The attribute copyright was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.numOfItems, this.f49265M)) {
            throw new IllegalStateException("The attribute numOfItems was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.labelViews, this.f49266Q)) {
            throw new IllegalStateException("The attribute labelViews was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C14176q)) {
            mo14956K(viewDataBinding);
            return;
        }
        C14176q c14176q = (C14176q) abstractC10469w;
        boolean z10 = this.f49267k;
        if (z10 != c14176q.f49267k) {
            viewDataBinding.mo11688j0(C13449BR.isDigitalMaster, Boolean.valueOf(z10));
        }
        Boolean bool = this.f49268l;
        if (bool == null ? c14176q.f49268l != null : !bool.equals(c14176q.f49268l)) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f49268l);
        }
        Integer num = this.f49269x;
        if (num == null ? c14176q.f49269x != null : !num.equals(c14176q.f49269x)) {
            viewDataBinding.mo11688j0(26, this.f49269x);
        }
        String str = this.f49270y;
        if (str == null ? c14176q.f49270y != null : !str.equals(c14176q.f49270y)) {
            viewDataBinding.mo11688j0(C13449BR.duration, this.f49270y);
        }
        String str2 = this.f49263H;
        if (str2 == null ? c14176q.f49263H != null : !str2.equals(c14176q.f49263H)) {
            viewDataBinding.mo11688j0(C13449BR.releaseDate, this.f49263H);
        }
        String str3 = this.f49264L;
        if (str3 == null ? c14176q.f49264L != null : !str3.equals(c14176q.f49264L)) {
            viewDataBinding.mo11688j0(96, this.f49264L);
        }
        Integer num2 = this.f49265M;
        if (num2 == null ? c14176q.f49265M != null : !num2.equals(c14176q.f49265M)) {
            viewDataBinding.mo11688j0(C13449BR.numOfItems, this.f49265M);
        }
        ArrayList arrayList = this.f49266Q;
        if ((arrayList == null) != (c14176q.f49266Q == null)) {
            viewDataBinding.mo11688j0(C13449BR.labelViews, arrayList);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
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
        Boolean bool;
        Integer num;
        String str;
        String str2;
        String str3;
        Integer num2;
        if (obj != this) {
            if ((obj instanceof C14176q) && super.equals(obj)) {
                C14176q c14176q = (C14176q) obj;
                c14176q.getClass();
                if (this.f49267k == c14176q.f49267k && ((bool = this.f49268l) == null ? c14176q.f49268l == null : bool.equals(c14176q.f49268l)) && ((num = this.f49269x) == null ? c14176q.f49269x == null : num.equals(c14176q.f49269x)) && ((str = this.f49270y) == null ? c14176q.f49270y == null : str.equals(c14176q.f49270y)) && ((str2 = this.f49263H) == null ? c14176q.f49263H == null : str2.equals(c14176q.f49263H)) && ((str3 = this.f49264L) == null ? c14176q.f49264L == null : str3.equals(c14176q.f49264L)) && ((num2 = this.f49265M) == null ? c14176q.f49265M == null : num2.equals(c14176q.f49265M))) {
                    if ((this.f49266Q == null) != (c14176q.f49266Q == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 28629151) + (this.f49267k ? 1 : 0)) * 31;
        Boolean bool = this.f49268l;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.f49269x;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f49270y;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f49263H;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f49264L;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.f49265M;
        return ((iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.f49266Q != null ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.album_page_footer;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "AlbumPageFooterBindingModel_{isDigitalMaster=" + this.f49267k + ", isDarkArtwork=" + this.f49268l + ", artworkBGColor=" + this.f49269x + ", duration=" + this.f49270y + ", releaseDate=" + this.f49263H + ", copyright=" + this.f49264L + ", numOfItems=" + this.f49265M + ", labelViews=" + this.f49266Q + "}" + super.toString();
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
