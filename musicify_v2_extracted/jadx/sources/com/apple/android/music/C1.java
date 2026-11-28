package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public EnumC3607i0 f37924H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f37925L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f37926M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f37927Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f37928T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Boolean f37929U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Integer f37930V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C1, AbstractC3235l.a> f37931k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37932x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f37933y;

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
        if (!viewDataBinding.j0(26, this.f37932x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f37933y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f37924H)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f37925L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f37926M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f37927Q)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37928T))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f37929U)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(84, this.f37930V)) {
            throw new IllegalStateException("The attribute collectionArtworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C1)) {
            K(viewDataBinding);
            return;
        }
        C1 c10 = (C1) abstractC3245w;
        String str = this.l;
        if (str == null ? c10.l != null : !str.equals(c10.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        String str2 = this.f37932x;
        if (str2 == null ? c10.f37932x != null : !str2.equals(c10.f37932x)) {
            viewDataBinding.j0(26, this.f37932x);
        }
        Integer num = this.f37933y;
        if (num == null ? c10.f37933y != null : !num.equals(c10.f37933y)) {
            viewDataBinding.j0(323, this.f37933y);
        }
        EnumC3607i0 enumC3607i0 = this.f37924H;
        if (enumC3607i0 == null ? c10.f37924H != null : !enumC3607i0.equals(c10.f37924H)) {
            viewDataBinding.j0(28, this.f37924H);
        }
        String str3 = this.f37925L;
        if (str3 == null ? c10.f37925L != null : !str3.equals(c10.f37925L)) {
            viewDataBinding.j0(BR.title, this.f37925L);
        }
        String str4 = this.f37926M;
        if (str4 == null ? c10.f37926M != null : !str4.equals(c10.f37926M)) {
            viewDataBinding.j0(BR.subtitle, this.f37926M);
        }
        Integer num2 = this.f37927Q;
        if (num2 == null ? c10.f37927Q != null : !num2.equals(c10.f37927Q)) {
            viewDataBinding.j0(131, this.f37927Q);
        }
        if (Float.compare(c10.f37928T, this.f37928T) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f37928T));
        }
        Boolean bool = this.f37929U;
        if (bool == null ? c10.f37929U != null : !bool.equals(c10.f37929U)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.f37929U);
        }
        Integer num3 = this.f37930V;
        Integer num4 = c10.f37930V;
        if (num3 != null) {
            if (num3.equals(num4)) {
                return;
            }
        } else if (num4 == null) {
            return;
        }
        viewDataBinding.j0(84, this.f37930V);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C1, AbstractC3235l.a> b0Var = this.f37931k;
        if (b0Var != null) {
            b0Var.onModelBound(this, aVar, i10);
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1) || !super.equals(obj)) {
            return false;
        }
        C1 c10 = (C1) obj;
        if ((this.f37931k == null) != (c10.f37931k == null)) {
            return false;
        }
        String str = this.l;
        if (str == null ? c10.l != null : !str.equals(c10.l)) {
            return false;
        }
        String str2 = this.f37932x;
        if (str2 == null ? c10.f37932x != null : !str2.equals(c10.f37932x)) {
            return false;
        }
        Integer num = this.f37933y;
        if (num == null ? c10.f37933y != null : !num.equals(c10.f37933y)) {
            return false;
        }
        EnumC3607i0 enumC3607i0 = this.f37924H;
        if (enumC3607i0 == null ? c10.f37924H != null : !enumC3607i0.equals(c10.f37924H)) {
            return false;
        }
        String str3 = this.f37925L;
        if (str3 == null ? c10.f37925L != null : !str3.equals(c10.f37925L)) {
            return false;
        }
        String str4 = this.f37926M;
        if (str4 == null ? c10.f37926M != null : !str4.equals(c10.f37926M)) {
            return false;
        }
        Integer num2 = this.f37927Q;
        if (num2 == null ? c10.f37927Q != null : !num2.equals(c10.f37927Q)) {
            return false;
        }
        if (Float.compare(c10.f37928T, this.f37928T) != 0) {
            return false;
        }
        Boolean bool = this.f37929U;
        if (bool == null ? c10.f37929U != null : !bool.equals(c10.f37929U)) {
            return false;
        }
        Integer num3 = this.f37930V;
        return num3 == null ? c10.f37930V == null : num3.equals(c10.f37930V);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f37931k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37932x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f37933y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f37924H;
        int iHashCode5 = (iHashCode4 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        String str3 = this.f37925L;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f37926M;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num2 = this.f37927Q;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        float f10 = this.f37928T;
        int iFloatToIntBits = (iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Boolean bool = this.f37929U;
        int iHashCode9 = (iFloatToIntBits + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num3 = this.f37930V;
        return iHashCode9 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.swiping_grid_social_profile;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SwipingGridSocialProfileBindingModel_{imageUrl=" + this.l + ", artworkBGColor=" + this.f37932x + ", placeholderId=" + this.f37933y + ", artworkShapeType=" + this.f37924H + ", title=" + this.f37925L + ", subtitle=" + this.f37926M + ", entityType=" + this.f37927Q + ", imageAspectRatio=" + this.f37928T + ", isDarkArtwork=" + this.f37929U + ", collectionArtworkBGColor=" + this.f37930V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
