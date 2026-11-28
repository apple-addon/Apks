package p263mc;

import F9.j;
import J3.B;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G implements InterfaceC5482a, x, InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaEntity f65226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65230h;

    public G(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, String str5) {
        this.f65223a = str;
        this.f65224b = str2;
        this.f65225c = str3;
        this.f65226d = mediaEntity;
        this.f65227e = z10;
        this.f65228f = z11;
        this.f65229g = str4;
        this.f65230h = str5;
    }

    @Override // p263mc.InterfaceC5482a
    public final MediaEntity a() {
        return this.f65226d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return l.c(this.f65223a, g10.f65223a) && l.c(this.f65224b, g10.f65224b) && l.c(this.f65225c, g10.f65225c) && l.c(this.f65226d, g10.f65226d) && this.f65227e == g10.f65227e && this.f65228f == g10.f65228f && l.c(this.f65229g, g10.f65229g) && l.c(this.f65230h, g10.f65230h);
    }

    @Override // p263mc.InterfaceC5482a
    public final String getArtworkUrl() {
        return this.f65225c;
    }

    @Override // p263mc.InterfaceC5503w
    public final String getCaption() {
        return this.f65230h;
    }

    @Override // p263mc.x
    public final String getSubtitle() {
        return this.f65229g;
    }

    @Override // p263mc.InterfaceC5482a
    public final String getTitle() {
        return this.f65224b;
    }

    public final int hashCode() {
        int iHashCode = this.f65223a.hashCode() * 31;
        String str = this.f65224b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65225c;
        int iB = j.b(j.b((this.f65226d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f65227e), 31, this.f65228f);
        String str3 = this.f65229g;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65230h;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
        return this.f65227e;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
        return this.f65228f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RadioEntity(id=");
        sb2.append(this.f65223a);
        sb2.append(", title=");
        sb2.append(this.f65224b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f65225c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f65226d);
        sb2.append(", isActive=");
        sb2.append(this.f65227e);
        sb2.append(", isExplicit=");
        sb2.append(this.f65228f);
        sb2.append(", subtitle=");
        sb2.append(this.f65229g);
        sb2.append(", caption=");
        return B.a(sb2, this.f65230h, ")");
    }
}
