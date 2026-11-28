package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22939i {

    /* JADX INFO: renamed from: a */
    public final Error f76608a;

    /* JADX INFO: renamed from: b */
    public final String f76609b;

    /* JADX INFO: renamed from: c */
    public final Long f76610c;

    public C22939i() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22939i)) {
            return false;
        }
        C22939i c22939i = (C22939i) obj;
        return C19981l.m26521c(this.f76608a, c22939i.f76608a) && C19981l.m26521c(this.f76609b, c22939i.f76609b) && C19981l.m26521c(this.f76610c, c22939i.f76610c);
    }

    public final int hashCode() {
        Error error = this.f76608a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        String str = this.f76609b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f76610c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ResetInviteUrlCollaborationResponse(error=" + this.f76608a + ", inviteUrl=" + this.f76609b + ", inviteExpiryDate=" + this.f76610c + ")";
    }

    public C22939i(Error error, String str, Long l, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        str = (i10 & 2) != 0 ? null : str;
        l = (i10 & 4) != 0 ? null : l;
        this.f76608a = error;
        this.f76609b = str;
        this.f76610c = l;
    }
}
