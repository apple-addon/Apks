package com.apple.android.music;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.fragment.C3332x;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3617l1 extends AbstractC3235l implements com.airbnb.epoxy.N<AbstractC3235l.a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f43635H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f43636L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3332x f43637k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f43638x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f43639y;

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
        if (!viewDataBinding.j0(26, this.f43638x)) {
            throw new IllegalStateException("The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(323, this.f43639y)) {
            throw new IllegalStateException("The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.title, this.f43635H)) {
            throw new IllegalStateException("The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
        if (!viewDataBinding.j0(BR.subtitle, this.f43636L)) {
            throw new IllegalStateException("The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout.");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC3235l
    public final void L(AbstractC3245w abstractC3245w, ViewDataBinding viewDataBinding) {
        if (!(abstractC3245w instanceof C3617l1)) {
            K(viewDataBinding);
            return;
        }
        C3617l1 c3617l1 = (C3617l1) abstractC3245w;
        String str = this.l;
        if (str == null ? c3617l1.l != null : !str.equals(c3617l1.l)) {
            viewDataBinding.j0(BR.imageUrl, this.l);
        }
        String str2 = this.f43638x;
        if (str2 == null ? c3617l1.f43638x != null : !str2.equals(c3617l1.f43638x)) {
            viewDataBinding.j0(26, this.f43638x);
        }
        Integer num = this.f43639y;
        if (num == null ? c3617l1.f43639y != null : !num.equals(c3617l1.f43639y)) {
            viewDataBinding.j0(323, this.f43639y);
        }
        String str3 = this.f43635H;
        if (str3 == null ? c3617l1.f43635H != null : !str3.equals(c3617l1.f43635H)) {
            viewDataBinding.j0(BR.title, this.f43635H);
        }
        String str4 = this.f43636L;
        String str5 = c3617l1.f43636L;
        if (str4 != null) {
            if (str4.equals(str5)) {
                return;
            }
        } else if (str5 == null) {
            return;
        }
        viewDataBinding.j0(BR.subtitle, this.f43636L);
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        C3332x c3332x = this.f43637k;
        if (c3332x != null) {
            c3332x.onModelBound(this, aVar, i10);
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
        String str3;
        String str4;
        if (obj != this) {
            if ((obj instanceof C3617l1) && super.equals(obj)) {
                C3617l1 c3617l1 = (C3617l1) obj;
                if ((this.f43637k == null) == (c3617l1.f43637k == null) && ((str = this.l) == null ? c3617l1.l == null : str.equals(c3617l1.l)) && ((str2 = this.f43638x) == null ? c3617l1.f43638x == null : str2.equals(c3617l1.f43638x)) && ((num = this.f43639y) == null ? c3617l1.f43639y == null : num.equals(c3617l1.f43639y)) && ((str3 = this.f43635H) == null ? c3617l1.f43635H == null : str3.equals(c3617l1.f43635H)) && ((str4 = this.f43636L) == null ? c3617l1.f43636L == null : str4.equals(c3617l1.f43636L))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f43637k != null ? 1 : 0)) * 923521;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43638x;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f43639y;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str3 = this.f43635H;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f43636L;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.song_credits_page_header;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SongCreditsPageHeaderBindingModel_{imageUrl=" + this.l + ", artworkBGColor=" + this.f43638x + ", placeholderId=" + this.f43639y + ", title=" + this.f43635H + ", subtitle=" + this.f43636L + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void x(int i10, Object obj) {
    }
}
