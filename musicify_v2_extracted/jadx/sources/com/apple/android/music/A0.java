package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f37840H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public SpannableString f37841L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Boolean f37842M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Boolean f37843Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J4.M f37844k;
    public androidx.lifecycle.H<String[]> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f37845x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f37846y;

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
        if (!viewDataBinding.j0(BR.imageUrls, this.l)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f37845x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f37846y)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(80, this.f37840H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(135, this.f37841L)) {
            throw new IllegalStateException("The attribute expiryString was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isButtonEnabled, this.f37842M)) {
            throw new IllegalStateException("The attribute isButtonEnabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.showShareButtons, this.f37843Q)) {
            throw new IllegalStateException("The attribute showShareButtons was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof A0)) {
            K(viewDataBinding);
            return;
        }
        A0 a10 = (A0) abstractC3245w;
        androidx.lifecycle.H<String[]> h3 = this.l;
        if (h3 == null ? a10.l != null : !h3.equals(a10.l)) {
            viewDataBinding.j0(BR.imageUrls, this.l);
        }
        String str = this.f37845x;
        if (str == null ? a10.f37845x != null : !str.equals(a10.f37845x)) {
            viewDataBinding.j0(BR.title, this.f37845x);
        }
        Integer num = this.f37846y;
        if (num == null ? a10.f37846y != null : !num.equals(a10.f37846y)) {
            viewDataBinding.j0(131, this.f37846y);
        }
        String str2 = this.f37840H;
        if (str2 == null ? a10.f37840H != null : !str2.equals(a10.f37840H)) {
            viewDataBinding.j0(80, this.f37840H);
        }
        SpannableString spannableString = this.f37841L;
        if (spannableString == null ? a10.f37841L != null : !spannableString.equals(a10.f37841L)) {
            viewDataBinding.j0(135, this.f37841L);
        }
        Boolean bool = this.f37842M;
        if (bool == null ? a10.f37842M != null : !bool.equals(a10.f37842M)) {
            viewDataBinding.j0(BR.isButtonEnabled, this.f37842M);
        }
        Boolean bool2 = this.f37843Q;
        Boolean bool3 = a10.f37843Q;
        if (bool2 != null) {
            if (bool2.equals(bool3)) {
                return;
            }
        } else if (bool3 == null) {
            return;
        }
        viewDataBinding.j0(BR.showShareButtons, this.f37843Q);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        J4.M m10 = this.f37844k;
        if (m10 != null) {
            m10.onModelBound(this, aVar, i10);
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
        androidx.lifecycle.H<String[]> h3;
        String str;
        Integer num;
        String str2;
        SpannableString spannableString;
        Boolean bool;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof A0) && super.equals(obj)) {
                A0 a10 = (A0) obj;
                if ((this.f37844k == null) == (a10.f37844k == null) && ((h3 = this.l) == null ? a10.l == null : h3.equals(a10.l)) && ((str = this.f37845x) == null ? a10.f37845x == null : str.equals(a10.f37845x)) && ((num = this.f37846y) == null ? a10.f37846y == null : num.equals(a10.f37846y)) && ((str2 = this.f37840H) == null ? a10.f37840H == null : str2.equals(a10.f37840H)) && ((spannableString = this.f37841L) == null ? a10.f37841L == null : spannableString.equals(a10.f37841L)) && ((bool = this.f37842M) == null ? a10.f37842M == null : bool.equals(a10.f37842M)) && ((bool2 = this.f37843Q) == null ? a10.f37843Q == null : bool2.equals(a10.f37843Q))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f37844k != null ? 1 : 0)) * 923521;
        androidx.lifecycle.H<String[]> h3 = this.l;
        int iHashCode2 = (iHashCode + (h3 != null ? h3.hashCode() : 0)) * 31;
        String str = this.f37845x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f37846y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f37840H;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        SpannableString spannableString = this.f37841L;
        int iHashCode6 = (iHashCode5 + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        Boolean bool = this.f37842M;
        int iHashCode7 = (iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f37843Q;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.manage_collab_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ManageCollabHeaderBindingModel_{imageUrls=" + this.l + ", title=" + this.f37845x + ", entityType=" + this.f37846y + ", cloudLibraryId=" + this.f37840H + ", expiryString=" + ((Object) this.f37841L) + ", isButtonEnabled=" + this.f37842M + ", showShareButtons=" + this.f37843Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
