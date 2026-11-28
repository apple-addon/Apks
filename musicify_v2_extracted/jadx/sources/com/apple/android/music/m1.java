package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.C4027t;
import com.apple.android.music.profiles.C4028u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f45341H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f45342L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f45343M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f45344Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f45345T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C4027t f45346k;
    public C4028u l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f45347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f45348y;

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
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        C4028u c4028u = this.l;
        if (c4028u != null) {
            c4028u.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((AbstractC3235l.a) abstractC3243u);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f45347x))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f45348y)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f45341H)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrl, this.f45342L)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f45343M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f45344Q))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f45345T))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof m1)) {
            K(viewDataBinding);
            return;
        }
        m1 m1Var = (m1) abstractC3245w;
        if (Float.compare(m1Var.f45347x, this.f45347x) != 0) {
            viewDataBinding.j0(BR.imageAspectRatio, Float.valueOf(this.f45347x));
        }
        String str = this.f45348y;
        if (str == null ? m1Var.f45348y != null : !str.equals(m1Var.f45348y)) {
            viewDataBinding.j0(BR.title, this.f45348y);
        }
        String str2 = this.f45341H;
        if (str2 == null ? m1Var.f45341H != null : !str2.equals(m1Var.f45341H)) {
            viewDataBinding.j0(BR.subtitle, this.f45341H);
        }
        String str3 = this.f45342L;
        if (str3 == null ? m1Var.f45342L != null : !str3.equals(m1Var.f45342L)) {
            viewDataBinding.j0(BR.imageUrl, this.f45342L);
        }
        String str4 = this.f45343M;
        if (str4 == null ? m1Var.f45343M != null : !str4.equals(m1Var.f45343M)) {
            viewDataBinding.j0(26, this.f45343M);
        }
        boolean z10 = this.f45344Q;
        if (z10 != m1Var.f45344Q) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z10));
        }
        boolean z11 = this.f45345T;
        if (z11 != m1Var.f45345T) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4027t c4027t = this.f45346k;
        if (c4027t != null) {
            c4027t.onModelBound(this, aVar, i10);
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
        String str3;
        String str4;
        if (obj != this) {
            if ((obj instanceof m1) && super.equals(obj)) {
                m1 m1Var = (m1) obj;
                if ((this.f45346k == null) == (m1Var.f45346k == null)) {
                    if ((this.l == null) == (m1Var.l == null) && Float.compare(m1Var.f45347x, this.f45347x) == 0 && ((str = this.f45348y) == null ? m1Var.f45348y == null : str.equals(m1Var.f45348y)) && ((str2 = this.f45341H) == null ? m1Var.f45341H == null : str2.equals(m1Var.f45341H)) && ((str3 = this.f45342L) == null ? m1Var.f45342L == null : str3.equals(m1Var.f45342L)) && ((str4 = this.f45343M) == null ? m1Var.f45343M == null : str4.equals(m1Var.f45343M)) && this.f45344Q == m1Var.f45344Q && this.f45345T == m1Var.f45345T) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f45346k != null ? 1 : 0)) * 961) + (this.l == null ? 0 : 1)) * 961;
        float f10 = this.f45347x;
        int iFloatToIntBits = (iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str = this.f45348y;
        int iHashCode2 = (iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f45341H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f45342L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f45343M;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f45344Q ? 1 : 0)) * 31) + (this.f45345T ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.stacked_grid_f_video;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "StackedGridFVideoBindingModel_{imageAspectRatio=" + this.f45347x + ", title=" + this.f45348y + ", subtitle=" + this.f45341H + ", imageUrl=" + this.f45342L + ", artworkBGColor=" + this.f45343M + ", isExplicit=" + this.f45344Q + ", isFavorite=" + this.f45345T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C4028u c4028u = this.l;
        if (c4028u != null) {
            c4028u.g(this, aVar, i10);
        }
    }
}
