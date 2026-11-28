package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;
import p947x6.EnumC24915b;

/* JADX INFO: renamed from: r9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22932b {

    /* JADX INFO: renamed from: a */
    public final Error f76595a;

    /* JADX INFO: renamed from: b */
    public final Boolean f76596b;

    /* JADX INFO: renamed from: c */
    public final EnumC24915b f76597c;

    public C22932b() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22932b)) {
            return false;
        }
        C22932b c22932b = (C22932b) obj;
        return C19981l.m26521c(this.f76595a, c22932b.f76595a) && C19981l.m26521c(this.f76596b, c22932b.f76596b) && this.f76597c == c22932b.f76597c;
    }

    public final int hashCode() {
        Error error = this.f76595a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        Boolean bool = this.f76596b;
        return this.f76597c.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CanJoinCollaborationResponse(error=" + this.f76595a + ", openInvitation=" + this.f76596b + ", joinStatus=" + this.f76597c + ")";
    }

    public C22932b(Error error, Boolean bool, EnumC24915b joinStatus, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        bool = (i10 & 2) != 0 ? null : bool;
        joinStatus = (i10 & 4) != 0 ? EnumC24915b.UKNOWN : joinStatus;
        C19981l.m26525g(joinStatus, "joinStatus");
        this.f76595a = error;
        this.f76596b = bool;
        this.f76597c = joinStatus;
    }
}
