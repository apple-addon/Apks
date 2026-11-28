package p263mc;

import F9.j;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: mc.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5496o implements InterfaceC5482a, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaEntity f65401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f65405h;

    public C5496o(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, Integer num) {
        this.f65398a = str;
        this.f65399b = str2;
        this.f65400c = str3;
        this.f65401d = mediaEntity;
        this.f65402e = z10;
        this.f65403f = z11;
        this.f65404g = str4;
        this.f65405h = num;
    }

    @Override // p263mc.InterfaceC5482a
    public final MediaEntity a() {
        return this.f65401d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5496o)) {
            return false;
        }
        C5496o c5496o = (C5496o) obj;
        return l.c(this.f65398a, c5496o.f65398a) && l.c(this.f65399b, c5496o.f65399b) && l.c(this.f65400c, c5496o.f65400c) && l.c(this.f65401d, c5496o.f65401d) && this.f65402e == c5496o.f65402e && this.f65403f == c5496o.f65403f && l.c(this.f65404g, c5496o.f65404g) && l.c(this.f65405h, c5496o.f65405h);
    }

    @Override // p263mc.InterfaceC5482a
    public final String getArtworkUrl() {
        return this.f65400c;
    }

    @Override // p263mc.x
    public final String getSubtitle() {
        return this.f65404g;
    }

    @Override // p263mc.InterfaceC5482a
    public final String getTitle() {
        return this.f65399b;
    }

    public final int hashCode() {
        int iHashCode = this.f65398a.hashCode() * 31;
        String str = this.f65399b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65400c;
        int iB = j.b(j.b((this.f65401d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f65402e), 31, this.f65403f);
        String str3 = this.f65404g;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f65405h;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
        return this.f65402e;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
        return this.f65403f;
    }

    public final String toString() {
        return "ChartsEntity(id=" + this.f65398a + ", title=" + this.f65399b + ", artworkUrl=" + this.f65400c + ", mediaEntity=" + this.f65401d + ", isActive=" + this.f65402e + ", isExplicit=" + this.f65403f + ", subtitle=" + this.f65404g + ", index=" + this.f65405h + ")";
    }
}
