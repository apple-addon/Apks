package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public EnumC3607i0 f38180H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f38181L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f38182M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public SpannableString f38183Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f38184T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f38185U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.airbnb.epoxy.q0 f38186V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.J0 f38187k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38188x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f38189y;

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
        if (!viewDataBinding.j0(26, this.f38188x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38189y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(28, this.f38180H)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38181L))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38182M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38183Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(141, this.f38184T)) {
            throw new IllegalStateException("The attribute eyebrow was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(207, Boolean.valueOf(this.f38185U))) {
            throw new IllegalStateException("The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.onHeaderClickListener, this.f38186V)) {
            throw new IllegalStateException("The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof S)) {
            K(viewDataBinding);
            return;
        }
        S s10 = (S) abstractC3245w;
        String str = this.l;
        if (str == null ? s10.l != null : !str.equals(s10.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        String str2 = this.f38188x;
        if (str2 == null ? s10.f38188x != null : !str2.equals(s10.f38188x)) {
            viewDataBinding.j0(26, this.f38188x);
        }
        Integer num = this.f38189y;
        if (num == null ? s10.f38189y != null : !num.equals(s10.f38189y)) {
            viewDataBinding.j0(323, this.f38189y);
        }
        EnumC3607i0 enumC3607i0 = this.f38180H;
        if (enumC3607i0 == null ? s10.f38180H != null : !enumC3607i0.equals(s10.f38180H)) {
            viewDataBinding.j0(28, this.f38180H);
        }
        if (Float.compare(s10.f38181L, this.f38181L) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f38181L));
        }
        Integer num2 = this.f38182M;
        if (num2 == null ? s10.f38182M != null : !num2.equals(s10.f38182M)) {
            viewDataBinding.j0(131, this.f38182M);
        }
        SpannableString spannableString = this.f38183Q;
        if (spannableString == null ? s10.f38183Q != null : !spannableString.equals(s10.f38183Q)) {
            viewDataBinding.j0(BR.title, this.f38183Q);
        }
        String str3 = this.f38184T;
        if (str3 == null ? s10.f38184T != null : !str3.equals(s10.f38184T)) {
            viewDataBinding.j0(141, this.f38184T);
        }
        boolean z10 = this.f38185U;
        if (z10 != s10.f38185U) {
            viewDataBinding.j0(207, Boolean.valueOf(z10));
        }
        com.airbnb.epoxy.q0 q0Var = this.f38186V;
        if ((q0Var == null) != (s10.f38186V == null)) {
            viewDataBinding.j0(BR.onHeaderClickListener, q0Var);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        J4.J0 j10 = this.f38187k;
        if (j10 != null) {
            j10.onModelBound(this, aVar, i10);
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
        EnumC3607i0 enumC3607i0;
        Integer num2;
        SpannableString spannableString;
        String str3;
        if (obj != this) {
            if ((obj instanceof S) && super.equals(obj)) {
                S s10 = (S) obj;
                if ((this.f38187k == null) == (s10.f38187k == null) && ((str = this.l) == null ? s10.l == null : str.equals(s10.l)) && ((str2 = this.f38188x) == null ? s10.f38188x == null : str2.equals(s10.f38188x)) && ((num = this.f38189y) == null ? s10.f38189y == null : num.equals(s10.f38189y)) && ((enumC3607i0 = this.f38180H) == null ? s10.f38180H == null : enumC3607i0.equals(s10.f38180H)) && Float.compare(s10.f38181L, this.f38181L) == 0 && ((num2 = this.f38182M) == null ? s10.f38182M == null : num2.equals(s10.f38182M)) && ((spannableString = this.f38183Q) == null ? s10.f38183Q == null : spannableString.equals(s10.f38183Q)) && ((str3 = this.f38184T) == null ? s10.f38184T == null : str3.equals(s10.f38184T)) && this.f38185U == s10.f38185U) {
                    if ((this.f38186V == null) != (s10.f38186V == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38187k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38188x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f38189y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC3607i0 enumC3607i0 = this.f38180H;
        int iHashCode5 = (iHashCode4 + (enumC3607i0 != null ? enumC3607i0.hashCode() : 0)) * 31;
        float f10 = this.f38181L;
        int iFloatToIntBits = (iHashCode5 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Integer num2 = this.f38182M;
        int iHashCode6 = (iFloatToIntBits + (num2 != null ? num2.hashCode() : 0)) * 31;
        SpannableString spannableString = this.f38183Q;
        int iHashCode7 = (iHashCode6 + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str3 = this.f38184T;
        return ((((iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f38185U ? 1 : 0)) * 31) + (this.f38186V == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.content_based_linked_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ContentBasedLinkedHeaderBindingModel_{imageUrl=" + this.l + ", artworkBGColor=" + this.f38188x + ", placeholderId=" + this.f38189y + ", artworkShapeType=" + this.f38180H + ", imageAspectRatio=" + this.f38181L + ", entityType=" + this.f38182M + ", title=" + ((Object) this.f38183Q) + ", eyebrow=" + this.f38184T + ", isBottomMarginBare=" + this.f38185U + ", onHeaderClickListener=" + this.f38186V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
