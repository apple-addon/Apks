package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22940j {

    /* JADX INFO: renamed from: a */
    public final Error f76611a;

    /* JADX INFO: renamed from: b */
    public final String f76612b;

    /* JADX INFO: renamed from: c */
    public final Long f76613c;

    /* JADX INFO: renamed from: d */
    public final Boolean f76614d;

    /* JADX INFO: renamed from: e */
    public final Long f76615e;

    public C22940j() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22940j)) {
            return false;
        }
        C22940j c22940j = (C22940j) obj;
        return C19981l.m26521c(this.f76611a, c22940j.f76611a) && C19981l.m26521c(this.f76612b, c22940j.f76612b) && C19981l.m26521c(this.f76613c, c22940j.f76613c) && C19981l.m26521c(this.f76614d, c22940j.f76614d) && C19981l.m26521c(this.f76615e, c22940j.f76615e);
    }

    public final int hashCode() {
        Error error = this.f76611a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        String str = this.f76612b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f76613c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.f76614d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l10 = this.f76615e;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String toString() {
        return "StartCollaborationResponse(error=" + this.f76611a + ", inviteUrl=" + this.f76612b + ", inviteExpiryDate=" + this.f76613c + ", isInvitationTypeOpen=" + this.f76614d + ", persistentId=" + this.f76615e + ")";
    }

    public C22940j(Error error, String str, Long l, Long l10, int i10) {
        Boolean bool = Boolean.FALSE;
        error = (i10 & 1) != 0 ? null : error;
        str = (i10 & 2) != 0 ? null : str;
        l = (i10 & 4) != 0 ? null : l;
        bool = (i10 & 8) != 0 ? null : bool;
        l10 = (i10 & 16) != 0 ? null : l10;
        this.f76611a = error;
        this.f76612b = str;
        this.f76613c = l;
        this.f76614d = bool;
        this.f76615e = l10;
    }
}
