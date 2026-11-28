package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p792o7.C21116q0;

/* JADX INFO: renamed from: com.apple.android.music.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10589Q0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f38787H;

    /* JADX INFO: renamed from: L */
    public String f38788L;

    /* JADX INFO: renamed from: M */
    public String f38789M;

    /* JADX INFO: renamed from: Q */
    public int f38790Q;

    /* JADX INFO: renamed from: T */
    public Boolean f38791T;

    /* JADX INFO: renamed from: U */
    public boolean f38792U;

    /* JADX INFO: renamed from: V */
    public float f38793V;

    /* JADX INFO: renamed from: W */
    public boolean f38794W;

    /* JADX INFO: renamed from: k */
    public C21116q0 f38795k;

    /* JADX INFO: renamed from: l */
    public String f38796l;

    /* JADX INFO: renamed from: x */
    public String f38797x;

    /* JADX INFO: renamed from: y */
    public Integer f38798y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38796l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38797x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(84, this.f38798y)) {
            throw new IllegalStateException("The attribute collectionArtworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38787H)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38788L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38789M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, Integer.valueOf(this.f38790Q))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isSelected, this.f38791T)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isPreviewPlaying, Boolean.valueOf(this.f38792U))) {
            throw new IllegalStateException("The attribute isPreviewPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(338, Float.valueOf(this.f38793V))) {
            throw new IllegalStateException("The attribute previewProgress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(this.f38794W))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10589Q0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10589Q0 c10589q0 = (C10589Q0) abstractC10469w;
        String str = this.f38796l;
        if (str == null ? c10589q0.f38796l != null : !str.equals(c10589q0.f38796l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38796l);
        }
        String str2 = this.f38797x;
        if (str2 == null ? c10589q0.f38797x != null : !str2.equals(c10589q0.f38797x)) {
            viewDataBinding.mo11688j0(26, this.f38797x);
        }
        Integer num = this.f38798y;
        if (num == null ? c10589q0.f38798y != null : !num.equals(c10589q0.f38798y)) {
            viewDataBinding.mo11688j0(84, this.f38798y);
        }
        Boolean bool = this.f38787H;
        if (bool == null ? c10589q0.f38787H != null : !bool.equals(c10589q0.f38787H)) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38787H);
        }
        String str3 = this.f38788L;
        if (str3 == null ? c10589q0.f38788L != null : !str3.equals(c10589q0.f38788L)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38788L);
        }
        String str4 = this.f38789M;
        if (str4 == null ? c10589q0.f38789M != null : !str4.equals(c10589q0.f38789M)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38789M);
        }
        int i10 = this.f38790Q;
        if (i10 != c10589q0.f38790Q) {
            viewDataBinding.mo11688j0(131, Integer.valueOf(i10));
        }
        Boolean bool2 = this.f38791T;
        if (bool2 == null ? c10589q0.f38791T != null : !bool2.equals(c10589q0.f38791T)) {
            viewDataBinding.mo11688j0(C13449BR.isSelected, this.f38791T);
        }
        boolean z10 = this.f38792U;
        if (z10 != c10589q0.f38792U) {
            viewDataBinding.mo11688j0(C13449BR.isPreviewPlaying, Boolean.valueOf(z10));
        }
        if (Float.compare(c10589q0.f38793V, this.f38793V) != 0) {
            viewDataBinding.mo11688j0(338, Float.valueOf(this.f38793V));
        }
        boolean z11 = this.f38794W;
        if (z11 != c10589q0.f38794W) {
            viewDataBinding.mo11688j0(C13449BR.isExplicit, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C21116q0 c21116q0 = this.f38795k;
        if (c21116q0 != null) {
            c21116q0.onModelBound(this, aVar, i10);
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
        Boolean bool;
        String str3;
        String str4;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof C10589Q0) && super.equals(obj)) {
                C10589Q0 c10589q0 = (C10589Q0) obj;
                if ((this.f38795k == null) == (c10589q0.f38795k == null) && ((str = this.f38796l) == null ? c10589q0.f38796l == null : str.equals(c10589q0.f38796l)) && ((str2 = this.f38797x) == null ? c10589q0.f38797x == null : str2.equals(c10589q0.f38797x)) && ((num = this.f38798y) == null ? c10589q0.f38798y == null : num.equals(c10589q0.f38798y)) && ((bool = this.f38787H) == null ? c10589q0.f38787H == null : bool.equals(c10589q0.f38787H)) && ((str3 = this.f38788L) == null ? c10589q0.f38788L == null : str3.equals(c10589q0.f38788L)) && ((str4 = this.f38789M) == null ? c10589q0.f38789M == null : str4.equals(c10589q0.f38789M)) && this.f38790Q == c10589q0.f38790Q && ((bool2 = this.f38791T) == null ? c10589q0.f38791T == null : bool2.equals(c10589q0.f38791T)) && this.f38792U == c10589q0.f38792U && Float.compare(c10589q0.f38793V, this.f38793V) == 0 && this.f38794W == c10589q0.f38794W) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38795k != null ? 1 : 0)) * 923521;
        String str = this.f38796l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38797x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f38798y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        Boolean bool = this.f38787H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 961;
        String str3 = this.f38788L;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38789M;
        int iHashCode7 = (((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.f38790Q) * 31;
        Boolean bool2 = this.f38791T;
        int iHashCode8 = (((iHashCode7 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f38792U ? 1 : 0)) * 31;
        float f10 = this.f38793V;
        return ((iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f38794W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.recommended_song;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "RecommendedSongBindingModel_{imageUrl=" + this.f38796l + ", artworkBGColor=" + this.f38797x + ", collectionArtworkBGColor=" + this.f38798y + ", isDarkArtwork=" + this.f38787H + ", placeholderId=null, title=" + this.f38788L + ", subtitle=" + this.f38789M + ", entityType=" + this.f38790Q + ", isSelected=" + this.f38791T + ", isPreviewPlaying=" + this.f38792U + ", previewProgress=" + this.f38793V + ", isExplicit=" + this.f38794W + "}" + super.toString();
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
