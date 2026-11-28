package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.playback.C13449BR;
import p138G8.C1602w;

/* JADX INFO: renamed from: com.apple.android.music.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C15655x0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f53069H;

    /* JADX INFO: renamed from: L */
    public String f53070L;

    /* JADX INFO: renamed from: M */
    public String f53071M;

    /* JADX INFO: renamed from: Q */
    public Float f53072Q;

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C15655x0, AbstractC10432l.a> f53073k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10423g0<C15655x0, AbstractC10432l.a> f53074l;

    /* JADX INFO: renamed from: x */
    public C1602w f53075x;

    /* JADX INFO: renamed from: y */
    public String f53076y;

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        C1602w c1602w = this.f53075x;
        if (c1602w != null) {
            c1602w.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(318, this.f53076y)) {
            throw new IllegalStateException("The attribute pageTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(341, this.f53069H)) {
            throw new IllegalStateException("The attribute profileImageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f53070L)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.profileUserName, this.f53071M)) {
            throw new IllegalStateException("The attribute profileUserName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(50, this.f53072Q)) {
            throw new IllegalStateException("The attribute bottomMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C15655x0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C15655x0 c15655x0 = (C15655x0) abstractC10469w;
        String str = this.f53076y;
        if (str == null ? c15655x0.f53076y != null : !str.equals(c15655x0.f53076y)) {
            viewDataBinding.mo11688j0(318, this.f53076y);
        }
        String str2 = this.f53069H;
        if (str2 == null ? c15655x0.f53069H != null : !str2.equals(c15655x0.f53069H)) {
            viewDataBinding.mo11688j0(341, this.f53069H);
        }
        String str3 = this.f53070L;
        if (str3 == null ? c15655x0.f53070L != null : !str3.equals(c15655x0.f53070L)) {
            viewDataBinding.mo11688j0(26, this.f53070L);
        }
        String str4 = this.f53071M;
        if (str4 == null ? c15655x0.f53071M != null : !str4.equals(c15655x0.f53071M)) {
            viewDataBinding.mo11688j0(C13449BR.profileUserName, this.f53071M);
        }
        Float f10 = this.f53072Q;
        Float f11 = c15655x0.f53072Q;
        if (f10 != null) {
            if (f10.equals(f11)) {
                return;
            }
        } else if (f11 == null) {
            return;
        }
        viewDataBinding.mo11688j0(50, this.f53072Q);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: M */
    public final void mo2337A(AbstractC10432l.a aVar) {
        super.mo2337A(aVar);
        InterfaceC10423g0<C15655x0, AbstractC10432l.a> interfaceC10423g0 = this.f53074l;
        if (interfaceC10423g0 != null) {
            interfaceC10423g0.mo220d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C15655x0, AbstractC10432l.a> interfaceC10411b0 = this.f53073k;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, aVar, i10);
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
        Float f10;
        if (obj != this) {
            if ((obj instanceof C15655x0) && super.equals(obj)) {
                C15655x0 c15655x0 = (C15655x0) obj;
                if ((this.f53073k == null) == (c15655x0.f53073k == null)) {
                    if ((this.f53074l == null) == (c15655x0.f53074l == null)) {
                        if ((this.f53075x == null) == (c15655x0.f53075x == null) && ((str = this.f53076y) == null ? c15655x0.f53076y == null : str.equals(c15655x0.f53076y)) && ((str2 = this.f53069H) == null ? c15655x0.f53069H == null : str2.equals(c15655x0.f53069H)) && ((str3 = this.f53070L) == null ? c15655x0.f53070L == null : str3.equals(c15655x0.f53070L)) && ((str4 = this.f53071M) == null ? c15655x0.f53071M == null : str4.equals(c15655x0.f53071M)) && ((f10 = this.f53072Q) == null ? c15655x0.f53072Q == null : f10.equals(c15655x0.f53072Q))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f53073k != null ? 1 : 0)) * 31) + (this.f53074l != null ? 1 : 0)) * 31) + (this.f53075x == null ? 0 : 1)) * 961;
        String str = this.f53076y;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f53069H;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f53070L;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f53071M;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Float f10 = this.f53072Q;
        return iHashCode5 + (f10 != null ? f10.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.listen_now_page_header_c2_profile;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ListenNowPageHeaderC2ProfileBindingModel_{pageTitle=" + this.f53076y + ", profileImageUrl=" + this.f53069H + ", artworkBGColor=" + this.f53070L + ", profileUserName=" + this.f53071M + ", bottomMarginOverride=" + this.f53072Q + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C1602w c1602w = this.f53075x;
        if (c1602w != null) {
            c1602w.mo218g(this, aVar, i10);
        }
    }
}
