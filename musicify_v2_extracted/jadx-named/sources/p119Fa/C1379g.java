package p119Fa;

import android.view.ViewGroup;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10396N;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Fa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1379g extends AbstractC1378f implements InterfaceC10396N<C1375c> {

    /* JADX INFO: renamed from: Y */
    public InterfaceC10411b0<C1379g, C1375c> f4190Y;

    public C1379g(MediaEntity topResult) {
        C19981l.m26525g(topResult, "topResult");
        this.f4188x = topResult;
        this.f4189y = topResult.getId();
        this.f4184U = "";
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: A */
    public final void mo2337A(Object obj) {
        super.mo2337A((C1375c) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: D */
    public final AbstractC10467u mo2338D(ViewGroup viewGroup) {
        return new C1375c();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, AbstractC10467u abstractC10467u) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: H */
    public final void mo2348x(int i10, AbstractC10467u abstractC10467u) {
        super.mo2348x(i10, (C1375c) abstractC10467u);
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: I */
    public final void mo2337A(AbstractC10467u abstractC10467u) {
        super.mo2337A((C1375c) abstractC10467u);
    }

    @Override // p119Fa.AbstractC1378f
    /* JADX INFO: renamed from: K */
    public final boolean mo2369K() {
        return this.f4180L;
    }

    @Override // p119Fa.AbstractC1378f
    /* JADX INFO: renamed from: L */
    public final boolean mo2370L() {
        return this.f4185V;
    }

    @Override // p119Fa.AbstractC1378f
    /* JADX INFO: renamed from: M */
    public final boolean mo2371M() {
        return this.f4187X;
    }

    @Override // p119Fa.AbstractC1378f
    /* JADX INFO: renamed from: N */
    public final boolean mo2372N() {
        return this.f4182Q;
    }

    /* JADX INFO: renamed from: O */
    public final void m2373O(int i10) {
        m14991t();
        this.f4179H = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10396N
    /* JADX INFO: renamed from: b */
    public final void mo2342b(int i10, Object obj) {
        C1375c c1375c = (C1375c) obj;
        InterfaceC10411b0<C1379g, C1375c> interfaceC10411b0 = this.f4190Y;
        if (interfaceC10411b0 != null) {
            interfaceC10411b0.onModelBound(this, c1375c, i10);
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
        if (!(obj instanceof C1379g) || !super.equals(obj)) {
            return false;
        }
        C1379g c1379g = (C1379g) obj;
        if ((this.f4190Y == null) != (c1379g.f4190Y == null)) {
            return false;
        }
        String str = c1379g.f4189y;
        String str2 = this.f4189y;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (this.f4179H != c1379g.f4179H || this.f4180L != c1379g.f4180L || this.f4182Q != c1379g.f4182Q || Float.compare(c1379g.f4183T, this.f4183T) != 0) {
            return false;
        }
        String str3 = this.f4184U;
        if (str3 == null ? c1379g.f4184U != null : !str3.equals(c1379g.f4184U)) {
            return false;
        }
        if (this.f4185V != c1379g.f4185V) {
            return false;
        }
        String str4 = this.f4186W;
        if (str4 == null ? c1379g.f4186W == null : str4.equals(c1379g.f4186W)) {
            return this.f4187X == c1379g.f4187X;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + (this.f4190Y != null ? 1 : 0)) * 923521;
        String str = this.f4189y;
        int iHashCode2 = (((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f4179H) * 31) + (this.f4180L ? 1 : 0)) * 31) + (this.f4182Q ? 1 : 0)) * 31;
        float f10 = this.f4183T;
        int iFloatToIntBits = (iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        String str2 = this.f4184U;
        int iHashCode3 = (((iFloatToIntBits + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f4185V ? 1 : 0)) * 31;
        String str3 = this.f4186W;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f4187X ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: o */
    public final AbstractC10469w mo2346o(long j10) {
        super.mo2346o(j10);
        return this;
    }

    @Override // com.airbnb.epoxy.AbstractC10469w
    public final String toString() {
        return "SearchTopResultModel_{entityId=" + this.f4189y + ", buttonState=" + this.f4179H + ", isAddMusicMode=" + this.f4180L + ", isSelected=" + this.f4182Q + ", downloadProgress=" + this.f4183T + ", pattern=" + this.f4184U + ", isFavorite=" + this.f4185V + ", eyeBrow=" + this.f4186W + ", isNowPlaying=" + this.f4187X + "}" + super.toString();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ void mo2347w(float f10, float f11, int i10, int i11, Object obj) {
    }

    @Override // p579c8.AbstractC10157h, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: x */
    public final void mo2348x(int i10, Object obj) {
        super.mo2348x(i10, (C1375c) obj);
    }
}
