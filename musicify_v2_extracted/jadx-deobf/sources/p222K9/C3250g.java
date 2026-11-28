package p222K9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;

/* JADX INFO: renamed from: K9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3250g {

    /* JADX INFO: renamed from: a */
    public final String f10839a;

    /* JADX INFO: renamed from: b */
    public final String f10840b;

    /* JADX INFO: renamed from: c */
    public final String f10841c;

    /* JADX INFO: renamed from: d */
    public final Long f10842d;

    /* JADX INFO: renamed from: e */
    public final MediaEntity f10843e;

    public C3250g(String str, String str2, String str3, Long l, MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        this.f10839a = str;
        this.f10840b = str2;
        this.f10841c = str3;
        this.f10842d = l;
        this.f10843e = mediaEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3250g)) {
            return false;
        }
        C3250g c3250g = (C3250g) obj;
        return C19981l.m26521c(this.f10839a, c3250g.f10839a) && C19981l.m26521c(this.f10840b, c3250g.f10840b) && C19981l.m26521c(this.f10841c, c3250g.f10841c) && C19981l.m26521c(this.f10842d, c3250g.f10842d) && C19981l.m26521c(this.f10843e, c3250g.f10843e);
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(C2448C.m3853a(this.f10839a.hashCode() * 31, 31, this.f10840b), 31, this.f10841c);
        Long l = this.f10842d;
        return this.f10843e.hashCode() + ((iM3853a + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "PlaylistEditItem(itemUUID=" + this.f10839a + ", positionUUID=" + this.f10840b + ", mediaId=" + this.f10841c + ", persistentId=" + this.f10842d + ", mediaEntity=" + this.f10843e + ")";
    }
}
