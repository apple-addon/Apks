package p263mc;

import F9.j;
import J3.B;
import J3.C;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H implements InterfaceC5482a, x, InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaEntity f65234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65236f;

    public H(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, String str4) {
        this.f65231a = str;
        this.f65232b = str2;
        this.f65233c = str3;
        this.f65234d = mediaEntity;
        this.f65235e = z10;
        this.f65236f = str4;
    }

    @Override // p263mc.InterfaceC5482a
    public final MediaEntity a() {
        return this.f65234d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return this.f65231a.equals(h3.f65231a) && this.f65232b.equals(h3.f65232b) && l.c(this.f65233c, h3.f65233c) && this.f65234d.equals(h3.f65234d) && this.f65235e == h3.f65235e && l.c(this.f65236f, h3.f65236f);
    }

    @Override // p263mc.InterfaceC5482a
    public final String getArtworkUrl() {
        return this.f65233c;
    }

    @Override // p263mc.InterfaceC5503w
    public final String getCaption() {
        return null;
    }

    @Override // p263mc.x
    public final String getSubtitle() {
        return this.f65236f;
    }

    @Override // p263mc.InterfaceC5482a
    public final String getTitle() {
        return this.f65232b;
    }

    public final int hashCode() {
        int iA = C.a(this.f65231a.hashCode() * 31, 31, this.f65232b);
        String str = this.f65233c;
        int iB = j.b(j.b((this.f65234d.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, false), 31, this.f65235e);
        String str2 = this.f65236f;
        return (iB + (str2 != null ? str2.hashCode() : 0)) * 31;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
        return false;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
        return this.f65235e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecentlyPlayedEntity(id=");
        sb2.append(this.f65231a);
        sb2.append(", title=");
        sb2.append(this.f65232b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f65233c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f65234d);
        sb2.append(", isActive=false, isExplicit=");
        sb2.append(this.f65235e);
        sb2.append(", subtitle=");
        return B.a(sb2, this.f65236f, ", caption=null)");
    }
}
