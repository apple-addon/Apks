package p263mc;

import F9.j;
import J3.B;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I implements InterfaceC5482a, x, InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaEntity f65240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f65245i;

    public I(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, String str5, String str6) {
        this.f65237a = str;
        this.f65238b = str2;
        this.f65239c = str3;
        this.f65240d = mediaEntity;
        this.f65241e = z10;
        this.f65242f = z11;
        this.f65243g = str4;
        this.f65244h = str5;
        this.f65245i = str6;
    }

    @Override // p263mc.InterfaceC5482a
    public final MediaEntity a() {
        return this.f65240d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return l.c(this.f65237a, i10.f65237a) && l.c(this.f65238b, i10.f65238b) && l.c(this.f65239c, i10.f65239c) && l.c(this.f65240d, i10.f65240d) && this.f65241e == i10.f65241e && this.f65242f == i10.f65242f && l.c(this.f65243g, i10.f65243g) && l.c(this.f65244h, i10.f65244h) && l.c(this.f65245i, i10.f65245i);
    }

    @Override // p263mc.InterfaceC5482a
    public final String getArtworkUrl() {
        return this.f65239c;
    }

    @Override // p263mc.InterfaceC5503w
    public final String getCaption() {
        return this.f65244h;
    }

    @Override // p263mc.x
    public final String getSubtitle() {
        return this.f65243g;
    }

    @Override // p263mc.InterfaceC5482a
    public final String getTitle() {
        return this.f65238b;
    }

    public final int hashCode() {
        int iHashCode = this.f65237a.hashCode() * 31;
        String str = this.f65238b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65239c;
        int iB = j.b(j.b((this.f65240d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f65241e), 31, this.f65242f);
        String str3 = this.f65243g;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65244h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65245i;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
        return this.f65241e;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
        return this.f65242f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecommendationsEntity(id=");
        sb2.append(this.f65237a);
        sb2.append(", title=");
        sb2.append(this.f65238b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f65239c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f65240d);
        sb2.append(", isActive=");
        sb2.append(this.f65241e);
        sb2.append(", isExplicit=");
        sb2.append(this.f65242f);
        sb2.append(", subtitle=");
        sb2.append(this.f65243g);
        sb2.append(", caption=");
        sb2.append(this.f65244h);
        sb2.append(", catalogId=");
        return B.a(sb2, this.f65245i, ")");
    }
}
