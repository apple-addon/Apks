package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p196J4.C2570G0;

/* JADX INFO: renamed from: com.apple.android.music.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10656c0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a>, InterfaceC10631b0 {

    /* JADX INFO: renamed from: k */
    public C2570G0 f39567k;

    /* JADX INFO: renamed from: l */
    public String f39568l;

    /* JADX INFO: renamed from: x */
    public boolean f39569x;

    /* JADX INFO: renamed from: y */
    public String f39570y;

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
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        C2570G0 c2570g0 = this.f39567k;
        if (c2570g0 != null) {
            c2570g0.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39568l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subImageUrl, null)) {
            throw new IllegalStateException("The attribute subImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.removeThreeDotsIcon, Boolean.valueOf(this.f39569x))) {
            throw new IllegalStateException("The attribute removeThreeDotsIcon was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showDescription, Boolean.FALSE)) {
            throw new IllegalStateException("The attribute showDescription was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, null)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39570y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10656c0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10656c0 c10656c0 = (C10656c0) abstractC10469w;
        String str = this.f39568l;
        if (str == null ? c10656c0.f39568l != null : !str.equals(c10656c0.f39568l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f39568l);
        }
        boolean z10 = this.f39569x;
        if (z10 != c10656c0.f39569x) {
            viewDataBinding.mo11688j0(C13449BR.removeThreeDotsIcon, Boolean.valueOf(z10));
        }
        String str2 = this.f39570y;
        String str3 = c10656c0.f39570y;
        if (str2 != null) {
            if (str2.equals(str3)) {
                return;
            }
        } else if (str3 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.title, this.f39570y);
    }

    @Override // com.apple.android.music.InterfaceC10631b0
    /* JADX INFO: renamed from: a */
    public final C10656c0 mo15234a(C2570G0 c2570g0) {
        m14991t();
        this.f39567k = c2570g0;
        return this;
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
        String str;
        String str2;
        if (obj != this) {
            if ((obj instanceof C10656c0) && super.equals(obj)) {
                C10656c0 c10656c0 = (C10656c0) obj;
                c10656c0.getClass();
                if ((this.f39567k == null) == (c10656c0.f39567k == null) && ((str = this.f39568l) == null ? c10656c0.f39568l == null : str.equals(c10656c0.f39568l)) && this.f39569x == c10656c0.f39569x && ((str2 = this.f39570y) == null ? c10656c0.f39570y == null : str2.equals(c10656c0.f39570y))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 29791) + (this.f39567k != null ? 1 : 0)) * 961;
        String str = this.f39568l;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 961) + (this.f39569x ? 1 : 0)) * 29791;
        String str2 = this.f39570y;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.header_b_artwork;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "HeaderBArtworkBindingModel_{imageUrl=" + this.f39568l + ", subImageUrl=null, removeThreeDotsIcon=" + this.f39569x + ", showDescription=false, description=null, title=" + this.f39570y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2570G0 c2570g0 = this.f39567k;
        if (c2570g0 != null) {
            c2570g0.mo218g(this, aVar, i10);
        }
    }
}
