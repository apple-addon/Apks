package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3257c1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f38403H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Boolean f38404L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38405M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f38406Q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Cg.a f38407k;
    public Integer l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38408x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f38409y;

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
        if (!viewDataBinding.j0(BR.sideImage, this.l)) {
            throw new IllegalStateException("The attribute sideImage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38408x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38409y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(64, this.f38403H)) {
            throw new IllegalStateException("The attribute buttonShow was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(49, this.f38404L)) {
            throw new IllegalStateException("The attribute bottomDividerGone was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(341, this.f38405M)) {
            throw new IllegalStateException("The attribute profileImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.profileUserName, this.f38406Q)) {
            throw new IllegalStateException("The attribute profileUserName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3257c1)) {
            K(viewDataBinding);
            return;
        }
        C3257c1 c3257c1 = (C3257c1) abstractC3245w;
        Integer num = this.l;
        if (num == null ? c3257c1.l != null : !num.equals(c3257c1.l)) {
            viewDataBinding.j0(BR.sideImage, this.l);
        }
        String str = this.f38408x;
        if (str == null ? c3257c1.f38408x != null : !str.equals(c3257c1.f38408x)) {
            viewDataBinding.j0(BR.title, this.f38408x);
        }
        String str2 = this.f38409y;
        if (str2 == null ? c3257c1.f38409y != null : !str2.equals(c3257c1.f38409y)) {
            viewDataBinding.j0(BR.subtitle, this.f38409y);
        }
        Boolean bool = this.f38403H;
        if (bool == null ? c3257c1.f38403H != null : !bool.equals(c3257c1.f38403H)) {
            viewDataBinding.j0(64, this.f38403H);
        }
        Boolean bool2 = this.f38404L;
        if (bool2 == null ? c3257c1.f38404L != null : !bool2.equals(c3257c1.f38404L)) {
            viewDataBinding.j0(49, this.f38404L);
        }
        String str3 = this.f38405M;
        if (str3 == null ? c3257c1.f38405M != null : !str3.equals(c3257c1.f38405M)) {
            viewDataBinding.j0(341, this.f38405M);
        }
        String str4 = this.f38406Q;
        String str5 = c3257c1.f38406Q;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.j0(BR.profileUserName, this.f38406Q);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        Cg.a aVar2 = this.f38407k;
        if (aVar2 != null) {
            aVar2.onModelBound(this, aVar, i10);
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
        Integer num;
        String str;
        String str2;
        Boolean bool;
        Boolean bool2;
        String str3;
        String str4;
        if (obj != this) {
            if ((obj instanceof C3257c1) && super.equals(obj)) {
                C3257c1 c3257c1 = (C3257c1) obj;
                if ((this.f38407k == null) == (c3257c1.f38407k == null) && ((num = this.l) == null ? c3257c1.l == null : num.equals(c3257c1.l)) && ((str = this.f38408x) == null ? c3257c1.f38408x == null : str.equals(c3257c1.f38408x)) && ((str2 = this.f38409y) == null ? c3257c1.f38409y == null : str2.equals(c3257c1.f38409y)) && ((bool = this.f38403H) == null ? c3257c1.f38403H == null : bool.equals(c3257c1.f38403H)) && ((bool2 = this.f38404L) == null ? c3257c1.f38404L == null : bool2.equals(c3257c1.f38404L)) && ((str3 = this.f38405M) == null ? c3257c1.f38405M == null : str3.equals(c3257c1.f38405M)) && ((str4 = this.f38406Q) == null ? c3257c1.f38406Q == null : str4.equals(c3257c1.f38406Q))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38407k != null ? 1 : 0)) * 923521;
        Integer num = this.l;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f38408x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38409y;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.f38403H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f38404L;
        int iHashCode6 = (iHashCode5 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str3 = this.f38405M;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38406Q;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.shareplay_session_manager_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "ShareplaySessionManagerListItemBindingModel_{sideImage=" + this.l + ", title=" + this.f38408x + ", subtitle=" + this.f38409y + ", buttonShow=" + this.f38403H + ", bottomDividerGone=" + this.f38404L + ", profileImageUrl=" + this.f38405M + ", profileUserName=" + this.f38406Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
