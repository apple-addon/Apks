package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f74890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f74891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f74892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f74893e;

    public j() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return l.c(this.f74889a, jVar.f74889a) && l.c(this.f74890b, jVar.f74890b) && l.c(this.f74891c, jVar.f74891c) && l.c(this.f74892d, jVar.f74892d) && l.c(this.f74893e, jVar.f74893e);
    }

    public final int hashCode() {
        Error error = this.f74889a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        String str = this.f74890b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f74891c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.f74892d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l10 = this.f74893e;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String toString() {
        return "StartCollaborationResponse(error=" + this.f74889a + ", inviteUrl=" + this.f74890b + ", inviteExpiryDate=" + this.f74891c + ", isInvitationTypeOpen=" + this.f74892d + ", persistentId=" + this.f74893e + ")";
    }

    public j(Error error, String str, Long l, Long l10, int i10) {
        Boolean bool = Boolean.FALSE;
        error = (i10 & 1) != 0 ? null : error;
        str = (i10 & 2) != 0 ? null : str;
        l = (i10 & 4) != 0 ? null : l;
        bool = (i10 & 8) != 0 ? null : bool;
        l10 = (i10 & 16) != 0 ? null : l10;
        this.f74889a = error;
        this.f74890b = str;
        this.f74891c = l;
        this.f74892d = bool;
        this.f74893e = l10;
    }
}
