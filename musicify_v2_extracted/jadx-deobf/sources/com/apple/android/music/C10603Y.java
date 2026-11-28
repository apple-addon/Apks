package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p060Cg.C0638a;
import p196J4.C2651W2;

/* JADX INFO: renamed from: com.apple.android.music.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10603Y extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: k */
    public C2651W2 f39414k;

    /* JADX INFO: renamed from: l */
    public C0638a f39415l;

    /* JADX INFO: renamed from: x */
    public int f39416x;

    /* JADX INFO: renamed from: y */
    public String f39417y;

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
        C0638a c0638a = this.f39415l;
        if (c0638a != null) {
            c0638a.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(336, Integer.valueOf(this.f39416x))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39417y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10603Y)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10603Y c10603y = (C10603Y) abstractC10469w;
        int i10 = this.f39416x;
        if (i10 != c10603y.f39416x) {
            viewDataBinding.mo11688j0(336, Integer.valueOf(i10));
        }
        String str = this.f39417y;
        String str2 = c10603y.f39417y;
        if (str != null) {
            if (str.equals(str2)) {
                return;
            }
        } else if (str2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.title, this.f39417y);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2651W2 c2651w2 = this.f39414k;
        if (c2651w2 != null) {
            c2651w2.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C10603Y) && super.equals(obj)) {
                C10603Y c10603y = (C10603Y) obj;
                if ((this.f39414k == null) == (c10603y.f39414k == null)) {
                    if ((this.f39415l == null) == (c10603y.f39415l == null) && this.f39416x == c10603y.f39416x && ((str = this.f39417y) == null ? c10603y.f39417y == null : str.equals(c10603y.f39417y))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f39414k != null ? 1 : 0)) * 961) + (this.f39415l == null ? 0 : 1)) * 961) + this.f39416x) * 31;
        String str = this.f39417y;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.epoxy_link_block_multiroom;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "EpoxyLinkBlockMultiroomBindingModel_{position=" + this.f39416x + ", title=" + this.f39417y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C0638a c0638a = this.f39415l;
        if (c0638a != null) {
            c0638a.mo218g(this, aVar, i10);
        }
    }
}
