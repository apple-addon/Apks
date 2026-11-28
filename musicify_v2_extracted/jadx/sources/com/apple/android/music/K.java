package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class K extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Integer f38029H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38030L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f38031M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f38032Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f38033T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f38034U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f38035V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Boolean f38036W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f38037X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Integer f38038Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f38039Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f38040a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f38041b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public C3348b f38042c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Integer f38043d0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.epoxy.b0<K, AbstractC3235l.a> f38044k;
    public com.airbnb.epoxy.g0<K, AbstractC3235l.a> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.h0<K, AbstractC3235l.a> f38045x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.lifecycle.H<String[]> f38046y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        com.airbnb.epoxy.h0<K, AbstractC3235l.a> h0Var = this.f38045x;
        if (h0Var != null) {
            h0Var.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ void x(int i10, AbstractC3243u abstractC3243u) {
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.imageUrls, this.f38046y)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38029H)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f38030L)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f38031M)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38032Q)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38033T)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38034U)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.notes, this.f38035V)) {
            throw new IllegalStateException("The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isAddMusicMode, this.f38036W)) {
            throw new IllegalStateException("The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelectAllChecked, Boolean.valueOf(this.f38037X))) {
            throw new IllegalStateException("The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(32, this.f38038Y)) {
            throw new IllegalStateException("The attribute audioTraits was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(339, this.f38039Z)) {
            throw new IllegalStateException("The attribute profileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(224, Boolean.valueOf(this.f38040a0))) {
            throw new IllegalStateException("The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, Boolean.valueOf(this.f38041b0))) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(7, this.f38042c0)) {
            throw new IllegalStateException("The attribute actionButtonState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(94, this.f38043d0)) {
            throw new IllegalStateException("The attribute contrastGradientColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof K)) {
            K(viewDataBinding);
            return;
        }
        K k10 = (K) abstractC3245w;
        androidx.lifecycle.H<String[]> h3 = this.f38046y;
        if (h3 == null ? k10.f38046y != null : !h3.equals(k10.f38046y)) {
            viewDataBinding.j0(BR.imageUrls, this.f38046y);
        }
        Integer num = this.f38029H;
        if (num == null ? k10.f38029H != null : !num.equals(k10.f38029H)) {
            viewDataBinding.j0(26, this.f38029H);
        }
        String str = this.f38030L;
        if (str == null ? k10.f38030L != null : !str.equals(k10.f38030L)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f38030L);
        }
        Integer num2 = this.f38031M;
        if (num2 == null ? k10.f38031M != null : !num2.equals(k10.f38031M)) {
            viewDataBinding.j0(323, this.f38031M);
        }
        String str2 = this.f38032Q;
        if (str2 == null ? k10.f38032Q != null : !str2.equals(k10.f38032Q)) {
            viewDataBinding.j0(BR.title, this.f38032Q);
        }
        String str3 = this.f38033T;
        if (str3 == null ? k10.f38033T != null : !str3.equals(k10.f38033T)) {
            viewDataBinding.j0(BR.subtitle, this.f38033T);
        }
        String str4 = this.f38034U;
        if (str4 == null ? k10.f38034U != null : !str4.equals(k10.f38034U)) {
            viewDataBinding.j0(108, this.f38034U);
        }
        String str5 = this.f38035V;
        if (str5 == null ? k10.f38035V != null : !str5.equals(k10.f38035V)) {
            viewDataBinding.j0(BR.notes, this.f38035V);
        }
        Boolean bool = this.f38036W;
        if (bool == null ? k10.f38036W != null : !bool.equals(k10.f38036W)) {
            viewDataBinding.j0(BR.isAddMusicMode, this.f38036W);
        }
        boolean z10 = this.f38037X;
        if (z10 != k10.f38037X) {
            viewDataBinding.j0(BR.isSelectAllChecked, Boolean.valueOf(z10));
        }
        Integer num3 = this.f38038Y;
        if (num3 == null ? k10.f38038Y != null : !num3.equals(k10.f38038Y)) {
            viewDataBinding.j0(32, this.f38038Y);
        }
        List<p020ai.u<String, String, String>> list = this.f38039Z;
        if (list == null ? k10.f38039Z != null : !list.equals(k10.f38039Z)) {
            viewDataBinding.j0(339, this.f38039Z);
        }
        boolean z11 = this.f38040a0;
        if (z11 != k10.f38040a0) {
            viewDataBinding.j0(224, Boolean.valueOf(z11));
        }
        boolean z12 = this.f38041b0;
        if (z12 != k10.f38041b0) {
            viewDataBinding.j0(BR.isDarkArtwork, Boolean.valueOf(z12));
        }
        C3348b c3348b = this.f38042c0;
        if (c3348b == null ? k10.f38042c0 != null : !c3348b.equals(k10.f38042c0)) {
            viewDataBinding.j0(7, this.f38042c0);
        }
        Integer num4 = this.f38043d0;
        Integer num5 = k10.f38043d0;
        if (num4 != null) {
            if (num4.equals(num5)) {
                return;
            }
        } else if (num5 == null) {
            return;
        }
        viewDataBinding.j0(94, this.f38043d0);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        com.airbnb.epoxy.g0<K, AbstractC3235l.a> g0Var = this.l;
        if (g0Var != null) {
            g0Var.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.b0<K, AbstractC3235l.a> b0Var = this.f38044k;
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
        if (!(obj instanceof K) || !super.equals(obj)) {
            return false;
        }
        K k10 = (K) obj;
        if ((this.f38044k == null) != (k10.f38044k == null)) {
            return false;
        }
        if ((this.l == null) != (k10.l == null)) {
            return false;
        }
        if ((this.f38045x == null) != (k10.f38045x == null)) {
            return false;
        }
        androidx.lifecycle.H<String[]> h3 = this.f38046y;
        if (h3 == null ? k10.f38046y != null : !h3.equals(k10.f38046y)) {
            return false;
        }
        Integer num = this.f38029H;
        if (num == null ? k10.f38029H != null : !num.equals(k10.f38029H)) {
            return false;
        }
        String str = this.f38030L;
        if (str == null ? k10.f38030L != null : !str.equals(k10.f38030L)) {
            return false;
        }
        Integer num2 = this.f38031M;
        if (num2 == null ? k10.f38031M != null : !num2.equals(k10.f38031M)) {
            return false;
        }
        String str2 = this.f38032Q;
        if (str2 == null ? k10.f38032Q != null : !str2.equals(k10.f38032Q)) {
            return false;
        }
        String str3 = this.f38033T;
        if (str3 == null ? k10.f38033T != null : !str3.equals(k10.f38033T)) {
            return false;
        }
        String str4 = this.f38034U;
        if (str4 == null ? k10.f38034U != null : !str4.equals(k10.f38034U)) {
            return false;
        }
        String str5 = this.f38035V;
        if (str5 == null ? k10.f38035V != null : !str5.equals(k10.f38035V)) {
            return false;
        }
        Boolean bool = this.f38036W;
        if (bool == null ? k10.f38036W != null : !bool.equals(k10.f38036W)) {
            return false;
        }
        if (this.f38037X != k10.f38037X) {
            return false;
        }
        Integer num3 = this.f38038Y;
        if (num3 == null ? k10.f38038Y != null : !num3.equals(k10.f38038Y)) {
            return false;
        }
        List<p020ai.u<String, String, String>> list = this.f38039Z;
        if (list == null ? k10.f38039Z != null : !list.equals(k10.f38039Z)) {
            return false;
        }
        if (this.f38040a0 != k10.f38040a0 || this.f38041b0 != k10.f38041b0) {
            return false;
        }
        C3348b c3348b = this.f38042c0;
        if (c3348b == null ? k10.f38042c0 != null : !c3348b.equals(k10.f38042c0)) {
            return false;
        }
        Integer num4 = this.f38043d0;
        return num4 == null ? k10.f38043d0 == null : num4.equals(k10.f38043d0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + (this.f38044k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 961) + (this.f38045x == null ? 0 : 1)) * 31;
        androidx.lifecycle.H<String[]> h3 = this.f38046y;
        int iHashCode2 = (iHashCode + (h3 != null ? h3.hashCode() : 0)) * 31;
        Integer num = this.f38029H;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f38030L;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.f38031M;
        int iHashCode5 = (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str2 = this.f38032Q;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38033T;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38034U;
        int iHashCode8 = (iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38035V;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool = this.f38036W;
        int iHashCode10 = (((iHashCode9 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.f38037X ? 1 : 0)) * 31;
        Integer num3 = this.f38038Y;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f38039Z;
        int iHashCode12 = (((((iHashCode11 + (list != null ? list.hashCode() : 0)) * 31) + (this.f38040a0 ? 1 : 0)) * 31) + (this.f38041b0 ? 1 : 0)) * 31;
        C3348b c3348b = this.f38042c0;
        int iHashCode13 = (iHashCode12 + (c3348b != null ? c3348b.hashCode() : 0)) * 31;
        Integer num4 = this.f38043d0;
        return iHashCode13 + (num4 != null ? num4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.epoxy_layout_collection_page_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "CollectionPageHeaderBindingModel_{imageUrls=" + this.f38046y + ", artworkBGColor=" + this.f38029H + ", videoAssetUrl=" + this.f38030L + ", placeholderId=" + this.f38031M + ", title=" + this.f38032Q + ", subtitle=" + this.f38033T + ", description=" + this.f38034U + ", notes=" + this.f38035V + ", isAddMusicMode=" + this.f38036W + ", isSelectAllChecked=" + this.f38037X + ", audioTraits=" + this.f38038Y + ", profileAttributesList=" + this.f38039Z + ", isFavorite=" + this.f38040a0 + ", isDarkArtwork=" + this.f38041b0 + ", actionButtonState=" + this.f38042c0 + ", contrastGradientColor=" + this.f38043d0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        com.airbnb.epoxy.h0<K, AbstractC3235l.a> h0Var = this.f38045x;
        if (h0Var != null) {
            h0Var.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
