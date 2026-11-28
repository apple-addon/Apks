package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14116x;
import com.apple.android.music.profiles.C14117y;

/* JADX INFO: renamed from: com.apple.android.music.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10582N extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38723H;

    /* JADX INFO: renamed from: L */
    public String f38724L;

    /* JADX INFO: renamed from: M */
    public Integer f38725M;

    /* JADX INFO: renamed from: k */
    public C14116x f38726k;

    /* JADX INFO: renamed from: l */
    public C14117y f38727l;

    /* JADX INFO: renamed from: x */
    public String f38728x;

    /* JADX INFO: renamed from: y */
    public String f38729y;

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
        C14117y c14117y = this.f38727l;
        if (c14117y != null) {
            c14117y.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38728x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38729y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.month, this.f38723H)) {
            throw new IllegalStateException("The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(103, this.f38724L)) {
            throw new IllegalStateException("The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(336, this.f38725M)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10582N)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10582N c10582n = (C10582N) abstractC10469w;
        String str = this.f38728x;
        if (str == null ? c10582n.f38728x != null : !str.equals(c10582n.f38728x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38728x);
        }
        String str2 = this.f38729y;
        if (str2 == null ? c10582n.f38729y != null : !str2.equals(c10582n.f38729y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38729y);
        }
        String str3 = this.f38723H;
        if (str3 == null ? c10582n.f38723H != null : !str3.equals(c10582n.f38723H)) {
            viewDataBinding.mo11688j0(C13449BR.month, this.f38723H);
        }
        String str4 = this.f38724L;
        if (str4 == null ? c10582n.f38724L != null : !str4.equals(c10582n.f38724L)) {
            viewDataBinding.mo11688j0(103, this.f38724L);
        }
        Integer num = this.f38725M;
        Integer num2 = c10582n.f38725M;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(336, this.f38725M);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14116x c14116x = this.f38726k;
        if (c14116x != null) {
            c14116x.onModelBound(this, aVar, i10);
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
        Integer num;
        if (obj != this) {
            if ((obj instanceof C10582N) && super.equals(obj)) {
                C10582N c10582n = (C10582N) obj;
                if ((this.f38726k == null) == (c10582n.f38726k == null)) {
                    if ((this.f38727l == null) == (c10582n.f38727l == null) && ((str = this.f38728x) == null ? c10582n.f38728x == null : str.equals(c10582n.f38728x)) && ((str2 = this.f38729y) == null ? c10582n.f38729y == null : str2.equals(c10582n.f38729y)) && ((str3 = this.f38723H) == null ? c10582n.f38723H == null : str3.equals(c10582n.f38723H)) && ((str4 = this.f38724L) == null ? c10582n.f38724L == null : str4.equals(c10582n.f38724L)) && ((num = this.f38725M) == null ? c10582n.f38725M == null : num.equals(c10582n.f38725M))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38726k != null ? 1 : 0)) * 961) + (this.f38727l == null ? 0 : 1)) * 961;
        String str = this.f38728x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38729y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38723H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38724L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.f38725M;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.concert_layout_item;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ConcertLayoutItemBindingModel_{title=" + this.f38728x + ", subtitle=" + this.f38729y + ", month=" + this.f38723H + ", day=" + this.f38724L + ", position=" + this.f38725M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C14117y c14117y = this.f38727l;
        if (c14117y != null) {
            c14117y.mo218g(this, aVar, i10);
        }
    }
}
