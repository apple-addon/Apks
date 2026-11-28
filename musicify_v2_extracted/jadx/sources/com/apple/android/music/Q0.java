package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q0 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Boolean f38160H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f38161L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f38162M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f38163Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Boolean f38164T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f38165U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f38166V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f38167W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p297o7.q0 f38168k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f38169x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f38170y;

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
        if (!viewDataBinding.j0(BR.imageUrl, this.l)) {
            throw new IllegalStateException("The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(26, this.f38169x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(84, this.f38170y)) {
            throw new IllegalStateException("The attribute collectionArtworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isDarkArtwork, this.f38160H)) {
            throw new IllegalStateException("The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, null)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f38161L)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f38162M)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(131, Integer.valueOf(this.f38163Q))) {
            throw new IllegalStateException("The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isSelected, this.f38164T)) {
            throw new IllegalStateException("The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isPreviewPlaying, Boolean.valueOf(this.f38165U))) {
            throw new IllegalStateException("The attribute isPreviewPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(338, Float.valueOf(this.f38166V))) {
            throw new IllegalStateException("The attribute previewProgress was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(this.f38167W))) {
            throw new IllegalStateException("The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof Q0)) {
            K(viewDataBinding);
            return;
        }
        Q0 q2 = (Q0) abstractC3245w;
        String str = this.l;
        if (str == null ? q2.l != null : !str.equals(q2.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        String str2 = this.f38169x;
        if (str2 == null ? q2.f38169x != null : !str2.equals(q2.f38169x)) {
            viewDataBinding.j0(26, this.f38169x);
        }
        Integer num = this.f38170y;
        if (num == null ? q2.f38170y != null : !num.equals(q2.f38170y)) {
            viewDataBinding.j0(84, this.f38170y);
        }
        Boolean bool = this.f38160H;
        if (bool == null ? q2.f38160H != null : !bool.equals(q2.f38160H)) {
            viewDataBinding.j0(BR.isDarkArtwork, this.f38160H);
        }
        String str3 = this.f38161L;
        if (str3 == null ? q2.f38161L != null : !str3.equals(q2.f38161L)) {
            viewDataBinding.j0(BR.title, this.f38161L);
        }
        String str4 = this.f38162M;
        if (str4 == null ? q2.f38162M != null : !str4.equals(q2.f38162M)) {
            viewDataBinding.j0(BR.subtitle, this.f38162M);
        }
        int i10 = this.f38163Q;
        if (i10 != q2.f38163Q) {
            viewDataBinding.j0(131, Integer.valueOf(i10));
        }
        Boolean bool2 = this.f38164T;
        if (bool2 == null ? q2.f38164T != null : !bool2.equals(q2.f38164T)) {
            viewDataBinding.j0(BR.isSelected, this.f38164T);
        }
        boolean z10 = this.f38165U;
        if (z10 != q2.f38165U) {
            viewDataBinding.j0(BR.isPreviewPlaying, Boolean.valueOf(z10));
        }
        if (Float.compare(q2.f38166V, this.f38166V) != 0) {
            viewDataBinding.j0(338, Float.valueOf(this.f38166V));
        }
        boolean z11 = this.f38167W;
        if (z11 != q2.f38167W) {
            viewDataBinding.j0(BR.isExplicit, Boolean.valueOf(z11));
        }
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        p297o7.q0 q0Var = this.f38168k;
        if (q0Var != null) {
            q0Var.onModelBound(this, aVar, i10);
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
        String str2;
        Integer num;
        Boolean bool;
        String str3;
        String str4;
        Boolean bool2;
        if (obj != this) {
            if ((obj instanceof Q0) && super.equals(obj)) {
                Q0 q2 = (Q0) obj;
                if ((this.f38168k == null) == (q2.f38168k == null) && ((str = this.l) == null ? q2.l == null : str.equals(q2.l)) && ((str2 = this.f38169x) == null ? q2.f38169x == null : str2.equals(q2.f38169x)) && ((num = this.f38170y) == null ? q2.f38170y == null : num.equals(q2.f38170y)) && ((bool = this.f38160H) == null ? q2.f38160H == null : bool.equals(q2.f38160H)) && ((str3 = this.f38161L) == null ? q2.f38161L == null : str3.equals(q2.f38161L)) && ((str4 = this.f38162M) == null ? q2.f38162M == null : str4.equals(q2.f38162M)) && this.f38163Q == q2.f38163Q && ((bool2 = this.f38164T) == null ? q2.f38164T == null : bool2.equals(q2.f38164T)) && this.f38165U == q2.f38165U && Float.compare(q2.f38166V, this.f38166V) == 0 && this.f38167W == q2.f38167W) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f38168k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38169x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f38170y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        Boolean bool = this.f38160H;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 961;
        String str3 = this.f38161L;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38162M;
        int iHashCode7 = (((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.f38163Q) * 31;
        Boolean bool2 = this.f38164T;
        int iHashCode8 = (((iHashCode7 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.f38165U ? 1 : 0)) * 31;
        float f10 = this.f38166V;
        return ((iHashCode8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f38167W ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.recommended_song;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "RecommendedSongBindingModel_{imageUrl=" + this.l + ", artworkBGColor=" + this.f38169x + ", collectionArtworkBGColor=" + this.f38170y + ", isDarkArtwork=" + this.f38160H + ", placeholderId=null, title=" + this.f38161L + ", subtitle=" + this.f38162M + ", entityType=" + this.f38163Q + ", isSelected=" + this.f38164T + ", isPreviewPlaying=" + this.f38165U + ", previewProgress=" + this.f38166V + ", isExplicit=" + this.f38167W + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
