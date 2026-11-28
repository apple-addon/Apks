package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.apple.android.music.playback.C13449BR;
import p157H6.C1901b;
import p485X8.C7698N;

/* JADX INFO: renamed from: com.apple.android.music.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10553D1 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: H */
    public String f38548H;

    /* JADX INFO: renamed from: L */
    public float f38549L;

    /* JADX INFO: renamed from: M */
    public String f38550M;

    /* JADX INFO: renamed from: Q */
    public String f38551Q;

    /* JADX INFO: renamed from: T */
    public Integer f38552T;

    /* JADX INFO: renamed from: k */
    public C7698N f38553k;

    /* JADX INFO: renamed from: l */
    public C1901b f38554l;

    /* JADX INFO: renamed from: x */
    public String f38555x;

    /* JADX INFO: renamed from: y */
    public String f38556y;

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
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) abstractC10467u;
        C1901b c1901b = this.f38554l;
        if (c1901b != null) {
            c1901b.mo218g(this, aVar, i10);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((AbstractC10432l.a) abstractC10467u);
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: K */
    public final void mo14956K(ViewDataBinding viewDataBinding) {
        if (!viewDataBinding.mo11688j0(336, 0)) {
            throw new IllegalStateException("The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f38555x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38556y)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(108, this.f38548H)) {
            throw new IllegalStateException("The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38549L))) {
            throw new IllegalStateException("The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(26, this.f38550M)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38551Q)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(391, null)) {
            throw new IllegalStateException("The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.mo11688j0(323, this.f38552T)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C10553D1)) {
            mo14956K(viewDataBinding);
            return;
        }
        C10553D1 c10553d1 = (C10553D1) abstractC10469w;
        String str = this.f38555x;
        if (str == null ? c10553d1.f38555x != null : !str.equals(c10553d1.f38555x)) {
            viewDataBinding.mo11688j0(C13449BR.title, this.f38555x);
        }
        String str2 = this.f38556y;
        if (str2 == null ? c10553d1.f38556y != null : !str2.equals(c10553d1.f38556y)) {
            viewDataBinding.mo11688j0(C13449BR.subtitle, this.f38556y);
        }
        String str3 = this.f38548H;
        if (str3 == null ? c10553d1.f38548H != null : !str3.equals(c10553d1.f38548H)) {
            viewDataBinding.mo11688j0(108, this.f38548H);
        }
        if (Float.compare(c10553d1.f38549L, this.f38549L) != 0) {
            viewDataBinding.mo11688j0(C13449BR.imageAspectRatio, Float.valueOf(this.f38549L));
        }
        String str4 = this.f38550M;
        if (str4 == null ? c10553d1.f38550M != null : !str4.equals(c10553d1.f38550M)) {
            viewDataBinding.mo11688j0(26, this.f38550M);
        }
        String str5 = this.f38551Q;
        if (str5 == null ? c10553d1.f38551Q != null : !str5.equals(c10553d1.f38551Q)) {
            viewDataBinding.mo11688j0(C13449BR.imageUrl, this.f38551Q);
        }
        Integer num = this.f38552T;
        Integer num2 = c10553d1.f38552T;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(323, this.f38552T);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C7698N c7698n = this.f38553k;
        if (c7698n != null) {
            c7698n.onModelBound(this, aVar, i10);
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
        String str5;
        Integer num;
        if (obj != this) {
            if ((obj instanceof C10553D1) && super.equals(obj)) {
                C10553D1 c10553d1 = (C10553D1) obj;
                if ((this.f38553k == null) == (c10553d1.f38553k == null)) {
                    if ((this.f38554l == null) == (c10553d1.f38554l == null) && ((str = this.f38555x) == null ? c10553d1.f38555x == null : str.equals(c10553d1.f38555x)) && ((str2 = this.f38556y) == null ? c10553d1.f38556y == null : str2.equals(c10553d1.f38556y)) && ((str3 = this.f38548H) == null ? c10553d1.f38548H == null : str3.equals(c10553d1.f38548H)) && Float.compare(c10553d1.f38549L, this.f38549L) == 0 && ((str4 = this.f38550M) == null ? c10553d1.f38550M == null : str4.equals(c10553d1.f38550M)) && ((str5 = this.f38551Q) == null ? c10553d1.f38551Q == null : str5.equals(c10553d1.f38551Q)) && ((num = this.f38552T) == null ? c10553d1.f38552T == null : num.equals(c10553d1.f38552T))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f38553k != null ? 1 : 0)) * 961) + (this.f38554l == null ? 0 : 1)) * 29791;
        String str = this.f38555x;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38556y;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f38548H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        float f10 = this.f38549L;
        int iFloatToIntBits = (iHashCode4 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str4 = this.f38550M;
        int iHashCode5 = (iFloatToIntBits + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f38551Q;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 961;
        Integer num = this.f38552T;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.swiping_large_list_d_multiroom;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SwipingLargeListDMultiroomBindingModel_{position=0, title=" + this.f38555x + ", subtitle=" + this.f38556y + ", description=" + this.f38548H + ", imageAspectRatio=" + this.f38549L + ", artworkBGColor=" + this.f38550M + ", imageUrl=" + this.f38551Q + ", showProviderName=null, placeholderId=" + this.f38552T + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        C1901b c1901b = this.f38554l;
        if (c1901b != null) {
            c1901b.mo218g(this, aVar, i10);
        }
    }
}
