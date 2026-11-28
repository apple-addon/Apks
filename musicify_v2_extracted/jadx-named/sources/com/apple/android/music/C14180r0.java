package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14180r0 extends AbstractC10432l implements InterfaceC10396N<AbstractC10432l.a> {

    /* JADX INFO: renamed from: k */
    public InterfaceC10411b0<C14180r0, AbstractC10432l.a> f49281k;

    /* JADX INFO: renamed from: l */
    public InterfaceC10427i0<C14180r0, AbstractC10432l.a> f49282l;

    /* JADX INFO: renamed from: x */
    public String f49283x;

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
        InterfaceC10427i0<C14180r0, AbstractC10432l.a> interfaceC10427i0 = this.f49282l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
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
        if (!viewDataBinding.mo11688j0(C13449BR.title, this.f49283x)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10432l
    /* JADX INFO: renamed from: L */
    public final void mo14957L(AbstractC10469w abstractC10469w, ViewDataBinding viewDataBinding) {
        if (!(abstractC10469w instanceof C14180r0)) {
            mo14956K(viewDataBinding);
            return;
        }
        String str = this.f49283x;
        String str2 = ((C14180r0) abstractC10469w).f49283x;
        if (str != null) {
            if (str.equals(str2)) {
                return;
            }
        } else if (str2 == null) {
            return;
        }
        viewDataBinding.mo11688j0(C13449BR.title, this.f49283x);
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10411b0<C14180r0, AbstractC10432l.a> interfaceC10411b0 = this.f49281k;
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C14180r0) || !super.equals(obj)) {
            return false;
        }
        C14180r0 c14180r0 = (C14180r0) obj;
        if ((this.f49281k == null) != (c14180r0.f49281k == null)) {
            return false;
        }
        if ((this.f49282l == null) != (c14180r0.f49282l == null)) {
            return false;
        }
        String str = this.f49283x;
        return str == null ? c14180r0.f49283x == null : str.equals(c14180r0.f49283x);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + (this.f49281k != null ? 1 : 0)) * 961) + (this.f49282l == null ? 0 : 1)) * 961;
        String str = this.f49283x;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: l */
    public final int mo2345l() {
        return R.layout.link_item_param_basic_types;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "LinkItemParamBasicTypesBindingModel_{title=" + this.f49283x + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        InterfaceC10427i0<C14180r0, AbstractC10432l.a> interfaceC10427i0 = this.f49282l;
        if (interfaceC10427i0 != null) {
            interfaceC10427i0.mo218g(this, aVar, i10);
        }
    }
}
