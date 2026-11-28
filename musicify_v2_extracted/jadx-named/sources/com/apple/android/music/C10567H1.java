package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.listennow.C13176U;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10567H1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38622H;

    /* JADX INFO: renamed from: k */
    public C13176U f38623k;

    /* JADX INFO: renamed from: l */
    public String f38624l;

    /* JADX INFO: renamed from: x */
    public String f38625x;

    /* JADX INFO: renamed from: y */
    public String f38626y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38624l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38625x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38626y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(100, this.f38622H)) {
            throw new IllegalStateException("The attribute cta was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10567H1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10567H1 c10567h1 = (C10567H1) abstractC10469w;
        String str = this.f38624l;
        if (str == null ? c10567h1.f38624l != null : !str.equals(c10567h1.f38624l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38624l);
        }
        String str2 = this.f38625x;
        if (str2 == null ? c10567h1.f38625x != null : !str2.equals(c10567h1.f38625x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38625x);
        }
        String str3 = this.f38626y;
        if (str3 == null ? c10567h1.f38626y != null : !str3.equals(c10567h1.f38626y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38626y);
        }
        String str4 = this.f38622H;
        String str5 = c10567h1.f38622H;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.mo11688j0(100, this.f38622H);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C13176U c13176u = this.f38623k;
        if (c13176u != null) {
            c13176u.onModelBound(this, aVar, i10);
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
        if (obj != this) {
            if ((obj instanceof C10567H1) && super.equals(obj)) {
                C10567H1 c10567h1 = (C10567H1) obj;
                if ((this.f38623k == null) == (c10567h1.f38623k == null) && ((str = this.f38624l) == null ? c10567h1.f38624l == null : str.equals(c10567h1.f38624l)) && ((str2 = this.f38625x) == null ? c10567h1.f38625x == null : str2.equals(c10567h1.f38625x)) && ((str3 = this.f38626y) == null ? c10567h1.f38626y == null : str3.equals(c10567h1.f38626y)) && ((str4 = this.f38622H) == null ? c10567h1.f38622H == null : str4.equals(c10567h1.f38622H))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38623k != null ? 1 : 0)) * 923521;
        String str = this.f38624l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38625x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38626y;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38622H;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.unsubscribed_upsell;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "UnsubscribedUpsellBindingModel_{imageUrl=" + this.f38624l + ", title=" + this.f38625x + ", subtitle=" + this.f38626y + ", cta=" + this.f38622H + "}" + super.toString();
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
