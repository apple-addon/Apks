package Fa;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.r;
import com.apple.android.music.R;
import com.apple.android.music.search.fragments.viewpager.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends m implements N<c> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public B f4202W;

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void A(Object obj) {
        super.A((c) obj);
    }

    @Override // com.airbnb.epoxy.D
    public final AbstractC3243u D(ViewGroup viewGroup) {
        return new c();
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, AbstractC3243u abstractC3243u) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: H */
    public final void x(int i10, AbstractC3243u abstractC3243u) {
        super.x(i10, (c) abstractC3243u);
    }

    @Override // p054c8.h, com.airbnb.epoxy.D
    /* JADX INFO: renamed from: I */
    public final void A(AbstractC3243u abstractC3243u) {
        super.A((c) abstractC3243u);
    }

    @Override // Fa.m
    public final boolean K() {
        return this.f4194L;
    }

    @Override // Fa.m
    public final boolean L() {
        return this.f4197T;
    }

    @Override // Fa.m
    public final boolean M() {
        return this.f4199V;
    }

    @Override // Fa.m
    public final boolean N() {
        return this.f4195M;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        c cVar = (c) obj;
        B b10 = this.f4202W;
        if (b10 != null) {
            b10.onModelBound(this, cVar, i10);
        }
        B(i10, "The model was changed during the bind call.");
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int i10, Object obj) {
        B(i10, "The model was changed between being added to the controller and being bound.");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void d(r rVar) {
        rVar.addInternal(this);
        e(rVar);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof n) && super.equals(obj)) {
                n nVar = (n) obj;
                if ((this.f4202W == null) == (nVar.f4202W == null)) {
                    String str = nVar.f4201y;
                    String str2 = this.f4201y;
                    if (str2 == null ? str == null : str2.equals(str)) {
                        if (this.f4193H == nVar.f4193H && this.f4194L == nVar.f4194L && this.f4195M == nVar.f4195M && Float.compare(nVar.f4196Q, this.f4196Q) == 0 && this.f4197T == nVar.f4197T && this.f4199V == nVar.f4199V) {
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
        int iHashCode = ((super.hashCode() * 31) + (this.f4202W != null ? 1 : 0)) * 923521;
        String str = this.f4201y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f4193H) * 31) + (this.f4194L ? 1 : 0)) * 31) + (this.f4195M ? 1 : 0)) * 31;
        float f10 = this.f4196Q;
        return ((((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + (this.f4197T ? 1 : 0)) * 31) + (this.f4199V ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
        return R.layout.search_list_a;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SingleSearchResultModel_{mediaEntity=" + this.f4201y + ", buttonState=" + this.f4193H + ", isAddMusicMode=" + this.f4194L + ", isSelected=" + this.f4195M + ", downloadProgress=" + this.f4196Q + ", isFavorite=" + this.f4197T + ", isNowPlaying=" + this.f4199V + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        super.x(i10, (c) obj);
    }
}
