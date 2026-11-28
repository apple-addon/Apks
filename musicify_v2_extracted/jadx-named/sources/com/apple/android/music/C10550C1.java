package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10550C1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public EnumC12444i0 f38524H;

    /* JADX INFO: renamed from: L */
    public String f38525L;

    /* JADX INFO: renamed from: M */
    public String f38526M;

    /* JADX INFO: renamed from: Q */
    public Integer f38527Q;

    /* JADX INFO: renamed from: T */
    public float f38528T;

    /* JADX INFO: renamed from: U */
    public Boolean f38529U;

    /* JADX INFO: renamed from: V */
    public Integer f38530V;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C10550C1, AbstractC10432l.a> f38531k;

    /* JADX INFO: renamed from: l */
    public String f38532l;

    /* JADX INFO: renamed from: x */
    public String f38533x;

    /* JADX INFO: renamed from: y */
    public Integer f38534y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38532l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38533x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f38534y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f38524H)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38525L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38526M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38527Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38528T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38529U)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(84, this.f38530V)) {
            throw new IllegalStateException("The attribute collectionArtworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10550C1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10550C1 c10550c1 = (C10550C1) abstractC10469w;
        String str = this.f38532l;
        if (str == null ? c10550c1.f38532l != null : !str.equals(c10550c1.f38532l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38532l);
        }
        String str2 = this.f38533x;
        if (str2 == null ? c10550c1.f38533x != null : !str2.equals(c10550c1.f38533x)) {
            viewDataBinding.mo11688j0(26, this.f38533x);
        }
        Integer num = this.f38534y;
        if (num == null ? c10550c1.f38534y != null : !num.equals(c10550c1.f38534y)) {
            viewDataBinding.mo11688j0(323, this.f38534y);
        }
        EnumC12444i0 enumC12444i0 = this.f38524H;
        if (enumC12444i0 == null ? c10550c1.f38524H != null : !enumC12444i0.equals(c10550c1.f38524H)) {
            viewDataBinding.mo11688j0(28, this.f38524H);
        }
        String str3 = this.f38525L;
        if (str3 == null ? c10550c1.f38525L != null : !str3.equals(c10550c1.f38525L)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38525L);
        }
        String str4 = this.f38526M;
        if (str4 == null ? c10550c1.f38526M != null : !str4.equals(c10550c1.f38526M)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38526M);
        }
        Integer num2 = this.f38527Q;
        if (num2 == null ? c10550c1.f38527Q != null : !num2.equals(c10550c1.f38527Q)) {
            viewDataBinding.mo11688j0(131, this.f38527Q);
        }
        if (Float.compare(c10550c1.f38528T, this.f38528T) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38528T));
        }
        Boolean bool = this.f38529U;
        if (bool == null ? c10550c1.f38529U != null : !bool.equals(c10550c1.f38529U)) {
            viewDataBinding.mo11688j0(C13449BR.isDarkArtwork, this.f38529U);
        }
        Integer num3 = this.f38530V;
        Integer num4 = c10550c1.f38530V;
        if (num3 != null) {
            if (num3.equals(num4)) {
                return;
            }
        } else if (num4 == null) {
            return;
        }
        viewDataBinding.mo11688j0(84, this.f38530V);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C10550C1, AbstractC10432l.a> interfaceC10411b0 = this.f38531k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10550C1) || !super.equals(obj)) {
            return false;
        }
        C10550C1 c10550c1 = (C10550C1) obj;
        if ((this.f38531k == null) != (c10550c1.f38531k == null)) {
            return false;
        }
        String str = this.f38532l;
        if (str == null ? c10550c1.f38532l != null : !str.equals(c10550c1.f38532l)) {
            return false;
        }
        String str2 = this.f38533x;
        if (str2 == null ? c10550c1.f38533x != null : !str2.equals(c10550c1.f38533x)) {
            return false;
        }
        Integer num = this.f38534y;
        if (num == null ? c10550c1.f38534y != null : !num.equals(c10550c1.f38534y)) {
            return false;
        }
        EnumC12444i0 enumC12444i0 = this.f38524H;
        if (enumC12444i0 == null ? c10550c1.f38524H != null : !enumC12444i0.equals(c10550c1.f38524H)) {
            return false;
        }
        String str3 = this.f38525L;
        if (str3 == null ? c10550c1.f38525L != null : !str3.equals(c10550c1.f38525L)) {
            return false;
        }
        String str4 = this.f38526M;
        if (str4 == null ? c10550c1.f38526M != null : !str4.equals(c10550c1.f38526M)) {
            return false;
        }
        Integer num2 = this.f38527Q;
        if (num2 == null ? c10550c1.f38527Q != null : !num2.equals(c10550c1.f38527Q)) {
            return false;
        }
        if (Float.compare(c10550c1.f38528T, this.f38528T) != 0) {
            return false;
        }
        Boolean bool = this.f38529U;
        if (bool == null ? c10550c1.f38529U != null : !bool.equals(c10550c1.f38529U)) {
            return false;
        }
        Integer num3 = this.f38530V;
        return num3 == null ? c10550c1.f38530V == null : num3.equals(c10550c1.f38530V);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38531k != null ? 1 : 0)) * 923521;
        String str = this.f38532l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38533x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f38534y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f38524H;
        int iHashCode5 = (iHashCode4 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        String str3 = this.f38525L;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38526M;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num2 = this.f38527Q;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f38528T;
        int iFloatToIntBits = (iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Boolean bool = this.f38529U;
        int iHashCode9 = (iFloatToIntBits + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num3 = this.f38530V;
        return iHashCode9 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_grid_social_profile;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingGridSocialProfileBindingModel_{imageUrl=" + this.f38532l + ", artworkBGColor=" + this.f38533x + ", placeholderId=" + this.f38534y + ", artworkShapeType=" + this.f38524H + ", title=" + this.f38525L + ", subtitle=" + this.f38526M + ", entityType=" + this.f38527Q + ", imageAspectRatio=" + this.f38528T + ", isDarkArtwork=" + this.f38529U + ", collectionArtworkBGColor=" + this.f38530V + "}" + super.toString();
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
