package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;
import p947x6.EnumC24915b;

/* JADX INFO: renamed from: r9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22936f {

    /* JADX INFO: renamed from: a */
    public final Error f76603a;

    /* JADX INFO: renamed from: b */
    public final EnumC24915b f76604b;

    /* JADX INFO: renamed from: c */
    public final Long f76605c;

    public C22936f() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22936f)) {
            return false;
        }
        C22936f c22936f = (C22936f) obj;
        return C19981l.m26521c(this.f76603a, c22936f.f76603a) && this.f76604b == c22936f.f76604b && C19981l.m26521c(this.f76605c, c22936f.f76605c);
    }

    public final int hashCode() {
        Error error = this.f76603a;
        int iHashCode = (this.f76604b.hashCode() + ((error == null ? 0 : error.hashCode()) * 31)) * 31;
        Long l = this.f76605c;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "JoinCollaborationResponse(error=" + this.f76603a + ", joinStatus=" + this.f76604b + ", persistentId=" + this.f76605c + ")";
    }

    public C22936f(Error error, EnumC24915b joinStatus, Long l, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        joinStatus = (i10 & 2) != 0 ? EnumC24915b.NOT_JOINED : joinStatus;
        l = (i10 & 4) != 0 ? null : l;
        C19981l.m26525g(joinStatus, "joinStatus");
        this.f76603a = error;
        this.f76604b = joinStatus;
        this.f76605c = l;
    }
}
