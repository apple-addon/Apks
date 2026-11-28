package K9;

import J3.C;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f10720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaEntity f10721e;

    public g(String str, String str2, String str3, Long l, MediaEntity mediaEntity) {
        l.g(mediaEntity, "mediaEntity");
        this.f10717a = str;
        this.f10718b = str2;
        this.f10719c = str3;
        this.f10720d = l;
        this.f10721e = mediaEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.c(this.f10717a, gVar.f10717a) && l.c(this.f10718b, gVar.f10718b) && l.c(this.f10719c, gVar.f10719c) && l.c(this.f10720d, gVar.f10720d) && l.c(this.f10721e, gVar.f10721e);
    }

    public final int hashCode() {
        int iA = C.a(C.a(this.f10717a.hashCode() * 31, 31, this.f10718b), 31, this.f10719c);
        Long l = this.f10720d;
        return this.f10721e.hashCode() + ((iA + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "PlaylistEditItem(itemUUID=" + this.f10717a + ", positionUUID=" + this.f10718b + ", mediaId=" + this.f10719c + ", persistentId=" + this.f10720d + ", mediaEntity=" + this.f10721e + ")";
    }
}
