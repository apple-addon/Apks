package Fa;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.N;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.r;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends f implements N<c> {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public b0<g, c> f4173Y;

    public g(MediaEntity topResult) {
        kotlin.jvm.internal.l.g(topResult, "topResult");
        this.f4171x = topResult;
        this.f4172y = topResult.getId();
        this.f4167U = "";
    }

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

    @Override // Fa.f
    public final boolean K() {
        return this.f4163L;
    }

    @Override // Fa.f
    public final boolean L() {
        return this.f4168V;
    }

    @Override // Fa.f
    public final boolean M() {
        return this.f4170X;
    }

    @Override // Fa.f
    public final boolean N() {
        return this.f4165Q;
    }

    public final void O(int i10) {
        t();
        this.f4162H = i10;
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int i10, Object obj) {
        c cVar = (c) obj;
        b0<g, c> b0Var = this.f4173Y;
        if (b0Var != null) {
            b0Var.onModelBound(this, cVar, i10);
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g) || !super.equals(obj)) {
            return false;
        }
        g gVar = (g) obj;
        if ((this.f4173Y == null) != (gVar.f4173Y == null)) {
            return false;
        }
        String str = gVar.f4172y;
        String str2 = this.f4172y;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (this.f4162H != gVar.f4162H || this.f4163L != gVar.f4163L || this.f4165Q != gVar.f4165Q || Float.compare(gVar.f4166T, this.f4166T) != 0) {
            return false;
        }
        String str3 = this.f4167U;
        if (str3 == null ? gVar.f4167U != null : !str3.equals(gVar.f4167U)) {
            return false;
        }
        if (this.f4168V != gVar.f4168V) {
            return false;
        }
        String str4 = this.f4169W;
        if (str4 == null ? gVar.f4169W == null : str4.equals(gVar.f4169W)) {
            return this.f4170X == gVar.f4170X;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f4173Y != null ? 1 : 0)) * 923521;
        String str = this.f4172y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f4162H) * 31) + (this.f4163L ? 1 : 0)) * 31) + (this.f4165Q ? 1 : 0)) * 31;
        float f10 = this.f4166T;
        int iFloatToIntBits = (iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str2 = this.f4167U;
        int iHashCode3 = (((iFloatToIntBits + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f4168V ? 1 : 0)) * 31;
        String str3 = this.f4169W;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f4170X ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final AbstractC3245w o(long j10) {
        super.o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final String toString() {
        return "SearchTopResultModel_{entityId=" + this.f4172y + ", buttonState=" + this.f4162H + ", isAddMusicMode=" + this.f4163L + ", isSelected=" + this.f4165Q + ", downloadProgress=" + this.f4166T + ", pattern=" + this.f4167U + ", isFavorite=" + this.f4168V + ", eyeBrow=" + this.f4169W + ", isNowPlaying=" + this.f4170X + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p054c8.h, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void x(int i10, Object obj) {
        super.x(i10, (c) obj);
    }
}
