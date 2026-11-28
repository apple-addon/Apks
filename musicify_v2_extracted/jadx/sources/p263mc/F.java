package p263mc;

import F9.j;
import J3.B;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F implements InterfaceC5482a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaEntity f65217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f65219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f65221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f65222i;

    public F(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, Integer num, String str5) {
        this.f65214a = str;
        this.f65215b = str2;
        this.f65216c = str3;
        this.f65217d = mediaEntity;
        this.f65218e = z10;
        this.f65219f = z11;
        this.f65220g = str4;
        this.f65221h = num;
        this.f65222i = str5;
    }

    @Override // p263mc.InterfaceC5482a
    public final MediaEntity a() {
        return this.f65217d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return l.c(this.f65214a, f10.f65214a) && l.c(this.f65215b, f10.f65215b) && l.c(this.f65216c, f10.f65216c) && l.c(this.f65217d, f10.f65217d) && this.f65218e == f10.f65218e && this.f65219f == f10.f65219f && l.c(this.f65220g, f10.f65220g) && l.c(this.f65221h, f10.f65221h) && l.c(this.f65222i, f10.f65222i);
    }

    @Override // p263mc.InterfaceC5482a
    public final String getArtworkUrl() {
        return this.f65216c;
    }

    @Override // p263mc.InterfaceC5482a
    public final String getTitle() {
        return this.f65215b;
    }

    public final int hashCode() {
        int iHashCode = this.f65214a.hashCode() * 31;
        String str = this.f65215b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65216c;
        int iB = j.b(j.b((this.f65217d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f65218e), 31, this.f65219f);
        String str3 = this.f65220g;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f65221h;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f65222i;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
        return this.f65218e;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
        return this.f65219f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PinsEntity(id=");
        sb2.append(this.f65214a);
        sb2.append(", title=");
        sb2.append(this.f65215b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f65216c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f65217d);
        sb2.append(", isActive=");
        sb2.append(this.f65218e);
        sb2.append(", isExplicit=");
        sb2.append(this.f65219f);
        sb2.append(", catalogId=");
        sb2.append(this.f65220g);
        sb2.append(", pinAction=");
        sb2.append(this.f65221h);
        sb2.append(", albumAdamId=");
        return B.a(sb2, this.f65222i, ")");
    }
}
