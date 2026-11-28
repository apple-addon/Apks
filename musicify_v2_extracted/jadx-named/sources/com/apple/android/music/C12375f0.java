package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.library2.C12860j;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12375f0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a>, InterfaceC12371e0 {

    /* JADX INFO: renamed from: k */
    public C12860j f44307k;

    /* JADX INFO: renamed from: l */
    public CommonHeaderCollectionItem f44308l;

    /* JADX INFO: renamed from: x */
    public String f44309x;

    /* JADX INFO: renamed from: y */
    public String f44310y;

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
        if (!viewDataBinding.mo11688j0(92, this.f44308l)) {
            throw new IllegalStateException("The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(17, this.f44309x)) {
            throw new IllegalStateException("The attribute alternateTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(16, this.f44310y)) {
            throw new IllegalStateException("The attribute alternateSubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showMoreOptionsButton, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute showMoreOptionsButton was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C12375f0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C12375f0 c12375f0 = (C12375f0) abstractC10469w;
        CommonHeaderCollectionItem commonHeaderCollectionItem = this.f44308l;
        if ((commonHeaderCollectionItem == null) != (c12375f0.f44308l == null)) {
            viewDataBinding.mo11688j0(92, commonHeaderCollectionItem);
        }
        String str = this.f44309x;
        if (str == null ? c12375f0.f44309x != null : !str.equals(c12375f0.f44309x)) {
            viewDataBinding.mo11688j0(17, this.f44309x);
        }
        String str2 = this.f44310y;
        String str3 = c12375f0.f44310y;
        if (str2 != null) {
            if (str2.equals(str3)) {
                return;
            }
        } else if (str3 == null) {
            return;
        }
        viewDataBinding.mo11688j0(16, this.f44310y);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C12860j c12860j = this.f44307k;
        if (c12860j != null) {
            c12860j.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C12375f0) && super.equals(obj)) {
                C12375f0 c12375f0 = (C12375f0) obj;
                if ((this.f44307k == null) == (c12375f0.f44307k == null)) {
                    if ((this.f44308l == null) == (c12375f0.f44308l == null) && ((str = this.f44309x) == null ? c12375f0.f44309x == null : str.equals(c12375f0.f44309x)) && ((str2 = this.f44310y) == null ? c12375f0.f44310y == null : str2.equals(c12375f0.f44310y))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f44307k != null ? 1 : 0)) * 923521) + (this.f44308l == null ? 0 : 1)) * 31;
        String str = this.f44309x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44310y;
        return (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.header_page_c_a;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "HeaderPageCABindingModel_{contentItem=" + this.f44308l + ", alternateTitle=" + this.f44309x + ", alternateSubtitle=" + this.f44310y + ", showMoreOptionsButton=false}" + super.toString();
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
