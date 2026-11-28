package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f74874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p472x6.b f74875c;

    public b() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f74873a, bVar.f74873a) && l.c(this.f74874b, bVar.f74874b) && this.f74875c == bVar.f74875c;
    }

    public final int hashCode() {
        Error error = this.f74873a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        Boolean bool = this.f74874b;
        return this.f74875c.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CanJoinCollaborationResponse(error=" + this.f74873a + ", openInvitation=" + this.f74874b + ", joinStatus=" + this.f74875c + ")";
    }

    public b(Error error, Boolean bool, p472x6.b joinStatus, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        bool = (i10 & 2) != 0 ? null : bool;
        joinStatus = (i10 & 4) != 0 ? p472x6.b.UKNOWN : joinStatus;
        l.g(joinStatus, "joinStatus");
        this.f74873a = error;
        this.f74874b = bool;
        this.f74875c = joinStatus;
    }
}
