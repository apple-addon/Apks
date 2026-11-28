package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.playback.C13449BR;
import p196J4.C2585J0;

/* JADX INFO: renamed from: com.apple.android.music.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10591S extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public EnumC12444i0 f39332H;

    /* JADX INFO: renamed from: L */
    public float f39333L;

    /* JADX INFO: renamed from: M */
    public Integer f39334M;

    /* JADX INFO: renamed from: Q */
    public SpannableString f39335Q;

    /* JADX INFO: renamed from: T */
    public String f39336T;

    /* JADX INFO: renamed from: U */
    public boolean f39337U;

    /* JADX INFO: renamed from: V */
    public ViewOnClickListenerC10448q0 f39338V;

    /* JADX INFO: renamed from: k */
    public C2585J0 f39339k;

    /* JADX INFO: renamed from: l */
    public String f39340l;

    /* JADX INFO: renamed from: x */
    public String f39341x;

    /* JADX INFO: renamed from: y */
    public Integer f39342y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39340l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f39341x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f39342y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(28, this.f39332H)) {
            throw new IllegalStateException("The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39333L))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f39334M)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39335Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(141, this.f39336T)) {
            throw new IllegalStateException("The attribute eyebrow was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(207, Boolean.valueOf(this.f39337U))) {
            throw new IllegalStateException("The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.onHeaderClickListener, this.f39338V)) {
            throw new IllegalStateException("The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10591S)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10591S c10591s = (C10591S) abstractC10469w;
        String str = this.f39340l;
        if (str == null ? c10591s.f39340l != null : !str.equals(c10591s.f39340l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39340l);
        }
        String str2 = this.f39341x;
        if (str2 == null ? c10591s.f39341x != null : !str2.equals(c10591s.f39341x)) {
            viewDataBinding.mo11688j0(26, this.f39341x);
        }
        Integer num = this.f39342y;
        if (num == null ? c10591s.f39342y != null : !num.equals(c10591s.f39342y)) {
            viewDataBinding.mo11688j0(323, this.f39342y);
        }
        EnumC12444i0 enumC12444i0 = this.f39332H;
        if (enumC12444i0 == null ? c10591s.f39332H != null : !enumC12444i0.equals(c10591s.f39332H)) {
            viewDataBinding.mo11688j0(28, this.f39332H);
        }
        if (Float.compare(c10591s.f39333L, this.f39333L) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f39333L));
        }
        Integer num2 = this.f39334M;
        if (num2 == null ? c10591s.f39334M != null : !num2.equals(c10591s.f39334M)) {
            viewDataBinding.mo11688j0(131, this.f39334M);
        }
        SpannableString spannableString = this.f39335Q;
        if (spannableString == null ? c10591s.f39335Q != null : !spannableString.equals(c10591s.f39335Q)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39335Q);
        }
        String str3 = this.f39336T;
        if (str3 == null ? c10591s.f39336T != null : !str3.equals(c10591s.f39336T)) {
            viewDataBinding.mo11688j0(141, this.f39336T);
        }
        boolean z10 = this.f39337U;
        if (z10 != c10591s.f39337U) {
            viewDataBinding.mo11688j0(207, Boolean.valueOf(z10));
        }
        ViewOnClickListenerC10448q0 viewOnClickListenerC10448q0 = this.f39338V;
        if ((viewOnClickListenerC10448q0 == null) != (c10591s.f39338V == null)) {
            viewDataBinding.mo11688j0(C13449BR.onHeaderClickListener, viewOnClickListenerC10448q0);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2585J0 c2585j0 = this.f39339k;
        if (c2585j0 != null) {
            c2585j0.onModelBound(this, aVar, i10);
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
        EnumC12444i0 enumC12444i0;
        Integer num2;
        SpannableString spannableString;
        String str3;
        if (obj != this) {
            if ((obj instanceof C10591S) && super.equals(obj)) {
                C10591S c10591s = (C10591S) obj;
                if ((this.f39339k == null) == (c10591s.f39339k == null) && ((str = this.f39340l) == null ? c10591s.f39340l == null : str.equals(c10591s.f39340l)) && ((str2 = this.f39341x) == null ? c10591s.f39341x == null : str2.equals(c10591s.f39341x)) && ((num = this.f39342y) == null ? c10591s.f39342y == null : num.equals(c10591s.f39342y)) && ((enumC12444i0 = this.f39332H) == null ? c10591s.f39332H == null : enumC12444i0.equals(c10591s.f39332H)) && Float.compare(c10591s.f39333L, this.f39333L) == 0 && ((num2 = this.f39334M) == null ? c10591s.f39334M == null : num2.equals(c10591s.f39334M)) && ((spannableString = this.f39335Q) == null ? c10591s.f39335Q == null : spannableString.equals(c10591s.f39335Q)) && ((str3 = this.f39336T) == null ? c10591s.f39336T == null : str3.equals(c10591s.f39336T)) && this.f39337U == c10591s.f39337U) {
                    if ((this.f39338V == null) != (c10591s.f39338V == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f39339k != null ? 1 : 0)) * 923521;
        String str = this.f39340l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f39341x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f39342y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        EnumC12444i0 enumC12444i0 = this.f39332H;
        int iHashCode5 = (iHashCode4 + (enumC12444i0 != null ? enumC12444i0.hashCode() : 0)) * 31;
        float f10 = this.f39333L;
        int iFloatToIntBits = (iHashCode5 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        Integer num2 = this.f39334M;
        int iHashCode6 = (iFloatToIntBits + (num2 != null ? num2.hashCode() : 0)) * 31;
        SpannableString spannableString = this.f39335Q;
        int iHashCode7 = (iHashCode6 + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        String str3 = this.f39336T;
        return ((((iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f39337U ? 1 : 0)) * 31) + (this.f39338V == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.content_based_linked_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ContentBasedLinkedHeaderBindingModel_{imageUrl=" + this.f39340l + ", artworkBGColor=" + this.f39341x + ", placeholderId=" + this.f39342y + ", artworkShapeType=" + this.f39332H + ", imageAspectRatio=" + this.f39333L + ", entityType=" + this.f39334M + ", title=" + ((Object) this.f39335Q) + ", eyebrow=" + this.f39336T + ", isBottomMarginBare=" + this.f39337U + ", onHeaderClickListener=" + this.f39338V + "}" + super.toString();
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
