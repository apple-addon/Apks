package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p060Cg.C0638a;

/* JADX INFO: renamed from: com.apple.android.music.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10657c1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public Boolean f39571H;

    /* JADX INFO: renamed from: L */
    public Boolean f39572L;

    /* JADX INFO: renamed from: M */
    public String f39573M;

    /* JADX INFO: renamed from: Q */
    public String f39574Q;

    /* JADX INFO: renamed from: k */
    public C0638a f39575k;

    /* JADX INFO: renamed from: l */
    public Integer f39576l;

    /* JADX INFO: renamed from: x */
    public String f39577x;

    /* JADX INFO: renamed from: y */
    public String f39578y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.sideImage, this.f39576l)) {
            throw new IllegalStateException("The attribute sideImage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f39577x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39578y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(64, this.f39571H)) {
            throw new IllegalStateException("The attribute buttonShow was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(49, this.f39572L)) {
            throw new IllegalStateException("The attribute bottomDividerGone was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(341, this.f39573M)) {
            throw new IllegalStateException("The attribute profileImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.profileUserName, this.f39574Q)) {
            throw new IllegalStateException("The attribute profileUserName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10657c1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10657c1 c10657c1 = (C10657c1) abstractC10469w;
        Integer num = this.f39576l;
        if (num == null ? c10657c1.f39576l != null : !num.equals(c10657c1.f39576l)) {
            viewDataBinding.mo11688j0(C13449BR.sideImage, this.f39576l);
        }
        String str = this.f39577x;
        if (str == null ? c10657c1.f39577x != null : !str.equals(c10657c1.f39577x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f39577x);
        }
        String str2 = this.f39578y;
        if (str2 == null ? c10657c1.f39578y != null : !str2.equals(c10657c1.f39578y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f39578y);
        }
        Boolean bool = this.f39571H;
        if (bool == null ? c10657c1.f39571H != null : !bool.equals(c10657c1.f39571H)) {
            viewDataBinding.mo11688j0(64, this.f39571H);
        }
        Boolean bool2 = this.f39572L;
        if (bool2 == null ? c10657c1.f39572L != null : !bool2.equals(c10657c1.f39572L)) {
            viewDataBinding.mo11688j0(49, this.f39572L);
        }
        String str3 = this.f39573M;
        if (str3 == null ? c10657c1.f39573M != null : !str3.equals(c10657c1.f39573M)) {
            viewDataBinding.mo11688j0(341, this.f39573M);
        }
        String str4 = this.f39574Q;
        String str5 = c10657c1.f39574Q;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.profileUserName, this.f39574Q);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C0638a c0638a = this.f39575k;
        if (c0638a != null) {
            c0638a.onModelBound(this, aVar, i10);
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
        Integer num;
        String str;
        String str2;
        Boolean bool;
        Boolean bool2;
        String str3;
        String str4;
        if (obj != this) {
            if ((obj instanceof C10657c1) && super.equals(obj)) {
                C10657c1 c10657c1 = (C10657c1) obj;
                if ((this.f39575k == null) == (c10657c1.f39575k == null) && ((num = this.f39576l) == null ? c10657c1.f39576l == null : num.equals(c10657c1.f39576l)) && ((str = this.f39577x) == null ? c10657c1.f39577x == null : str.equals(c10657c1.f39577x)) && ((str2 = this.f39578y) == null ? c10657c1.f39578y == null : str2.equals(c10657c1.f39578y)) && ((bool = this.f39571H) == null ? c10657c1.f39571H == null : bool.equals(c10657c1.f39571H)) && ((bool2 = this.f39572L) == null ? c10657c1.f39572L == null : bool2.equals(c10657c1.f39572L)) && ((str3 = this.f39573M) == null ? c10657c1.f39573M == null : str3.equals(c10657c1.f39573M)) && ((str4 = this.f39574Q) == null ? c10657c1.f39574Q == null : str4.equals(c10657c1.f39574Q))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f39575k != null ? 1 : 0)) * 923521;
        Integer num = this.f39576l;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f39577x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f39578y;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.f39571H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f39572L;
        int iHashCode6 = (iHashCode5 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str3 = this.f39573M;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f39574Q;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.shareplay_session_manager_list_item;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ShareplaySessionManagerListItemBindingModel_{sideImage=" + this.f39576l + ", title=" + this.f39577x + ", subtitle=" + this.f39578y + ", buttonShow=" + this.f39571H + ", bottomDividerGone=" + this.f39572L + ", profileImageUrl=" + this.f39573M + ", profileUserName=" + this.f39574Q + "}" + super.toString();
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
