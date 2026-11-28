package p263mc;

import F9.j;
import J3.B;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements InterfaceC5482a, x, InterfaceC5503w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaEntity f65211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65213f;

    public E(String str, String str2, String str3, MediaEntity mediaEntity, String str4, String str5) {
        this.f65208a = str;
        this.f65209b = str2;
        this.f65210c = str3;
        this.f65211d = mediaEntity;
        this.f65212e = str4;
        this.f65213f = str5;
    }

    @Override // p263mc.InterfaceC5482a
    public final MediaEntity a() {
        return this.f65211d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f65208a.equals(e10.f65208a) && l.c(this.f65209b, e10.f65209b) && l.c(this.f65210c, e10.f65210c) && this.f65211d.equals(e10.f65211d) && l.c(this.f65212e, e10.f65212e) && l.c(this.f65213f, e10.f65213f);
    }

    @Override // p263mc.InterfaceC5482a
    public final String getArtworkUrl() {
        return this.f65210c;
    }

    @Override // p263mc.InterfaceC5503w
    public final String getCaption() {
        return this.f65213f;
    }

    @Override // p263mc.x
    public final String getSubtitle() {
        return this.f65212e;
    }

    @Override // p263mc.InterfaceC5482a
    public final String getTitle() {
        return this.f65209b;
    }

    public final int hashCode() {
        int iHashCode = this.f65208a.hashCode() * 31;
        String str = this.f65209b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65210c;
        int iB = j.b(j.b((this.f65211d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, true), 31, false);
        String str3 = this.f65212e;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65213f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isActive() {
        return true;
    }

    @Override // p263mc.InterfaceC5482a
    public final boolean isExplicit() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NowPlayingSlotEntity(id=");
        sb2.append(this.f65208a);
        sb2.append(", title=");
        sb2.append(this.f65209b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f65210c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f65211d);
        sb2.append(", isActive=true, isExplicit=false, subtitle=");
        sb2.append(this.f65212e);
        sb2.append(", caption=");
        return B.a(sb2, this.f65213f, ")");
    }
}
