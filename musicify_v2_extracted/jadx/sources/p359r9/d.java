package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f74879b;

    public d() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.c(this.f74878a, dVar.f74878a) && l.c(this.f74879b, dVar.f74879b);
    }

    public final int hashCode() {
        Error error = this.f74878a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        Long l = this.f74879b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "EndCollaborationResponse(error=" + this.f74878a + ", persistentId=" + this.f74879b + ")";
    }

    public d(Error error, Long l, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        l = (i10 & 2) != 0 ? null : l;
        this.f74878a = error;
        this.f74879b = l;
    }
}
