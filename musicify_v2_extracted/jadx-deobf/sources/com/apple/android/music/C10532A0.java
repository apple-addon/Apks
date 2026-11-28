package com.apple.android.music;

import android.text.SpannableString;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p196J4.C2599M;

/* JADX INFO: renamed from: com.apple.android.music.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10532A0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38435H;

    /* JADX INFO: renamed from: L */
    public SpannableString f38436L;

    /* JADX INFO: renamed from: M */
    public Boolean f38437M;

    /* JADX INFO: renamed from: Q */
    public Boolean f38438Q;

    /* JADX INFO: renamed from: k */
    public C2599M f38439k;

    /* JADX INFO: renamed from: l */
    public AbstractC9138H<String[]> f38440l;

    /* JADX INFO: renamed from: x */
    public String f38441x;

    /* JADX INFO: renamed from: y */
    public Integer f38442y;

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
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38440l)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38441x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(131, this.f38442y)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(80, this.f38435H)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(135, this.f38436L)) {
            throw new IllegalStateException("The attribute expiryString was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.isButtonEnabled, this.f38437M)) {
            throw new IllegalStateException("The attribute isButtonEnabled was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.showShareButtons, this.f38438Q)) {
            throw new IllegalStateException("The attribute showShareButtons was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10532A0)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10532A0 c10532a0 = (C10532A0) abstractC10469w;
        AbstractC9138H<String[]> abstractC9138H = this.f38440l;
        if (abstractC9138H == null ? c10532a0.f38440l != null : !abstractC9138H.equals(c10532a0.f38440l)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrls, this.f38440l);
        }
        String str = this.f38441x;
        if (str == null ? c10532a0.f38441x != null : !str.equals(c10532a0.f38441x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38441x);
        }
        Integer num = this.f38442y;
        if (num == null ? c10532a0.f38442y != null : !num.equals(c10532a0.f38442y)) {
            viewDataBinding.mo11688j0(131, this.f38442y);
        }
        String str2 = this.f38435H;
        if (str2 == null ? c10532a0.f38435H != null : !str2.equals(c10532a0.f38435H)) {
            viewDataBinding.mo11688j0(80, this.f38435H);
        }
        SpannableString spannableString = this.f38436L;
        if (spannableString == null ? c10532a0.f38436L != null : !spannableString.equals(c10532a0.f38436L)) {
            viewDataBinding.mo11688j0(135, this.f38436L);
        }
        Boolean bool = this.f38437M;
        if (bool == null ? c10532a0.f38437M != null : !bool.equals(c10532a0.f38437M)) {
            viewDataBinding.mo11688j0(C13449BR.isButtonEnabled, this.f38437M);
        }
        Boolean bool2 = this.f38438Q;
        Boolean bool3 = c10532a0.f38438Q;
        if (bool2 != null) {
            if (bool2.equals(bool3)) {
                return;
            }
        } else if (bool3 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.showShareButtons, this.f38438Q);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C2599M c2599m = this.f38439k;
        if (c2599m != null) {
            c2599m.onModelBound(this, aVar, i10);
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
        AbstractC9138H<String[]> abstractC9138H;
        String str;
        Integer num;
        String str2;
        SpannableString spannableString;
        Boolean bool;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof C10532A0) && super.equals(obj)) {
                C10532A0 c10532a0 = (C10532A0) obj;
                if ((this.f38439k == null) == (c10532a0.f38439k == null) && ((abstractC9138H = this.f38440l) == null ? c10532a0.f38440l == null : abstractC9138H.equals(c10532a0.f38440l)) && ((str = this.f38441x) == null ? c10532a0.f38441x == null : str.equals(c10532a0.f38441x)) && ((num = this.f38442y) == null ? c10532a0.f38442y == null : num.equals(c10532a0.f38442y)) && ((str2 = this.f38435H) == null ? c10532a0.f38435H == null : str2.equals(c10532a0.f38435H)) && ((spannableString = this.f38436L) == null ? c10532a0.f38436L == null : spannableString.equals(c10532a0.f38436L)) && ((bool = this.f38437M) == null ? c10532a0.f38437M == null : bool.equals(c10532a0.f38437M)) && ((bool2 = this.f38438Q) == null ? c10532a0.f38438Q == null : bool2.equals(c10532a0.f38438Q))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38439k != null ? 1 : 0)) * 923521;
        AbstractC9138H<String[]> abstractC9138H = this.f38440l;
        int iHashCode2 = (iHashCode + (abstractC9138H != null ? abstractC9138H.hashCode() : 0)) * 31;
        String str = this.f38441x;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f38442y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f38435H;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        SpannableString spannableString = this.f38436L;
        int iHashCode6 = (iHashCode5 + (spannableString != null ? spannableString.hashCode() : 0)) * 31;
        Boolean bool = this.f38437M;
        int iHashCode7 = (iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f38438Q;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.manage_collab_header;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "ManageCollabHeaderBindingModel_{imageUrls=" + this.f38440l + ", title=" + this.f38441x + ", entityType=" + this.f38442y + ", cloudLibraryId=" + this.f38435H + ", expiryString=" + ((Object) this.f38436L) + ", isButtonEnabled=" + this.f38437M + ", showShareButtons=" + this.f38438Q + "}" + super.toString();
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
