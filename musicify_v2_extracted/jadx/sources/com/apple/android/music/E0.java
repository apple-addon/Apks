package com.apple.android.music;

import J4.C1443o3;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37958H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f37959L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f37960M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C1443o3 f37961k;
    public J4.F0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37963y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.title, this.f37962x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isTitleEditable, Boolean.valueOf(this.f37963y))) {
            throw new IllegalStateException("The attribute isTitleEditable was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f37958H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDescriptionVisible, Boolean.valueOf(this.f37959L))) {
            throw new IllegalStateException("The attribute isDescriptionVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDescriptionEnabled, Boolean.valueOf(this.f37960M))) {
            throw new IllegalStateException("The attribute isDescriptionEnabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof E0)) {
            K(viewDataBinding);
            return;
        }
        E0 e10 = (E0) abstractC3245w;
        String str = this.f37962x;
        if (str == null ? e10.f37962x != null : !str.equals(e10.f37962x)) {
            viewDataBinding.j0(BR.title, this.f37962x);
        }
        boolean z10 = this.f37963y;
        if (z10 != e10.f37963y) {
            viewDataBinding.j0(BR.isTitleEditable, Boolean.valueOf(z10));
        }
        String str2 = this.f37958H;
        if (str2 == null ? e10.f37958H != null : !str2.equals(e10.f37958H)) {
            viewDataBinding.j0(108, this.f37958H);
        }
        boolean z11 = this.f37959L;
        if (z11 != e10.f37959L) {
            viewDataBinding.j0(BR.isDescriptionVisible, Boolean.valueOf(z11));
        }
        boolean z12 = this.f37960M;
        if (z12 != e10.f37960M) {
            viewDataBinding.j0(BR.isDescriptionEnabled, Boolean.valueOf(z12));
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        J4.F0 f10 = this.l;
        if (f10 != null) {
            f10.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C1443o3 c1443o3 = this.f37961k;
        if (c1443o3 != null) {
            c1443o3.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof E0) && super.equals(obj)) {
                E0 e10 = (E0) obj;
                if ((this.f37961k == null) == (e10.f37961k == null)) {
                    if ((this.l == null) == (e10.l == null) && ((str = this.f37962x) == null ? e10.f37962x == null : str.equals(e10.f37962x)) && this.f37963y == e10.f37963y && ((str2 = this.f37958H) == null ? e10.f37958H == null : str2.equals(e10.f37958H)) && this.f37959L == e10.f37959L && this.f37960M == e10.f37960M) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f37961k != null ? 1 : 0)) * 31) + (this.l == null ? 0 : 1)) * 29791;
        String str = this.f37962x;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f37963y ? 1 : 0)) * 31;
        String str2 = this.f37958H;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f37959L ? 1 : 0)) * 31) + (this.f37960M ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.new_playlist_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "NewPlaylistHeaderBindingModel_{title=" + this.f37962x + ", isTitleEditable=" + this.f37963y + ", description=" + this.f37958H + ", isDescriptionVisible=" + this.f37959L + ", isDescriptionEnabled=" + this.f37960M + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
