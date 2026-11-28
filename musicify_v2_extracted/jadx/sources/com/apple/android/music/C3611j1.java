package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3611j1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CollectionItemView f43593k;
    public com.apple.android.music.common.R0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f43594x;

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
        if (!viewDataBinding.j0(92, this.f43593k)) {
            throw new IllegalStateException("The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(95, this.l)) {
            throw new IllegalStateException("The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(336, Integer.valueOf(this.f43594x))) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3611j1)) {
            K(viewDataBinding);
            return;
        }
        C3611j1 c3611j1 = (C3611j1) abstractC3245w;
        CollectionItemView collectionItemView = this.f43593k;
        if ((collectionItemView == null) != (c3611j1.f43593k == null)) {
            viewDataBinding.j0(92, collectionItemView);
        }
        com.apple.android.music.common.R0 r10 = this.l;
        if ((r10 == null) != (c3611j1.l == null)) {
            viewDataBinding.j0(95, r10);
        }
        int i10 = this.f43594x;
        if (i10 != c3611j1.f43594x) {
            viewDataBinding.j0(336, Integer.valueOf(i10));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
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
        if (!(obj instanceof C3611j1) || !super.equals(obj)) {
            return false;
        }
        C3611j1 c3611j1 = (C3611j1) obj;
        c3611j1.getClass();
        if ((this.f43593k == null) != (c3611j1.f43593k == null)) {
            return false;
        }
        return (this.l == null) == (c3611j1.l == null) && this.f43594x == c3611j1.f43594x;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        return (((((super.hashCode() * 28629151) + (this.f43593k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + this.f43594x;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.small_list_h_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SmallListHItemBindingModel_{contentItem=" + this.f43593k + ", controller=" + this.l + ", position=" + this.f43594x + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
