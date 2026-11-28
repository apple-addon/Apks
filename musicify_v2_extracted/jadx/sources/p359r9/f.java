package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;
import p472x6.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f74882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f74883c;

    public f() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f74881a, fVar.f74881a) && this.f74882b == fVar.f74882b && l.c(this.f74883c, fVar.f74883c);
    }

    public final int hashCode() {
        Error error = this.f74881a;
        int iHashCode = (this.f74882b.hashCode() + ((error == null ? 0 : error.hashCode()) * 31)) * 31;
        Long l = this.f74883c;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "JoinCollaborationResponse(error=" + this.f74881a + ", joinStatus=" + this.f74882b + ", persistentId=" + this.f74883c + ")";
    }

    public f(Error error, b joinStatus, Long l, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        joinStatus = (i10 & 2) != 0 ? b.NOT_JOINED : joinStatus;
        l = (i10 & 4) != 0 ? null : l;
        l.g(joinStatus, "joinStatus");
        this.f74881a = error;
        this.f74882b = joinStatus;
        this.f74883c = l;
    }
}
