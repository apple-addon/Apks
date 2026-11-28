package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f74887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f74888c;

    public i() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return l.c(this.f74886a, iVar.f74886a) && l.c(this.f74887b, iVar.f74887b) && l.c(this.f74888c, iVar.f74888c);
    }

    public final int hashCode() {
        Error error = this.f74886a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        String str = this.f74887b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f74888c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ResetInviteUrlCollaborationResponse(error=" + this.f74886a + ", inviteUrl=" + this.f74887b + ", inviteExpiryDate=" + this.f74888c + ")";
    }

    public i(Error error, String str, Long l, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        str = (i10 & 2) != 0 ? null : str;
        l = (i10 & 4) != 0 ? null : l;
        this.f74886a = error;
        this.f74887b = str;
        this.f74888c = l;
    }
}
