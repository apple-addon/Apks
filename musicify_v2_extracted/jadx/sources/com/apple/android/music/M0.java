package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class M0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f38083H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public MutableLiveData f38084L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38085M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f38086Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f38087T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f38088U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public String f38089V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f38090W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f38091X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public String f38092Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f38093Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Integer f38094a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f38095b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f38096c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f38097d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public List<p020ai.u<String, String, String>> f38098e0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListenNowEpoxyController.C3749y f38099k;
    public H6.b l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListenNowEpoxyController.A f38100x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ListenNowEpoxyController.C3750z f38101y;

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        ListenNowEpoxyController.C3750z c3750z = this.f38101y;
        if (c3750z != null) {
            c3750z.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) abstractC3243u;
        ListenNowEpoxyController.A a10 = this.f38100x;
        if (a10 != null) {
            a10.g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.j0(BR.explanation, this.f38083H)) {
            throw new IllegalStateException("The attribute explanation was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.imageUrls, this.f38084L)) {
            throw new IllegalStateException("The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(80, this.f38085M)) {
            throw new IllegalStateException("The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(this.f38086Q))) {
            throw new IllegalStateException("The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(72, this.f38087T)) {
            throw new IllegalStateException("The attribute cardBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38088U)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.videoAssetUrl, this.f38089V)) {
            throw new IllegalStateException("The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38090W)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38091X)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(108, this.f38092Y)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38093Z))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, this.f38094a0)) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplanationVisible, Boolean.valueOf(this.f38095b0))) {
            throw new IllegalStateException("The attribute isExplanationVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isLive, Boolean.valueOf(this.f38096c0))) {
            throw new IllegalStateException("The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.upcomingTime, this.f38097d0)) {
            throw new IllegalStateException("The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(41, this.f38098e0)) {
            throw new IllegalStateException("The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof M0)) {
            K(viewDataBinding);
            return;
        }
        M0 m10 = (M0) abstractC3245w;
        String str = this.f38083H;
        if (str == null ? m10.f38083H != null : !str.equals(m10.f38083H)) {
            viewDataBinding.j0(BR.explanation, this.f38083H);
        }
        MutableLiveData mutableLiveData = this.f38084L;
        if (mutableLiveData == null ? m10.f38084L != null : !mutableLiveData.equals(m10.f38084L)) {
            viewDataBinding.j0(BR.imageUrls, this.f38084L);
        }
        String str2 = this.f38085M;
        if (str2 == null ? m10.f38085M != null : !str2.equals(m10.f38085M)) {
            viewDataBinding.j0(80, this.f38085M);
        }
        boolean z10 = this.f38086Q;
        if (z10 != m10.f38086Q) {
            viewDataBinding.j0(BR.isCloudIdUniversal, Boolean.valueOf(z10));
        }
        String str3 = this.f38087T;
        if (str3 == null ? m10.f38087T != null : !str3.equals(m10.f38087T)) {
            viewDataBinding.j0(72, this.f38087T);
        }
        String str4 = this.f38088U;
        if (str4 == null ? m10.f38088U != null : !str4.equals(m10.f38088U)) {
            viewDataBinding.j0(26, this.f38088U);
        }
        String str5 = this.f38089V;
        if (str5 == null ? m10.f38089V != null : !str5.equals(m10.f38089V)) {
            viewDataBinding.j0(BR.videoAssetUrl, this.f38089V);
        }
        String str6 = this.f38090W;
        if (str6 == null ? m10.f38090W != null : !str6.equals(m10.f38090W)) {
            viewDataBinding.j0(BR.title, this.f38090W);
        }
        String str7 = this.f38091X;
        if (str7 == null ? m10.f38091X != null : !str7.equals(m10.f38091X)) {
            viewDataBinding.j0(BR.subtitle, this.f38091X);
        }
        String str8 = this.f38092Y;
        if (str8 == null ? m10.f38092Y != null : !str8.equals(m10.f38092Y)) {
            viewDataBinding.j0(108, this.f38092Y);
        }
        boolean z11 = this.f38093Z;
        if (z11 != m10.f38093Z) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z11));
        }
        Integer num = this.f38094a0;
        if (num == null ? m10.f38094a0 != null : !num.equals(m10.f38094a0)) {
            viewDataBinding.j0(131, this.f38094a0);
        }
        boolean z12 = this.f38095b0;
        if (z12 != m10.f38095b0) {
            viewDataBinding.j0(BR.isExplanationVisible, Boolean.valueOf(z12));
        }
        boolean z13 = this.f38096c0;
        if (z13 != m10.f38096c0) {
            viewDataBinding.j0(BR.isLive, Boolean.valueOf(z13));
        }
        String str9 = this.f38097d0;
        if (str9 == null ? m10.f38097d0 != null : !str9.equals(m10.f38097d0)) {
            viewDataBinding.j0(BR.upcomingTime, this.f38097d0);
        }
        List<p020ai.u<String, String, String>> list = this.f38098e0;
        List<p020ai.u<String, String, String>> list2 = m10.f38098e0;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        viewDataBinding.j0(41, this.f38098e0);
    }

    @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: M */
    public final void A(AbstractC3235l.a aVar) {
        super.A(aVar);
        H6.b bVar = this.l;
        if (bVar != null) {
            bVar.d(this, aVar);
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.C3749y c3749y = this.f38099k;
        if (c3749y != null) {
            c3749y.onModelBound(this, aVar, i10);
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
        MutableLiveData mutableLiveData;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num;
        String str9;
        List<p020ai.u<String, String, String>> list;
        if (obj != this) {
            if ((obj instanceof M0) && super.equals(obj)) {
                M0 m10 = (M0) obj;
                if ((this.f38099k == null) == (m10.f38099k == null)) {
                    if ((this.l == null) == (m10.l == null)) {
                        if ((this.f38100x == null) == (m10.f38100x == null)) {
                            if ((this.f38101y == null) == (m10.f38101y == null) && ((str = this.f38083H) == null ? m10.f38083H == null : str.equals(m10.f38083H)) && ((mutableLiveData = this.f38084L) == null ? m10.f38084L == null : mutableLiveData.equals(m10.f38084L)) && ((str2 = this.f38085M) == null ? m10.f38085M == null : str2.equals(m10.f38085M)) && this.f38086Q == m10.f38086Q && ((str3 = this.f38087T) == null ? m10.f38087T == null : str3.equals(m10.f38087T)) && ((str4 = this.f38088U) == null ? m10.f38088U == null : str4.equals(m10.f38088U)) && ((str5 = this.f38089V) == null ? m10.f38089V == null : str5.equals(m10.f38089V)) && ((str6 = this.f38090W) == null ? m10.f38090W == null : str6.equals(m10.f38090W)) && ((str7 = this.f38091X) == null ? m10.f38091X == null : str7.equals(m10.f38091X)) && ((str8 = this.f38092Y) == null ? m10.f38092Y == null : str8.equals(m10.f38092Y)) && this.f38093Z == m10.f38093Z && ((num = this.f38094a0) == null ? m10.f38094a0 == null : num.equals(m10.f38094a0)) && this.f38095b0 == m10.f38095b0 && this.f38096c0 == m10.f38096c0 && ((str9 = this.f38097d0) == null ? m10.f38097d0 == null : str9.equals(m10.f38097d0)) && ((list = this.f38098e0) == null ? m10.f38098e0 == null : list.equals(m10.f38098e0))) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.f38099k != null ? 1 : 0)) * 31) + (this.l != null ? 1 : 0)) * 31) + (this.f38100x != null ? 1 : 0)) * 31) + (this.f38101y == null ? 0 : 1)) * 31;
        String str = this.f38083H;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        MutableLiveData mutableLiveData = this.f38084L;
        int iHashCode3 = (iHashCode2 + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31;
        String str2 = this.f38085M;
        int iHashCode4 = (((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f38086Q ? 1 : 0)) * 31;
        String str3 = this.f38087T;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38088U;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38089V;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f38090W;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f38091X;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f38092Y;
        int iHashCode10 = (((iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.f38093Z ? 1 : 0)) * 31;
        Integer num = this.f38094a0;
        int iHashCode11 = (((((iHashCode10 + (num != null ? num.hashCode() : 0)) * 31) + (this.f38095b0 ? 1 : 0)) * 31) + (this.f38096c0 ? 1 : 0)) * 31;
        String str9 = this.f38097d0;
        int iHashCode12 = (iHashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
        List<p020ai.u<String, String, String>> list = this.f38098e0;
        return iHashCode12 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.power_swoosh_container_a;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "PowerSwooshContainerABindingModel_{explanation=" + this.f38083H + ", imageUrls=" + this.f38084L + ", cloudLibraryId=" + this.f38085M + ", isCloudIdUniversal=" + this.f38086Q + ", cardBGColor=" + this.f38087T + ", artworkBGColor=" + this.f38088U + ", videoAssetUrl=" + this.f38089V + ", title=" + this.f38090W + ", subtitle=" + this.f38091X + ", description=" + this.f38092Y + ", isExplicit=" + this.f38093Z + ", entityType=" + this.f38094a0 + ", isExplanationVisible=" + this.f38095b0 + ", isLive=" + this.f38096c0 + ", upcomingTime=" + this.f38097d0 + ", badgeProfileAttributesList=" + this.f38098e0 + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void w(float f10, float f11, int i10, int i11, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.C3750z c3750z = this.f38101y;
        if (c3750z != null) {
            c3750z.a(this, aVar, f10, f11, i10, i11);
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ListenNowEpoxyController.A a10 = this.f38100x;
        if (a10 != null) {
            a10.g(this, aVar, i10);
        }
    }
}
