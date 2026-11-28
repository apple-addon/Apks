package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4061s0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<C4061s0, AbstractC3235l.a> f48700k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f48701x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f48702y;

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
        if (!viewDataBinding.j0(BR.title, this.l)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.textColor, null)) {
            throw new IllegalStateException("The attribute textColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(38, null)) {
            throw new IllegalStateException("The attribute backgroundColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.itemChecked, Boolean.valueOf(this.f48701x))) {
            throw new IllegalStateException("The attribute itemChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.sortOrdering, this.f48702y)) {
            throw new IllegalStateException("The attribute sortOrdering was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C4061s0)) {
            K(viewDataBinding);
            return;
        }
        C4061s0 c4061s0 = (C4061s0) abstractC3245w;
        String str = this.l;
        if (str == null ? c4061s0.l != null : !str.equals(c4061s0.l)) {
            viewDataBinding.j0(BR.title, this.l);
        }
        boolean z10 = this.f48701x;
        if (z10 != c4061s0.f48701x) {
            viewDataBinding.j0(BR.itemChecked, Boolean.valueOf(z10));
        }
        Integer num = this.f48702y;
        Integer num2 = c4061s0.f48702y;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.j0(BR.sortOrdering, this.f48702y);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<C4061s0, AbstractC3235l.a> b0Var = this.f48700k;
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
        if (!(obj instanceof C4061s0) || !super.equals(obj)) {
            return false;
        }
        C4061s0 c4061s0 = (C4061s0) obj;
        if ((this.f48700k == null) != (c4061s0.f48700k == null)) {
            return false;
        }
        String str = this.l;
        if (str == null ? c4061s0.l != null : !str.equals(c4061s0.l)) {
            return false;
        }
        if (this.f48701x != c4061s0.f48701x) {
            return false;
        }
        Integer num = this.f48702y;
        return num == null ? c4061s0.f48702y == null : num.equals(c4061s0.f48702y);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f48700k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 29791) + (this.f48701x ? 1 : 0)) * 31;
        Integer num = this.f48702y;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.list_item_actionsheet;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ListItemActionsheetBindingModel_{title=" + this.l + ", textColor=null, backgroundColor=null, itemChecked=" + this.f48701x + ", sortOrdering=" + this.f48702y + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
